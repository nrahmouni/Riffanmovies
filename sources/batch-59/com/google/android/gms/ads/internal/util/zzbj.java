package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.zzapj;
import com.google.android.gms.internal.ads.zzaqf;
import com.google.android.gms.internal.ads.zzaqg;
import com.google.android.gms.internal.ads.zzarg;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzbj extends zzarg {
    public final /* synthetic */ byte[] zza;
    public final /* synthetic */ Map zzb;
    public final /* synthetic */ com.google.android.gms.ads.internal.util.client.zzl zzc;

    public final byte[] zzx() throws zzapj {
        byte[] bArr = this.zza;
        if (bArr == null) {
            return null;
        }
        return bArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbj(zzbo zzboVar, int i, String str, zzaqg zzaqgVar, zzaqf zzaqfVar, byte[] bArr, Map map, com.google.android.gms.ads.internal.util.client.zzl zzlVar) {
        super(i, str, zzaqgVar, zzaqfVar);
        this.zza = bArr;
        this.zzb = map;
        this.zzc = zzlVar;
    }

    public final Map zzl() throws zzapj {
        Map map = this.zzb;
        return map == null ? Collections.emptyMap() : map;
    }

    public final /* bridge */ /* synthetic */ void zzo(Object obj) {
        zzz((String) obj);
    }

    public final void zzz(String str) {
        this.zzc.zzg(str);
        super.zzz(str);
    }
}
