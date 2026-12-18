package com.bytedance.adsdk.MY;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bytedance.adsdk.MY.Cc.vAh;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class DmF extends Drawable implements Animatable, Drawable.Callback {
    private int AXM;
    private Matrix BS;
    private boolean Bc;
    private final com.bytedance.adsdk.MY.vCE.EO Cc;
    private RectF DM;
    private MY DmF;
    public AXM EO;
    private final ValueAnimator.AnimatorUpdateListener EV;
    public String IlO;
    public EO MY;
    private final ArrayList<IlO> NV;
    private final Matrix OOq;
    private Rect YA;
    private tV bWL;
    private boolean cL;
    private boolean cl;
    private RectF dY;
    private com.bytedance.adsdk.MY.MY.IlO ea;
    private boolean es;
    private boolean gQ;
    private String hp;
    private boolean kBB;
    private boolean lEW;
    private Paint lMM;
    private RectF mmj;
    private Rect nvX;
    private Canvas oc;
    private boolean oeT;
    private xF pP;
    private com.bytedance.adsdk.MY.MY.MY rp;
    private View ssS;
    private Bc tV;
    private boolean tl;
    private boolean vAh;
    private boolean vCE;
    private Rect vSq;
    private Bitmap wPn;
    private com.bytedance.adsdk.MY.EO.EO.MY xF;
    private Matrix zLG;
    private Map<String, Typeface> zPa;

    public interface IlO {
        void IlO(Bc bc);
    }

    public enum MY {
        NONE,
        PLAY,
        RESUME
    }

    public boolean Bc() {
        return this.tl;
    }

    public boolean Cc() {
        return this.cL;
    }

    public boolean EO() {
        return this.es;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public es lEW() {
        Bc bc = this.tV;
        if (bc != null) {
            return bc.EO();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public String tV() {
        return this.hp;
    }

    public xF vCE() {
        return this.tl ? xF.EO : xF.MY;
    }

    private void DM() {
        if (this.oc != null) {
            return;
        }
        this.oc = new Canvas();
        this.DM = new RectF();
        this.zLG = new Matrix();
        this.BS = new Matrix();
        this.vSq = new Rect();
        this.dY = new RectF();
        this.lMM = new com.bytedance.adsdk.MY.IlO.IlO();
        this.nvX = new Rect();
        this.YA = new Rect();
        this.mmj = new RectF();
    }

    private void dY() {
        Bc bc = this.tV;
        if (bc == null) {
            return;
        }
        this.tl = this.pP.IlO(Build.VERSION.SDK_INT, bc.IlO(), bc.MY());
    }

    private boolean lMM() {
        return this.vCE || this.Bc;
    }

    private com.bytedance.adsdk.MY.MY.MY nvX() {
        com.bytedance.adsdk.MY.MY.MY my = this.rp;
        if (my != null && !my.IlO(mmj())) {
            this.rp = null;
        }
        if (this.rp == null) {
            this.rp = new com.bytedance.adsdk.MY.MY.MY(getCallback(), this.hp, this.bWL, this.tV.zPa());
        }
        return this.rp;
    }

    public int AXM() {
        return this.Cc.getRepeatCount();
    }

    public void Bc(boolean z) {
        this.Bc = z;
    }

    public void Cc(boolean z) {
        this.kBB = z;
    }

    public boolean DmF() {
        return this.kBB;
    }

    public void EO(boolean z) {
        this.oeT = z;
        Bc bc = this.tV;
        if (bc != null) {
            bc.MY(z);
        }
    }

    public void EV() {
        if (this.xF == null) {
            this.NV.add(new IlO() { // from class: com.bytedance.adsdk.MY.DmF.6
                @Override // com.bytedance.adsdk.MY.DmF.IlO
                public void IlO(Bc bc) {
                    DmF.this.EV();
                }
            });
            return;
        }
        dY();
        if (lMM() || AXM() == 0) {
            if (isVisible()) {
                this.Cc.EV();
                this.DmF = MY.NONE;
            } else {
                this.DmF = MY.PLAY;
            }
        }
        if (lMM()) {
            return;
        }
        EO((int) (zPa() < 0.0f ? bWL() : ea()));
        this.Cc.rp();
        if (isVisible()) {
            return;
        }
        this.DmF = MY.NONE;
    }

    public void IlO(View view) {
        this.ssS = view;
    }

    public com.bytedance.adsdk.MY.EO.EO.MY MY() {
        return this.xF;
    }

    public void NV() {
        if (this.Cc.isRunning()) {
            this.Cc.cancel();
            if (!isVisible()) {
                this.DmF = MY.NONE;
            }
        }
        this.tV = null;
        this.xF = null;
        this.rp = null;
        this.Cc.lEW();
        invalidateSelf();
    }

    public void OOq() {
        this.NV.clear();
        this.Cc.cancel();
        if (isVisible()) {
            return;
        }
        this.DmF = MY.NONE;
    }

    public float bWL() {
        return this.Cc.ea();
    }

    public void cL() {
        this.Cc.removeAllListeners();
    }

    public void cl() {
        this.Cc.removeAllUpdateListeners();
        this.Cc.addUpdateListener(this.EV);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Cc.IlO("Drawable#draw");
        try {
            if (this.tl) {
                IlO(canvas, this.xF);
            } else {
                IlO(canvas);
            }
        } catch (Throwable unused) {
        }
        this.gQ = false;
        Cc.MY("Drawable#draw");
    }

    public float ea() {
        return this.Cc.zPa();
    }

    public int es() {
        return (int) this.Cc.Bc();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.AXM;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Bc bc = this.tV;
        if (bc == null) {
            return -1;
        }
        return bc.tV().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Bc bc = this.tV;
        if (bc == null) {
            return -1;
        }
        return bc.tV().width();
    }

    public void hp() {
        if (this.xF == null) {
            this.NV.add(new IlO() { // from class: com.bytedance.adsdk.MY.DmF.7
                @Override // com.bytedance.adsdk.MY.DmF.IlO
                public void IlO(Bc bc) {
                    DmF.this.hp();
                }
            });
            return;
        }
        dY();
        if (lMM() || AXM() == 0) {
            if (isVisible()) {
                this.Cc.bWL();
                this.DmF = MY.NONE;
            } else {
                this.DmF = MY.RESUME;
            }
        }
        if (lMM()) {
            return;
        }
        EO((int) (zPa() < 0.0f ? bWL() : ea()));
        this.Cc.rp();
        if (isVisible()) {
            return;
        }
        this.DmF = MY.NONE;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.gQ) {
            return;
        }
        this.gQ = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    public AXM kBB() {
        return this.EO;
    }

    public float oc() {
        return this.Cc.vCE();
    }

    public boolean oeT() {
        com.bytedance.adsdk.MY.vCE.EO eo = this.Cc;
        if (eo == null) {
            return false;
        }
        return eo.isRunning();
    }

    public boolean pP() {
        return this.zPa == null && this.EO == null && this.tV.bWL().size() > 0;
    }

    public void rp() {
        this.NV.clear();
        this.Cc.rp();
        if (isVisible()) {
            return;
        }
        this.DmF = MY.NONE;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.AXM = i;
        invalidateSelf();
    }

    public void tV(boolean z) {
        if (this.vAh == z) {
            return;
        }
        this.vAh = z;
        com.bytedance.adsdk.MY.EO.EO.MY my = this.xF;
        if (my != null) {
            my.IlO(z);
        }
    }

    public Bc tl() {
        return this.tV;
    }

    public void vCE(boolean z) {
        this.lEW = z;
    }

    public RectF vSq() {
        return this.DM;
    }

    public void wPn() {
        this.NV.clear();
        this.Cc.hp();
        if (isVisible()) {
            return;
        }
        this.DmF = MY.NONE;
    }

    @SuppressLint({"WrongConstant"})
    public int xF() {
        return this.Cc.getRepeatMode();
    }

    public float zPa() {
        return this.Cc.NV();
    }

    public DmF() {
        com.bytedance.adsdk.MY.vCE.EO eo = new com.bytedance.adsdk.MY.vCE.EO();
        this.Cc = eo;
        this.vCE = true;
        this.Bc = false;
        this.lEW = false;
        this.DmF = MY.NONE;
        this.NV = new ArrayList<>();
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.MY.DmF.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (DmF.this.xF != null) {
                    DmF.this.xF.IlO(DmF.this.Cc.vCE());
                }
            }
        };
        this.EV = animatorUpdateListener;
        this.cL = false;
        this.es = true;
        this.AXM = DefaultImageHeaderParser.SEGMENT_START_ID;
        this.pP = xF.IlO;
        this.tl = false;
        this.OOq = new Matrix();
        this.gQ = false;
        eo.addUpdateListener(animatorUpdateListener);
    }

    private com.bytedance.adsdk.MY.MY.IlO YA() {
        if (getCallback() == null) {
            return null;
        }
        if (this.ea == null) {
            com.bytedance.adsdk.MY.MY.IlO ilO = new com.bytedance.adsdk.MY.MY.IlO(getCallback(), this.MY);
            this.ea = ilO;
            String str = this.IlO;
            if (str != null) {
                ilO.IlO(str);
            }
        }
        return this.ea;
    }

    private Context mmj() {
        Drawable.Callback callback = getCallback();
        if (callback == null || !(callback instanceof View)) {
            return null;
        }
        return ((View) callback).getContext();
    }

    private boolean zLG() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        ViewParent parent = ((View) callback).getParent();
        if (!(parent instanceof ViewGroup) || ((ViewGroup) parent).getClipChildren()) {
            return false;
        }
        return true;
    }

    public void Bc(String str) {
        this.IlO = str;
        com.bytedance.adsdk.MY.MY.IlO ilOYA = YA();
        if (ilOYA != null) {
            ilOYA.IlO(str);
        }
    }

    public void Cc(int i) {
        this.Cc.setRepeatCount(i);
    }

    public View IlO() {
        return this.ssS;
    }

    public void MY(boolean z) {
        this.cL = z;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return oeT();
    }

    public void lEW(boolean z) {
        this.Cc.EO(z);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean z3 = !isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            MY my = this.DmF;
            if (my == MY.PLAY) {
                EV();
            } else if (my == MY.RESUME) {
                hp();
            }
        } else if (this.Cc.isRunning()) {
            wPn();
            this.DmF = MY.RESUME;
        } else if (!z3) {
            this.DmF = MY.NONE;
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        EV();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        rp();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public boolean vAh() {
        if (isVisible()) {
            return this.Cc.isRunning();
        }
        MY my = this.DmF;
        if (my != MY.PLAY && my != MY.RESUME) {
            return false;
        }
        return true;
    }

    public NV vCE(String str) {
        Bc bc = this.tV;
        if (bc == null) {
            return null;
        }
        return (NV) bc.zPa().get(str);
    }

    public Bitmap Cc(String str) {
        com.bytedance.adsdk.MY.MY.MY myNvX = nvX();
        if (myNvX != null) {
            return myNvX.IlO(str);
        }
        return null;
    }

    public void IlO(boolean z, Context context) {
        if (this.cl == z) {
            return;
        }
        this.cl = z;
        if (this.tV != null) {
            IlO(context);
        }
    }

    public void MY(final int i) {
        if (this.tV == null) {
            this.NV.add(new IlO() { // from class: com.bytedance.adsdk.MY.DmF.10
                @Override // com.bytedance.adsdk.MY.DmF.IlO
                public void IlO(Bc bc) {
                    DmF.this.MY(i);
                }
            });
        } else {
            this.Cc.MY(i + 0.99f);
        }
    }

    public void EO(final String str) {
        Bc bc = this.tV;
        if (bc == null) {
            this.NV.add(new IlO() { // from class: com.bytedance.adsdk.MY.DmF.13
                @Override // com.bytedance.adsdk.MY.DmF.IlO
                public void IlO(Bc bc2) {
                    DmF.this.EO(str);
                }
            });
            return;
        }
        com.bytedance.adsdk.MY.EO.vCE vceEO = bc.EO(str);
        if (vceEO != null) {
            MY((int) (vceEO.IlO + vceEO.MY));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void tV(final String str) {
        Bc bc = this.tV;
        if (bc == null) {
            this.NV.add(new IlO() { // from class: com.bytedance.adsdk.MY.DmF.2
                @Override // com.bytedance.adsdk.MY.DmF.IlO
                public void IlO(Bc bc2) {
                    DmF.this.tV(str);
                }
            });
            return;
        }
        com.bytedance.adsdk.MY.EO.vCE vceEO = bc.EO(str);
        if (vceEO != null) {
            int i = (int) vceEO.IlO;
            IlO(i, ((int) vceEO.MY) + i);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
    }

    public void MY(final float f) {
        Bc bc = this.tV;
        if (bc == null) {
            this.NV.add(new IlO() { // from class: com.bytedance.adsdk.MY.DmF.11
                @Override // com.bytedance.adsdk.MY.DmF.IlO
                public void IlO(Bc bc2) {
                    DmF.this.MY(f);
                }
            });
        } else {
            this.Cc.MY(com.bytedance.adsdk.MY.vCE.Cc.IlO(bc.vCE(), this.tV.Bc(), f));
        }
    }

    public void IlO(boolean z) {
        if (z != this.es) {
            this.es = z;
            com.bytedance.adsdk.MY.EO.EO.MY my = this.xF;
            if (my != null) {
                my.MY(z);
            }
            invalidateSelf();
        }
    }

    public void EO(float f) {
        this.Cc.EO(f);
    }

    public void MY(final String str) {
        Bc bc = this.tV;
        if (bc == null) {
            this.NV.add(new IlO() { // from class: com.bytedance.adsdk.MY.DmF.12
                @Override // com.bytedance.adsdk.MY.DmF.IlO
                public void IlO(Bc bc2) {
                    DmF.this.MY(str);
                }
            });
            return;
        }
        com.bytedance.adsdk.MY.EO.vCE vceEO = bc.EO(str);
        if (vceEO != null) {
            IlO((int) vceEO.IlO);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void EO(final int i) {
        if (this.tV == null) {
            this.NV.add(new IlO() { // from class: com.bytedance.adsdk.MY.DmF.4
                @Override // com.bytedance.adsdk.MY.DmF.IlO
                public void IlO(Bc bc) {
                    DmF.this.EO(i);
                }
            });
        } else {
            this.Cc.IlO(i);
        }
    }

    public void tV(final float f) {
        if (this.tV == null) {
            this.NV.add(new IlO() { // from class: com.bytedance.adsdk.MY.DmF.5
                @Override // com.bytedance.adsdk.MY.DmF.IlO
                public void IlO(Bc bc) {
                    DmF.this.tV(f);
                }
            });
            return;
        }
        Cc.IlO("Drawable#setProgress");
        this.Cc.IlO(this.tV.IlO(f));
        Cc.MY("Drawable#setProgress");
    }

    public void IlO(String str) {
        this.hp = str;
    }

    public boolean IlO(Bc bc, Context context) {
        if (this.tV == bc) {
            return false;
        }
        this.gQ = true;
        NV();
        this.tV = bc;
        IlO(context);
        this.Cc.IlO(bc);
        tV(this.Cc.getAnimatedFraction());
        Iterator it = new ArrayList(this.NV).iterator();
        while (it.hasNext()) {
            IlO ilO = (IlO) it.next();
            if (ilO != null) {
                ilO.IlO(bc);
            }
            it.remove();
        }
        this.NV.clear();
        bc.MY(this.oeT);
        dY();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public void MY(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.Cc.removeUpdateListener(animatorUpdateListener);
    }

    public void MY(Animator.AnimatorListener animatorListener) {
        this.Cc.removeListener(animatorListener);
    }

    private void MY(int i, int i2) {
        Bitmap bitmap = this.wPn;
        if (bitmap != null && bitmap.getWidth() >= i && this.wPn.getHeight() >= i2) {
            if (this.wPn.getWidth() > i || this.wPn.getHeight() > i2) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.wPn, 0, 0, i, i2);
                this.wPn = bitmapCreateBitmap;
                this.oc.setBitmap(bitmapCreateBitmap);
                this.gQ = true;
                return;
            }
            return;
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        this.wPn = bitmapCreateBitmap2;
        this.oc.setBitmap(bitmapCreateBitmap2);
        this.gQ = true;
    }

    public void tV(int i) {
        this.Cc.setRepeatMode(i);
    }

    public void IlO(xF xFVar) {
        this.pP = xFVar;
        dY();
    }

    private void IlO(Context context) {
        Bc bc = this.tV;
        if (bc == null) {
            return;
        }
        com.bytedance.adsdk.MY.EO.EO.MY my = new com.bytedance.adsdk.MY.EO.EO.MY(this, vAh.IlO(bc), bc.hp(), bc, context);
        this.xF = my;
        if (this.vAh) {
            my.IlO(true);
        }
        this.xF.MY(this.es);
    }

    public void IlO(final int i) {
        if (this.tV == null) {
            this.NV.add(new IlO() { // from class: com.bytedance.adsdk.MY.DmF.8
                @Override // com.bytedance.adsdk.MY.DmF.IlO
                public void IlO(Bc bc) {
                    DmF.this.IlO(i);
                }
            });
        } else {
            this.Cc.IlO(i);
        }
    }

    public void IlO(final float f) {
        Bc bc = this.tV;
        if (bc == null) {
            this.NV.add(new IlO() { // from class: com.bytedance.adsdk.MY.DmF.9
                @Override // com.bytedance.adsdk.MY.DmF.IlO
                public void IlO(Bc bc2) {
                    DmF.this.IlO(f);
                }
            });
        } else {
            IlO((int) com.bytedance.adsdk.MY.vCE.Cc.IlO(bc.vCE(), this.tV.Bc(), f));
        }
    }

    public void IlO(final int i, final int i2) {
        if (this.tV == null) {
            this.NV.add(new IlO() { // from class: com.bytedance.adsdk.MY.DmF.3
                @Override // com.bytedance.adsdk.MY.DmF.IlO
                public void IlO(Bc bc) {
                    DmF.this.IlO(i, i2);
                }
            });
        } else {
            this.Cc.IlO(i, i2 + 0.99f);
        }
    }

    public void IlO(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.Cc.addUpdateListener(animatorUpdateListener);
    }

    public void IlO(Animator.AnimatorListener animatorListener) {
        this.Cc.addListener(animatorListener);
    }

    public void IlO(Boolean bool) {
        this.vCE = bool.booleanValue();
    }

    public void IlO(tV tVVar) {
        this.bWL = tVVar;
        com.bytedance.adsdk.MY.MY.MY my = this.rp;
        if (my != null) {
            my.IlO(tVVar);
        }
    }

    public void IlO(EO eo) {
        this.MY = eo;
        com.bytedance.adsdk.MY.MY.IlO ilO = this.ea;
        if (ilO != null) {
            ilO.IlO(eo);
        }
    }

    public void IlO(Map<String, Typeface> map) {
        if (map == this.zPa) {
            return;
        }
        this.zPa = map;
        invalidateSelf();
    }

    public void IlO(AXM axm) {
        this.EO = axm;
    }

    public Bitmap IlO(String str, Bitmap bitmap) {
        com.bytedance.adsdk.MY.MY.MY myNvX = nvX();
        if (myNvX == null) {
            return null;
        }
        Bitmap bitmapIlO = myNvX.IlO(str, bitmap);
        invalidateSelf();
        return bitmapIlO;
    }

    public Typeface IlO(com.bytedance.adsdk.MY.EO.EO eo) {
        Map<String, Typeface> map = this.zPa;
        if (map != null) {
            String strIlO = eo.IlO();
            if (map.containsKey(strIlO)) {
                return map.get(strIlO);
            }
            String strMY = eo.MY();
            if (map.containsKey(strMY)) {
                return map.get(strMY);
            }
            String str = eo.IlO() + "-" + eo.EO();
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        com.bytedance.adsdk.MY.MY.IlO ilOYA = YA();
        if (ilOYA != null) {
            return ilOYA.IlO(eo);
        }
        return null;
    }

    private void IlO(Canvas canvas) {
        com.bytedance.adsdk.MY.EO.EO.MY my = this.xF;
        Bc bc = this.tV;
        if (my == null || bc == null) {
            return;
        }
        this.OOq.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            this.OOq.preScale(bounds.width() / bc.tV().width(), bounds.height() / bc.tV().height());
            this.OOq.preTranslate(bounds.left, bounds.top);
        }
        my.IlO(canvas, this.OOq, this.AXM);
    }

    private void IlO(Canvas canvas, com.bytedance.adsdk.MY.EO.EO.MY my) {
        if (this.tV == null || my == null) {
            return;
        }
        DM();
        canvas.getMatrix(this.zLG);
        canvas.getClipBounds(this.vSq);
        IlO(this.vSq, this.dY);
        this.zLG.mapRect(this.dY);
        IlO(this.dY, this.vSq);
        if (this.es) {
            this.DM.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            my.IlO(this.DM, null, false);
        }
        this.zLG.mapRect(this.DM);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        IlO(this.DM, fWidth, fHeight);
        if (!zLG()) {
            RectF rectF = this.DM;
            Rect rect = this.vSq;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int iCeil = (int) Math.ceil(this.DM.width());
        int iCeil2 = (int) Math.ceil(this.DM.height());
        if (iCeil == 0 || iCeil2 == 0) {
            return;
        }
        MY(iCeil, iCeil2);
        if (this.gQ) {
            this.OOq.set(this.zLG);
            this.OOq.preScale(fWidth, fHeight);
            Matrix matrix = this.OOq;
            RectF rectF2 = this.DM;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.wPn.eraseColor(0);
            my.IlO(this.oc, this.OOq, this.AXM);
            this.zLG.invert(this.BS);
            this.BS.mapRect(this.mmj, this.DM);
            IlO(this.mmj, this.YA);
        }
        this.nvX.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.wPn, this.nvX, this.YA, this.lMM);
    }

    private void IlO(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    private void IlO(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    private void IlO(RectF rectF, float f, float f2) {
        rectF.set(rectF.left * f, rectF.top * f2, rectF.right * f, rectF.bottom * f2);
    }
}
