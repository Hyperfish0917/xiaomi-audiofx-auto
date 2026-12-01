#!/usr/bin/env python3
"""Release structure checks, independent of APK signature verification and device testing."""
from pathlib import Path
import hashlib, struct, sys, zipfile, zlib

p=Path(sys.argv[1])
raw=p.read_bytes()
with zipfile.ZipFile(p) as apk:
    assert apk.testzip() is None, 'ZIP CRC mismatch'
    assert set(apk.namelist())=={'AndroidManifest.xml','res/drawable/ic_audio.xml','resources.arsc','classes.dex'}
    for item in apk.infolist():
        if item.compress_type==zipfile.ZIP_STORED:
            off=item.header_offset
            name,extra=struct.unpack_from('<HH',raw,off+26)
            assert (off+30+name+extra)%4==0, 'Unaligned '+item.filename
    dex=apk.read('classes.dex')
    assert dex[:4]==b'dex\n' and struct.unpack_from('<I',dex,32)[0]==len(dex)
    assert hashlib.sha1(dex[32:]).digest()==dex[12:32], 'DEX SHA1'
    assert zlib.adler32(dex[12:])&0xffffffff==struct.unpack_from('<I',dex,8)[0], 'DEX Adler32'
    def u32(off):return struct.unpack_from('<I',dex,off)[0]
    def string(off):
        while dex[off]&128:off+=1
        off+=1
        return dex[off:dex.index(b'\0',off)].decode('utf-8',errors='replace')
    strings=[string(u32(u32(60)+i*4)) for i in range(u32(56))]
    types=[strings[u32(u32(68)+i*4)] for i in range(u32(64))]
    classes=[types[u32(u32(100)+i*32)] for i in range(u32(96))]
    assert not any(x.startswith(('Landroid/','Lcom/dolby/')) for x in classes), 'Bundled platform classes'
    for expected in ['Lmi14/audiofx/PlatformSupport;','Lmi14/audiofx/RuntimeApi;',
                     'Ldev/mi14/audiofxauto/PageSyncSupport;']:
        assert expected in classes, 'Missing compatibility class '+expected
    assert 'AFX_AUTO_V65' in strings and 'AFX_AUTO_V64' not in strings
    assert 'V62_SINGLE_ENGINE_FALLBACK; firmware differs from target' not in strings
print('APK_STRUCTURE=PASS; ZIP_CRC=PASS; DEX_HASHES=PASS; ALIGNMENT_4=PASS')
print('UPGRADE_CLASSES=PASS; PLATFORM_CLASSES_NOT_BUNDLED=PASS; PROBE_V65=PASS')
print('APK_SHA256='+hashlib.sha256(raw).hexdigest())
