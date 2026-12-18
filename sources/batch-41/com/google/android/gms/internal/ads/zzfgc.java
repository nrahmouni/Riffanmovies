package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzfgc {
    public static final zzfgi zzb(Callable callable, zzgdm zzgdmVar, Object obj, zzfgk zzfgkVar) {
        return new zzfgi(zzfgkVar, obj, zzfgk.zza, Collections.emptyList(), zzgdmVar.zzb(callable));
    }

    public static final zzfgi zzc(o5.i iVar, Object obj, zzfgk zzfgkVar) {
        return new zzfgi(zzfgkVar, obj, zzfgk.zza, Collections.emptyList(), iVar);
    }

    public static final zzfgi zzd(final zzffx zzffxVar, zzgdm zzgdmVar, Object obj, zzfgk zzfgkVar) {
        return zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzfgb
            @Override // java.util.concurrent.Callable
            public final Object call() throws Exception {
                zzffxVar.zza();
                return null;
            }
        }, zzgdmVar, obj, zzfgkVar);
    }

    public static final zzfgi zza(Callable callable, Object obj, zzfgk zzfgkVar) {
        return zzb(callable, zzfgkVar.zzb, obj, zzfgkVar);
    }
}
