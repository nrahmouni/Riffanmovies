package com.google.android.gms.internal.ads;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.io.UnsupportedEncodingException;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class zzarg extends zzaqb {
    private final Object zza;

    @Nullable
    @GuardedBy("mLock")
    private final zzaqg zzb;

    @Override // com.google.android.gms.internal.ads.zzaqb
    public final zzaqh zzh(zzapx zzapxVar) {
        String str;
        String str2;
        try {
            byte[] bArr = zzapxVar.zzb;
            Map map = zzapxVar.zzc;
            String str3 = "ISO-8859-1";
            if (map != null && (str2 = (String) map.get("Content-Type")) != null) {
                String[] strArrSplit = str2.split(";", 0);
                for (int i = 1; i < strArrSplit.length; i++) {
                    String[] strArrSplit2 = strArrSplit[i].trim().split("=", 0);
                    if (strArrSplit2.length == 2 && strArrSplit2[0].equals("charset")) {
                        str3 = strArrSplit2[1];
                        break;
                    }
                }
            }
            str = new String(bArr, str3);
        } catch (UnsupportedEncodingException unused) {
            str = new String(zzapxVar.zzb);
        }
        return zzaqh.zzb(str, zzaqy.zzb(zzapxVar));
    }

    @Override // com.google.android.gms.internal.ads.zzaqb
    /* JADX INFO: renamed from: zzz, reason: from bridge method before code generation */
    public void zzo(String str) {
        zzaqg zzaqgVar;
        synchronized (this.zza) {
            zzaqgVar = this.zzb;
        }
        zzaqgVar.zza(str);
    }

    public zzarg(int i, String str, zzaqg zzaqgVar, @Nullable zzaqf zzaqfVar) {
        super(i, str, zzaqfVar);
        this.zza = new Object();
        this.zzb = zzaqgVar;
    }
}
