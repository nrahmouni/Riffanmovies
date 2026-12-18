package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import com.google.android.gms.ads.rewarded.OnAdMetadataChangedListener;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzfaw implements OnAdMetadataChangedListener, zzcxf, zzcvu, zzcvr, zzcwh, zzcyd, zzezh, zzddw {
    private final zzfdx zza;
    private final AtomicReference zzb = new AtomicReference();
    private final AtomicReference zzc = new AtomicReference();
    private final AtomicReference zzd = new AtomicReference();
    private final AtomicReference zze = new AtomicReference();
    private final AtomicReference zzf = new AtomicReference();
    private final AtomicReference zzg = new AtomicReference();
    private final AtomicReference zzh = new AtomicReference();
    private zzfaw zzi = null;

    public final void zzu() {
    }

    public final void onAdMetadataChanged() {
        zzfaw zzfawVar = this.zzi;
        if (zzfawVar != null) {
            zzfawVar.onAdMetadataChanged();
        } else {
            zzeyy.zza(this.zzb, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzfak
                @Override // com.google.android.gms.internal.ads.zzeyx
                public final void zza(Object obj) {
                    ((OnAdMetadataChangedListener) obj).onAdMetadataChanged();
                }
            });
        }
    }

    public final void zza() {
        zzfaw zzfawVar = this.zzi;
        if (zzfawVar != null) {
            zzfawVar.zza();
            return;
        }
        this.zza.zza();
        zzeyy.zza(this.zzd, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzfas
            @Override // com.google.android.gms.internal.ads.zzeyx
            public final void zza(Object obj) {
                ((zzbww) obj).zzg();
            }
        });
        zzeyy.zza(this.zze, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzfat
            @Override // com.google.android.gms.internal.ads.zzeyx
            public final void zza(Object obj) {
                ((zzbwg) obj).zzf();
            }
        });
    }

    public final void zzb() {
        zzfaw zzfawVar = this.zzi;
        if (zzfawVar != null) {
            zzfawVar.zzb();
        } else {
            zzeyy.zza(this.zze, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzfau
                @Override // com.google.android.gms.internal.ads.zzeyx
                public final void zza(Object obj) {
                    ((zzbwg) obj).zzh();
                }
            });
        }
    }

    public final void zzc() {
        zzfaw zzfawVar = this.zzi;
        if (zzfawVar != null) {
            zzfawVar.zzc();
            return;
        }
        AtomicReference atomicReference = this.zzd;
        zzeyy.zza(atomicReference, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzfae
            @Override // com.google.android.gms.internal.ads.zzeyx
            public final void zza(Object obj) {
                ((zzbww) obj).zzj();
            }
        });
        zzeyy.zza(this.zze, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzfaf
            @Override // com.google.android.gms.internal.ads.zzeyx
            public final void zza(Object obj) {
                ((zzbwg) obj).zzj();
            }
        });
        zzeyy.zza(atomicReference, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzfag
            @Override // com.google.android.gms.internal.ads.zzeyx
            public final void zza(Object obj) {
                ((zzbww) obj).zzf();
            }
        });
    }

    public final void zzdD(final com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzfaw zzfawVar = this.zzi;
        if (zzfawVar != null) {
            zzfawVar.zzdD(zzeVar);
            return;
        }
        final int i = zzeVar.zza;
        AtomicReference atomicReference = this.zzc;
        zzeyy.zza(atomicReference, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzfap
            @Override // com.google.android.gms.internal.ads.zzeyx
            public final void zza(Object obj) {
                ((zzbxa) obj).zzf(zzeVar);
            }
        });
        zzeyy.zza(atomicReference, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzfaq
            @Override // com.google.android.gms.internal.ads.zzeyx
            public final void zza(Object obj) {
                ((zzbxa) obj).zze(i);
            }
        });
        zzeyy.zza(this.zze, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzfar
            @Override // com.google.android.gms.internal.ads.zzeyx
            public final void zza(Object obj) {
                ((zzbwg) obj).zzg(i);
            }
        });
    }

    public final void zzdf() {
        zzfaw zzfawVar = this.zzi;
        if (zzfawVar != null) {
            zzfawVar.zzdf();
        } else {
            zzeyy.zza(this.zzd, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzfal
                @Override // com.google.android.gms.internal.ads.zzeyx
                public final void zza(Object obj) {
                    ((zzbww) obj).zze();
                }
            });
        }
    }

    public final void zzdu(final zzbwa zzbwaVar, final String str, final String str2) {
        zzfaw zzfawVar = this.zzi;
        if (zzfawVar != null) {
            zzfawVar.zzdu(zzbwaVar, str, str2);
            return;
        }
        zzeyy.zza(this.zzd, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzfav
            @Override // com.google.android.gms.internal.ads.zzeyx
            public final void zza(Object obj) {
                zzbwa zzbwaVar2 = zzbwaVar;
                ((zzbww) obj).zzk(new zzbxk(zzbwaVar2.zzc(), zzbwaVar2.zzb()));
            }
        });
        zzeyy.zza(this.zzf, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzfab
            @Override // com.google.android.gms.internal.ads.zzeyx
            public final void zza(Object obj) {
                zzbwa zzbwaVar2 = zzbwaVar;
                ((zzbxb) obj).zze(new zzbxk(zzbwaVar2.zzc(), zzbwaVar2.zzb()), str, str2);
            }
        });
        zzeyy.zza(this.zze, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzfac
            @Override // com.google.android.gms.internal.ads.zzeyx
            public final void zza(Object obj) {
                ((zzbwg) obj).zze(zzbwaVar);
            }
        });
        zzeyy.zza(this.zzg, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzfad
            @Override // com.google.android.gms.internal.ads.zzeyx
            public final void zza(Object obj) {
                ((zzbwb) obj).zze(zzbwaVar, str, str2);
            }
        });
    }

    public final void zze() {
        zzfaw zzfawVar = this.zzi;
        if (zzfawVar != null) {
            zzfawVar.zze();
        } else {
            zzeyy.zza(this.zze, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzfao
                @Override // com.google.android.gms.internal.ads.zzeyx
                public final void zza(Object obj) {
                    ((zzbwg) obj).zzk();
                }
            });
        }
    }

    public final void zzf() {
        zzfaw zzfawVar = this.zzi;
        if (zzfawVar != null) {
            zzfawVar.zzf();
        } else {
            zzeyy.zza(this.zze, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzfaa
                @Override // com.google.android.gms.internal.ads.zzeyx
                public final void zza(Object obj) {
                    ((zzbwg) obj).zzl();
                }
            });
        }
    }

    public final void zzg(OnAdMetadataChangedListener onAdMetadataChangedListener) {
        this.zzb.set(onAdMetadataChangedListener);
    }

    public final void zzh(@NonNull final com.google.android.gms.ads.internal.client.zzt zztVar) {
        zzfaw zzfawVar = this.zzi;
        if (zzfawVar != null) {
            zzfawVar.zzh(zztVar);
        } else {
            zzeyy.zza(this.zzh, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzfah
                @Override // com.google.android.gms.internal.ads.zzeyx
                public final void zza(Object obj) {
                    ((com.google.android.gms.ads.internal.client.zzdt) obj).zze(zztVar);
                }
            });
        }
    }

    public final void zzi(com.google.android.gms.ads.internal.client.zzdt zzdtVar) {
        this.zzh.set(zzdtVar);
    }

    public final void zzj(zzbww zzbwwVar) {
        this.zzd.set(zzbwwVar);
    }

    public final void zzk(zzbxa zzbxaVar) {
        this.zzc.set(zzbxaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzezh
    public final void zzl(zzezh zzezhVar) {
        this.zzi = (zzfaw) zzezhVar;
    }

    @Deprecated
    public final void zzm(zzbwg zzbwgVar) {
        this.zze.set(zzbwgVar);
    }

    @Deprecated
    public final void zzn(zzbwb zzbwbVar) {
        this.zzg.set(zzbwbVar);
    }

    public final void zzo(zzbxb zzbxbVar) {
        this.zzf.set(zzbxbVar);
    }

    public final void zzr(final com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzfaw zzfawVar = this.zzi;
        if (zzfawVar != null) {
            zzfawVar.zzr(zzeVar);
            return;
        }
        AtomicReference atomicReference = this.zzd;
        zzeyy.zza(atomicReference, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzfam
            @Override // com.google.android.gms.internal.ads.zzeyx
            public final void zza(Object obj) {
                ((zzbww) obj).zzi(zzeVar);
            }
        });
        zzeyy.zza(atomicReference, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzfan
            @Override // com.google.android.gms.internal.ads.zzeyx
            public final void zza(Object obj) {
                ((zzbww) obj).zzh(zzeVar.zza);
            }
        });
    }

    public final void zzt() {
        zzfaw zzfawVar = this.zzi;
        if (zzfawVar != null) {
            zzfawVar.zzt();
        } else {
            zzeyy.zza(this.zzc, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzfai
                @Override // com.google.android.gms.internal.ads.zzeyx
                public final void zza(Object obj) {
                    ((zzbxa) obj).zzg();
                }
            });
            zzeyy.zza(this.zze, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzfaj
                @Override // com.google.android.gms.internal.ads.zzeyx
                public final void zza(Object obj) {
                    ((zzbwg) obj).zzi();
                }
            });
        }
    }

    public zzfaw(zzfdx zzfdxVar) {
        this.zza = zzfdxVar;
    }
}
