package com.bytedance.adsdk.ugeno.DmF.tV;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.Bc.lEW;
import com.bytedance.adsdk.ugeno.Bc.tV;
import com.bytedance.adsdk.ugeno.Cc;
import com.bytedance.adsdk.ugeno.core.DmF;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class EO extends com.bytedance.adsdk.ugeno.MY.EO<IlO> {
    private float Aw;
    public boolean BES;
    public String IlO;
    private int La;
    public ImageView.ScaleType eeU;
    private float uF;

    private ImageView.ScaleType Bc(String str) {
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        str.hashCode();
        switch (str) {
            case "center":
                return ImageView.ScaleType.CENTER;
            case "fitEnd":
                return ImageView.ScaleType.FIT_END;
            case "fitStart":
                return ImageView.ScaleType.FIT_START;
            case "centerInside":
                return ImageView.ScaleType.CENTER_INSIDE;
            case "fit":
            case "fitCenter":
                return ImageView.ScaleType.FIT_CENTER;
            case "crop":
            case "centerCrop":
                return ImageView.ScaleType.CENTER_CROP;
            case "fill":
            case "fitXY":
                return ImageView.ScaleType.FIT_XY;
            default:
                return scaleType;
        }
    }

    private void DmF() {
        if (this.Aw > 0.0f) {
            Cc.IlO().MY().IlO(((com.bytedance.adsdk.ugeno.MY.EO) this).DmF, this.IlO, new com.bytedance.adsdk.ugeno.IlO.InterfaceC0001IlO() { // from class: com.bytedance.adsdk.ugeno.DmF.tV.EO.1
                @Override // com.bytedance.adsdk.ugeno.IlO.InterfaceC0001IlO
                public void IlO(Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    final Bitmap bitmapIlO = lEW.IlO(((com.bytedance.adsdk.ugeno.MY.EO) EO.this).MY, bitmap, (int) EO.this.Aw);
                    if (bitmapIlO != null) {
                        lEW.IlO(new Runnable() { // from class: com.bytedance.adsdk.ugeno.DmF.tV.EO.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ((IlO) ((com.bytedance.adsdk.ugeno.MY.EO) EO.this).Cc).setImageBitmap(bitmapIlO);
                            }
                        });
                    }
                    EO eo = EO.this;
                    if (eo.BES || eo.uF > 0.0f) {
                        Bitmap bitmapIlO2 = lEW.IlO(((com.bytedance.adsdk.ugeno.MY.EO) EO.this).MY, bitmap, EO.this.uF > 0.0f ? (int) EO.this.uF : 10);
                        if (bitmapIlO2 != null) {
                            final BitmapDrawable bitmapDrawable = new BitmapDrawable(((com.bytedance.adsdk.ugeno.MY.EO) EO.this).MY.getResources(), bitmapIlO2);
                            lEW.IlO(new Runnable() { // from class: com.bytedance.adsdk.ugeno.DmF.tV.EO.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    ((IlO) ((com.bytedance.adsdk.ugeno.MY.EO) EO.this).Cc).setBackground(bitmapDrawable);
                                }
                            });
                        }
                    }
                }
            });
            return;
        }
        com.bytedance.adsdk.ugeno.IlO ilOMY = Cc.IlO().MY();
        DmF dmF = ((com.bytedance.adsdk.ugeno.MY.EO) this).DmF;
        String str = this.IlO;
        View view = ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc;
        ilOMY.IlO(dmF, str, (ImageView) view, ((IlO) view).getWidth(), ((IlO) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).getHeight());
        if (this.BES || this.uF > 0.0f) {
            Cc.IlO().MY().IlO(((com.bytedance.adsdk.ugeno.MY.EO) this).DmF, this.IlO, new com.bytedance.adsdk.ugeno.IlO.InterfaceC0001IlO() { // from class: com.bytedance.adsdk.ugeno.DmF.tV.EO.2
                @Override // com.bytedance.adsdk.ugeno.IlO.InterfaceC0001IlO
                public void IlO(Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    final Bitmap bitmapIlO = lEW.IlO(((com.bytedance.adsdk.ugeno.MY.EO) EO.this).MY, bitmap, EO.this.uF > 0.0f ? (int) EO.this.uF : 10);
                    lEW.IlO(new Runnable() { // from class: com.bytedance.adsdk.ugeno.DmF.tV.EO.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (bitmapIlO != null) {
                                ((IlO) ((com.bytedance.adsdk.ugeno.MY.EO) EO.this).Cc).setBackground(new BitmapDrawable(((com.bytedance.adsdk.ugeno.MY.EO) EO.this).MY.getResources(), bitmapIlO));
                            }
                        }
                    });
                }
            });
        }
    }

    private void tV() {
        if (TextUtils.isEmpty(this.IlO)) {
            return;
        }
        ((IlO) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).setImageDrawable(null);
        if (this.IlO.startsWith("local://")) {
            try {
                ((IlO) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).setImageResource(tV.IlO(((com.bytedance.adsdk.ugeno.MY.EO) this).MY, this.IlO.replace("local://", "")));
            } catch (Throwable unused) {
            }
        } else {
            if (!this.IlO.startsWith("@")) {
                DmF();
                return;
            }
            try {
                ((IlO) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).setImageResource(Integer.parseInt(this.IlO.substring(1)));
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: EO, reason: merged with bridge method [inline-methods] */
    public IlO IlO() {
        IlO ilO = new IlO(((com.bytedance.adsdk.ugeno.MY.EO) this).MY);
        ilO.IlO(this);
        return ilO;
    }

    public void MY() {
        super.MY();
        tV();
        ((IlO) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).setScaleType(this.eeU);
        ((IlO) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).setBorderColor(((com.bytedance.adsdk.ugeno.MY.EO) this).nm);
        ((IlO) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).setCornerRadius(((com.bytedance.adsdk.ugeno.MY.EO) this).AK);
        ((IlO) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).setBorderWidth(((com.bytedance.adsdk.ugeno.MY.EO) this).wD);
        int i = this.La;
        if (i != -1) {
            ((IlO) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).setColorFilter(i);
        }
    }

    public void lEW(String str) {
        this.IlO = str;
    }

    public EO(Context context) {
        super(context);
        this.eeU = ImageView.ScaleType.FIT_XY;
        this.La = -1;
        this.Aw = -1.0f;
        this.uF = -1.0f;
    }

    public void IlO(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.IlO(str, str2);
        str.hashCode();
        switch (str) {
            case "scaleMode":
            case "scaleType":
                this.eeU = Bc(str2);
                break;
            case "imageBlur":
                this.Aw = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, -1.0f);
                break;
            case "isBgGaussianBlur":
                this.BES = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, false);
                break;
            case "src":
                this.IlO = str2;
                break;
            case "tintColor":
                this.La = com.bytedance.adsdk.ugeno.Bc.IlO.IlO(str2);
                break;
            case "imageBgBlur":
                this.uF = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, -1.0f);
                break;
        }
    }

    public void lEW() {
        super.lEW();
        Drawable drawable = ((IlO) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).getDrawable();
        if (Build.VERSION.SDK_INT < 28 || !(drawable instanceof AnimatedImageDrawable)) {
            return;
        }
        ((AnimatedImageDrawable) drawable).stop();
    }

    public void Bc() {
        super.Bc();
        ((IlO) ((com.bytedance.adsdk.ugeno.MY.EO) this).Cc).post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.DmF.tV.EO.3
            @Override // java.lang.Runnable
            public void run() {
                Drawable drawable = ((IlO) ((com.bytedance.adsdk.ugeno.MY.EO) EO.this).Cc).getDrawable();
                if (Build.VERSION.SDK_INT < 28 || !(drawable instanceof AnimatedImageDrawable)) {
                    return;
                }
                ((AnimatedImageDrawable) drawable).start();
            }
        });
    }
}
