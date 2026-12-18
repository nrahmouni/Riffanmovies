package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class zzdwe extends Exception {
    private final int zza;

    public zzdwe(int i) {
        this.zza = i;
    }

    public final int zza() {
        return this.zza;
    }

    public zzdwe(int i, String str) {
        super(str);
        this.zza = i;
    }

    public zzdwe(int i, String str, Throwable th) {
        super(str, th);
        this.zza = 1;
    }
}
