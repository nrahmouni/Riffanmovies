package com.bytedance.adsdk.MY;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class vCE extends ImageView {
    private static final String IlO = vCE.class.getSimpleName();
    private static final EV<Throwable> MY = new EV<Throwable>() { // from class: com.bytedance.adsdk.MY.vCE.1
        public void IlO(Throwable th) {
            com.bytedance.adsdk.MY.vCE.vCE.IlO(th);
        }
    };
    private com.bytedance.adsdk.MY.EO.EO.EO AXM;
    private final DmF Bc;
    private EV<Throwable> Cc;
    private int DmF;
    private final EV<Bc> EO;
    private boolean EV;
    private boolean NV;
    private JSONArray OOq;
    private final Set<Object> bWL;
    private int cL;
    private final Handler cl;
    private hp<Bc> ea;
    private Handler es;
    private final Set<tV> hp;
    private int kBB;
    private String lEW;
    private MY oc;
    private int oeT;
    private int pP;
    private boolean rp;
    private final EV<Throwable> tV;
    private String tl;
    private int vAh;
    private int vCE;
    private IlO vSq;
    private final Runnable wPn;
    private long xF;
    private Bc zPa;

    public static class EO extends View.BaseSavedState {
        public static final Parcelable.Creator<EO> CREATOR = new Parcelable.Creator<EO>() { // from class: com.bytedance.adsdk.MY.vCE.EO.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
            public EO createFromParcel(Parcel parcel) {
                return new EO(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
            public EO[] newArray(int i) {
                return new EO[i];
            }
        };
        public int Bc;
        public String Cc;
        public float EO;
        public String IlO;
        public int MY;
        public boolean tV;
        public int vCE;

        public EO(Parcelable parcelable) {
            super(parcelable);
        }

        private EO(Parcel parcel) {
            super(parcel);
            this.IlO = parcel.readString();
            this.EO = parcel.readFloat();
            this.tV = parcel.readInt() == 1;
            this.Cc = parcel.readString();
            this.vCE = parcel.readInt();
            this.Bc = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.IlO);
            parcel.writeFloat(this.EO);
            parcel.writeInt(this.tV ? 1 : 0);
            parcel.writeString(this.Cc);
            parcel.writeInt(this.vCE);
            parcel.writeInt(this.Bc);
        }
    }

    public interface IlO {
    }

    public interface MY {
    }

    public enum tV {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    public static /* synthetic */ int Cc(vCE vce) {
        int i = vce.cL;
        vce.cL = i + 1;
        return i;
    }

    public static /* synthetic */ int cL(vCE vce) {
        int i = vce.oeT;
        vce.oeT = i - 1;
        return i;
    }

    public void setAnimation(int i) {
        this.DmF = i;
        this.lEW = null;
        setCompositionTask(IlO(i));
    }

    public void setAnimationFromJson(String str) {
        IlO(str, (String) null);
    }

    public void setMaxFrame(int i) {
        this.Bc.MY(i);
    }

    public void setMinFrame(int i) {
        this.Bc.IlO(i);
    }

    public void setProgress(float f) {
        IlO(f, true);
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.MY.vCE$5, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {
        public static final /* synthetic */ int[] IlO;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            IlO = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IlO[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IlO[ImageView.ScaleType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                IlO[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void DmF() {
        IlO(new Animator.AnimatorListener() { // from class: com.bytedance.adsdk.MY.vCE.8
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                vCE.this.MY(this);
                vCE.this.bWL();
                vCE.this.EV();
            }
        });
    }

    private void EO(Matrix matrix, float f, float f2, float f3, float f4) {
        matrix.postTranslate((f - f3) / 2.0f, (f2 - f4) / 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EV() {
        final Bc.IlO globalConfig = getGlobalConfig();
        if (globalConfig == null || globalConfig.Cc <= 0) {
            return;
        }
        if (TextUtils.isEmpty(globalConfig.vCE) && globalConfig.Bc == null) {
            return;
        }
        int maxFrame = globalConfig.Cc;
        if (maxFrame > getMaxFrame()) {
            maxFrame = (int) getMaxFrame();
        }
        final float maxFrame2 = maxFrame / getMaxFrame();
        IlO(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.MY.vCE.10
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Object animatedValue = valueAnimator.getAnimatedValue();
                if ((animatedValue instanceof Float) && ((Float) animatedValue).floatValue() >= maxFrame2) {
                    vCE.this.MY(this);
                    if (vCE.this.oc != null) {
                        MY unused = vCE.this.oc;
                    }
                }
            }
        });
    }

    private void MY(RectF rectF, RectF rectF2) {
        float width = getWidth();
        float height = getHeight();
        float fWidth = this.Bc.getBounds().width();
        float fHeight = this.Bc.getBounds().height();
        if (width == 0.0f || height == 0.0f || fWidth == 0.0f || fHeight == 0.0f) {
            return;
        }
        Matrix matrix = new Matrix();
        int i = AnonymousClass5.IlO[getScaleType().ordinal()];
        if (i == 1) {
            IlO(matrix, width, height, fWidth, fHeight);
        } else if (i == 2) {
            MY(matrix, width, height, fWidth, fHeight);
        } else if (i == 3) {
            EO(matrix, width, height, fWidth, fHeight);
        } else if (i == 4) {
            tV(matrix, width, height, fWidth, fHeight);
        }
        matrix.mapRect(rectF, rectF2);
    }

    private void NV() {
        IlO(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.MY.vCE.9
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i;
                Object animatedValue = valueAnimator.getAnimatedValue();
                if ((animatedValue instanceof Float) && ((Float) animatedValue).floatValue() >= 0.98f) {
                    vCE.Cc(vCE.this);
                    Bc.IlO globalConfig = vCE.this.getGlobalConfig();
                    if (globalConfig != null && (i = globalConfig.tV) > 0 && i > vCE.this.cL) {
                        vCE.this.bWL();
                        vCE.this.IlO();
                        vCE.this.setProgress(0.0f);
                    } else {
                        vCE.this.MY(this);
                        if (vCE.this.vSq != null) {
                            IlO unused = vCE.this.vSq;
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bWL() {
        DmF dmF;
        int i;
        int i2;
        final int i3;
        if (this.zPa == null || (dmF = this.Bc) == null) {
            return;
        }
        AXM axmKBB = dmF.kBB();
        Bc.EO eoLEW = this.zPa.lEW();
        if (eoLEW == null || axmKBB == null) {
            return;
        }
        final int i4 = eoLEW.IlO;
        if (i4 < 0) {
            Log.i("TMe", "--==--- timer fail, ke is invalid: ".concat(String.valueOf(i4)));
            return;
        }
        int[] iArr = eoLEW.Cc;
        final int i5 = -1;
        if (iArr == null || iArr.length < 2) {
            i = -1;
            i2 = -1;
        } else {
            i2 = iArr[0];
            i = iArr[1];
        }
        String strIlO = axmKBB.IlO(eoLEW.EO);
        String strIlO2 = axmKBB.IlO(eoLEW.tV);
        try {
            i3 = Integer.parseInt(strIlO);
            try {
                i5 = Integer.parseInt(strIlO2);
            } catch (NumberFormatException unused) {
            }
        } catch (NumberFormatException unused2) {
            i3 = -1;
        }
        Log.i("TMe", "--==--- prepare timer, startS: " + i3 + ", lenS: " + i5);
        if (TextUtils.isEmpty(eoLEW.MY)) {
            Log.i("TMe", "--==--- timer fail, id is invalid: " + eoLEW.MY);
            return;
        }
        Log.i("TMe", "--==--- timer, id:" + eoLEW.MY);
        com.bytedance.adsdk.MY.EO.EO.EO EO2 = EO(eoLEW.MY);
        if (EO2 != null) {
            Log.i("TMe", "--==--- timer success");
            this.tl = eoLEW.vCE;
            this.OOq = eoLEW.Bc;
            this.AXM = EO2;
            this.oeT = i3;
            this.vAh = i3 - i5;
            this.kBB = i2;
            this.pP = i;
            StringBuilder sb = new StringBuilder();
            sb.append(this.oeT);
            EO2.IlO(sb.toString());
            IlO(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.MY.vCE.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    if (vCE.this.getFrame() < i4 - 1 || vCE.this.getFrame() >= i4 + 2) {
                        return;
                    }
                    Log.i("TMe", "--==--- enter timer point, frame: " + vCE.this.getFrame());
                    vCE.this.MY(this);
                    if (i3 < 0 || i5 < 0) {
                        Log.i("TMe", "--==--- enter timer callback, NOT start timer");
                    } else {
                        Log.i("TMe", "--==--- enter timer callback, start timer");
                        vCE.this.ea();
                    }
                    vCE.this.vCE();
                }
            });
        }
    }

    private void cL() {
        boolean zTV = tV();
        setImageDrawable(null);
        setImageDrawable(this.Bc);
        if (zTV) {
            this.Bc.hp();
        }
    }

    private void cl() {
        this.zPa = null;
        this.Bc.NV();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ea() {
        this.cl.postDelayed(this.wPn, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bc.IlO getGlobalConfig() {
        Bc bcTl;
        DmF dmF = this.Bc;
        if (dmF == null || (bcTl = dmF.tl()) == null) {
            return null;
        }
        return bcTl.EV();
    }

    private Bc.MY getGlobalEvent() {
        Bc bcTl;
        DmF dmF = this.Bc;
        if (dmF == null || (bcTl = dmF.tl()) == null) {
            return null;
        }
        return bcTl.NV();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getPlayDelayedELExpressTimeS() {
        Bc bcTl;
        DmF dmF = this.Bc;
        if (dmF == null || (bcTl = dmF.tl()) == null) {
            return null;
        }
        return bcTl.DmF();
    }

    private void hp() {
        hp<Bc> hpVar = this.ea;
        if (hpVar != null) {
            hpVar.MY(this.EO);
            this.ea.tV(this.tV);
        }
    }

    private void lEW() {
        setSaveEnabled(false);
        this.rp = true;
        setFallbackResource(0);
        setImageAssetsFolder("");
        IlO(0.0f, false);
        IlO(false, getContext().getApplicationContext());
        setIgnoreDisabledSystemAnimations(false);
        this.Bc.IlO(Boolean.valueOf(com.bytedance.adsdk.MY.vCE.vCE.IlO(getContext()) != 0.0f));
        DmF();
        NV();
        rp();
    }

    private void rp() {
        IlO(new Animator.AnimatorListener() { // from class: com.bytedance.adsdk.MY.vCE.11
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                AXM axmKBB;
                final long jElapsedRealtime = SystemClock.elapsedRealtime() - vCE.this.xF;
                vCE.this.MY(this);
                String playDelayedELExpressTimeS = vCE.this.getPlayDelayedELExpressTimeS();
                if (!TextUtils.isEmpty(playDelayedELExpressTimeS) && (axmKBB = vCE.this.Bc.kBB()) != null) {
                    try {
                        int i = Integer.parseInt(axmKBB.IlO(playDelayedELExpressTimeS)) * TTAdConstant.STYLE_SIZE_RADIO_1_1;
                        if (vCE.this.xF > 0) {
                            long jElapsedRealtime2 = (vCE.this.xF + ((long) i)) - SystemClock.elapsedRealtime();
                            Log.i("TMe", "--==-- lottie delayed time: ".concat(String.valueOf(jElapsedRealtime2)));
                            if (jElapsedRealtime2 > 0) {
                                vCE.this.vCE();
                                vCE.this.setVisibility(8);
                                if (vCE.this.es == null) {
                                    vCE.this.es = new Handler(Looper.getMainLooper());
                                }
                                vCE.this.es.removeCallbacksAndMessages(null);
                                vCE.this.es.postDelayed(new Runnable() { // from class: com.bytedance.adsdk.MY.vCE.11.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        Log.i("TMe", "--==-- lottie real start play");
                                        vCE.this.setVisibility(0);
                                        vCE.this.IlO();
                                        vCE.this.IlO(jElapsedRealtime);
                                    }
                                }, jElapsedRealtime2);
                                return;
                            }
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
                vCE.this.IlO(jElapsedRealtime);
            }
        });
    }

    private void setCompositionTask(hp<Bc> hpVar) {
        this.hp.add(tV.SET_ANIMATION);
        cl();
        hp();
        this.ea = hpVar.IlO(this.EO).EO(this.tV);
    }

    private void tV(Matrix matrix, float f, float f2, float f3, float f4) {
        if (f3 >= f || f4 >= f2) {
            if (f3 / f4 >= f / f2) {
                float f5 = f / f3;
                matrix.preScale(f5, f5);
                matrix.postTranslate(0.0f, (f2 - (f4 * f5)) / 2.0f);
                return;
            } else {
                float f6 = f2 / f4;
                matrix.preScale(f6, f6);
                matrix.postTranslate((f - (f3 * f6)) / 2.0f, 0.0f);
                return;
            }
        }
        if (f3 / f4 >= f / f2) {
            float f7 = f / f3;
            matrix.preScale(f7, f7);
            matrix.postTranslate(0.0f, (f2 - (f4 * f7)) / 2.0f);
        } else {
            float f8 = f2 / f4;
            matrix.preScale(f8, f8);
            matrix.postTranslate((f - (f3 * f8)) / 2.0f, 0.0f);
        }
    }

    private void zPa() {
        this.cl.removeCallbacksAndMessages(null);
    }

    public void Cc() {
        this.hp.add(tV.PLAY_OPTION);
        this.Bc.OOq();
    }

    public boolean getClipToCompositionBounds() {
        return this.Bc.EO();
    }

    public Bc getComposition() {
        return this.zPa;
    }

    public long getDuration() {
        Bc bc = this.zPa;
        if (bc != null) {
            return (long) bc.Cc();
        }
        return 0L;
    }

    public int getFrame() {
        return this.Bc.es();
    }

    public String getImageAssetsFolder() {
        return this.Bc.tV();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.Bc.Cc();
    }

    public float getMaxFrame() {
        return this.Bc.ea();
    }

    public float getMinFrame() {
        return this.Bc.bWL();
    }

    public es getPerformanceTracker() {
        return this.Bc.lEW();
    }

    public float getProgress() {
        return this.Bc.oc();
    }

    public xF getRenderMode() {
        return this.Bc.vCE();
    }

    public int getRepeatCount() {
        return this.Bc.AXM();
    }

    public int getRepeatMode() {
        return this.Bc.xF();
    }

    public float getSpeed() {
        return this.Bc.zPa();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof EO)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        EO eo = (EO) parcelable;
        super.onRestoreInstanceState(eo.getSuperState());
        this.lEW = eo.IlO;
        Set<tV> set = this.hp;
        tV tVVar = tV.SET_ANIMATION;
        if (!set.contains(tVVar) && !TextUtils.isEmpty(this.lEW)) {
            setAnimation(this.lEW);
        }
        this.DmF = eo.MY;
        if (!this.hp.contains(tVVar) && (i = this.DmF) != 0) {
            setAnimation(i);
        }
        if (!this.hp.contains(tV.SET_PROGRESS)) {
            IlO(eo.EO, false);
        }
        if (!this.hp.contains(tV.PLAY_OPTION) && eo.tV) {
            IlO();
        }
        if (!this.hp.contains(tV.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(eo.Cc);
        }
        if (!this.hp.contains(tV.SET_REPEAT_MODE)) {
            setRepeatMode(eo.vCE);
        }
        if (this.hp.contains(tV.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(eo.Bc);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.rp ? lEW.IlO(getContext(), str) : lEW.IlO(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.Bc.Cc(z);
    }

    public void setCacheComposition(boolean z) {
        this.rp = z;
    }

    public void setClipToCompositionBounds(boolean z) {
        this.Bc.IlO(z);
    }

    public void setComposition(Bc bc) {
        if (Cc.IlO) {
            Log.v(IlO, "Set Composition \n".concat(String.valueOf(bc)));
        }
        this.Bc.setCallback(this);
        this.zPa = bc;
        this.NV = true;
        boolean zIlO = this.Bc.IlO(bc, getContext().getApplicationContext());
        this.NV = false;
        if (getDrawable() != this.Bc || zIlO) {
            if (!zIlO) {
                cL();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<Object> it = this.bWL.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.Bc.Bc(str);
    }

    public void setFailureListener(EV<Throwable> ev) {
        this.Cc = ev;
    }

    public void setFallbackResource(int i) {
        this.vCE = i;
    }

    public void setFontAssetDelegate(com.bytedance.adsdk.MY.EO eo) {
        this.Bc.IlO(eo);
    }

    public void setFontMap(Map<String, Typeface> map) {
        this.Bc.IlO(map);
    }

    public void setFrame(int i) {
        this.Bc.EO(i);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.Bc.Bc(z);
    }

    public void setImageAssetDelegate(com.bytedance.adsdk.MY.tV tVVar) {
        this.Bc.IlO(tVVar);
    }

    public void setImageAssetsFolder(String str) {
        this.Bc.IlO(str);
    }

    public void setLottieAnimListener(IlO ilO) {
        this.vSq = ilO;
    }

    public void setLottieClicklistener(MY my) {
        this.oc = my;
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.Bc.MY(z);
    }

    public void setMaxFrame(String str) {
        this.Bc.EO(str);
    }

    public void setMaxProgress(float f) {
        this.Bc.MY(f);
    }

    public void setMinAndMaxFrame(String str) {
        this.Bc.tV(str);
    }

    public void setMinFrame(String str) {
        this.Bc.MY(str);
    }

    public void setMinProgress(float f) {
        this.Bc.IlO(f);
    }

    public void setOutlineMasksAndMattes(boolean z) {
        this.Bc.tV(z);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.Bc.EO(z);
    }

    public void setRenderMode(xF xFVar) {
        this.Bc.IlO(xFVar);
    }

    public void setRepeatCount(int i) {
        this.hp.add(tV.SET_REPEAT_COUNT);
        this.Bc.Cc(i);
    }

    public void setRepeatMode(int i) {
        this.hp.add(tV.SET_REPEAT_MODE);
        this.Bc.tV(i);
    }

    public void setSafeMode(boolean z) {
        this.Bc.vCE(z);
    }

    public void setSpeed(float f) {
        this.Bc.EO(f);
    }

    public void setTextDelegate(AXM axm) {
        this.Bc.IlO(axm);
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.Bc.lEW(z);
    }

    public void setView(View view) {
        this.Bc.IlO(view);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        DmF dmF;
        if (!this.NV && drawable == (dmF = this.Bc) && dmF.oeT()) {
            vCE();
        } else if (!this.NV && (drawable instanceof DmF)) {
            DmF dmF2 = (DmF) drawable;
            if (dmF2.oeT()) {
                dmF2.wPn();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void vCE() {
        this.EV = false;
        this.Bc.wPn();
    }

    public vCE(Context context) {
        super(context);
        this.EO = new EV<Bc>() { // from class: com.bytedance.adsdk.MY.vCE.6
            public void IlO(Bc bc) {
                vCE.this.setComposition(bc);
            }
        };
        this.tV = new EV<Throwable>() { // from class: com.bytedance.adsdk.MY.vCE.7
            public void IlO(Throwable th) {
                if (vCE.this.vCE != 0) {
                    vCE vce = vCE.this;
                    vce.setImageResource(vce.vCE);
                }
                (vCE.this.Cc == null ? vCE.MY : vCE.this.Cc).IlO(th);
            }
        };
        this.vCE = 0;
        this.Bc = new DmF();
        this.NV = false;
        this.EV = false;
        this.rp = true;
        this.hp = new HashSet();
        this.bWL = new HashSet();
        this.cl = new Handler(Looper.getMainLooper());
        this.cL = 0;
        this.xF = 0L;
        this.wPn = new Runnable() { // from class: com.bytedance.adsdk.MY.vCE.4
            @Override // java.lang.Runnable
            public void run() {
                Log.i("TMe", "--==--- timer callback, timer: " + vCE.this.oeT + ", " + vCE.this.vAh);
                if (vCE.this.oeT > vCE.this.vAh) {
                    vCE.cL(vCE.this);
                    com.bytedance.adsdk.MY.EO.EO.EO eo = vCE.this.AXM;
                    StringBuilder sb = new StringBuilder();
                    sb.append(vCE.this.oeT);
                    eo.IlO(sb.toString());
                    vCE.this.invalidate();
                    vCE.this.ea();
                    return;
                }
                if (vCE.this.kBB < 0 || vCE.this.pP < 0) {
                    Log.i("TMe", "--==--- timer end, frame invalid: " + vCE.this.kBB + "," + vCE.this.pP);
                } else {
                    Log.i("TMe", "--==--- timer end, play anim, startframe: " + vCE.this.kBB);
                    vCE.this.IlO();
                    vCE vce = vCE.this;
                    vce.setFrame(vce.kBB);
                    vCE.this.IlO(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.MY.vCE.4.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            if (vCE.this.getFrame() < vCE.this.pP - 1 || vCE.this.getFrame() >= vCE.this.pP + 2) {
                                return;
                            }
                            Log.i("TMe", "--==--- timer end, play anim, endframe: " + vCE.this.pP);
                            vCE.this.MY(this);
                            vCE.this.vCE();
                        }
                    });
                }
                if ((!TextUtils.isEmpty(vCE.this.tl) || (vCE.this.OOq != null && vCE.this.OOq.length() > 0)) && vCE.this.oc != null) {
                    MY unused = vCE.this.oc;
                    String unused2 = vCE.this.tl;
                    JSONArray unused3 = vCE.this.OOq;
                }
            }
        };
        lEW();
    }

    private com.bytedance.adsdk.MY.EO.EO.EO EO(String str) {
        com.bytedance.adsdk.MY.EO.EO.MY MY2;
        DmF dmF = this.Bc;
        if (dmF == null || (MY2 = dmF.MY()) == null) {
            return null;
        }
        return IlO(MY2, str);
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof DmF) && ((DmF) drawable).vCE() == xF.EO) {
            this.Bc.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        DmF dmF = this.Bc;
        if (drawable2 == dmF) {
            super.invalidateDrawable(dmF);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode() && this.EV) {
            this.Bc.EV();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zPa();
        Handler handler = this.es;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        EO();
        MY();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        EO eo = new EO(super.onSaveInstanceState());
        eo.IlO = this.lEW;
        eo.MY = this.DmF;
        eo.EO = this.Bc.oc();
        eo.tV = this.Bc.vAh();
        eo.Cc = this.Bc.tV();
        eo.vCE = this.Bc.xF();
        eo.Bc = this.Bc.AXM();
        return eo;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int[][] iArr;
        com.bytedance.adsdk.MY.EO.EO.IlO IlO2 = IlO(motionEvent);
        boolean z = true;
        if (IlO2 != null) {
            String strDmF = IlO2.DmF();
            if (IlO2 instanceof com.bytedance.adsdk.MY.EO.EO.MY) {
                if (getGlobalConfig() != null && getGlobalConfig().IlO == 1) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            }
            if (strDmF != null && strDmF.startsWith("CSJCLOSE")) {
                zPa();
            }
            NV nvIlO = IlO(IlO2.Cc());
            if (nvIlO != null && motionEvent.getAction() == 1) {
                IlO(strDmF, nvIlO.Cc(), nvIlO.Bc());
                int[][] iArrVCE = nvIlO.vCE();
                if (iArrVCE != null) {
                    IlO(iArrVCE);
                } else if (getGlobalEvent() != null && (iArr = getGlobalEvent().MY) != null) {
                    IlO(iArr);
                }
            }
            if (strDmF == null || !strDmF.startsWith("CSJNTP")) {
                z = false;
            }
            if (z) {
                return false;
            }
            return super.onTouchEvent(motionEvent);
        }
        if (getGlobalConfig() != null && getGlobalConfig().IlO == 1) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        hp();
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        hp();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        hp();
        super.setImageResource(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(long j) {
        Map map;
        Bc.IlO globalConfig = getGlobalConfig();
        if (this.vSq != null) {
            HashMap map2 = new HashMap();
            map2.put("duration", Long.valueOf(j));
            if (globalConfig == null || (map = globalConfig.MY) == null || map.isEmpty()) {
                return;
            }
            map2.putAll(globalConfig.MY);
        }
    }

    public void setAnimation(String str) {
        this.lEW = str;
        this.DmF = 0;
        setCompositionTask(MY(str));
    }

    public void EO() {
        this.Bc.cL();
    }

    private NV IlO(String str) {
        DmF dmF;
        Bc bcTl;
        Map mapZPa;
        if (TextUtils.isEmpty(str) || (dmF = this.Bc) == null || (bcTl = dmF.tl()) == null || (mapZPa = bcTl.zPa()) == null) {
            return null;
        }
        return (NV) mapZPa.get(str);
    }

    public boolean tV() {
        return this.Bc.oeT();
    }

    private void MY(Matrix matrix, float f, float f2, float f3, float f4) {
        if (f3 < f && f4 < f2) {
            matrix.postTranslate((f - f3) / 2.0f, (f2 - f4) / 2.0f);
            return;
        }
        if (f3 / f4 >= f / f2) {
            float f5 = f / f3;
            matrix.preScale(f5, f5);
            matrix.postTranslate(0.0f, (f2 - (f4 * f5)) / 2.0f);
        } else {
            float f6 = f2 / f4;
            matrix.preScale(f6, f6);
            matrix.postTranslate((f - (f3 * f6)) / 2.0f, 0.0f);
        }
    }

    private void IlO(int[][] iArr) {
        if (iArr == null || iArr.length == 0) {
            return;
        }
        try {
            int[] iArr2 = iArr[0];
            int i = iArr2[0];
            final int i2 = iArr2[1];
            if (i < 0 || i2 < 0) {
                return;
            }
            Log.i("TMe", "--==--- inel enter, play anim, startframe: ".concat(String.valueOf(i)));
            zPa();
            IlO();
            setFrame(i);
            IlO(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.MY.vCE.12
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    if (vCE.this.getFrame() < i2 - 1 || vCE.this.getFrame() >= i2 + 2) {
                        return;
                    }
                    Log.i("TMe", "--==--- inel enter, play anim end, endframe: " + i2 + ", realFrame: " + vCE.this.getFrame());
                    vCE.this.MY(this);
                    vCE.this.vCE();
                }
            });
        } catch (Throwable unused) {
        }
    }

    private hp<Bc> MY(final String str) {
        if (isInEditMode()) {
            return new hp<>(new Callable<rp<Bc>>() { // from class: com.bytedance.adsdk.MY.vCE.2
                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
                public rp<Bc> call() throws Exception {
                    return vCE.this.rp ? lEW.EO(vCE.this.getContext(), str) : lEW.EO(vCE.this.getContext(), str, null);
                }
            }, true);
        }
        return this.rp ? lEW.MY(getContext(), str) : lEW.MY(getContext(), str, null);
    }

    public void MY(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.Bc.MY(animatorUpdateListener);
    }

    private void IlO(String str, String str2, JSONArray jSONArray) {
        Bc.MY globalEvent = getGlobalEvent();
        if (globalEvent != null && str != null) {
            if (TextUtils.isEmpty(str2) && !str.contains("CSJNO")) {
                str2 = globalEvent.IlO;
            }
            if ((jSONArray == null || jSONArray.length() <= 0) && !str.contains("CSJLELNO")) {
                jSONArray = globalEvent.EO;
            }
        }
        if (!TextUtils.isEmpty(str2) || jSONArray == null) {
            return;
        }
        jSONArray.length();
    }

    public void MY() {
        this.Bc.cl();
    }

    public void MY(Animator.AnimatorListener animatorListener) {
        this.Bc.MY(animatorListener);
    }

    private com.bytedance.adsdk.MY.EO.EO.IlO IlO(MotionEvent motionEvent) {
        com.bytedance.adsdk.MY.EO.EO.MY MY2;
        DmF dmF = this.Bc;
        if (dmF == null || (MY2 = dmF.MY()) == null) {
            return null;
        }
        return IlO(MY2, motionEvent);
    }

    private com.bytedance.adsdk.MY.EO.EO.IlO IlO(com.bytedance.adsdk.MY.EO.EO.MY my, MotionEvent motionEvent) {
        com.bytedance.adsdk.MY.EO.EO.IlO IlO2;
        for (com.bytedance.adsdk.MY.EO.EO.IlO ilO : my.rp()) {
            if (ilO instanceof com.bytedance.adsdk.MY.EO.EO.MY) {
                if (ilO.lEW() && ilO.vCE() > 0.0f) {
                    RectF rectF = new RectF();
                    ilO.IlO(rectF, ilO.tV(), true);
                    if (rectF.width() >= 3.0f && rectF.height() >= 3.0f && (IlO2 = IlO((com.bytedance.adsdk.MY.EO.EO.MY) ilO, motionEvent)) != null) {
                        return IlO2;
                    }
                }
            } else if (ilO.lEW() && ilO.vCE() > 0.0f) {
                RectF rectF2 = new RectF();
                DmF dmF = this.Bc;
                if (dmF != null && dmF.Bc()) {
                    ilO.IlO(rectF2, ilO.tV(), true);
                    RectF rectFVSq = this.Bc.vSq();
                    if (rectFVSq != null) {
                        IlO(rectF2, rectFVSq);
                    }
                } else {
                    RectF rectF3 = new RectF();
                    ilO.IlO(rectF3, ilO.tV(), true);
                    MY(rectF2, rectF3);
                }
                if (IlO(motionEvent, rectF2)) {
                    return ilO;
                }
            }
        }
        return null;
    }

    private boolean IlO(MotionEvent motionEvent, RectF rectF) {
        if (motionEvent != null && rectF != null) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (x >= rectF.left && x <= rectF.right && y >= rectF.top && y <= rectF.bottom) {
                return true;
            }
        }
        return false;
    }

    private void IlO(RectF rectF, RectF rectF2) {
        float width = getWidth();
        float height = getHeight();
        float fWidth = rectF2.width();
        float fHeight = rectF2.height();
        if (width == 0.0f || height == 0.0f || fWidth == 0.0f || fHeight == 0.0f) {
            return;
        }
        Matrix matrix = new Matrix();
        int i = AnonymousClass5.IlO[getScaleType().ordinal()];
        if (i == 1) {
            IlO(matrix, width, height, fWidth, fHeight);
        } else if (i == 2) {
            MY(matrix, width, height, fWidth, fHeight);
        } else if (i == 3) {
            EO(matrix, width, height, fWidth, fHeight);
        } else if (i == 4) {
            tV(matrix, width, height, fWidth, fHeight);
        }
        matrix.mapRect(rectF);
    }

    private void IlO(Matrix matrix, float f, float f2, float f3, float f4) {
        if (f3 / f4 >= f / f2) {
            float f5 = f2 / f4;
            matrix.preScale(f5, f5);
            matrix.postTranslate(-(((f3 * f5) - f) / 2.0f), 0.0f);
        } else {
            float f6 = f / f3;
            matrix.preScale(f6, f6);
            matrix.postTranslate(0.0f, -(((f4 * f6) - f2) / 2.0f));
        }
    }

    public void IlO(boolean z, Context context) {
        this.Bc.IlO(z, context);
    }

    private hp<Bc> IlO(final int i) {
        if (isInEditMode()) {
            return new hp<>(new Callable<rp<Bc>>() { // from class: com.bytedance.adsdk.MY.vCE.13
                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
                public rp<Bc> call() throws Exception {
                    return vCE.this.rp ? lEW.MY(vCE.this.getContext(), i) : lEW.MY(vCE.this.getContext(), i, null);
                }
            }, true);
        }
        return this.rp ? lEW.IlO(getContext(), i) : lEW.IlO(getContext(), i, null);
    }

    public void IlO(String str, String str2) {
        IlO(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void IlO(InputStream inputStream, String str) {
        setCompositionTask(lEW.IlO(inputStream, str));
    }

    private com.bytedance.adsdk.MY.EO.EO.EO IlO(com.bytedance.adsdk.MY.EO.EO.MY my, String str) {
        for (com.bytedance.adsdk.MY.EO.EO.IlO ilO : my.rp()) {
            if (ilO instanceof com.bytedance.adsdk.MY.EO.EO.MY) {
                com.bytedance.adsdk.MY.EO.EO.EO eoIlO = IlO((com.bytedance.adsdk.MY.EO.EO.MY) ilO, str);
                if (eoIlO != null) {
                    return eoIlO;
                }
            } else if (TextUtils.equals(str, ilO.DmF()) && (ilO instanceof com.bytedance.adsdk.MY.EO.EO.EO)) {
                return (com.bytedance.adsdk.MY.EO.EO.EO) ilO;
            }
        }
        return null;
    }

    public void IlO() {
        if (this.xF == 0) {
            this.xF = SystemClock.elapsedRealtime();
        }
        this.hp.add(tV.PLAY_OPTION);
        this.Bc.EV();
    }

    public void IlO(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.Bc.IlO(animatorUpdateListener);
    }

    public void IlO(Animator.AnimatorListener animatorListener) {
        this.Bc.IlO(animatorListener);
    }

    public void IlO(boolean z) {
        this.Bc.Cc(z ? -1 : 0);
    }

    public Bitmap IlO(String str, Bitmap bitmap) {
        return this.Bc.IlO(str, bitmap);
    }

    private void IlO(float f, boolean z) {
        if (z) {
            this.hp.add(tV.SET_PROGRESS);
        }
        this.Bc.tV(f);
    }
}
