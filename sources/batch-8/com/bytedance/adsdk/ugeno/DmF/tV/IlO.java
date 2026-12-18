package com.bytedance.adsdk.ugeno.DmF.tV;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.Log;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.IlO.Cc;
import com.bytedance.adsdk.ugeno.IlO.vCE;
import com.bytedance.adsdk.ugeno.core.IAnimation;
import com.bytedance.adsdk.ugeno.tV;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class IlO extends ImageView implements Cc, IAnimation {
    private vCE AXM;
    private ColorStateList Bc;
    private final float[] Cc;
    private ColorFilter DmF;
    private float EO;
    private Drawable EV;
    private boolean NV;
    private boolean bWL;
    private Shader.TileMode cL;
    private ImageView.ScaleType cl;
    private int ea;
    private Shader.TileMode es;
    private boolean hp;
    private float lEW;
    private boolean rp;
    private Drawable vCE;
    private tV xF;
    private int zPa;
    public static final /* synthetic */ boolean MY = true;
    public static final Shader.TileMode IlO = Shader.TileMode.CLAMP;
    private static final ImageView.ScaleType[] tV = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    private Drawable IlO() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i = this.ea;
        if (i != 0) {
            try {
                drawable = resources.getDrawable(i);
            } catch (Exception e) {
                Log.w("RoundedImageView", "Unable to find resource: " + this.ea, e);
                this.ea = 0;
            }
        }
        return MY.IlO(drawable);
    }

    public void setBorderColor(int i) {
        setBorderColor(ColorStateList.valueOf(i));
    }

    public void setBorderWidth(int i) {
        setBorderWidth(getResources().getDimension(i));
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.ea = 0;
        this.EV = MY.IlO(bitmap);
        EO();
        super.setImageDrawable(this.EV);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.ea = 0;
        this.EV = MY.IlO(drawable);
        EO();
        super.setImageDrawable(drawable);
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.DmF.tV.IlO$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] IlO;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            IlO = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IlO[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IlO[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                IlO[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                IlO[ImageView.ScaleType.CENTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                IlO[ImageView.ScaleType.CENTER_CROP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                IlO[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private void EO() {
        IlO(this.EV, this.cl);
    }

    private void tV() {
        Drawable drawable = this.EV;
        if (drawable == null || !this.NV) {
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.EV = drawableMutate;
        if (this.rp) {
            drawableMutate.setColorFilter(this.DmF);
        }
    }

    public int getBorderColor() {
        return this.Bc.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        return this.Bc;
    }

    public float getBorderRadius() {
        return this.AXM.IlO();
    }

    public float getBorderWidth() {
        return this.lEW;
    }

    public float getMaxCornerRadius() {
        float fMax = 0.0f;
        for (float f : this.Cc) {
            fMax = Math.max(f, fMax);
        }
        return fMax;
    }

    public float getRipple() {
        return this.EO;
    }

    public float getRubIn() {
        return this.AXM.getRubIn();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.cl;
    }

    public float getShine() {
        return this.AXM.getShine();
    }

    public float getStretch() {
        return this.AXM.getStretch();
    }

    public Shader.TileMode getTileModeX() {
        return this.cL;
    }

    public Shader.TileMode getTileModeY() {
        return this.es;
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        tV tVVar = this.xF;
        if (tVVar != null) {
            tVVar.IlO(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        tV tVVar = this.xF;
        if (tVVar == null) {
            super.onMeasure(i, i2);
        } else {
            int[] iArrIlO = tVVar.IlO(i, i2);
            super.onMeasure(iArrIlO[0], iArrIlO[1]);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        ColorDrawable colorDrawable = new ColorDrawable(i);
        this.vCE = colorDrawable;
        setBackgroundDrawable(colorDrawable);
    }

    @Override // android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable drawable) {
        this.vCE = drawable;
        IlO(true);
        super.setBackgroundDrawable(this.vCE);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        if (this.zPa != i) {
            this.zPa = i;
            Drawable drawableMY = MY();
            this.vCE = drawableMY;
            setBackgroundDrawable(drawableMY);
        }
    }

    public void setBorderColor(ColorStateList colorStateList) {
        if (this.Bc.equals(colorStateList)) {
            return;
        }
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(-16777216);
        }
        this.Bc = colorStateList;
        EO();
        IlO(false);
        if (this.lEW > 0.0f) {
            invalidate();
        }
    }

    public void setBorderRadius(float f) {
        vCE vce = this.AXM;
        if (vce != null) {
            vce.IlO(f);
        }
    }

    public void setBorderWidth(float f) {
        if (this.lEW == f) {
            return;
        }
        this.lEW = f;
        EO();
        IlO(false);
        invalidate();
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.DmF != colorFilter) {
            this.DmF = colorFilter;
            this.rp = true;
            this.NV = true;
            tV();
            invalidate();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        if (this.ea != i) {
            this.ea = i;
            this.EV = IlO();
            EO();
            super.setImageDrawable(this.EV);
        }
    }

    public void setOval(boolean z) {
        this.hp = z;
        EO();
        IlO(false);
        invalidate();
    }

    public void setRipple(float f) {
        this.EO = f;
        vCE vce = this.AXM;
        if (vce != null) {
            vce.MY(f);
        }
        postInvalidate();
    }

    public void setRubIn(float f) {
        vCE vce = this.AXM;
        if (vce != null) {
            vce.Cc(f);
        }
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (!MY && scaleType == null) {
            throw new AssertionError();
        }
        if (this.cl != scaleType) {
            this.cl = scaleType;
            int i = AnonymousClass1.IlO[scaleType.ordinal()];
            if (i == 1 || i == 2 || i == 3 || i == 4) {
                super.setScaleType(scaleType);
            } else {
                super.setScaleType(ImageView.ScaleType.FIT_XY);
            }
            EO();
            IlO(false);
            invalidate();
        }
    }

    public void setShine(float f) {
        vCE vce = this.AXM;
        if (vce != null) {
            vce.EO(f);
        }
    }

    public void setStretch(float f) {
        vCE vce = this.AXM;
        if (vce != null) {
            vce.tV(f);
        }
    }

    public void setTileModeX(Shader.TileMode tileMode) {
        if (this.cL == tileMode) {
            return;
        }
        this.cL = tileMode;
        EO();
        IlO(false);
        invalidate();
    }

    public void setTileModeY(Shader.TileMode tileMode) {
        if (this.es == tileMode) {
            return;
        }
        this.es = tileMode;
        EO();
        IlO(false);
        invalidate();
    }

    public IlO(Context context) {
        super(context);
        this.Cc = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.Bc = ColorStateList.valueOf(-16777216);
        this.lEW = 0.0f;
        this.DmF = null;
        this.NV = false;
        this.rp = false;
        this.hp = false;
        this.bWL = false;
        Shader.TileMode tileMode = IlO;
        this.cL = tileMode;
        this.es = tileMode;
        this.AXM = new vCE(this);
    }

    private Drawable MY() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i = this.zPa;
        if (i != 0) {
            try {
                drawable = resources.getDrawable(i);
            } catch (Exception e) {
                Log.w("RoundedImageView", "Unable to find resource: " + this.zPa, e);
                this.zPa = 0;
            }
        }
        return MY.IlO(drawable);
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        tV tVVar = this.xF;
        if (tVVar != null) {
            tVVar.MY(canvas);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    public float getCornerRadius() {
        return getMaxCornerRadius();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        tV tVVar = this.xF;
        if (tVVar != null) {
            tVVar.Bc();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tV tVVar = this.xF;
        if (tVVar != null) {
            tVVar.lEW();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        tV tVVar = this.xF;
        if (tVVar != null) {
            tVVar.IlO(canvas, this);
            this.xF.IlO(canvas);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        tV tVVar = this.xF;
        if (tVVar != null) {
            tVVar.MY(i, i2, i3, i3);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    public void setCornerRadius(float f) {
        IlO(f, f, f, f);
    }

    public void setCornerRadiusDimen(int i) {
        float dimension = getResources().getDimension(i);
        IlO(dimension, dimension, dimension, dimension);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        setImageDrawable(getDrawable());
    }

    private void IlO(boolean z) {
        if (this.bWL) {
            if (z) {
                this.vCE = MY.IlO(this.vCE);
            }
            IlO(this.vCE, ImageView.ScaleType.FIT_XY);
        }
    }

    private void IlO(Drawable drawable, ImageView.ScaleType scaleType) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof MY) {
            MY my = (MY) drawable;
            my.IlO(scaleType).IlO(this.lEW).IlO(this.Bc).IlO(this.hp).IlO(this.cL).MY(this.es);
            float[] fArr = this.Cc;
            if (fArr != null) {
                my.IlO(fArr[0], fArr[1], fArr[2], fArr[3]);
            }
            tV();
            return;
        }
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i = 0; i < numberOfLayers; i++) {
                IlO(layerDrawable.getDrawable(i), scaleType);
            }
        }
    }

    public void IlO(float f, float f2, float f3, float f4) {
        float[] fArr = this.Cc;
        if (fArr[0] == f && fArr[1] == f2 && fArr[2] == f4 && fArr[3] == f3) {
            return;
        }
        fArr[0] = f;
        fArr[1] = f2;
        fArr[3] = f3;
        fArr[2] = f4;
        EO();
        IlO(false);
        invalidate();
    }

    public void IlO(tV tVVar) {
        this.xF = tVVar;
    }
}
