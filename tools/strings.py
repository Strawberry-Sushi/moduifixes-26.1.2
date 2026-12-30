"""Lists candidate English strings of the mixin target classes, one block per mod.
usage: python -I tools/strings.py <mods dir> <out dir>   (run from the repo root)
"""
import io, json, os, re, struct, sys, zipfile
sys.path.insert(0, 'tools')
from targets_lib import u2, pool_of

mods, out = sys.argv[1], sys.argv[2]
targets = set()
for f in os.listdir('src/main/java/moduifixes/mixin'):
    targets |= set(re.findall(r'^        "([\w.$]+)"', open('src/main/java/moduifixes/mixin/' + f).read(), re.M))

LOGGY = re.compile(r'^(Failed to (load|parse|read|write|register|encode|decode|sync)|Unknown (packet|payload)|Unable to|Could not|Missing key)')

def good(s):
    t = re.sub(r'§.', '', s).replace('{}', '').strip()
    if not re.search(r'[A-Za-z]{2,}', t) or LOGGY.match(t) or len(t) > 400:
        return False
    if re.fullmatch(r'[a-z0-9_./:\-#]+', t) or re.fullmatch(r'[A-Z0-9_]{4,}', t) and '_' in t:
        return False
    if re.match(r'^(\(L|\(\)|\[[LZIBCSFJD]|L[\w/$]+;)|^[a-z]+[A-Z]|^#|^textures/', t) or re.fullmatch(r'[\w$]+(\.[\w$]+)+', t) or re.fullmatch(r'[\w]+(/[\w.]+)+', t):
        return False
    return ' ' in t or bool(re.match(r'[A-Z]', t))

os.makedirs(out, exist_ok=True)
total = 0
for jar in sorted(os.listdir(mods)):
    z = None
    found = {}
    if not jar.endswith('.jar'):
        continue
    z = zipfile.ZipFile(os.path.join(mods, jar))
    for n in z.namelist():
        if n.endswith('.class') and n[:-6].replace('/', '.') in targets:
            for s in pool_of(z.read(n)):
                s = s.replace('\x01', '{}').replace('\x02', '{}')
                if good(s):
                    found.setdefault(s, n[:-6].split('/')[-1])
    if found:
        name = jar.split('-')[0]
        with open(os.path.join(out, name + '.tsv'), 'w', encoding='utf-8') as f:
            for s, c in sorted(found.items(), key=lambda x: (x[1], x[0])):
                f.write(c + '\t' + json.dumps(s, ensure_ascii=False) + '\n')
        print(name, len(found), sum(map(len, found)))
        total += len(found)
print('total', total)
