"""Compare isolated Maven outputs using the accepted hierarchy as input."""
import collections
import pathlib
import subprocess
import sys
import xml.etree.ElementTree as xml

base, work, only = map(pathlib.Path, sys.argv[1:])
def cases(root):
    return collections.Counter((case.attrib['classname'], case.attrib['name'])
                               for file in (root/'target/surefire-reports').glob('TEST-*.xml')
                               for case in xml.parse(file).iter('testcase'))

old, new, focused = map(cases, (base, work, only))
assert old.total() == 500 and focused.total() == 18
assert not old & focused and new == old + focused
print(collections.Counter(name.split('.')[-1] for name, test in focused.elements()))
classes = pathlib.Path('target/classes')
cim = pathlib.Path('net/fhirfactory/harmonia/model/cim')
def core(root):
    directory = root/classes/cim.parent/'core'
    return {f.relative_to(directory): f.read_bytes() for f in directory.rglob('*.class')}

baseline = core(base)
assert len(baseline) == 135 and baseline == core(work)
def hierarchy(root):
    path = root/classes/cim
    files = [path/'Element.class', path/'CompositeBusinessElement.class', *(path/'archimate').rglob('*.class')]
    return sorted('.'.join(f.relative_to(root/classes).with_suffix('').parts) for f in files)

types = hierarchy(base)
assert types == hierarchy(work) and len(types) == 81
(base.parent/'types').write_text('\n'.join(types) + '\n')

def api(root):
    lines = subprocess.check_output(['javap', '-protected', '-classpath', str(root/classes), *types],
                                    text=True).splitlines()
    return {line.strip() for line in lines if ' class ' in line or
            any(line.strip().startswith(access + name + '(') for name in types
                for access in ('public ', 'protected '))}

before, after = api(base), api(work)
assert before <= after, before - after
assert sum(' class ' in s for s in before) == 81 and len(before) == 163
assert len(after - before) == 82 and all('ElementDigest' in s for s in after - before)
print('500 retained + 18 focused, 135 core files identical, 81 declarations and 82 constructors retained')
