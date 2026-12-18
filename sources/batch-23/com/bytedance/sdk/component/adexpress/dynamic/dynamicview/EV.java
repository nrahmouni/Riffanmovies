package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.partials.PangleVideoBridge;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class EV extends vCE {
    private String IlO;

    public static class IlO implements com.bytedance.sdk.component.Cc.lEW {
        private final WeakReference<Context> IlO;

        public Bitmap IlO(Bitmap bitmap) {
            Context context = this.IlO.get();
            if (context != null) {
                return com.bytedance.sdk.component.adexpress.tV.IlO.IlO(context, bitmap, 25);
            }
            return null;
        }

        public IlO(Context context) {
            this.IlO = new WeakReference<>(context);
        }
    }

    public static class MY implements com.bytedance.sdk.component.Cc.zPa {
        private WeakReference<View> IlO;
        private Resources MY;

        public void IlO(int i, String str, @Nullable Throwable th) {
        }

        public void IlO(com.bytedance.sdk.component.Cc.EV ev) {
            Object objMY;
            View view = this.IlO.get();
            if (view == null || (objMY = ev.MY()) == null || ev.EO() == null) {
                return;
            }
            if (objMY instanceof Bitmap) {
                view.setBackground(new BitmapDrawable(this.MY, (Bitmap) objMY));
            } else if (objMY instanceof Drawable) {
                if (Build.VERSION.SDK_INT >= 28 && (objMY instanceof AnimatedImageDrawable)) {
                    ((AnimatedImageDrawable) objMY).start();
                }
                view.setBackground((Drawable) objMY);
            }
        }

        public MY(View view, Resources resources) {
            this.IlO = new WeakReference<>(view);
            this.MY = resources;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    private boolean IlO() {
        String strRp = ((Cc) this).rp.rp();
        if (((Cc) this).rp.xF()) {
            return true;
        }
        if (TextUtils.isEmpty(strRp)) {
            return false;
        }
        try {
            JSONObject jSONObjectJsonObjectInit = PangleVideoBridge.jsonObjectInit(strRp);
            return Math.abs((((float) ((Cc) this).Bc) / (((float) ((Cc) this).lEW) * 1.0f)) - (((float) jSONObjectJsonObjectInit.optInt("width")) / (((float) jSONObjectJsonObjectInit.optInt("height")) * 1.0f))) > 0.01f;
        } catch (JSONException unused) {
            return false;
        }
    }

    private String getImageKey() {
        Map mapEV = ((Cc) this).bWL.getRenderRequest().EV();
        if (mapEV == null || mapEV.size() <= 0) {
            return null;
        }
        return (String) mapEV.get(((Cc) this).rp.EV());
    }

    public EV(Context context, @NonNull DynamicRootView dynamicRootView, @NonNull com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        super(context, dynamicRootView, lew);
        if (!TextUtils.isEmpty(((Cc) this).rp.ts()) && lew.es()) {
            com.bytedance.sdk.component.adexpress.vCE.NV nv = new com.bytedance.sdk.component.adexpress.vCE.NV(context);
            nv.setAnimationsLoop(((Cc) this).rp.BO());
            nv.setImageLottieTosPath(((Cc) this).rp.ts());
            nv.setLottieAppNameMaxLength(((Cc) this).rp.aa());
            nv.setLottieAdTitleMaxLength(((Cc) this).rp.gm());
            nv.setLottieAdDescMaxLength(((Cc) this).rp.dm());
            nv.setData(lew.xF());
            ((Cc) this).ea = nv;
        } else if (((Cc) this).rp.ea() > 0.0f) {
            com.bytedance.sdk.component.adexpress.vCE.tl tlVar = new com.bytedance.sdk.component.adexpress.vCE.tl(context);
            ((Cc) this).ea = tlVar;
            tlVar.setXRound((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(context, ((Cc) this).rp.ea()));
            ((com.bytedance.sdk.component.adexpress.vCE.tl) ((Cc) this).ea).setYRound((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(context, ((Cc) this).rp.ea()));
        } else if (!lEW() && "arrowButton".equals(lew.NV().MY())) {
            com.bytedance.sdk.component.adexpress.dynamic.animation.view.MY my = new com.bytedance.sdk.component.adexpress.dynamic.animation.view.MY(context);
            my.setBrickNativeValue(((Cc) this).rp);
            ((Cc) this).ea = my;
        } else if (com.bytedance.sdk.component.adexpress.tV.DmF.MY(((Cc) this).rp.EV())) {
            ((Cc) this).ea = new com.bytedance.sdk.component.adexpress.vCE.hp(context);
        } else {
            ((Cc) this).ea = new ImageView(context);
        }
        this.IlO = getImageKey();
        ((Cc) this).ea.setTag(Integer.valueOf(getClickArea()));
        if ("arrowButton".equals(lew.NV().MY())) {
            if (((Cc) this).rp.MY() <= 0 && ((Cc) this).rp.IlO() <= 0) {
                int iMax = Math.max(((Cc) this).Bc, ((Cc) this).lEW);
                ((Cc) this).Bc = iMax;
                ((Cc) this).lEW = Math.max(iMax, ((Cc) this).lEW);
            } else {
                int iMin = Math.min(((Cc) this).Bc, ((Cc) this).lEW);
                ((Cc) this).Bc = iMin;
                ((Cc) this).lEW = Math.min(iMin, ((Cc) this).lEW);
                ((Cc) this).DmF = (int) (((Cc) this).DmF + com.bytedance.sdk.component.adexpress.tV.Bc.IlO(context, ((Cc) this).rp.MY() + (((Cc) this).rp.IlO() / 2) + 0.5f));
            }
            ((Cc) this).rp.IlO(((Cc) this).Bc / 2);
        }
        addView(((Cc) this).ea, new FrameLayout.LayoutParams(((Cc) this).Bc, ((Cc) this).lEW));
    }

    public boolean DmF() {
        int iZPa;
        super.DmF();
        if (!TextUtils.isEmpty(((Cc) this).rp.ts())) {
            ((ImageView) ((Cc) this).ea).setScaleType(ImageView.ScaleType.CENTER_CROP);
            return true;
        }
        int iEa = 0;
        if ("arrowButton".equals(((Cc) this).hp.NV().MY())) {
            ((ImageView) ((Cc) this).ea).setImageResource(com.bytedance.sdk.component.utils.pP.tV(((Cc) this).EV, "tt_white_righterbackicon_titlebar"));
            if (((ImageView) ((Cc) this).ea).getDrawable() != null) {
                ((ImageView) ((Cc) this).ea).getDrawable().setAutoMirrored(true);
            }
            ((Cc) this).ea.setPadding(0, 0, 0, 0);
            ((ImageView) ((Cc) this).ea).setScaleType(ImageView.ScaleType.FIT_XY);
            return true;
        }
        ((Cc) this).ea.setBackgroundColor(((Cc) this).rp.wPn());
        String strEO = ((Cc) this).hp.NV().EO();
        if ("user".equals(strEO)) {
            ((ImageView) ((Cc) this).ea).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            ((ImageView) ((Cc) this).ea).setColorFilter(((Cc) this).rp.Bc());
            ((ImageView) ((Cc) this).ea).setImageDrawable(com.bytedance.sdk.component.utils.pP.EO(getContext(), "tt_user"));
            ImageView imageView = (ImageView) ((Cc) this).ea;
            int i = ((Cc) this).Bc;
            imageView.setPadding(i / 10, ((Cc) this).lEW / 5, i / 10, 0);
        } else if (strEO != null && strEO.startsWith("@")) {
            try {
                ((ImageView) ((Cc) this).ea).setImageResource(Integer.parseInt(strEO.substring(1)));
            } catch (Exception unused) {
            }
        }
        com.bytedance.sdk.component.Cc.ea eaVarCc = com.bytedance.sdk.component.adexpress.IlO.IlO.IlO.IlO().Cc();
        String strEV = ((Cc) this).rp.EV();
        if (!TextUtils.isEmpty(strEV) && !strEV.startsWith("http:") && !strEV.startsWith("https:")) {
            String strKBB = null;
            DynamicRootView dynamicRootView = ((Cc) this).bWL;
            if (dynamicRootView != null && dynamicRootView.getRenderRequest() != null) {
                strKBB = ((Cc) this).bWL.getRenderRequest().kBB();
            }
            strEV = com.bytedance.sdk.component.adexpress.dynamic.Cc.DmF.MY(strEV, strKBB);
        }
        com.bytedance.sdk.component.adexpress.IlO.IlO.EO EO = com.bytedance.sdk.component.adexpress.IlO.IlO.IlO.IlO().EO();
        if (EO != null) {
            iEa = EO.ea();
            iZPa = EO.zPa();
        } else {
            iZPa = 0;
        }
        com.bytedance.sdk.component.Cc.NV nvCc = eaVarCc.IlO(strEV).IlO(this.IlO).IlO(((Cc) this).Bc).MY(((Cc) this).lEW).tV(iEa).Cc(iZPa);
        String strBWL = ((Cc) this).bWL.getRenderRequest().bWL();
        if (!TextUtils.isEmpty(strBWL)) {
            nvCc.MY(strBWL);
        }
        if (IlO()) {
            ((ImageView) ((Cc) this).ea).setScaleType(ImageView.ScaleType.FIT_CENTER);
            nvCc.IlO(Bitmap.Config.ARGB_4444).EO(2).IlO(new IlO(((Cc) this).EV)).IlO(new MY(((Cc) this).ea, getResources()));
        } else {
            if (com.bytedance.sdk.component.adexpress.tV.MY()) {
                nvCc.EO(1).IlO((ImageView) ((Cc) this).ea);
            }
            ((ImageView) ((Cc) this).ea).setScaleType(ImageView.ScaleType.FIT_XY);
        }
        if ((((Cc) this).ea instanceof ImageView) && "cover".equals(getImageObjectFit())) {
            ((ImageView) ((Cc) this).ea).setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = ((ImageView) ((Cc) this).ea).getDrawable();
        if (Build.VERSION.SDK_INT >= 28 && (drawable instanceof AnimatedImageDrawable)) {
            ((AnimatedImageDrawable) drawable).start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = ((ImageView) ((Cc) this).ea).getDrawable();
        if (Build.VERSION.SDK_INT >= 28 && (drawable instanceof AnimatedImageDrawable)) {
            ((AnimatedImageDrawable) drawable).stop();
        }
    }
}
