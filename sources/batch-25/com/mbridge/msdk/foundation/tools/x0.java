package com.mbridge.msdk.foundation.tools;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: StringSetEncoder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
class x0 implements FastKV.b<Set<String>> {
    public static final x0 a = new x0();

    public String a() {
        return "StringSet";
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public Set<String> a(byte[] bArr, int i, int i2) {
        int i3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (i2 > 0) {
            z zVar = new z(bArr, i);
            int i4 = i + i2;
            while (true) {
                i3 = zVar.b;
                if (i3 >= i4) {
                    break;
                }
                linkedHashSet.add(zVar.e(zVar.g()));
            }
            if (i3 != i4) {
                throw new IllegalArgumentException("Invalid String set");
            }
        }
        return linkedHashSet;
    }

    private x0() {
    }

    public byte[] a(Set<String> set) {
        if (set.isEmpty()) {
            return new byte[0];
        }
        int size = set.size();
        int[] iArr = new int[size];
        String[] strArr = new String[size];
        int iF = 0;
        int i = 0;
        for (String str : set) {
            if (str == null) {
                iF += 5;
                iArr[i] = -1;
            } else {
                int iB = z.b(str);
                strArr[i] = str;
                iArr[i] = iB;
                iF += z.f(iB) + iB;
            }
            i++;
        }
        z zVar = new z(iF);
        for (int i2 = 0; i2 < size; i2++) {
            int i3 = iArr[i2];
            zVar.h(i3);
            if (i3 >= 0) {
                zVar.c(strArr[i2]);
            }
        }
        return zVar.a;
    }
}
