package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzavk implements zzavn {

    @Nullable
    private static zzavk zzb;
    private final Context zzc;
    private final zzfpm zzd;
    private final zzfpt zze;
    private final zzfpv zzf;
    private final zzawp zzg;
    private final zzfnz zzh;
    private final Executor zzi;
    private final zzfps zzj;
    private final zzaxe zzl;

    @Nullable
    private final zzaww zzm;

    @Nullable
    private final zzawn zzn;
    private volatile boolean zzp;
    private volatile boolean zzq;
    private final int zzr;

    @VisibleForTesting
    public volatile long zza = 0L;
    private final Object zzo = new Object();
    private final CountDownLatch zzk = new CountDownLatch(1);

    @Override // com.google.android.gms.internal.ads.zzavn
    public final String zzd(Context context, @Nullable String str, @Nullable View view) {
        return zze(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.zzavn
    public final String zzg(Context context) {
        return "19";
    }

    public final synchronized void zzm() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        zzfpl zzfplVarZzu = zzu(1);
        if (zzfplVarZzu == null) {
            this.zzh.zzd(4013, System.currentTimeMillis() - jCurrentTimeMillis);
        } else if (this.zzf.zzc(zzfplVarZzu)) {
            this.zzq = true;
            this.zzk.countDown();
        }
    }

    public final synchronized boolean zzr() {
        return this.zzq;
    }

    public static synchronized zzavk zza(@NonNull Context context, @NonNull zzarv zzarvVar, boolean z) {
        zzfoa zzfoaVarZzc;
        zzfoaVarZzc = zzfob.zzc();
        zzfoaVarZzc.zza(zzarvVar.zzf());
        zzfoaVarZzc.zzg(zzarvVar.zzi());
        return zzs(context, Executors.newCachedThreadPool(), zzfoaVarZzc.zzh(), z);
    }

    private static synchronized zzavk zzs(@NonNull Context context, @NonNull Executor executor, zzfob zzfobVar, boolean z) {
        if (zzb == null) {
            zzfnz zzfnzVarZza = zzfnz.zza(context, executor, z);
            zzavy zzavyVarZzc = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdE)).booleanValue() ? zzavy.zzc(context) : null;
            zzaxe zzaxeVarZzd = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdF)).booleanValue() ? zzaxe.zzd(context, executor) : null;
            zzaww zzawwVar = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcT)).booleanValue() ? new zzaww() : null;
            zzawn zzawnVar = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdb)).booleanValue() ? new zzawn() : null;
            zzfoq zzfoqVarZzc = zzfoq.zzc(context, executor, zzfnzVarZza, zzfobVar);
            zzawo zzawoVar = new zzawo(context);
            zzawp zzawpVar = new zzawp(zzfobVar, zzfoqVarZzc, new zzaxc(context, zzawoVar), zzawoVar, zzavyVarZzc, zzaxeVarZzd, zzawwVar, zzawnVar);
            int iZzb = zzfoz.zzb(context, zzfnzVarZza);
            zzfnu zzfnuVar = new zzfnu();
            zzavk zzavkVar = new zzavk(context, zzfnzVarZza, new zzfpm(context, iZzb), new zzfpt(context, iZzb, new zzavh(zzfnzVarZza), ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcD)).booleanValue()), new zzfpv(context, zzawpVar, zzfnzVarZza, zzfnuVar, false), zzawpVar, executor, zzfnuVar, iZzb, zzaxeVarZzd, zzawwVar, zzawnVar);
            zzb = zzavkVar;
            zzavkVar.zzm();
            zzb.zzp();
        }
        return zzb;
    }

    private final void zzt() {
        zzaxe zzaxeVar = this.zzl;
        if (zzaxeVar != null) {
            zzaxeVar.zzh();
        }
    }

    private final zzfpl zzu(int i) {
        if (zzfoz.zza(this.zzr)) {
            return ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcB)).booleanValue() ? this.zze.zzc(1) : this.zzd.zzc(1);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzavn
    public final String zze(Context context, String str, @Nullable View view, @Nullable Activity activity) {
        zzt();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcT)).booleanValue()) {
            this.zzm.zzi();
        }
        zzp();
        zzfoc zzfocVarZza = this.zzf.zza();
        if (zzfocVarZza == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strZza = zzfocVarZza.zza(context, null, str, view, activity);
        this.zzh.zzf(5000, System.currentTimeMillis() - jCurrentTimeMillis, strZza, null);
        return strZza;
    }

    @Override // com.google.android.gms.internal.ads.zzavn
    public final void zzk(@Nullable MotionEvent motionEvent) {
        zzfoc zzfocVarZza = this.zzf.zza();
        if (zzfocVarZza != null) {
            try {
                zzfocVarZza.zzd(null, motionEvent);
            } catch (zzfpu e) {
                this.zzh.zzc(e.zza(), -1L, e);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzavn
    public final void zzl(int i, int i2, int i3) {
        DisplayMetrics displayMetrics;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzmj)).booleanValue() || (displayMetrics = this.zzc.getResources().getDisplayMetrics()) == null) {
            return;
        }
        float f = i;
        float f2 = displayMetrics.density;
        float f3 = i2;
        MotionEvent motionEventObtain = MotionEvent.obtain(0L, 0L, 0, f * f2, f3 * f2, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        zzk(motionEventObtain);
        motionEventObtain.recycle();
        float f4 = displayMetrics.density;
        MotionEvent motionEventObtain2 = MotionEvent.obtain(0L, 0L, 2, f * f4, f3 * f4, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        zzk(motionEventObtain2);
        motionEventObtain2.recycle();
        float f5 = displayMetrics.density;
        MotionEvent motionEventObtain3 = MotionEvent.obtain(0L, i3, 1, f * f5, f3 * f5, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        zzk(motionEventObtain3);
        motionEventObtain3.recycle();
    }

    @Override // com.google.android.gms.internal.ads.zzavn
    public final void zzn(StackTraceElement[] stackTraceElementArr) {
        zzawn zzawnVar = this.zzn;
        if (zzawnVar != null) {
            zzawnVar.zzb(Arrays.asList(stackTraceElementArr));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzavn
    public final void zzo(@Nullable View view) {
        this.zzg.zzd(view);
    }

    public final void zzp() {
        if (this.zzp) {
            return;
        }
        synchronized (this.zzo) {
            if (!this.zzp) {
                if ((System.currentTimeMillis() / 1000) - this.zza < 3600) {
                    return;
                }
                zzfpl zzfplVarZzb = this.zzf.zzb();
                if ((zzfplVarZzb == null || zzfplVarZzb.zzd(3600L)) && zzfoz.zza(this.zzr)) {
                    this.zzi.execute(new zzavj(this));
                }
            }
        }
    }

    @VisibleForTesting
    public zzavk(@NonNull Context context, @NonNull zzfnz zzfnzVar, @NonNull zzfpm zzfpmVar, @NonNull zzfpt zzfptVar, @NonNull zzfpv zzfpvVar, @NonNull zzawp zzawpVar, @NonNull Executor executor, @NonNull zzfnu zzfnuVar, int i, @Nullable zzaxe zzaxeVar, @Nullable zzaww zzawwVar, @Nullable zzawn zzawnVar) {
        this.zzq = false;
        this.zzc = context;
        this.zzh = zzfnzVar;
        this.zzd = zzfpmVar;
        this.zze = zzfptVar;
        this.zzf = zzfpvVar;
        this.zzg = zzawpVar;
        this.zzi = executor;
        this.zzr = i;
        this.zzl = zzaxeVar;
        this.zzm = zzawwVar;
        this.zzn = zzawnVar;
        this.zzq = false;
        this.zzj = new zzavi(this, zzfnuVar);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b3 */
    /* JADX WARN: Code duplicated, block: B:31:0x00b6 */
    /* JADX WARN: Code duplicated, block: B:32:0x00bd */
    /* JADX WARN: Code duplicated, block: B:34:0x00c0 */
    /* JADX WARN: Code duplicated, block: B:35:0x00c7 */
    /* JADX WARN: Code duplicated, block: B:37:0x00cf */
    /* JADX WARN: Code duplicated, block: B:38:0x00dc */
    /* JADX WARN: Code duplicated, block: B:40:0x00e2 */
    /* JADX WARN: Code duplicated, block: B:42:0x00ea */
    /* JADX WARN: Code duplicated, block: B:44:0x00f6 */
    public static /* bridge */ /* synthetic */ void zzj(zzavk zzavkVar) {
        String str;
        String strZzj;
        int length;
        zzfps zzfpsVar;
        int i;
        boolean zZza;
        zzfpl zzfplVarZzu;
        long jCurrentTimeMillis = System.currentTimeMillis();
        zzfpl zzfplVarZzu2 = zzavkVar.zzu(1);
        if (zzfplVarZzu2 != null) {
            String strZzk = zzfplVarZzu2.zza().zzk();
            strZzj = zzfplVarZzu2.zza().zzj();
            str = strZzk;
        } else {
            str = null;
            strZzj = null;
        }
        try {
            try {
                Context context = zzavkVar.zzc;
                int i2 = zzavkVar.zzr;
                zzfnz zzfnzVar = zzavkVar.zzh;
                zzfpq zzfpqVarZza = zzfoj.zza(context, 1, i2, str, strZzj, "1", zzfnzVar);
                byte[] bArr = zzfpqVarZza.zzb;
                if (bArr != null && (length = bArr.length) != 0) {
                    try {
                        zzayn zzaynVarZzb = zzayn.zzb(zzgxn.zzv(bArr, 0, length), zzgyf.zza());
                        if (!zzaynVarZzb.zzc().zzk().isEmpty() && !zzaynVarZzb.zzc().zzj().isEmpty() && zzaynVarZzb.zzd().zzA().length != 0) {
                            zzfpl zzfplVarZzu3 = zzavkVar.zzu(1);
                            if (zzfplVarZzu3 != null) {
                                zzayq zzayqVarZza = zzfplVarZzu3.zza();
                                if (!zzaynVarZzb.zzc().zzk().equals(zzayqVarZza.zzk()) || !zzaynVarZzb.zzc().zzj().equals(zzayqVarZza.zzj())) {
                                    zzfpsVar = zzavkVar.zzj;
                                    i = zzfpqVarZza.zzc;
                                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcB)).booleanValue()) {
                                        if (i == 3) {
                                            zZza = zzavkVar.zze.zza(zzaynVarZzb);
                                            if (!zZza) {
                                                zzavkVar.zzh.zzd(4009, System.currentTimeMillis() - jCurrentTimeMillis);
                                            } else {
                                                zzfplVarZzu = zzavkVar.zzu(1);
                                                if (zzfplVarZzu != null) {
                                                    if (zzavkVar.zzf.zzc(zzfplVarZzu)) {
                                                        zzavkVar.zzq = true;
                                                    }
                                                    zzavkVar.zza = System.currentTimeMillis() / 1000;
                                                }
                                            }
                                        } else if (i == 4) {
                                            zZza = zzavkVar.zze.zzb(zzaynVarZzb, zzfpsVar);
                                            if (!zZza) {
                                                zzavkVar.zzh.zzd(4009, System.currentTimeMillis() - jCurrentTimeMillis);
                                            } else {
                                                zzfplVarZzu = zzavkVar.zzu(1);
                                                if (zzfplVarZzu != null) {
                                                    if (zzavkVar.zzf.zzc(zzfplVarZzu)) {
                                                        zzavkVar.zzq = true;
                                                    }
                                                    zzavkVar.zza = System.currentTimeMillis() / 1000;
                                                }
                                            }
                                        } else {
                                            zzavkVar.zzh.zzd(4009, System.currentTimeMillis() - jCurrentTimeMillis);
                                        }
                                    } else {
                                        zZza = zzavkVar.zzd.zza(zzaynVarZzb, zzfpsVar);
                                        if (!zZza) {
                                            zzavkVar.zzh.zzd(4009, System.currentTimeMillis() - jCurrentTimeMillis);
                                        } else {
                                            zzfplVarZzu = zzavkVar.zzu(1);
                                            if (zzfplVarZzu != null) {
                                                if (zzavkVar.zzf.zzc(zzfplVarZzu)) {
                                                    zzavkVar.zzq = true;
                                                }
                                                zzavkVar.zza = System.currentTimeMillis() / 1000;
                                            }
                                        }
                                    }
                                } else {
                                    zzavkVar.zzh.zzd(5010, System.currentTimeMillis() - jCurrentTimeMillis);
                                }
                            } else {
                                zzfpsVar = zzavkVar.zzj;
                                i = zzfpqVarZza.zzc;
                                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcB)).booleanValue()) {
                                    if (i == 3) {
                                        zZza = zzavkVar.zze.zza(zzaynVarZzb);
                                        if (!zZza) {
                                            zzavkVar.zzh.zzd(4009, System.currentTimeMillis() - jCurrentTimeMillis);
                                        } else {
                                            zzfplVarZzu = zzavkVar.zzu(1);
                                            if (zzfplVarZzu != null) {
                                                if (zzavkVar.zzf.zzc(zzfplVarZzu)) {
                                                    zzavkVar.zzq = true;
                                                }
                                                zzavkVar.zza = System.currentTimeMillis() / 1000;
                                            }
                                        }
                                    } else if (i == 4) {
                                        zZza = zzavkVar.zze.zzb(zzaynVarZzb, zzfpsVar);
                                        if (!zZza) {
                                            zzavkVar.zzh.zzd(4009, System.currentTimeMillis() - jCurrentTimeMillis);
                                        } else {
                                            zzfplVarZzu = zzavkVar.zzu(1);
                                            if (zzfplVarZzu != null) {
                                                if (zzavkVar.zzf.zzc(zzfplVarZzu)) {
                                                    zzavkVar.zzq = true;
                                                }
                                                zzavkVar.zza = System.currentTimeMillis() / 1000;
                                            }
                                        }
                                    } else {
                                        zzavkVar.zzh.zzd(4009, System.currentTimeMillis() - jCurrentTimeMillis);
                                    }
                                } else {
                                    zZza = zzavkVar.zzd.zza(zzaynVarZzb, zzfpsVar);
                                    if (!zZza) {
                                        zzavkVar.zzh.zzd(4009, System.currentTimeMillis() - jCurrentTimeMillis);
                                    } else {
                                        zzfplVarZzu = zzavkVar.zzu(1);
                                        if (zzfplVarZzu != null) {
                                            if (zzavkVar.zzf.zzc(zzfplVarZzu)) {
                                                zzavkVar.zzq = true;
                                            }
                                            zzavkVar.zza = System.currentTimeMillis() / 1000;
                                        }
                                    }
                                }
                            }
                        } else {
                            zzavkVar.zzh.zzd(5010, System.currentTimeMillis() - jCurrentTimeMillis);
                        }
                    } catch (NullPointerException unused) {
                        zzavkVar.zzh.zzd(2030, System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                } else {
                    zzfnzVar.zzd(5009, System.currentTimeMillis() - jCurrentTimeMillis);
                }
            } catch (zzgzk e) {
                zzavkVar.zzh.zzc(4002, System.currentTimeMillis() - jCurrentTimeMillis, e);
            }
        } finally {
            zzavkVar.zzk.countDown();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzavn
    public final String zzf(Context context) {
        zzt();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcT)).booleanValue()) {
            this.zzm.zzj();
        }
        zzp();
        zzfoc zzfocVarZza = this.zzf.zza();
        if (zzfocVarZza != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strZzc = zzfocVarZza.zzc(context, null);
            this.zzh.zzf(5001, System.currentTimeMillis() - jCurrentTimeMillis, strZzc, null);
            return strZzc;
        }
        return "";
    }

    @Override // com.google.android.gms.internal.ads.zzavn
    public final String zzh(Context context, @Nullable View view, @Nullable Activity activity) {
        zzt();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcT)).booleanValue()) {
            this.zzm.zzk(context, view);
        }
        zzp();
        zzfoc zzfocVarZza = this.zzf.zza();
        if (zzfocVarZza != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strZzb = zzfocVarZza.zzb(context, null, view, activity);
            this.zzh.zzf(5002, System.currentTimeMillis() - jCurrentTimeMillis, strZzb, null);
            return strZzb;
        }
        return "";
    }
}
