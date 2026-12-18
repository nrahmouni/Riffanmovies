package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class eo extends ek {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static long f751 = -3355755856841908672L;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m893(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (g.ﾇ) {
            g.ﾒ = i;
            char[] cArr2 = new char[cArr.length];
            g.ｋ = 0;
            while (true) {
                int i2 = g.ｋ;
                if (i2 < cArr.length) {
                    cArr2[i2] = (char) (((long) (cArr[i2] ^ (g.ﾒ * i2))) ^ f751);
                    g.ｋ++;
                } else {
                    str2 = new String(cArr2);
                }
            }
        }
        return str2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ek
    /* JADX INFO: renamed from: ﻛ */
    public final boolean mo887(Object obj, Object obj2) {
        StringBuilder sb = new StringBuilder();
        sb.append(m893("布뼄鱤﵁\udabb㮍ᢾ瘠圇둠镂\uf2b6펎ツ\u0e66", 57637 - ((Process.getThreadPriority(0) + 20) >> 6)).intern());
        sb.append(obj);
        sb.append(m893("幠મ\uf730ꎉ౜", 21646 - ((byte) KeyEvent.getModifierMetaStateMask())).intern());
        sb.append(obj2);
        throw new RuntimeException(sb.toString());
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ek
    /* JADX INFO: renamed from: ﾇ */
    public final boolean mo888(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(m893("布뼄鱤﵁\udabb㮍ᢾ瘠圇둠镂\uf2b6펎ツ\u0e66", 57636 - TextUtils.lastIndexOf("", '0')).intern());
        sb.append(str);
        sb.append(m893("幠મ\uf730ꎉ౜", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 21646).intern());
        sb.append(str2);
        throw new RuntimeException(sb.toString());
    }

    public eo(ee eeVar, ee eeVar2, dm dmVar) {
        super(eeVar, eeVar2, dmVar);
    }
}
