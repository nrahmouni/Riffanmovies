package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class zzagl extends zzaeg {
    public final /* synthetic */ zzaes zza;
    public final /* synthetic */ zzagm zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzagl(zzagm zzagmVar, zzaes zzaesVar, zzaes zzaesVar2) {
        super(zzaesVar);
        this.zza = zzaesVar2;
        this.zzb = zzagmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaes
    public final zzaeq zzg(long j) {
        zzaeq zzaeqVarZzg = this.zza.zzg(j);
        zzaet zzaetVar = zzaeqVarZzg.zza;
        long j2 = zzaetVar.zzc;
        zzagm zzagmVar = this.zzb;
        zzaet zzaetVar2 = new zzaet(zzaetVar.zzb, j2 + zzagmVar.zzb);
        zzaet zzaetVar3 = zzaeqVarZzg.zzb;
        return new zzaeq(zzaetVar2, new zzaet(zzaetVar3.zzb, zzaetVar3.zzc + zzagmVar.zzb));
    }
}
