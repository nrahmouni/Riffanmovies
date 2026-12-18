package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zzaop {
    private final List zza;
    private final String zzb = "video/mp2t";
    private final zzaez[] zzc;
    private final zzfz zzd;

    public final void zzc(zzadw zzadwVar, zzaol zzaolVar) {
        int i = 0;
        while (true) {
            zzaez[] zzaezVarArr = this.zzc;
            if (i >= zzaezVarArr.length) {
                return;
            }
            zzaolVar.zzc();
            zzaez zzaezVarZzw = zzadwVar.zzw(zzaolVar.zza(), 3);
            zzz zzzVar = (zzz) this.zza.get(i);
            String str = zzzVar.zzo;
            boolean z = true;
            if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                z = false;
            }
            zzdd.zze(z, "Invalid closed caption MIME type provided: ".concat(String.valueOf(str)));
            zzx zzxVar = new zzx();
            zzxVar.zzS(zzaolVar.zzb());
            zzxVar.zzG(this.zzb);
            zzxVar.zzah(str);
            zzxVar.zzaj(zzzVar.zze);
            zzxVar.zzW(zzzVar.zzd);
            zzxVar.zzB(zzzVar.zzL);
            zzxVar.zzT(zzzVar.zzr);
            zzaezVarZzw.zzm(zzxVar.zzan());
            zzaezVarArr[i] = zzaezVarZzw;
            i++;
        }
    }

    public zzaop(List list, String str) {
        this.zza = list;
        this.zzc = new zzaez[list.size()];
        zzfz zzfzVar = new zzfz(new zzfy() { // from class: com.google.android.gms.internal.ads.zzaoo
            public final void zza(long j, zzen zzenVar) {
                zzadg.zzb(j, zzenVar, this.zza.zzc);
            }
        });
        this.zzd = zzfzVar;
        zzfzVar.zze(3);
    }

    public final void zzb(long j, zzen zzenVar) {
        if (zzenVar.zza() >= 9) {
            int iZzg = zzenVar.zzg();
            int iZzg2 = zzenVar.zzg();
            int iZzm = zzenVar.zzm();
            if (iZzg == 434 && iZzg2 == 1195456820 && iZzm == 3) {
                this.zzd.zzb(j, zzenVar);
            }
        }
    }
}
