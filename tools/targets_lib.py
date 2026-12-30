import struct

def u2(b, o): return struct.unpack_from('>H', b, o)[0]

def pool_of(b):
    """String constants and string-concatenation recipes of a class."""
    n = u2(b, 8); pool = [None] * n; strings = []; o = 10; i = 1
    while i < n:
        t = b[o]; o += 1
        if t == 1:
            l = u2(b, o); pool[i] = b[o+2:o+2+l].decode('utf-8', 'replace'); o += 2 + l
        elif t in (3, 4): o += 4
        elif t in (5, 6): o += 8; i += 1
        elif t == 8: strings.append(u2(b, o)); o += 2
        elif t in (7, 16, 19, 20): o += 2
        elif t in (9, 10, 11, 12, 17, 18): o += 4
        elif t == 15: o += 3
        else: raise ValueError(t)
        i += 1
    return [pool[k] for k in strings]
