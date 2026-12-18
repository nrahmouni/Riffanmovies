package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class zzfup implements zzfvf {
    public static zzfup zzc(char c) {
        return new zzfum(c);
    }

    public abstract boolean zzb(char c);

    @Override // com.google.android.gms.internal.ads.zzfvf
    @Deprecated
    public final /* synthetic */ boolean zza(Object obj) {
        return zzb(((Character) obj).charValue());
    }
}
