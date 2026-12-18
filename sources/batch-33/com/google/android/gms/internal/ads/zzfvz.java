package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zzfvz implements zzfvw {
    private static final zzfvw zza = new zzfvw() { // from class: com.google.android.gms.internal.ads.zzfvy
        @Override // com.google.android.gms.internal.ads.zzfvw
        public final Object zza() {
            throw new IllegalStateException();
        }
    };
    private final zzfwd zzb = new zzfwd();
    private volatile zzfvw zzc;
    private Object zzd;

    public final String toString() {
        Object obj = this.zzc;
        if (obj == zza) {
            obj = "<supplier that returned " + String.valueOf(this.zzd) + ">";
        }
        return "Suppliers.memoize(" + String.valueOf(obj) + ")";
    }

    @Override // com.google.android.gms.internal.ads.zzfvw
    public final Object zza() {
        zzfvw zzfvwVar = this.zzc;
        zzfvw zzfvwVar2 = zza;
        if (zzfvwVar != zzfvwVar2) {
            synchronized (this.zzb) {
                if (this.zzc != zzfvwVar2) {
                    Object objZza = this.zzc.zza();
                    this.zzd = objZza;
                    this.zzc = zzfvwVar2;
                    return objZza;
                }
            }
        }
        return this.zzd;
    }

    public zzfvz(zzfvw zzfvwVar) {
        this.zzc = zzfvwVar;
    }
}
