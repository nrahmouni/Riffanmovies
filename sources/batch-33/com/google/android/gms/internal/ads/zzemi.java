package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Insets;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.core.view.x1;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzemi implements zzetu {
    private final zzetu zza;
    private final zzfco zzb;
    private final Context zzc;
    private final zzbzq zzd;

    public zzemi(zzeom zzeomVar, zzfco zzfcoVar, Context context, zzbzq zzbzqVar) {
        this.zza = zzeomVar;
        this.zzb = zzfcoVar;
        this.zzc = context;
        this.zzd = zzbzqVar;
    }

    public final int zza() {
        return 7;
    }

    public static /* synthetic */ zzemj zzc(zzemi zzemiVar, zzeud zzeudVar) {
        String str;
        boolean z;
        String strZzj;
        float f;
        int i;
        int i2;
        int i3;
        Insets insetsOf;
        DisplayMetrics displayMetrics;
        zzfco zzfcoVar = zzemiVar.zzb;
        com.google.android.gms.ads.internal.client.zzr zzrVar = zzfcoVar.zze;
        com.google.android.gms.ads.internal.client.zzr[] zzrVarArr = zzrVar.zzg;
        if (zzrVarArr != null) {
            str = null;
            boolean z2 = false;
            boolean z3 = false;
            z = false;
            for (com.google.android.gms.ads.internal.client.zzr zzrVar2 : zzrVarArr) {
                boolean z4 = zzrVar2.zzi;
                if (!z4 && !z2) {
                    str = zzrVar2.zza;
                    z2 = true;
                }
                if (z4) {
                    if (z3) {
                        z3 = true;
                    } else {
                        z3 = true;
                        z = true;
                    }
                }
                if (z2 && z3) {
                    break;
                }
            }
        } else {
            str = zzrVar.zza;
            z = zzrVar.zzi;
        }
        Context context = zzemiVar.zzc;
        Resources resources = context.getResources();
        int i4 = Build.VERSION.SDK_INT;
        Insets insets = i4 >= 29 ? Insets.NONE : null;
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            strZzj = null;
            f = 0.0f;
            i = 0;
            i2 = 0;
        } else {
            zzbzq zzbzqVar = zzemiVar.zzd;
            float f2 = displayMetrics.density;
            int i5 = displayMetrics.widthPixels;
            int i6 = displayMetrics.heightPixels;
            strZzj = zzbzqVar.zzi().zzj();
            f = f2;
            i2 = i6;
            i = i5;
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zznw)).booleanValue() || i4 < 35) {
            str = str;
        } else {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager == null || f == 0.0f) {
                insetsOf = Insets.NONE;
            } else {
                Insets insetsA = x1.a(androidx.window.layout.b.a(windowManager).getWindowInsets(), WindowInsets.Type.statusBars() | WindowInsets.Type.displayCutout() | WindowInsets.Type.navigationBars() | WindowInsets.Type.captionBar());
                insetsOf = Insets.of((int) Math.ceil(insetsA.left / f), (int) Math.ceil(insetsA.top / f), (int) Math.ceil(insetsA.right / f), (int) Math.ceil(insetsA.bottom / f));
            }
            insets = insetsOf;
        }
        StringBuilder sb = new StringBuilder();
        if (zzrVarArr != null) {
            boolean z5 = false;
            for (com.google.android.gms.ads.internal.client.zzr zzrVar3 : zzrVarArr) {
                if (zzrVar3.zzi) {
                    z5 = true;
                } else {
                    if (sb.length() != 0) {
                        sb.append("|");
                    }
                    int i7 = zzrVar3.zze;
                    if (i7 == -1) {
                        i7 = f != 0.0f ? (int) (zzrVar3.zzf / f) : -1;
                    }
                    sb.append(i7);
                    sb.append("x");
                    int i8 = zzrVar3.zzb;
                    if (i8 == -2) {
                        i8 = f != 0.0f ? (int) (zzrVar3.zzc / f) : -2;
                    }
                    sb.append(i8);
                }
            }
            if (z5) {
                if (sb.length() != 0) {
                    i3 = 0;
                    sb.insert(0, "|");
                } else {
                    i3 = 0;
                }
                sb.insert(i3, "320x50");
            }
        }
        return new zzemj(zzrVar, str, z, sb.toString(), f, i, i2, strZzj, zzfcoVar.zzq, insets);
    }

    public final o5.i zzb() {
        return zzgdb.zzm(this.zza.zzb(), new zzfut() { // from class: com.google.android.gms.internal.ads.zzemh
            @Override // com.google.android.gms.internal.ads.zzfut
            public final Object apply(Object obj) {
                return zzemi.zzc(this.zza, (zzeud) obj);
            }
        }, zzcad.zzg);
    }
}
