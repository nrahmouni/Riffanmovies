package f;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import android.view.ViewGroup;
import com.yk.e.I1I;
import com.yk.e.callBack.MainBannerCallBack;
import com.yk.e.pl.PreloadDownloadHandler;
import com.yk.e.subad.BannerView;
import com.yk.e.util.AdLog;
import com.yk.e.util.LogUtil;
import com.yk.e.util.MainPreloadService;
import com.yk.e.util.ScreenUtil;
import com.yk.e.util.StringUtil;

/* JADX INFO: compiled from: MainBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e extends l implements View.OnClickListener {
    public MainBannerCallBack C;
    public Activity D;
    public BannerView E;

    public final boolean C() {
        return false;
    }

    public static void U(e eVar, Object obj) {
        if (eVar.E != null) {
            LogUtil.info("destroyBannerView");
            aj.w.a(eVar.E);
            eVar.E = null;
        }
        BannerView bannerView = new BannerView(eVar.D);
        eVar.E = bannerView;
        bannerView.setNativeCallBack(new g(eVar));
        LogUtil.info("expressWidth = " + eVar.A);
        LogUtil.info("expressHeight = " + eVar.B);
        eVar.E.IL1Iii(obj, eVar.A, eVar.B);
        eVar.E.setLayoutParams(new ViewGroup.LayoutParams(eVar.A, eVar.B));
        eVar.E.setOnClickListener(eVar);
    }

    public final void K() {
        if (this.C == null || this.E == null) {
            h("adCallBack 为空！");
            return;
        }
        p(aj.l.w(((j.d) this).i.webPrice));
        this.C.onAdLoaded(this.E);
        MainPreloadService.IL1Iii(this.D);
    }

    @Override // f.l
    public final void M(Activity activity, j.k.a aVar) {
        this.D = activity;
        this.C = aVar;
        try {
            if (StringUtil.isAppInstalled(activity, ((j.d) this).i.packageName)) {
                x();
            } else {
                Activity activity2 = this.D;
                String str = ((j.d) this).i.imgUrl;
                new PreloadDownloadHandler().start(activity2, str, String.valueOf(System.currentTimeMillis()), new o(this, activity2, str));
            }
        } catch (Exception e2) {
            StringBuilder sbIL1Iii = I1I.IL1Iii("Mainbanner loadAd error, msg = ");
            sbIL1Iii.append(e2.getMessage());
            AdLog.e(sbIL1Iii.toString(), e2);
            v(e2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        s(this.D, 7);
        MainBannerCallBack mainBannerCallBack = this.C;
        if (mainBannerCallBack != null) {
            mainBannerCallBack.onAdClick();
        }
    }

    public static void P(e eVar, String str) {
        eVar.getClass();
        try {
            eVar.S(BitmapFactory.decodeStream(eVar.D.openFileInput(StringUtil.encryptToMD5(str))));
        } catch (Exception e2) {
            b.d.a(e2, I1I.IL1Iii("MainBanner initWH4Gif error, msg "), e2);
        }
    }

    public static String R(e eVar, String str) {
        eVar.getClass();
        return str.substring(str.lastIndexOf("."));
    }

    public final void S(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = this.A;
        if (i == 0) {
            this.A = (this.B * width) / height;
        } else {
            int i2 = this.B;
            if (i2 == 0) {
                this.B = (i * height) / width;
            } else {
                this.A = (int) (width * (i2 / height));
            }
        }
        int screenWidth = ScreenUtil.getScreenWidth(this.D);
        if (this.A == 0 && this.B == 0) {
            this.A = screenWidth;
            this.B = (height * screenWidth) / width;
        }
        if (this.A >= screenWidth) {
            this.A = screenWidth;
            this.B = (screenWidth * height) / width;
        }
        int screenHeight = ScreenUtil.getScreenHeight(this.D);
        if (this.B >= screenHeight) {
            this.B = screenHeight;
            this.A = (width * screenHeight) / height;
        }
    }
}
