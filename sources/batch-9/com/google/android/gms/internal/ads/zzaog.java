package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseIntArray;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class zzaog implements zzany {
    public final /* synthetic */ zzaoh zza;
    private final zzem zzb = new zzem(new byte[5], 5);
    private final SparseArray zzc = new SparseArray();
    private final SparseIntArray zzd = new SparseIntArray();
    private final int zze;

    @Override // com.google.android.gms.internal.ads.zzany
    public final void zzb(zzeu zzeuVar, zzadw zzadwVar, zzaol zzaolVar) {
    }

    public zzaog(zzaoh zzaohVar, int i) {
        this.zza = zzaohVar;
        this.zze = i;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00c6 */
    /* JADX WARN: Code duplicated, block: B:31:0x00dd */
    /* JADX WARN: Code duplicated, block: B:34:0x00ec */
    @Override // com.google.android.gms.internal.ads.zzany
    public final void zza(zzen zzenVar) {
        zzeu zzeuVar;
        int i;
        int i2;
        if (zzenVar.zzm() == 2) {
            zzaoh zzaohVar = this.zza;
            zzeu zzeuVar2 = (zzeu) zzaohVar.zzb.get(0);
            if ((zzenVar.zzm() & 128) != 0) {
                zzenVar.zzM(1);
                int iZzq = zzenVar.zzq();
                int i3 = 3;
                zzenVar.zzM(3);
                zzem zzemVar = this.zzb;
                zzenVar.zzG(zzemVar, 2);
                zzemVar.zzn(3);
                int i4 = 13;
                zzaohVar.zzr = zzemVar.zzd(13);
                zzenVar.zzG(zzemVar, 2);
                int i5 = 4;
                zzemVar.zzn(4);
                int i6 = 12;
                zzenVar.zzM(zzemVar.zzd(12));
                SparseArray sparseArray = this.zzc;
                sparseArray.clear();
                SparseIntArray sparseIntArray = this.zzd;
                sparseIntArray.clear();
                int iZza = zzenVar.zza();
                while (iZza > 0) {
                    zzenVar.zzG(zzemVar, 5);
                    int iZzd = zzemVar.zzd(8);
                    zzemVar.zzn(i3);
                    int iZzd2 = zzemVar.zzd(i4);
                    zzemVar.zzn(i5);
                    int iZzd3 = zzemVar.zzd(i6);
                    int iZzc = zzenVar.zzc();
                    int i7 = iZzc + iZzd3;
                    int i8 = -1;
                    String str = null;
                    ArrayList arrayList = null;
                    int iZzm = 0;
                    while (zzenVar.zzc() < i7) {
                        int iZzm2 = zzenVar.zzm();
                        int iZzc2 = zzenVar.zzc() + zzenVar.zzm();
                        if (iZzc2 > i7) {
                            break;
                        }
                        if (iZzm2 == 5) {
                            long jZzu = zzenVar.zzu();
                            if (jZzu == 1094921523) {
                                zzeuVar2 = zzeuVar2;
                                iZzq = iZzq;
                                i8 = 129;
                                zzemVar = zzemVar;
                            } else if (jZzu == 1161904947) {
                                i8 = 135;
                            } else if (jZzu == 1094921524) {
                                i8 = 172;
                            } else if (jZzu == 1212503619) {
                                i2 = 36;
                                i8 = i2;
                            }
                        } else if (iZzm2 == 106) {
                            zzeuVar2 = zzeuVar2;
                            iZzq = iZzq;
                            i8 = 129;
                            zzemVar = zzemVar;
                        } else if (iZzm2 == 122) {
                            i8 = 135;
                        } else if (iZzm2 == 127) {
                            int iZzm3 = zzenVar.zzm();
                            if (iZzm3 == 21) {
                                i8 = 172;
                            } else {
                                if (iZzm3 == 14) {
                                    i2 = 136;
                                } else if (iZzm3 == 33) {
                                    i2 = 139;
                                }
                                i8 = i2;
                            }
                        } else if (iZzm2 == 123) {
                            i2 = 138;
                            i8 = i2;
                        } else if (iZzm2 == 10) {
                            String strTrim = zzenVar.zzB(3, StandardCharsets.UTF_8).trim();
                            iZzm = zzenVar.zzm();
                            str = strTrim;
                        } else if (iZzm2 == 89) {
                            ArrayList arrayList2 = new ArrayList();
                            while (zzenVar.zzc() < iZzc2) {
                                zzem zzemVar2 = zzemVar;
                                String strTrim2 = zzenVar.zzB(3, StandardCharsets.UTF_8).trim();
                                int iZzm4 = zzenVar.zzm();
                                zzeu zzeuVar3 = zzeuVar2;
                                byte[] bArr = new byte[4];
                                zzenVar.zzH(bArr, 0, 4);
                                arrayList2.add(new zzaoi(strTrim2, iZzm4, bArr));
                                zzeuVar2 = zzeuVar3;
                                zzemVar = zzemVar2;
                                iZzq = iZzq;
                            }
                            zzeuVar2 = zzeuVar2;
                            iZzq = iZzq;
                            zzemVar = zzemVar;
                            arrayList = arrayList2;
                            i8 = 89;
                        } else {
                            zzeuVar2 = zzeuVar2;
                            iZzq = iZzq;
                            zzemVar = zzemVar;
                            if (iZzm2 == 111) {
                                i8 = 257;
                            }
                        }
                        zzenVar.zzM(iZzc2 - zzenVar.zzc());
                        zzeuVar2 = zzeuVar2;
                        zzemVar = zzemVar;
                        iZzq = iZzq;
                    }
                    zzeu zzeuVar4 = zzeuVar2;
                    int i9 = iZzq;
                    zzem zzemVar3 = zzemVar;
                    zzenVar.zzL(i7);
                    zzaoj zzaojVar = new zzaoj(i8, str, iZzm, arrayList, Arrays.copyOfRange(zzenVar.zzN(), iZzc, i7));
                    if (iZzd == 6 || iZzd == 5) {
                        iZzd = zzaojVar.zza;
                    }
                    iZza -= iZzd3 + 5;
                    if (!zzaohVar.zzh.get(iZzd2)) {
                        zzaom zzaomVarZzb = zzaohVar.zze.zzb(iZzd, zzaojVar);
                        sparseIntArray.put(iZzd2, iZzd2);
                        sparseArray.put(iZzd2, zzaomVarZzb);
                    }
                    i5 = 4;
                    zzeuVar2 = zzeuVar4;
                    zzemVar = zzemVar3;
                    iZzq = i9;
                    i3 = 3;
                    i4 = 13;
                    i6 = 12;
                }
                zzeu zzeuVar5 = zzeuVar2;
                int i10 = iZzq;
                int size = sparseIntArray.size();
                int i11 = 0;
                while (i11 < size) {
                    int iKeyAt = sparseIntArray.keyAt(i11);
                    int iValueAt = sparseIntArray.valueAt(i11);
                    zzaohVar.zzh.put(iKeyAt, true);
                    zzaohVar.zzi.put(iValueAt, true);
                    zzaom zzaomVar = (zzaom) sparseArray.valueAt(i11);
                    if (zzaomVar != null) {
                        zzadw zzadwVar = zzaohVar.zzl;
                        i = i10;
                        zzaol zzaolVar = new zzaol(i, iKeyAt, 8192);
                        zzeuVar = zzeuVar5;
                        zzaomVar.zzb(zzeuVar, zzadwVar, zzaolVar);
                        zzaohVar.zzg.put(iValueAt, zzaomVar);
                    } else {
                        zzeuVar = zzeuVar5;
                        i = i10;
                    }
                    i11++;
                    zzeuVar5 = zzeuVar;
                    i10 = i;
                }
                zzaohVar.zzg.remove(this.zze);
                zzaohVar.zzm = 0;
                if (zzaohVar.zzm == 0) {
                    zzaohVar.zzl.zzG();
                    zzaohVar.zzn = true;
                }
            }
        }
    }
}
