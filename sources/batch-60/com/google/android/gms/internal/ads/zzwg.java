package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.InterruptedIOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzwg implements zzzv, zzuw {
    public final /* synthetic */ zzwl zza;
    private final Uri zzc;
    private final zzhi zzd;
    private final zzwa zze;
    private final zzadw zzf;
    private final zzdm zzg;
    private volatile boolean zzi;
    private long zzk;

    @Nullable
    private zzaez zzm;
    private boolean zzn;
    private final zzaep zzh = new zzaep();
    private boolean zzj = true;
    private final long zzb = zzuy.zza();
    private zzgo zzl = zzi(0L);

    public static /* bridge */ /* synthetic */ void zzf(zzwg zzwgVar, long j, long j2) {
        zzwgVar.zzh.zza = j;
        zzwgVar.zzk = j2;
        zzwgVar.zzj = true;
        zzwgVar.zzn = false;
    }

    @Override // com.google.android.gms.internal.ads.zzzv
    public final void zzg() {
        this.zzi = true;
    }

    public zzwg(zzwl zzwlVar, Uri uri, zzgj zzgjVar, zzwa zzwaVar, zzadw zzadwVar, zzdm zzdmVar) {
        this.zza = zzwlVar;
        this.zzc = uri;
        this.zzd = new zzhi(zzgjVar);
        this.zze = zzwaVar;
        this.zzf = zzadwVar;
        this.zzg = zzdmVar;
    }

    private final zzgo zzi(long j) {
        zzgm zzgmVar = new zzgm();
        zzgmVar.zzd(this.zzc);
        zzgmVar.zzc(j);
        zzgmVar.zza(6);
        zzgmVar.zzb(zzwl.zzb);
        return zzgmVar.zze();
    }

    public final void zza(zzen zzenVar) {
        long jMax = !this.zzn ? this.zzk : Math.max(this.zza.zzS(true), this.zzk);
        int iZza = zzenVar.zza();
        zzaez zzaezVar = this.zzm;
        zzaezVar.getClass();
        zzaezVar.zzr(zzenVar, iZza);
        zzaezVar.zzt(jMax, 1, iZza, 0, null);
        this.zzn = true;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01f8 */
    /* JADX WARN: Code duplicated, block: B:111:0x0204 */
    @Override // com.google.android.gms.internal.ads.zzzv
    public final void zzh() throws Throwable {
        Throwable th;
        int i;
        int i2;
        zzwa zzwaVar;
        boolean z;
        int i3;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        int i4;
        zzl zzlVar;
        int i5;
        int i6;
        int i7;
        while (!this.zzi) {
            try {
                long j = this.zzh.zza;
                zzgo zzgoVarZzi = zzi(j);
                this.zzl = zzgoVarZzi;
                zzhi zzhiVar = this.zzd;
                long jZzb = zzhiVar.zzb(zzgoVarZzi);
                if (this.zzi) {
                    zzwa zzwaVar2 = this.zze;
                    if (zzwaVar2.zzb() != -1) {
                        this.zzh.zza = zzwaVar2.zzb();
                    }
                    zzgl.zza(this.zzd);
                    return;
                }
                if (jZzb != -1) {
                    jZzb += j;
                    zzwl zzwlVar = this.zza;
                    zzwlVar.zzq.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzwb
                        @Override // java.lang.Runnable
                        public final void run() {
                            zzwlVar.zzI = true;
                        }
                    });
                }
                long j2 = jZzb;
                zzwl zzwlVar2 = this.zza;
                Map mapZze = zzhiVar.zze();
                List list = (List) mapZze.get("icy-br");
                if (list != null) {
                    String str4 = (String) list.get(0);
                    try {
                        i7 = Integer.parseInt(str4) * 1000;
                        if (i7 > 0) {
                            i3 = i7;
                            z = true;
                        } else {
                            try {
                                zzea.zzf("IcyHeaders", "Invalid bitrate: " + str4);
                                z = false;
                                i3 = -1;
                            } catch (NumberFormatException unused) {
                                zzea.zzf("IcyHeaders", "Invalid bitrate header: ".concat(String.valueOf(str4)));
                                z = false;
                                i3 = i7;
                            }
                        }
                    } catch (NumberFormatException unused2) {
                        i7 = -1;
                    }
                } else {
                    z = false;
                    i3 = -1;
                }
                List list2 = (List) mapZze.get("icy-genre");
                if (list2 != null) {
                    str = (String) list2.get(0);
                    z = true;
                } else {
                    str = null;
                }
                List list3 = (List) mapZze.get("icy-name");
                if (list3 != null) {
                    str2 = (String) list3.get(0);
                    z = true;
                } else {
                    str2 = null;
                }
                List list4 = (List) mapZze.get("icy-url");
                if (list4 != null) {
                    str3 = (String) list4.get(0);
                    z = true;
                } else {
                    str3 = null;
                }
                List list5 = (List) mapZze.get("icy-pub");
                if (list5 != null) {
                    zEquals = ((String) list5.get(0)).equals("1");
                    z = true;
                } else {
                    zEquals = false;
                }
                List list6 = (List) mapZze.get("icy-metaint");
                if (list6 != null) {
                    String str5 = (String) list6.get(0);
                    try {
                        i6 = Integer.parseInt(str5);
                        if (i6 > 0) {
                            i4 = i6;
                            z = true;
                        } else {
                            try {
                                zzea.zzf("IcyHeaders", "Invalid metadata interval: " + str5);
                                i4 = -1;
                            } catch (NumberFormatException unused3) {
                                zzea.zzf("IcyHeaders", "Invalid metadata interval: ".concat(String.valueOf(str5)));
                                i4 = i6;
                            }
                        }
                    } catch (NumberFormatException unused4) {
                        i6 = -1;
                    }
                } else {
                    i4 = -1;
                }
                zzwlVar2.zzs = z ? new zzagt(i3, str, str2, str3, zEquals, i4) : null;
                zzhi zzhiVar2 = this.zzd;
                zzwl zzwlVar3 = this.zza;
                if (zzwlVar3.zzs == null || zzwlVar3.zzs.zzf == -1) {
                    zzlVar = zzhiVar2;
                } else {
                    zzux zzuxVar = new zzux(zzhiVar2, zzwlVar3.zzs.zzf, this);
                    zzaez zzaezVarZzv = zzwlVar3.zzv();
                    this.zzm = zzaezVarZzv;
                    zzaezVarZzv.zzm(zzwl.zzc);
                    zzlVar = zzuxVar;
                }
                zzwa zzwaVar3 = this.zze;
                try {
                    zzwaVar3.zzd(zzlVar, this.zzc, zzhiVar2.zze(), j, j2, this.zzf);
                    if (zzwlVar3.zzs != null) {
                        zzwaVar3.zzc();
                    }
                    if (this.zzj) {
                        zzwaVar3.zzf(j, this.zzk);
                        i = 0;
                        try {
                            this.zzj = false;
                        } catch (Throwable th2) {
                            th = th2;
                            i2 = i;
                            if (i2 != 1) {
                                zzwaVar = this.zze;
                                if (zzwaVar.zzb() != -1) {
                                    this.zzh.zza = zzwaVar.zzb();
                                }
                            }
                            zzgl.zza(this.zzd);
                            throw th;
                        }
                    } else {
                        i = 0;
                    }
                    long j3 = j;
                    int iZza = i;
                    while (iZza == 0) {
                        try {
                            if (this.zzi) {
                                iZza = i;
                                break;
                            }
                            try {
                                zzdm zzdmVar = this.zzg;
                                zzdmVar.zza();
                                iZza = zzwaVar3.zza(this.zzh);
                                long jZzb2 = zzwaVar3.zzb();
                                if (jZzb2 > zzwlVar3.zzj + j3) {
                                    zzdmVar.zzd();
                                    zzwlVar3.zzq.post(zzwlVar3.zzp);
                                    j3 = jZzb2;
                                }
                            } catch (InterruptedException unused5) {
                                throw new InterruptedIOException();
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            i2 = iZza;
                            if (i2 != 1) {
                                zzwaVar = this.zze;
                                if (zzwaVar.zzb() != -1) {
                                    this.zzh.zza = zzwaVar.zzb();
                                }
                            }
                            zzgl.zza(this.zzd);
                            throw th;
                        }
                    }
                    if (iZza == 1) {
                        i5 = i;
                    } else {
                        if (zzwaVar3.zzb() != -1) {
                            this.zzh.zza = zzwaVar3.zzb();
                        }
                        i5 = iZza;
                    }
                    zzgl.zza(zzhiVar2);
                    if (i5 != 0) {
                        return;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    i = 0;
                }
            } catch (Throwable th5) {
                th = th5;
                i = 0;
            }
        }
    }
}
