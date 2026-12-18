package com.google.android.gms.internal.ads;

import java.io.Closeable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class zzfqw implements Closeable {
    public static zzfri zza() {
        return new zzfri();
    }

    public static zzfri zzc(zzfvw<Integer> zzfvwVar, zzfvw<Integer> zzfvwVar2, zzfrh zzfrhVar) {
        return new zzfri(zzfvwVar, zzfvwVar2, zzfrhVar);
    }

    public static /* synthetic */ Integer zze() {
        return -1;
    }

    public static zzfri zzb(final int i, zzfrh zzfrhVar) {
        return new zzfri(new zzfvw() { // from class: com.google.android.gms.internal.ads.zzfqu
            public final Object zza() {
                return Integer.valueOf(i);
            }
        }, new zzfvw() { // from class: com.google.android.gms.internal.ads.zzfqv
            public final Object zza() {
                return zzfqw.zze();
            }
        }, zzfrhVar);
    }
}
