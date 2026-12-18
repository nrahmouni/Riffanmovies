package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class zzdjm {
    public static final ImageView.ScaleType zza = ImageView.ScaleType.CENTER_INSIDE;
    private final com.google.android.gms.ads.internal.util.zzg zzb;
    private final zzfco zzc;
    private final zzdir zzd;
    private final zzdim zze;

    @Nullable
    private final zzdka zzf;

    @Nullable
    private final zzdki zzg;
    private final Executor zzh;
    private final Executor zzi;
    private final zzbgc zzj;
    private final zzdij zzk;

    public zzdjm(com.google.android.gms.ads.internal.util.zzg zzgVar, zzfco zzfcoVar, zzdir zzdirVar, zzdim zzdimVar, @Nullable zzdka zzdkaVar, @Nullable zzdki zzdkiVar, Executor executor, Executor executor2, zzdij zzdijVar) {
        this.zzb = zzgVar;
        this.zzc = zzfcoVar;
        this.zzj = zzfcoVar.zzi;
        this.zzd = zzdirVar;
        this.zze = zzdimVar;
        this.zzf = zzdkaVar;
        this.zzg = zzdkiVar;
        this.zzh = executor;
        this.zzi = executor2;
        this.zzk = zzdijVar;
    }

    public final boolean zzf(@NonNull ViewGroup viewGroup) {
        return zzi(viewGroup, false);
    }

    public final boolean zzg(@NonNull ViewGroup viewGroup) {
        return zzi(viewGroup, true);
    }

    public static /* synthetic */ void zza(zzdjm zzdjmVar, ViewGroup viewGroup) {
        zzdim zzdimVar = zzdjmVar.zze;
        if (zzdimVar.zzf() != null) {
            boolean z = viewGroup != null;
            if (zzdimVar.zzc() == 2 || zzdimVar.zzc() == 1) {
                zzdjmVar.zzb.zzF(zzdjmVar.zzc.zzf, String.valueOf(zzdimVar.zzc()), z);
            } else if (zzdimVar.zzc() == 6) {
                com.google.android.gms.ads.internal.util.zzg zzgVar = zzdjmVar.zzb;
                String str = zzdjmVar.zzc.zzf;
                zzgVar.zzF(str, "2", z);
                zzgVar.zzF(str, "1", z);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0191 */
    public static /* synthetic */ void zzb(final zzdjm zzdjmVar, zzdkk zzdkkVar) {
        ViewGroup viewGroup;
        View viewZze;
        final ViewGroup viewGroup2;
        zzbgk zzbgkVarZza;
        Drawable drawable;
        zzdir zzdirVar = zzdjmVar.zzd;
        if (!zzdirVar.zzf() && !zzdirVar.zze()) {
            viewGroup = null;
            break;
        }
        String[] strArr = {"1098", "3011"};
        int i = 0;
        while (true) {
            if (i >= 2) {
                viewGroup = null;
                break;
            }
            View viewZzg = zzdkkVar.zzg(strArr[i]);
            if (viewZzg != null && (viewZzg instanceof ViewGroup)) {
                viewGroup = (ViewGroup) viewZzg;
                break;
            }
            i++;
        }
        Context context = zzdkkVar.zzf().getContext();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        zzdim zzdimVar = zzdjmVar.zze;
        if (zzdimVar.zze() != null) {
            viewZze = zzdimVar.zze();
            zzbgc zzbgcVar = zzdjmVar.zzj;
            if (zzbgcVar != null && viewGroup == null) {
                zzh(layoutParams, zzbgcVar.zze);
                viewZze.setLayoutParams(layoutParams);
                viewGroup = null;
            }
        } else if (zzdimVar.zzl() instanceof zzbfx) {
            zzbfx zzbfxVar = (zzbfx) zzdimVar.zzl();
            if (viewGroup == null) {
                zzh(layoutParams, zzbfxVar.zzc());
                viewGroup = null;
            }
            View zzbfyVar = new zzbfy(context, zzbfxVar, layoutParams);
            zzbfyVar.setContentDescription((CharSequence) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzeb));
            viewZze = zzbfyVar;
        } else {
            viewZze = null;
        }
        if (viewZze != null) {
            if (viewZze.getParent() instanceof ViewGroup) {
                ((ViewGroup) viewZze.getParent()).removeView(viewZze);
            }
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                viewGroup.addView(viewZze);
            } else {
                com.google.android.gms.ads.formats.zza zzaVar = new com.google.android.gms.ads.formats.zza(zzdkkVar.zzf().getContext());
                zzaVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                zzaVar.addView(viewZze);
                FrameLayout frameLayoutZzh = zzdkkVar.zzh();
                if (frameLayoutZzh != null) {
                    frameLayoutZzh.addView(zzaVar);
                }
            }
            zzdkkVar.zzq(zzdkkVar.zzk(), viewZze, true);
        }
        zzfyf zzfyfVar = zzdji.zza;
        int size = zzfyfVar.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                viewGroup2 = null;
                break;
            }
            View viewZzg2 = zzdkkVar.zzg((String) zzfyfVar.get(i2));
            i2++;
            if (viewZzg2 instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) viewZzg2;
                break;
            }
        }
        zzdjmVar.zzi.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdjj
            @Override // java.lang.Runnable
            public final void run() {
                zzdjm.zza(this.zza, viewGroup2);
            }
        });
        if (viewGroup2 == null) {
            return;
        }
        if (zzdjmVar.zzi(viewGroup2, true)) {
            if (zzdimVar.zzs() != null) {
                zzdimVar.zzs().zzar(new zzdjl(zzdkkVar, viewGroup2));
                return;
            }
            return;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzkm)).booleanValue() && zzdjmVar.zzi(viewGroup2, false)) {
            if (zzdimVar.zzq() != null) {
                zzdimVar.zzq().zzar(new zzdjl(zzdkkVar, viewGroup2));
                return;
            }
            return;
        }
        viewGroup2.removeAllViews();
        View viewZzf = zzdkkVar.zzf();
        Context context2 = viewZzf != null ? viewZzf.getContext() : null;
        if (context2 == null || (zzbgkVarZza = zzdjmVar.zzk.zza()) == null) {
            return;
        }
        try {
            IObjectWrapper iObjectWrapperZzi = zzbgkVarZza.zzi();
            if (iObjectWrapperZzi == null || (drawable = (Drawable) ObjectWrapper.unwrap(iObjectWrapperZzi)) == null) {
                return;
            }
            ImageView imageView = new ImageView(context2);
            imageView.setImageDrawable(drawable);
            IObjectWrapper iObjectWrapperZzj = zzdkkVar.zzj();
            if (iObjectWrapperZzj == null) {
                imageView.setScaleType(zza);
            } else if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzgp)).booleanValue()) {
                imageView.setScaleType((ImageView.ScaleType) ObjectWrapper.unwrap(iObjectWrapperZzj));
            } else {
                imageView.setScaleType(zza);
            }
            imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            viewGroup2.addView(imageView);
        } catch (RemoteException unused) {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Could not get main image drawable");
        }
    }

    private static void zzh(RelativeLayout.LayoutParams layoutParams, int i) {
        if (i == 0) {
            layoutParams.addRule(10);
            layoutParams.addRule(9);
        } else if (i == 2) {
            layoutParams.addRule(12);
            layoutParams.addRule(11);
        } else if (i != 3) {
            layoutParams.addRule(10);
            layoutParams.addRule(11);
        } else {
            layoutParams.addRule(12);
            layoutParams.addRule(9);
        }
    }

    private final boolean zzi(@NonNull ViewGroup viewGroup, boolean z) {
        View viewZzf = z ? this.zze.zzf() : this.zze.zzg();
        if (viewZzf == null) {
            return false;
        }
        viewGroup.removeAllViews();
        if (viewZzf.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewZzf.getParent()).removeView(viewZzf);
        }
        viewGroup.addView(viewZzf, ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzed)).booleanValue() ? new FrameLayout.LayoutParams(-1, -1, 17) : new FrameLayout.LayoutParams(-2, -2, 17));
        return true;
    }

    public final void zzc(@Nullable zzdkk zzdkkVar) {
        zzdka zzdkaVar;
        if (zzdkkVar == null || (zzdkaVar = this.zzf) == null || zzdkkVar.zzh() == null || !this.zzd.zzg()) {
            return;
        }
        try {
            zzdkkVar.zzh().addView(zzdkaVar.zza());
        } catch (zzcfq e) {
            com.google.android.gms.ads.internal.util.zze.zzb("web view can not be obtained", e);
        }
    }

    public final void zzd(@Nullable zzdkk zzdkkVar) {
        if (zzdkkVar == null) {
            return;
        }
        Context context = zzdkkVar.zzf().getContext();
        if (com.google.android.gms.ads.internal.util.zzbv.zzi(context, this.zzd.zza)) {
            if (!(context instanceof Activity)) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zze("Activity context is needed for policy validator.");
                return;
            }
            zzdki zzdkiVar = this.zzg;
            if (zzdkiVar == null || zzdkkVar.zzh() == null) {
                return;
            }
            try {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                windowManager.addView(zzdkiVar.zza(zzdkkVar.zzh(), windowManager), com.google.android.gms.ads.internal.util.zzbv.zzb());
            } catch (zzcfq e) {
                com.google.android.gms.ads.internal.util.zze.zzb("web view can not be obtained", e);
            }
        }
    }

    public final void zze(final zzdkk zzdkkVar) {
        this.zzh.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdjk
            @Override // java.lang.Runnable
            public final void run() {
                zzdjm.zzb(this.zza, zzdkkVar);
            }
        });
    }
}
