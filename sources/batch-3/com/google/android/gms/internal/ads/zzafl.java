package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zzafl implements zzadt {
    private final zzen zza;
    private final zzafj zzb;
    private final boolean zzc;
    private final zzakp zzd;
    private int zze;
    private zzadw zzf;
    private zzafm zzg;
    private long zzh;
    private zzafo[] zzi;
    private long zzj;

    @Nullable
    private zzafo zzk;
    private int zzl;
    private long zzm;
    private long zzn;
    private int zzo;
    private boolean zzp;

    @Deprecated
    public zzafl() {
        this(1, zzakp.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzadt
    public final /* synthetic */ zzadt zzc() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzadt
    public final void zze(zzadw zzadwVar) {
        this.zze = 0;
        if (this.zzc) {
            zzadwVar = new zzaks(zzadwVar, this.zzd);
        }
        this.zzf = zzadwVar;
        this.zzj = -1L;
    }

    public zzafl(int i, zzakp zzakpVar) {
        this.zzd = zzakpVar;
        this.zzc = 1 == (i ^ 1);
        this.zza = new zzen(12);
        this.zzb = new zzafj(null);
        this.zzf = new zzaen();
        this.zzi = new zzafo[0];
        this.zzm = -1L;
        this.zzn = -1L;
        this.zzl = -1;
        this.zzh = -9223372036854775807L;
    }

    @Nullable
    private final zzafo zzg(int i) {
        for (zzafo zzafoVar : this.zzi) {
            if (zzafoVar.zzf(i)) {
                return zzafoVar;
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzadt
    public final int zzb(zzadu zzaduVar, zzaep zzaepVar) throws IOException {
        boolean z;
        long j;
        long j2 = this.zzj;
        if (j2 != -1) {
            long jZzf = zzaduVar.zzf();
            if (j2 < jZzf || j2 > 262144 + jZzf) {
                zzaepVar.zza = j2;
                z = true;
            } else {
                zzaduVar.zzk((int) (j2 - jZzf));
                z = false;
            }
        } else {
            z = false;
        }
        this.zzj = -1L;
        if (z) {
            return 1;
        }
        int i = this.zze;
        zzafo zzafoVar = null;
        if (i == 0) {
            if (!zzi(zzaduVar)) {
                throw zzaz.zza("AVI Header List not found", null);
            }
            zzaduVar.zzk(12);
            this.zze = 1;
            return 0;
        }
        if (i == 1) {
            zzen zzenVar = this.zza;
            zzaduVar.zzi(zzenVar.zzN(), 0, 12);
            zzenVar.zzL(0);
            zzafj zzafjVar = this.zzb;
            zzafjVar.zza(zzenVar);
            int i2 = zzafjVar.zza;
            if (i2 != 1414744396) {
                throw zzaz.zza("LIST expected, found: " + i2, null);
            }
            int iZzi = zzenVar.zzi();
            if (iZzi == 1819436136) {
                this.zzl = zzafjVar.zzb;
                this.zze = 2;
                return 0;
            }
            throw zzaz.zza("hdrl expected, found: " + iZzi, null);
        }
        if (i == 2) {
            int i3 = this.zzl - 4;
            zzen zzenVar2 = new zzen(i3);
            zzaduVar.zzi(zzenVar2.zzN(), 0, i3);
            zzafp zzafpVarZzc = zzafp.zzc(1819436136, zzenVar2);
            if (zzafpVarZzc.zza() != 1819436136) {
                throw zzaz.zza("Unexpected header list type " + zzafpVarZzc.zza(), null);
            }
            zzafm zzafmVar = (zzafm) zzafpVarZzc.zzb(zzafm.class);
            if (zzafmVar == null) {
                throw zzaz.zza("AviHeader not found", null);
            }
            this.zzg = zzafmVar;
            this.zzh = ((long) zzafmVar.zzc) * ((long) zzafmVar.zza);
            ArrayList arrayList = new ArrayList();
            zzfyf zzfyfVar = zzafpVarZzc.zza;
            int size = zzfyfVar.size();
            int i4 = 0;
            int i5 = 0;
            while (i4 < size) {
                zzafh zzafhVar = (zzafh) zzfyfVar.get(i4);
                if (zzafhVar.zza() == 1819440243) {
                    zzafp zzafpVar = (zzafp) zzafhVar;
                    int i6 = i5 + 1;
                    zzafn zzafnVar = (zzafn) zzafpVar.zzb(zzafn.class);
                    zzafq zzafqVar = (zzafq) zzafpVar.zzb(zzafq.class);
                    if (zzafnVar == null) {
                        zzea.zzf("AviExtractor", "Missing Stream Header");
                    } else if (zzafqVar == null) {
                        zzea.zzf("AviExtractor", "Missing Stream Format");
                    } else {
                        long jZzc = zzafnVar.zzc();
                        zzz zzzVar = zzafqVar.zza;
                        zzx zzxVarZzb = zzzVar.zzb();
                        zzxVarZzb.zzR(i5);
                        int i7 = zzafnVar.zze;
                        if (i7 != 0) {
                            zzxVarZzb.zzX(i7);
                        }
                        zzafr zzafrVar = (zzafr) zzafpVar.zzb(zzafr.class);
                        if (zzafrVar != null) {
                            zzxVarZzb.zzU(zzafrVar.zza);
                        }
                        int iZzb = zzay.zzb(zzzVar.zzo);
                        if (iZzb == 1) {
                            zzaez zzaezVarZzw = this.zzf.zzw(i5, iZzb);
                            zzaezVarZzw.zzm(zzxVarZzb.zzan());
                            zzaezVarZzw.zzl(jZzc);
                            this.zzh = Math.max(this.zzh, jZzc);
                            zzafoVar = new zzafo(i5, zzafnVar, zzaezVarZzw);
                        } else if (iZzb == 2) {
                            iZzb = 2;
                            zzaez zzaezVarZzw2 = this.zzf.zzw(i5, iZzb);
                            zzaezVarZzw2.zzm(zzxVarZzb.zzan());
                            zzaezVarZzw2.zzl(jZzc);
                            this.zzh = Math.max(this.zzh, jZzc);
                            zzafoVar = new zzafo(i5, zzafnVar, zzaezVarZzw2);
                        } else {
                            zzafoVar = null;
                        }
                    }
                    if (zzafoVar != null) {
                        arrayList.add(zzafoVar);
                    }
                    i5 = i6;
                }
                i4++;
                zzafoVar = null;
            }
            this.zzi = (zzafo[]) arrayList.toArray(new zzafo[0]);
            this.zzf.zzG();
            this.zze = 3;
            return 0;
        }
        if (i == 3) {
            long j3 = this.zzm;
            if (j3 != -1 && zzaduVar.zzf() != j3) {
                this.zzj = j3;
                return 0;
            }
            zzen zzenVar3 = this.zza;
            zzaduVar.zzh(zzenVar3.zzN(), 0, 12);
            zzaduVar.zzj();
            zzenVar3.zzL(0);
            zzafj zzafjVar2 = this.zzb;
            zzafjVar2.zza(zzenVar3);
            int iZzi2 = zzenVar3.zzi();
            int i8 = zzafjVar2.zza;
            if (i8 == 1179011410) {
                zzaduVar.zzk(12);
                return 0;
            }
            if (i8 != 1414744396 || iZzi2 != 1769369453) {
                this.zzj = zzaduVar.zzf() + ((long) zzafjVar2.zzb) + 8;
                return 0;
            }
            long jZzf2 = zzaduVar.zzf();
            this.zzm = jZzf2;
            long j4 = jZzf2 + ((long) zzafjVar2.zzb) + 8;
            this.zzn = j4;
            if (!this.zzp) {
                zzafm zzafmVar2 = this.zzg;
                zzafmVar2.getClass();
                if ((zzafmVar2.zzb & 16) == 16) {
                    this.zze = 4;
                    this.zzj = j4;
                    return 0;
                }
                this.zzf.zzP(new zzaer(this.zzh, 0L));
                this.zzp = true;
            }
            this.zzj = zzaduVar.zzf() + 12;
            this.zze = 6;
            return 0;
        }
        if (i == 4) {
            zzen zzenVar4 = this.zza;
            zzaduVar.zzi(zzenVar4.zzN(), 0, 8);
            zzenVar4.zzL(0);
            int iZzi3 = zzenVar4.zzi();
            int iZzi4 = zzenVar4.zzi();
            if (iZzi3 == 829973609) {
                this.zze = 5;
                this.zzo = iZzi4;
            } else {
                this.zzj = zzaduVar.zzf() + ((long) iZzi4);
            }
            return 0;
        }
        if (i == 5) {
            zzen zzenVar5 = new zzen(this.zzo);
            zzaduVar.zzi(zzenVar5.zzN(), 0, this.zzo);
            if (zzenVar5.zza() < 16) {
                j = 0;
            } else {
                int iZzc = zzenVar5.zzc();
                zzenVar5.zzM(8);
                long jZzi = zzenVar5.zzi();
                long j5 = this.zzm;
                j = jZzi > j5 ? 0L : j5 + 8;
                zzenVar5.zzL(iZzc);
            }
            while (zzenVar5.zza() >= 16) {
                int iZzi5 = zzenVar5.zzi();
                int iZzi6 = zzenVar5.zzi();
                long jZzi2 = ((long) zzenVar5.zzi()) + j;
                zzenVar5.zzM(4);
                zzafo zzafoVarZzg = zzg(iZzi5);
                if (zzafoVarZzg != null) {
                    zzafoVarZzg.zzb(jZzi2, (iZzi6 & 16) == 16);
                }
            }
            for (zzafo zzafoVar2 : this.zzi) {
                zzafoVar2.zzc();
            }
            this.zzp = true;
            if (this.zzi.length == 0) {
                this.zzf.zzP(new zzaer(this.zzh, 0L));
            } else {
                this.zzf.zzP(new zzafi(this, this.zzh));
            }
            this.zze = 6;
            this.zzj = this.zzm;
            return 0;
        }
        if (zzaduVar.zzf() >= this.zzn) {
            return -1;
        }
        zzafo zzafoVar3 = this.zzk;
        if (zzafoVar3 != null) {
            if (!zzafoVar3.zzg(zzaduVar)) {
                return 0;
            }
            this.zzk = null;
            return 0;
        }
        if ((zzaduVar.zzf() & 1) == 1) {
            zzaduVar.zzk(1);
        }
        zzen zzenVar6 = this.zza;
        zzaduVar.zzh(zzenVar6.zzN(), 0, 12);
        zzenVar6.zzL(0);
        int iZzi7 = zzenVar6.zzi();
        if (iZzi7 == 1414744396) {
            zzenVar6.zzL(8);
            zzaduVar.zzk(zzenVar6.zzi() != 1769369453 ? 8 : 12);
            zzaduVar.zzj();
            return 0;
        }
        int iZzi8 = zzenVar6.zzi();
        if (iZzi7 == 1263424842) {
            this.zzj = zzaduVar.zzf() + ((long) iZzi8) + 8;
            return 0;
        }
        zzaduVar.zzk(8);
        zzaduVar.zzj();
        zzafo zzafoVarZzg2 = zzg(iZzi7);
        if (zzafoVarZzg2 == null) {
            this.zzj = zzaduVar.zzf() + ((long) iZzi8);
            return 0;
        }
        zzafoVarZzg2.zzd(iZzi8);
        this.zzk = zzafoVarZzg2;
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzadt
    public final void zzf(long j, long j2) {
        this.zzj = -1L;
        this.zzk = null;
        for (zzafo zzafoVar : this.zzi) {
            zzafoVar.zze(j);
        }
        if (j == 0) {
            this.zze = this.zzi.length != 0 ? 3 : 0;
        } else {
            this.zze = 6;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadt
    public final boolean zzi(zzadu zzaduVar) throws IOException {
        zzen zzenVar = this.zza;
        zzaduVar.zzh(zzenVar.zzN(), 0, 12);
        zzenVar.zzL(0);
        if (zzenVar.zzi() != 1179011410) {
            return false;
        }
        zzenVar.zzM(4);
        return zzenVar.zzi() == 541677121;
    }

    @Override // com.google.android.gms.internal.ads.zzadt
    public final /* synthetic */ List zzd() {
        return zzfyf.zzn();
    }
}
