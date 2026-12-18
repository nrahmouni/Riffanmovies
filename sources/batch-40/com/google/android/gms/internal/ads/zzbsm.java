package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.google.android.gms.common.util.CollectionUtils;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzbsm extends zzbss {
    private String zza;
    private boolean zzb;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private final Object zzi;
    private final zzcfe zzj;
    private final Activity zzk;
    private zzcgy zzl;
    private ImageView zzm;
    private LinearLayout zzn;
    private final zzbst zzo;
    private PopupWindow zzp;
    private RelativeLayout zzq;
    private ViewGroup zzr;

    public final void zze(int i, int i2) {
        this.zzc = i;
        this.zzd = i2;
    }

    static {
        CollectionUtils.setOf(new String[]{"top-left", "top-right", "top-center", "center", "bottom-left", "bottom-right", "bottom-center"});
    }

    public zzbsm(zzcfe zzcfeVar, zzbst zzbstVar) {
        super(zzcfeVar, "resize");
        this.zza = "top-right";
        this.zzb = true;
        this.zzc = 0;
        this.zzd = 0;
        this.zze = -1;
        this.zzf = 0;
        this.zzg = 0;
        this.zzh = -1;
        this.zzi = new Object();
        this.zzj = zzcfeVar;
        this.zzk = zzcfeVar.zzi();
        this.zzo = zzbstVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void zzm(boolean z) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzlc)).booleanValue()) {
            this.zzq.removeView((View) this.zzj);
            this.zzp.dismiss();
        } else {
            this.zzp.dismiss();
            this.zzq.removeView((View) this.zzj);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzld)).booleanValue()) {
            View view = (View) this.zzj;
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
        }
        ViewGroup viewGroup = this.zzr;
        if (viewGroup != null) {
            viewGroup.removeView(this.zzm);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzle)).booleanValue()) {
                try {
                    ViewGroup viewGroup2 = this.zzr;
                    zzcfe zzcfeVar = this.zzj;
                    viewGroup2.addView((View) zzcfeVar);
                    zzcfeVar.zzaj(this.zzl);
                } catch (IllegalStateException e) {
                    int i = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzh("Unable to add webview back to view hierarchy.", e);
                }
            } else {
                ViewGroup viewGroup3 = this.zzr;
                zzcfe zzcfeVar2 = this.zzj;
                viewGroup3.addView((View) zzcfeVar2);
                zzcfeVar2.zzaj(this.zzl);
            }
        }
        if (z) {
            zzl("default");
            zzbst zzbstVar = this.zzo;
            if (zzbstVar != null) {
                zzbstVar.zzb();
            }
        }
        this.zzp = null;
        this.zzq = null;
        this.zzr = null;
        this.zzn = null;
    }

    public final void zzb(boolean z) {
        synchronized (this.zzi) {
            if (this.zzp != null) {
                if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzlb)).booleanValue() || Looper.getMainLooper().getThread() == Thread.currentThread()) {
                    zzm(z);
                } else {
                    zzcad.zzf.zza(new zzbsk(this, z));
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:85:0x0180 */
    /* JADX WARN: Multi-variable type inference failed */
    public final void zzc(Map map) {
        byte b;
        int i;
        byte b2;
        int i2;
        int i3;
        int i5;
        int i6;
        synchronized (this.zzi) {
            Activity activity = this.zzk;
            if (activity == null) {
                zzh("Not an activity context. Cannot resize.");
                return;
            }
            zzcfe zzcfeVar = this.zzj;
            if (zzcfeVar.zzO() == null) {
                zzh("Webview is not yet available, size is not set.");
                return;
            }
            if (zzcfeVar.zzO().zzi()) {
                zzh("Is interstitial. Cannot resize an interstitial.");
                return;
            }
            if (zzcfeVar.zzaF()) {
                zzh("Cannot resize an expanded banner.");
                return;
            }
            if (!TextUtils.isEmpty((CharSequence) map.get("width"))) {
                com.google.android.gms.ads.internal.zzv.zzr();
                this.zzh = com.google.android.gms.ads.internal.util.zzs.zzP((String) map.get("width"));
            }
            if (!TextUtils.isEmpty((CharSequence) map.get("height"))) {
                com.google.android.gms.ads.internal.zzv.zzr();
                this.zze = com.google.android.gms.ads.internal.util.zzs.zzP((String) map.get("height"));
            }
            if (!TextUtils.isEmpty((CharSequence) map.get("offsetX"))) {
                com.google.android.gms.ads.internal.zzv.zzr();
                this.zzf = com.google.android.gms.ads.internal.util.zzs.zzP((String) map.get("offsetX"));
            }
            if (!TextUtils.isEmpty((CharSequence) map.get("offsetY"))) {
                com.google.android.gms.ads.internal.zzv.zzr();
                this.zzg = com.google.android.gms.ads.internal.util.zzs.zzP((String) map.get("offsetY"));
            }
            if (!TextUtils.isEmpty((CharSequence) map.get("allowOffscreen"))) {
                this.zzb = Boolean.parseBoolean((String) map.get("allowOffscreen"));
            }
            String str = (String) map.get("customClosePosition");
            if (!TextUtils.isEmpty(str)) {
                this.zza = str;
            }
            if (this.zzh < 0 || this.zze < 0) {
                zzh("Invalid width and height options. Cannot resize.");
                return;
            }
            Window window = activity.getWindow();
            if (window != null && window.getDecorView() != null) {
                com.google.android.gms.ads.internal.zzv.zzr();
                int[] iArrZzW = com.google.android.gms.ads.internal.util.zzs.zzW(activity);
                com.google.android.gms.ads.internal.zzv.zzr();
                int[] iArrZzS = com.google.android.gms.ads.internal.util.zzs.zzS(activity);
                int i7 = iArrZzW[0];
                int i8 = iArrZzW[1];
                int i9 = this.zzh;
                int[] iArr = null;
                if (i9 < 50 || i9 > i7) {
                    int i10 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Width is too small or too large.");
                } else {
                    int i11 = this.zze;
                    if (i11 < 50 || i11 > i8) {
                        int i12 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzj("Height is too small or too large.");
                    } else if (i11 == i8 && i9 == i7) {
                        int i13 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzj("Cannot resize to a full-screen ad.");
                    } else if (this.zzb) {
                        switch (this.zza) {
                            case "center":
                                b2 = 2;
                                break;
                            case "top-left":
                                b2 = 0;
                                break;
                            case "bottom-left":
                                b2 = 3;
                                break;
                            case "bottom-right":
                                b2 = 5;
                                break;
                            case "bottom-center":
                                b2 = 4;
                                break;
                            case "top-center":
                                b2 = 1;
                                break;
                            default:
                                b2 = -1;
                                break;
                        }
                        if (b2 == 0) {
                            i2 = this.zzc + this.zzf;
                            i3 = this.zzd;
                            i5 = i3 + this.zzg;
                        } else if (b2 == 1) {
                            i2 = ((this.zzc + this.zzf) + (i9 >> 1)) - 25;
                            i3 = this.zzd;
                            i5 = i3 + this.zzg;
                        } else if (b2 == 2) {
                            i2 = ((this.zzc + this.zzf) + (i9 >> 1)) - 25;
                            i5 = ((this.zzd + this.zzg) + (i11 >> 1)) - 25;
                        } else if (b2 == 3) {
                            i2 = this.zzc + this.zzf;
                            i6 = this.zzd;
                            i5 = ((i6 + this.zzg) + i11) - 50;
                        } else if (b2 == 4) {
                            i2 = ((this.zzc + this.zzf) + (i9 >> 1)) - 25;
                            i6 = this.zzd;
                            i5 = ((i6 + this.zzg) + i11) - 50;
                        } else if (b2 != 5) {
                            i2 = ((this.zzc + this.zzf) + i9) - 50;
                            i3 = this.zzd;
                            i5 = i3 + this.zzg;
                        } else {
                            i2 = ((this.zzc + this.zzf) + i9) - 50;
                            i6 = this.zzd;
                            i5 = ((i6 + this.zzg) + i11) - 50;
                        }
                        if (i2 >= 0 && i2 + 50 <= i7 && i5 >= iArrZzS[0] && i5 + 50 <= iArrZzS[1]) {
                            iArr = new int[]{this.zzc + this.zzf, this.zzd + this.zzg};
                        }
                    } else {
                        com.google.android.gms.ads.internal.zzv.zzr();
                        int[] iArrZzW2 = com.google.android.gms.ads.internal.util.zzs.zzW(activity);
                        com.google.android.gms.ads.internal.zzv.zzr();
                        int[] iArrZzS2 = com.google.android.gms.ads.internal.util.zzs.zzS(activity);
                        int i14 = iArrZzW2[0];
                        int i15 = this.zzc + this.zzf;
                        int i16 = this.zzd + this.zzg;
                        if (i15 < 0) {
                            i = 0;
                        } else {
                            int i17 = this.zzh;
                            i = i15 + i17 > i14 ? i14 - i17 : i15;
                        }
                        int i18 = iArrZzS2[0];
                        if (i16 < i18) {
                            i16 = i18;
                        } else {
                            int i19 = this.zze;
                            int i20 = i16 + i19;
                            int i21 = iArrZzS2[1];
                            if (i20 > i21) {
                                i16 = i21 - i19;
                            }
                        }
                        iArr = new int[]{i, i16};
                    }
                }
                if (iArr == null) {
                    zzh("Resize location out of screen or close button is not visible.");
                    return;
                }
                com.google.android.gms.ads.internal.client.zzbb.zzb();
                int iZzC = com.google.android.gms.ads.internal.util.client.zzf.zzC(activity, this.zzh);
                com.google.android.gms.ads.internal.client.zzbb.zzb();
                int iZzC2 = com.google.android.gms.ads.internal.util.client.zzf.zzC(activity, this.zze);
                ViewParent parent = ((View) zzcfeVar).getParent();
                if (parent == null || !(parent instanceof ViewGroup)) {
                    zzh("Webview is detached, probably in the middle of a resize or expand.");
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) parent;
                viewGroup.removeView((View) zzcfeVar);
                PopupWindow popupWindow = this.zzp;
                if (popupWindow == null) {
                    this.zzr = viewGroup;
                    com.google.android.gms.ads.internal.zzv.zzr();
                    ((View) zzcfeVar).setDrawingCacheEnabled(true);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((View) zzcfeVar).getDrawingCache());
                    ((View) zzcfeVar).setDrawingCacheEnabled(false);
                    ImageView imageView = new ImageView(activity);
                    this.zzm = imageView;
                    imageView.setImageBitmap(bitmapCreateBitmap);
                    this.zzl = zzcfeVar.zzO();
                    this.zzr.addView(this.zzm);
                } else {
                    popupWindow.dismiss();
                }
                RelativeLayout relativeLayout = new RelativeLayout(activity);
                this.zzq = relativeLayout;
                relativeLayout.setBackgroundColor(0);
                this.zzq.setLayoutParams(new ViewGroup.LayoutParams(iZzC, iZzC2));
                com.google.android.gms.ads.internal.zzv.zzr();
                PopupWindow popupWindow2 = new PopupWindow((View) this.zzq, iZzC, iZzC2, false);
                this.zzp = popupWindow2;
                popupWindow2.setOutsideTouchable(false);
                this.zzp.setTouchable(true);
                this.zzp.setClippingEnabled(!this.zzb);
                this.zzq.addView((View) zzcfeVar, -1, -1);
                this.zzn = new LinearLayout(activity);
                com.google.android.gms.ads.internal.client.zzbb.zzb();
                int iZzC3 = com.google.android.gms.ads.internal.util.client.zzf.zzC(activity, 50);
                com.google.android.gms.ads.internal.client.zzbb.zzb();
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iZzC3, com.google.android.gms.ads.internal.util.client.zzf.zzC(activity, 50));
                switch (this.zza) {
                    case "center":
                        b = 2;
                        break;
                    case "top-left":
                        b = 0;
                        break;
                    case "bottom-left":
                        b = 3;
                        break;
                    case "bottom-right":
                        b = 5;
                        break;
                    case "bottom-center":
                        b = 4;
                        break;
                    case "top-center":
                        b = 1;
                        break;
                    default:
                        b = -1;
                        break;
                }
                if (b == 0) {
                    layoutParams.addRule(10);
                    layoutParams.addRule(9);
                } else if (b == 1) {
                    layoutParams.addRule(10);
                    layoutParams.addRule(14);
                } else if (b == 2) {
                    layoutParams.addRule(13);
                } else if (b == 3) {
                    layoutParams.addRule(12);
                    layoutParams.addRule(9);
                } else if (b == 4) {
                    layoutParams.addRule(12);
                    layoutParams.addRule(14);
                } else if (b != 5) {
                    layoutParams.addRule(10);
                    layoutParams.addRule(11);
                } else {
                    layoutParams.addRule(12);
                    layoutParams.addRule(11);
                }
                this.zzn.setOnClickListener(new zzbsl(this));
                this.zzn.setContentDescription("Close button");
                this.zzq.addView(this.zzn, layoutParams);
                try {
                    PopupWindow popupWindow3 = this.zzp;
                    View decorView = window.getDecorView();
                    com.google.android.gms.ads.internal.client.zzbb.zzb();
                    int iZzC4 = com.google.android.gms.ads.internal.util.client.zzf.zzC(activity, iArr[0]);
                    com.google.android.gms.ads.internal.client.zzbb.zzb();
                    popupWindow3.showAtLocation(decorView, 0, iZzC4, com.google.android.gms.ads.internal.util.client.zzf.zzC(activity, iArr[1]));
                    int i22 = iArr[0];
                    int i23 = iArr[1];
                    zzbst zzbstVar = this.zzo;
                    if (zzbstVar != null) {
                        zzbstVar.zza(i22, i23, this.zzh, this.zze);
                    }
                    this.zzj.zzaj(zzcgy.zzb(iZzC, iZzC2));
                    int i24 = iArr[0];
                    int i25 = iArr[1];
                    com.google.android.gms.ads.internal.zzv.zzr();
                    zzk(i24, i25 - com.google.android.gms.ads.internal.util.zzs.zzS(this.zzk)[0], this.zzh, this.zze);
                    zzl("resized");
                    return;
                } catch (RuntimeException e) {
                    zzh("Cannot show popup window: " + e.getMessage());
                    RelativeLayout relativeLayout2 = this.zzq;
                    zzcfe zzcfeVar2 = this.zzj;
                    relativeLayout2.removeView((View) zzcfeVar2);
                    ViewGroup viewGroup2 = this.zzr;
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(this.zzm);
                        this.zzr.addView((View) zzcfeVar2);
                        zzcfeVar2.zzaj(this.zzl);
                    }
                    return;
                }
            }
            zzh("Activity context is not ready, cannot get window or decor view.");
        }
    }

    public final void zzd(int i, int i2, boolean z) {
        synchronized (this.zzi) {
            this.zzc = i;
            this.zzd = i2;
        }
    }

    public final boolean zzf() {
        boolean z;
        synchronized (this.zzi) {
            z = this.zzp != null;
        }
        return z;
    }
}
