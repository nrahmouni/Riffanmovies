package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.view.Display;
import android.view.Surface;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzabv {
    private final zzaat zza = new zzaat();

    @Nullable
    private final zzabt zzb;

    @Nullable
    private final zzabu zzc;
    private boolean zzd;

    @Nullable
    private Surface zze;
    private float zzf;
    private float zzg;
    private float zzh;
    private float zzi;
    private int zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzq;

    private final void zzl() {
        this.zzm = 0L;
        this.zzp = -1L;
        this.zzn = -1L;
    }

    public final void zzg() {
        this.zzd = true;
        zzl();
        zzabt zzabtVar = this.zzb;
        if (zzabtVar != null) {
            zzabu zzabuVar = this.zzc;
            zzabuVar.getClass();
            zzabuVar.zzb();
            zzabtVar.zza();
        }
        zzn(false);
    }

    public final void zzh() {
        this.zzd = false;
        zzabt zzabtVar = this.zzb;
        if (zzabtVar != null) {
            zzabtVar.zzb();
            zzabu zzabuVar = this.zzc;
            zzabuVar.getClass();
            zzabuVar.zzc();
        }
        zzk();
    }

    public static /* bridge */ /* synthetic */ void zzb(zzabv zzabvVar, Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            zzabvVar.zzk = refreshRate;
            zzabvVar.zzl = (refreshRate * 80) / 100;
        } else {
            zzea.zzf("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            zzabvVar.zzk = -9223372036854775807L;
            zzabvVar.zzl = -9223372036854775807L;
        }
    }

    private final void zzk() {
        Surface surface;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.zze) == null || this.zzj == Integer.MIN_VALUE || this.zzh == 0.0f) {
            return;
        }
        this.zzh = 0.0f;
        zzabs.zza(surface, 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005a */
    /* JADX WARN: Code duplicated, block: B:35:? */
    private final void zzm() {
        if (Build.VERSION.SDK_INT < 30 || this.zze == null) {
            return;
        }
        zzaat zzaatVar = this.zza;
        float fZza = zzaatVar.zzg() ? zzaatVar.zza() : this.zzf;
        float f = this.zzg;
        if (fZza != f) {
            boolean z = true;
            if (fZza != -1.0f && f != -1.0f) {
                float f2 = 1.0f;
                if (zzaatVar.zzg() && zzaatVar.zzd() >= 5000000000L) {
                    f2 = 0.02f;
                }
                if (Math.abs(fZza - this.zzg) < f2) {
                    z = false;
                }
                if (!z) {
                    return;
                }
            } else if (fZza == -1.0f) {
                if (zzaatVar.zzb() < 30) {
                    z = false;
                }
                if (!z) {
                    return;
                }
            }
            this.zzg = fZza;
            zzn(false);
        }
    }

    private final void zzn(boolean z) {
        Surface surface;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.zze) == null || this.zzj == Integer.MIN_VALUE) {
            return;
        }
        float f = 0.0f;
        if (this.zzd) {
            float f2 = this.zzg;
            if (f2 != -1.0f) {
                f = this.zzi * f2;
            }
        }
        if (z || this.zzh != f) {
            this.zzh = f;
            zzabs.zza(surface, f);
        }
    }

    public final long zza(long j) {
        long j2;
        if (this.zzp != -1) {
            zzaat zzaatVar = this.zza;
            if (zzaatVar.zzg()) {
                long jZzc = this.zzq + ((long) ((zzaatVar.zzc() * (this.zzm - this.zzp)) / this.zzi));
                if (Math.abs(j - jZzc) > 20000000) {
                    zzl();
                } else {
                    j = jZzc;
                }
            }
        }
        this.zzn = this.zzm;
        this.zzo = j;
        zzabu zzabuVar = this.zzc;
        if (zzabuVar != null && this.zzk != -9223372036854775807L) {
            long j3 = zzabuVar.zza;
            if (j3 != -9223372036854775807L) {
                long j4 = this.zzk;
                long j5 = j3 + (((j - j3) / j4) * j4);
                if (j <= j5) {
                    j2 = j5 - j4;
                } else {
                    j5 = j4 + j5;
                    j2 = j5;
                }
                long j6 = this.zzl;
                if (j5 - j >= j - j2) {
                    j5 = j2;
                }
                return j5 - j6;
            }
        }
        return j;
    }

    public final void zzc(float f) {
        this.zzf = f;
        this.zza.zzf();
        zzm();
    }

    public final void zzd(long j) {
        long j2 = this.zzn;
        if (j2 != -1) {
            this.zzp = j2;
            this.zzq = this.zzo;
        }
        this.zzm++;
        this.zza.zze(j * 1000);
        zzm();
    }

    public final void zze(float f) {
        this.zzi = f;
        zzl();
        zzn(false);
    }

    public final void zzi(@Nullable Surface surface) {
        if (this.zze == surface) {
            return;
        }
        zzk();
        this.zze = surface;
        zzn(true);
    }

    public final void zzj(int i) {
        if (this.zzj == i) {
            return;
        }
        this.zzj = i;
        zzn(true);
    }

    public zzabv(@Nullable Context context) {
        DisplayManager displayManager;
        zzabt zzabtVar;
        if (context == null || (displayManager = (DisplayManager) context.getSystemService("display")) == null) {
            zzabtVar = null;
        } else {
            zzabtVar = new zzabt(this, displayManager);
        }
        this.zzb = zzabtVar;
        this.zzc = zzabtVar != null ? zzabu.zza() : null;
        this.zzk = -9223372036854775807L;
        this.zzl = -9223372036854775807L;
        this.zzf = -1.0f;
        this.zzi = 1.0f;
        this.zzj = 0;
    }

    public final void zzf() {
        zzl();
    }
}
