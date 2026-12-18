package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class zzavo implements zzavn {
    public static volatile zzawv zza;
    public MotionEvent zzb;
    public double zzk;
    public float zzl;
    public float zzm;
    public float zzn;
    public float zzo;
    public DisplayMetrics zzq;

    @Nullable
    public zzawn zzr;
    private double zzs;
    private double zzt;
    public final LinkedList zzc = new LinkedList();
    public long zzd = 0L;
    public long zze = 0L;
    public long zzf = 0L;
    public long zzg = 0L;
    public long zzh = 0L;
    public long zzi = 0L;
    public long zzj = 0L;
    private boolean zzu = false;
    public boolean zzp = false;

    public abstract long zza(StackTraceElement[] stackTraceElementArr) throws zzawl;

    public abstract zzasr zzb(Context context, View view, Activity activity);

    public abstract zzasr zzc(Context context, zzase zzaseVar);

    @Override // com.google.android.gms.internal.ads.zzavn
    public final String zzd(Context context, @Nullable String str, @Nullable View view) {
        return zzp(context, str, 3, view, null, null);
    }

    @Override // com.google.android.gms.internal.ads.zzavn
    public final String zze(Context context, @Nullable String str, @Nullable View view, @Nullable Activity activity) {
        return zzp(context, str, 3, view, activity, null);
    }

    @Override // com.google.android.gms.internal.ads.zzavn
    public final String zzg(Context context) {
        return "19";
    }

    @Override // com.google.android.gms.internal.ads.zzavn
    public final String zzh(Context context, @Nullable View view, @Nullable Activity activity) {
        return zzp(context, null, 2, view, activity, null);
    }

    public abstract zzasr zzi(Context context, View view, Activity activity);

    public abstract zzawx zzj(MotionEvent motionEvent) throws zzawl;

    @Override // com.google.android.gms.internal.ads.zzavn
    public final synchronized void zzk(@Nullable MotionEvent motionEvent) {
        Long l;
        if (this.zzu) {
            zzm();
            this.zzu = false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.zzk = 0.0d;
            this.zzs = motionEvent.getRawX();
            this.zzt = motionEvent.getRawY();
        } else if (action == 1 || action == 2) {
            double rawX = motionEvent.getRawX();
            double rawY = motionEvent.getRawY();
            double d = rawX - this.zzs;
            double d2 = rawY - this.zzt;
            this.zzk += Math.sqrt((d * d) + (d2 * d2));
            this.zzs = rawX;
            this.zzt = rawY;
        }
        int action2 = motionEvent.getAction();
        if (action2 != 0) {
            try {
                if (action2 == 1) {
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    this.zzb = motionEventObtain;
                    LinkedList linkedList = this.zzc;
                    linkedList.add(motionEventObtain);
                    if (linkedList.size() > 6) {
                        ((MotionEvent) linkedList.remove()).recycle();
                    }
                    this.zzf++;
                    this.zzh = zza(new Throwable().getStackTrace());
                } else if (action2 == 2) {
                    this.zze += (long) (motionEvent.getHistorySize() + 1);
                    zzawx zzawxVarZzj = zzj(motionEvent);
                    Long l2 = zzawxVarZzj.zzd;
                    if (l2 != null && zzawxVarZzj.zzg != null) {
                        this.zzi += l2.longValue() + zzawxVarZzj.zzg.longValue();
                    }
                    if (this.zzq != null && (l = zzawxVarZzj.zze) != null && zzawxVarZzj.zzh != null) {
                        this.zzj += l.longValue() + zzawxVarZzj.zzh.longValue();
                    }
                } else if (action2 == 3) {
                    this.zzg++;
                }
            } catch (zzawl unused) {
            }
        } else {
            this.zzl = motionEvent.getX();
            this.zzm = motionEvent.getY();
            this.zzn = motionEvent.getRawX();
            this.zzo = motionEvent.getRawY();
            this.zzd++;
        }
        this.zzp = true;
    }

    @Override // com.google.android.gms.internal.ads.zzavn
    public void zzo(View view) {
    }

    private final void zzm() {
        this.zzh = 0L;
        this.zzd = 0L;
        this.zze = 0L;
        this.zzf = 0L;
        this.zzg = 0L;
        this.zzi = 0L;
        this.zzj = 0L;
        LinkedList linkedList = this.zzc;
        if (linkedList.isEmpty()) {
            MotionEvent motionEvent = this.zzb;
            if (motionEvent != null) {
                motionEvent.recycle();
            }
        } else {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((MotionEvent) it.next()).recycle();
            }
            linkedList.clear();
        }
        this.zzb = null;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00a6 */
    /* JADX WARN: Code duplicated, block: B:58:0x00e7 */
    private final String zzp(Context context, String str, int i, View view, Activity activity, byte[] bArr) {
        zzavm zzavmVarZzd;
        String str2;
        Exception e;
        int i2;
        Exception exc;
        int i3;
        int i5;
        String string;
        int i6;
        zzasr zzasrVarZzc;
        int i7;
        int i8;
        int i9 = i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcN)).booleanValue();
        zzasr zzasrVarZzb = null;
        if (zBooleanValue) {
            zzavmVarZzd = zza != null ? zza.zzd() : null;
            str2 = "be";
        } else {
            zzavmVarZzd = null;
            str2 = null;
        }
        int i10 = 1;
        try {
            if (i9 == 3) {
                zzasrVarZzb = zzb(context, view, activity);
                try {
                    this.zzu = true;
                    i8 = 1002;
                } catch (Exception e2) {
                    exc = e2;
                    i2 = 3;
                    i10 = 1;
                    if (!zBooleanValue) {
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    try {
                        if (zzasrVarZzb != null) {
                            string = Integer.toString(5);
                        } else {
                            string = Integer.toString(5);
                        }
                    } catch (Exception e3) {
                        string = Integer.toString(7);
                        if (zBooleanValue && zzavmVarZzd != null) {
                            zzavmVarZzd.zzc(i9 == i2 ? 1007 : i9 == i3 ? 1011 : 1005, -1, System.currentTimeMillis() - jCurrentTimeMillis2, str2, e3);
                        }
                    }
                    return string;
                }
            } else {
                if (i9 == 2) {
                    zzasrVarZzc = zzi(context, view, activity);
                    i7 = 1008;
                } else {
                    zzasrVarZzc = zzc(context, null);
                    i7 = 1000;
                }
                zzasrVarZzb = zzasrVarZzc;
                i8 = i7;
            }
            if (!zBooleanValue || zzavmVarZzd == null) {
                i2 = 3;
            } else {
                i2 = 3;
                try {
                    zzavmVarZzd.zzc(i8, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, null);
                } catch (Exception e4) {
                    e = e4;
                    exc = e;
                    if (!zBooleanValue && zzavmVarZzd != null) {
                        if (i9 == i2) {
                            i5 = 1003;
                            i3 = 2;
                        } else {
                            i3 = 2;
                            if (i9 == 2) {
                                i5 = 1009;
                            } else {
                                i5 = 1001;
                                i9 = i10;
                            }
                        }
                        zzavmVarZzd.zzc(i5, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, exc);
                    }
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    try {
                        if (zzasrVarZzb != null) {
                            string = Integer.toString(5);
                        } else {
                            string = Integer.toString(5);
                        }
                    } catch (Exception e5) {
                        string = Integer.toString(7);
                        if (zBooleanValue && zzavmVarZzd != null) {
                            zzavmVarZzd.zzc(i9 == i2 ? 1007 : i9 == i3 ? 1011 : 1005, -1, System.currentTimeMillis() - jCurrentTimeMillis3, str2, e5);
                        }
                    }
                    return string;
                }
            }
        } catch (Exception e6) {
            e = e6;
            i2 = 3;
        }
        i3 = 2;
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        try {
            if (zzasrVarZzb != null || ((zzato) zzasrVarZzb.zzbn()).zzaY() == 0) {
                string = Integer.toString(5);
            } else {
                zzato zzatoVar = (zzato) zzasrVarZzb.zzbn();
                boolean z = zzauq.zza;
                string = zzauq.zzb(zzatoVar.zzaV(), str);
                if (zBooleanValue && zzavmVarZzd != null) {
                    if (i9 == i2) {
                        i6 = 1006;
                    } else {
                        i6 = i9 == i3 ? 1010 : 1004;
                    }
                    zzavmVarZzd.zzc(i6, -1, System.currentTimeMillis() - jCurrentTimeMillis4, str2, null);
                }
            }
        } catch (Exception e7) {
            string = Integer.toString(7);
            if (zBooleanValue && zzavmVarZzd != null) {
                zzavmVarZzd.zzc(i9 == i2 ? 1007 : i9 == i3 ? 1011 : 1005, -1, System.currentTimeMillis() - jCurrentTimeMillis4, str2, e7);
            }
        }
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzavn
    public final synchronized void zzl(int i, int i2, int i3) {
        if (this.zzb != null) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcL)).booleanValue()) {
                zzm();
            } else {
                this.zzb.recycle();
            }
        }
        DisplayMetrics displayMetrics = this.zzq;
        if (displayMetrics != null) {
            float f = displayMetrics.density;
            this.zzb = MotionEvent.obtain(0L, i3, 1, i * f, i2 * f, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        } else {
            this.zzb = null;
        }
        this.zzp = false;
    }

    @Override // com.google.android.gms.internal.ads.zzavn
    public final void zzn(StackTraceElement[] stackTraceElementArr) {
        zzawn zzawnVar;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdb)).booleanValue() || (zzawnVar = this.zzr) == null) {
            return;
        }
        zzawnVar.zzb(Arrays.asList(stackTraceElementArr));
    }

    public zzavo(Context context) {
        try {
            zzauq.zze();
            this.zzq = context.getResources().getDisplayMetrics();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdb)).booleanValue()) {
                this.zzr = new zzawn();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.google.android.gms.internal.ads.zzavn
    public final String zzf(Context context) {
        if (!zzawy.zzc()) {
            return zzp(context, null, 1, null, null, null);
        }
        throw new IllegalStateException("The caller must not be called from the UI thread.");
    }
}
