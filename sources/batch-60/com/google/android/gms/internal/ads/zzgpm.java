package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgpm implements zzgok {
    private static final zzgpm zza = new zzgpm();

    private zzgpm() {
    }

    @Override // com.google.android.gms.internal.ads.zzgok
    public final Class zza() {
        return zzgpj.class;
    }

    @Override // com.google.android.gms.internal.ads.zzgok
    public final Class zzb() {
        return zzgpj.class;
    }

    @Override // com.google.android.gms.internal.ads.zzgok
    public final /* bridge */ /* synthetic */ Object zze(zzgmm zzgmmVar, zzgmv zzgmvVar, zzgof zzgofVar) throws GeneralSecurityException {
        zzgws zzgwsVarZzc;
        zzgeu zzgeuVarZzc = ((zzgew) zzgmmVar).zzc();
        zzgnx zzgnxVar = new zzgnx();
        for (int i = 0; i < zzgmmVar.zza(); i++) {
            zzgeu zzgeuVarZzb = ((zzgew) zzgmmVar).zzb(i);
            if (zzgeuVarZzb.zzc().equals(zzgep.zza)) {
                zzgpj zzgpjVar = (zzgpj) zzgofVar.zza(zzgeuVarZzb);
                zzgen zzgenVarZzb = zzgeuVarZzb.zzb();
                if (zzgenVarZzb instanceof zzgqb) {
                    zzgwsVarZzc = ((zzgqb) zzgenVarZzb).zzd();
                } else {
                    if (!(zzgenVarZzb instanceof zzgmr)) {
                        throw new GeneralSecurityException("Cannot get output prefix for key of class " + zzgenVarZzb.getClass().getName() + " with parameters " + String.valueOf(zzgenVarZzb.zza()));
                    }
                    zzgwsVarZzc = ((zzgmr) zzgenVarZzb).zzc();
                }
                zzgnxVar.zza(zzgwsVarZzc, zzgpjVar);
            }
        }
        return new zzgpk(zzgnxVar.zzb(), (zzgpj) zzgofVar.zza(zzgeuVarZzc), null);
    }

    public static void zzc() throws GeneralSecurityException {
        zzgnj.zza().zzd(zza);
    }
}
