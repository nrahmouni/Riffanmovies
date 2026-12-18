package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzalf implements zzakr {
    private final zzen zza = new zzen();
    private final zzen zzb = new zzen();
    private final zzale zzc = new zzale();

    @Nullable
    private Inflater zzd;

    @Override // com.google.android.gms.internal.ads.zzakr
    public final void zza(byte[] bArr, int i, int i2, zzakq zzakqVar, zzdn zzdnVar) {
        zzen zzenVar = this.zza;
        zzenVar.zzJ(bArr, i2 + i);
        zzenVar.zzL(i);
        if (this.zzd == null) {
            this.zzd = new Inflater();
        }
        zzen zzenVar2 = this.zzb;
        if (zzex.zzO(zzenVar, zzenVar2, this.zzd)) {
            zzenVar.zzJ(zzenVar2.zzN(), zzenVar2.zzd());
        }
        zzale zzaleVar = this.zzc;
        zzaleVar.zze();
        ArrayList arrayList = new ArrayList();
        while (zzenVar.zza() >= 3) {
            int iZzd = zzenVar.zzd();
            int iZzm = zzenVar.zzm();
            int iZzq = zzenVar.zzq();
            int iZzc = zzenVar.zzc() + iZzq;
            zzcu zzcuVar = null;
            if (iZzc > iZzd) {
                zzenVar.zzL(iZzd);
            } else {
                if (iZzm != 128) {
                    switch (iZzm) {
                        case 20:
                            zzale.zzd(zzaleVar, zzenVar, iZzq);
                            break;
                        case 21:
                            zzale.zzb(zzaleVar, zzenVar, iZzq);
                            break;
                        case 22:
                            zzale.zzc(zzaleVar, zzenVar, iZzq);
                            break;
                    }
                } else {
                    zzcu zzcuVarZza = zzaleVar.zza();
                    zzaleVar.zze();
                    zzcuVar = zzcuVarZza;
                }
                zzenVar.zzL(iZzc);
            }
            if (zzcuVar != null) {
                arrayList.add(zzcuVar);
            }
        }
        zzdnVar.zza(new zzakj(arrayList, -9223372036854775807L, -9223372036854775807L));
    }
}
