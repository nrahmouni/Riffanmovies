package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzamk implements zzakr {
    private final zzen zza = new zzen();
    private final zzama zzb = new zzama();

    public final void zza(byte[] bArr, int i, int i2, zzakq zzakqVar, zzdn zzdnVar) {
        zzen zzenVar = this.zza;
        zzenVar.zzJ(bArr, i2 + i);
        zzenVar.zzL(i);
        ArrayList arrayList = new ArrayList();
        try {
            int iZzc = zzenVar.zzc();
            String strZzz = zzenVar.zzz(StandardCharsets.UTF_8);
            if (strZzz == null || !strZzz.startsWith("WEBVTT")) {
                zzenVar.zzL(iZzc);
                throw zzaz.zza("Expected WEBVTT. Got ".concat(String.valueOf(zzenVar.zzz(StandardCharsets.UTF_8))), null);
            }
            while (!TextUtils.isEmpty(zzenVar.zzz(StandardCharsets.UTF_8))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                byte b = -1;
                int iZzc2 = 0;
                while (b == -1) {
                    iZzc2 = zzenVar.zzc();
                    String strZzz2 = zzenVar.zzz(StandardCharsets.UTF_8);
                    if (strZzz2 == null) {
                        b = 0;
                    } else if ("STYLE".equals(strZzz2)) {
                        b = 2;
                    } else {
                        b = strZzz2.startsWith("NOTE") ? (byte) 1 : (byte) 3;
                    }
                }
                zzenVar.zzL(iZzc2);
                if (b == 0) {
                    zzakl.zza(new zzamn(arrayList2), zzakqVar, zzdnVar);
                    return;
                }
                if (b == 1) {
                    while (!TextUtils.isEmpty(zzenVar.zzz(StandardCharsets.UTF_8))) {
                    }
                } else if (b != 2) {
                    zzamc zzamcVarZzc = zzamj.zzc(zzenVar, arrayList);
                    if (zzamcVarZzc != null) {
                        arrayList2.add(zzamcVarZzc);
                    }
                } else {
                    if (!arrayList2.isEmpty()) {
                        throw new IllegalArgumentException("A style block was found after the first cue.");
                    }
                    zzenVar.zzz(StandardCharsets.UTF_8);
                    arrayList.addAll(this.zzb.zzb(zzenVar));
                }
            }
        } catch (zzaz e) {
            throw new IllegalArgumentException(e);
        }
    }
}
