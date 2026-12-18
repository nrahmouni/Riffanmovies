package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzcup implements zzcxf, zzcwm {
    private final zzfbt zza;

    public zzcup(Context context, zzfbt zzfbtVar, zzbtt zzbttVar) {
        this.zza = zzfbtVar;
    }

    public final void zzdj(@Nullable Context context) {
    }

    public final void zzdl(@Nullable Context context) {
    }

    public final void zzdm(@Nullable Context context) {
    }

    public final void zzt() {
        zzbtu zzbtuVar = this.zza.zzad;
        if (zzbtuVar == null || !zzbtuVar.zza) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        String str = zzbtuVar.zzb;
        if (str.isEmpty()) {
            return;
        }
        arrayList.add(str);
    }
}
