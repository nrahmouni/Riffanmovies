package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgow extends RuntimeException {
    public zzgow(String str) {
        super(str);
    }

    public zzgow(String str, Throwable th) {
        super(str, th);
    }

    public zzgow(Throwable th) {
        super(th);
    }

    public static Object zza(zzgov zzgovVar) {
        try {
            return zzgovVar.zza();
        } catch (Exception e) {
            throw new zzgow(e);
        }
    }
}
