package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zzadg {
    private static int zzc(zzen zzenVar) {
        int i = 0;
        while (zzenVar.zza() != 0) {
            int iZzm = zzenVar.zzm();
            i += iZzm;
            if (iZzm != 255) {
                return i;
            }
        }
        return -1;
    }

    public static void zzb(long j, zzen zzenVar, zzaez[] zzaezVarArr) {
        int iZzm = zzenVar.zzm();
        if ((iZzm & 64) != 0) {
            int i = iZzm & 31;
            zzenVar.zzM(1);
            int iZzc = zzenVar.zzc();
            for (zzaez zzaezVar : zzaezVarArr) {
                int i2 = i * 3;
                zzenVar.zzL(iZzc);
                zzaezVar.zzr(zzenVar, i2);
                zzdd.zzf(j != -9223372036854775807L);
                zzaezVar.zzt(j, 1, i2, 0, null);
            }
        }
    }

    public static void zza(long j, zzen zzenVar, zzaez[] zzaezVarArr) {
        int iZzg;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (zzenVar.zza() > 1) {
                int iZzc = zzc(zzenVar);
                int iZzc2 = zzc(zzenVar);
                int iZzc3 = zzenVar.zzc() + iZzc2;
                if (iZzc2 != -1 && iZzc2 <= zzenVar.zza()) {
                    if (iZzc == 4 && iZzc2 >= 8) {
                        int iZzm = zzenVar.zzm();
                        int iZzq = zzenVar.zzq();
                        if (iZzq == 49) {
                            iZzg = zzenVar.zzg();
                            iZzq = 49;
                        } else {
                            iZzg = 0;
                        }
                        int iZzm2 = zzenVar.zzm();
                        if (iZzq == 47) {
                            zzenVar.zzM(1);
                            iZzq = 47;
                        }
                        if (iZzm == 181 && ((iZzq == 49 || iZzq == 47) && iZzm2 == 3)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (iZzq == 49) {
                            if (iZzg != 1195456820) {
                                z2 = false;
                            }
                            z &= z2;
                        }
                        if (z) {
                            zzb(j, zzenVar, zzaezVarArr);
                        }
                    }
                } else {
                    zzea.zzf("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    iZzc3 = zzenVar.zzd();
                }
                zzenVar.zzL(iZzc3);
            } else {
                return;
            }
        }
    }
}
