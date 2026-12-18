package bn;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.yk.e.I1I;
import com.yk.e.adview.PauseInterstitialView;
import com.yk.e.callBack.MainMaterialCallback;
import com.yk.e.object.MainParams;
import com.yk.e.pl.PreloadManager;
import com.yk.e.util.AdLog;
import com.yk.e.util.ImageLoader;
import com.yk.e.util.LogUtil;
import com.yk.e.util.ScreenUtil;
import com.yk.e.util.StringUtil;

/* JADX INFO: compiled from: MainPauseInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class o extends q implements View.OnClickListener {
    public MainMaterialCallback E;
    public Activity F;
    public PauseInterstitialView G;
    public boolean H = false;
    public boolean I = false;

    public final boolean C() {
        return false;
    }

    public final void K() {
        if (this.E == null || this.G == null) {
            h("adCallBack 为空！");
        } else {
            p(aj.l.w(((j.d) this).i.webPrice));
            this.E.onAdLoaded(this.G);
        }
    }

    @Override // bn.q
    public final void N(Activity activity, j.m.a aVar) {
        this.F = activity;
        this.E = aVar;
        try {
            if (StringUtil.isAppInstalled(activity, ((j.d) this).i.packageName)) {
                x();
                return;
            }
            try {
                PauseInterstitialView pauseInterstitialView = this.G;
                if (pauseInterstitialView != null) {
                    pauseInterstitialView.IL1Iii();
                    AdLog.d("destroyPauseInterstitialView");
                    aj.w.a(this.G);
                    this.G = null;
                }
            } catch (Exception e) {
                AdLog.e("removeCurView error, msg = " + e.getMessage(), e);
            }
            PauseInterstitialView pauseInterstitialView2 = new PauseInterstitialView(this.F);
            this.G = pauseInterstitialView2;
            pauseInterstitialView2.setContentClickListener(this);
            this.G.setMaterialAdCallBack(new t(this));
            if (TextUtils.isEmpty(((j.d) this).i.videoUrl)) {
                new ImageLoader().loadImg(this.F, ((j.d) this).i.imgUrl, new v(this));
                return;
            }
            PreloadManager.getInstance(this.F.getApplicationContext()).addPauseInsertLoadTask(((j.d) this).i.videoUrl, (int) System.currentTimeMillis(), false, new k(this));
            new Handler().postDelayed(new l(this), 60000L);
        } catch (Exception e2) {
            StringBuilder sbIL1Iii = I1I.IL1Iii("MainPauseInterstitial error, msg = ");
            sbIL1Iii.append(e2.getMessage());
            AdLog.e(sbIL1Iii.toString(), e2);
            v(e2);
        }
    }

    @Override // bn.q
    public final void Q() {
        AdLog.d("MainPauseInterstitial destroyView");
        try {
            PauseInterstitialView pauseInterstitialView = this.G;
            if (pauseInterstitialView != null) {
                pauseInterstitialView.IL1Iii();
                aj.w.a(this.G);
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }

    public final void S(int i, int i2) {
        int i3 = this.A;
        if (i3 == 0) {
            this.A = (this.B * i) / i2;
        } else {
            int i4 = this.B;
            if (i4 == 0) {
                this.B = (i3 * i2) / i;
            } else {
                this.A = (int) (i * (i4 / i2));
            }
        }
        int screenWidth = ScreenUtil.getScreenWidth(this.F);
        if (this.A == 0 && this.B == 0) {
            this.A = screenWidth;
            this.B = (i2 * screenWidth) / i;
        }
        if (this.A >= screenWidth) {
            this.A = screenWidth;
            this.B = (screenWidth * i2) / i;
        }
        int screenHeight = ScreenUtil.getScreenHeight(this.F);
        if (this.B >= screenHeight) {
            this.B = screenHeight;
            this.A = (i * screenHeight) / i2;
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.C) {
            AdLog.d("MainPauseInterstitial onClick removeCurView");
            try {
                PauseInterstitialView pauseInterstitialView = this.G;
                if (pauseInterstitialView != null) {
                    pauseInterstitialView.IL1Iii();
                    AdLog.d("destroyPauseInterstitialView");
                    aj.w.a(this.G);
                    this.G = null;
                }
            } catch (Exception e) {
                b.d.a(e, I1I.IL1Iii("removeCurView error, msg = "), e);
            }
        }
        s(this.F, 28);
        MainMaterialCallback mainMaterialCallback = this.E;
        if (mainMaterialCallback != null) {
            mainMaterialCallback.onAdClick();
        }
    }

    public static void U(o oVar, Bitmap bitmap) {
        oVar.getClass();
        oVar.S(bitmap.getWidth(), bitmap.getHeight());
    }

    public static void V(o oVar, MainParams mainParams) {
        oVar.getClass();
        oVar.S(mainParams.videoWidth, mainParams.videoHeight);
        LogUtil.info("expressWidth = " + oVar.A);
        LogUtil.info("expressHeight = " + oVar.B);
        oVar.G.IL1Iii(oVar.A, oVar.B);
        oVar.G.setContentClickListener4VideoView(oVar);
    }

    public static void W(o oVar, Object obj) {
        oVar.getClass();
        LogUtil.info("expressWidth = " + oVar.A);
        LogUtil.info("expressHeight = " + oVar.B);
        if (obj != null) {
            oVar.G.IL1Iii(obj, oVar.A, oVar.B);
        }
        oVar.G.setLayoutParams(new ViewGroup.LayoutParams(oVar.A, oVar.B));
    }

    public static void X(o oVar, String str) {
        oVar.getClass();
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(oVar.F.openFileInput(StringUtil.encryptToMD5(str)));
            oVar.S(bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
        } catch (Exception e) {
            b.d.a(e, I1I.IL1Iii("MainMaterial initWH4Gif error, msg "), e);
        }
    }
}
