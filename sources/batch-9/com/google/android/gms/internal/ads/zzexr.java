package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzexr implements zzcvu, zzcxq, zzezh, com.google.android.gms.ads.internal.overlay.zzr, zzcyd, zzcwh, zzddw {
    private final zzfdx zza;
    private final AtomicReference zzb = new AtomicReference();
    private final AtomicReference zzc = new AtomicReference();
    private final AtomicReference zzd = new AtomicReference();
    private final AtomicReference zze = new AtomicReference();
    private final AtomicReference zzf = new AtomicReference();
    private final AtomicReference zzg = new AtomicReference();

    @Nullable
    private zzexr zzh = null;

    public final void zzdH() {
    }

    public final void zzdk() {
    }

    public final void zzu() {
    }

    public static zzexr zzi(zzexr zzexrVar) {
        zzexr zzexrVar2 = new zzexr(zzexrVar.zza);
        zzexrVar2.zzh = zzexrVar;
        return zzexrVar2;
    }

    public final void zzdD(final com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzexr zzexrVar = this.zzh;
        if (zzexrVar != null) {
            zzexrVar.zzdD(zzeVar);
            return;
        }
        AtomicReference atomicReference = this.zzb;
        zzeyy.zza(atomicReference, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzexm
            public final void zza(Object obj) {
                ((zzbax) obj).zzc(zzeVar);
            }
        });
        zzeyy.zza(atomicReference, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzexn
            public final void zza(Object obj) {
                ((zzbax) obj).zzb(zzeVar.zza);
            }
        });
    }

    public final void zzdf() {
        zzexr zzexrVar = this.zzh;
        if (zzexrVar != null) {
            zzexrVar.zzdf();
        } else {
            zzeyy.zza(this.zzd, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzexi
                public final void zza(Object obj) {
                    ((zzbbb) obj).zzb();
                }
            });
        }
    }

    public final void zzds() {
        zzexr zzexrVar = this.zzh;
        if (zzexrVar != null) {
            zzexrVar.zzds();
        } else {
            zzeyy.zza(this.zzf, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzexf
                public final void zza(Object obj) {
                    ((com.google.android.gms.ads.internal.overlay.zzr) obj).zzds();
                }
            });
        }
    }

    public final void zzdt() {
        zzexr zzexrVar = this.zzh;
        if (zzexrVar != null) {
            zzexrVar.zzdt();
            return;
        }
        zzeyy.zza(this.zzf, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzexq
            public final void zza(Object obj) {
                ((com.google.android.gms.ads.internal.overlay.zzr) obj).zzdt();
            }
        });
        AtomicReference atomicReference = this.zzd;
        zzeyy.zza(atomicReference, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzexd
            public final void zza(Object obj) {
                ((zzbbb) obj).zzf();
            }
        });
        zzeyy.zza(atomicReference, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzexe
            public final void zza(Object obj) {
                ((zzbbb) obj).zze();
            }
        });
    }

    public final void zzdv() {
        zzexr zzexrVar = this.zzh;
        if (zzexrVar != null) {
            zzexrVar.zzdv();
        } else {
            zzeyy.zza(this.zzf, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzexp
                public final void zza(Object obj) {
                    ((com.google.android.gms.ads.internal.overlay.zzr) obj).zzdv();
                }
            });
        }
    }

    public final void zzdw(final int i) {
        zzexr zzexrVar = this.zzh;
        if (zzexrVar != null) {
            zzexrVar.zzdw(i);
        } else {
            zzeyy.zza(this.zzf, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzexl
                public final void zza(Object obj) {
                    ((com.google.android.gms.ads.internal.overlay.zzr) obj).zzdw(i);
                }
            });
        }
    }

    public final void zzg() {
        zzexr zzexrVar = this.zzh;
        if (zzexrVar != null) {
            zzexrVar.zzg();
        } else {
            zzeyy.zza(this.zze, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzexo
                public final void zza(Object obj) {
                    ((zzcxq) obj).zzg();
                }
            });
        }
    }

    public final void zzh(final com.google.android.gms.ads.internal.client.zzt zztVar) {
        zzexr zzexrVar = this.zzh;
        if (zzexrVar != null) {
            zzexrVar.zzh(zztVar);
        } else {
            zzeyy.zza(this.zzg, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzexc
                public final void zza(Object obj) {
                    ((com.google.android.gms.ads.internal.client.zzdt) obj).zze(zztVar);
                }
            });
        }
    }

    public final void zzj() {
        zzexr zzexrVar = this.zzh;
        if (zzexrVar != null) {
            zzexrVar.zzj();
            return;
        }
        this.zza.zza();
        zzeyy.zza(this.zzc, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzexj
            public final void zza(Object obj) {
                ((zzbay) obj).zza();
            }
        });
        zzeyy.zza(this.zzd, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzexk
            public final void zza(Object obj) {
                ((zzbbb) obj).zzc();
            }
        });
    }

    public final void zzk(final zzbau zzbauVar) {
        zzexr zzexrVar = this.zzh;
        if (zzexrVar != null) {
            zzexrVar.zzk(zzbauVar);
        } else {
            zzeyy.zza(this.zzb, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzexh
                public final void zza(Object obj) {
                    ((zzbax) obj).zzd(zzbauVar);
                }
            });
        }
    }

    public final void zzl(zzezh zzezhVar) {
        this.zzh = (zzexr) zzezhVar;
    }

    public final void zzm(com.google.android.gms.ads.internal.overlay.zzr zzrVar) {
        this.zzf.set(zzrVar);
    }

    public final void zzn(com.google.android.gms.ads.internal.client.zzdt zzdtVar) {
        this.zzg.set(zzdtVar);
    }

    public final void zzo(zzbax zzbaxVar) {
        this.zzb.set(zzbaxVar);
    }

    public final void zzp(zzbbb zzbbbVar) {
        this.zzd.set(zzbbbVar);
    }

    public final void zzr(final com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzexr zzexrVar = this.zzh;
        if (zzexrVar != null) {
            zzexrVar.zzr(zzeVar);
        } else {
            zzeyy.zza(this.zzd, new zzeyx() { // from class: com.google.android.gms.internal.ads.zzexg
                public final void zza(Object obj) {
                    ((zzbbb) obj).zzd(zzeVar);
                }
            });
        }
    }

    public zzexr(zzfdx zzfdxVar) {
        this.zza = zzfdxVar;
    }
}
