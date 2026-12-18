package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zzagm implements zzadw {
    private final long zzb;
    private final zzadw zzc;

    public zzagm(long j, zzadw zzadwVar) {
        this.zzb = j;
        this.zzc = zzadwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzadw
    public final void zzG() {
        this.zzc.zzG();
    }

    @Override // com.google.android.gms.internal.ads.zzadw
    public final void zzP(zzaes zzaesVar) {
        this.zzc.zzP(new zzagl(this, zzaesVar, zzaesVar));
    }

    @Override // com.google.android.gms.internal.ads.zzadw
    public final zzaez zzw(int i, int i2) {
        return this.zzc.zzw(i, i2);
    }
}
