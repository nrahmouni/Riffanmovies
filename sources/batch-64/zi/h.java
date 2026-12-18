package zi;

import aj.w;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import android.view.ViewGroup;
import com.yk.e.I1I;
import com.yk.e.callBack.MainThirdBannerCallBack;
import com.yk.e.pl.PreloadDownloadHandler;
import com.yk.e.subad.BannerView;
import com.yk.e.util.AdLog;
import com.yk.e.util.LogUtil;
import com.yk.e.util.MainPreloadService;
import com.yk.e.util.ScreenUtil;
import com.yk.e.util.StringUtil;

/* JADX INFO: compiled from: MainThirdBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class h extends i implements View.OnClickListener {
    public MainThirdBannerCallBack D;
    public Activity E;
    public BannerView F;

    public final boolean C() {
        return false;
    }

    public static void X(h hVar, Object obj) {
        if (hVar.F != null) {
            LogUtil.info("destroyBannerView");
            w.a(hVar.F);
            hVar.F = null;
        }
        BannerView bannerView = new BannerView(hVar.E);
        hVar.F = bannerView;
        bannerView.setNativeCallBack(new d(hVar));
        LogUtil.info("expressWidth = " + hVar.A);
        LogUtil.info("expressHeight = " + hVar.B);
        hVar.F.IL1Iii(obj, hVar.A, hVar.B);
        hVar.F.setLayoutParams(new ViewGroup.LayoutParams(hVar.A, hVar.B));
        hVar.F.setOnClickListener(hVar);
    }

    public final void K() {
        if (this.D == null || this.F == null) {
            h("adCallBack 为空！");
            return;
        }
        p(aj.l.w(((j.d) this).i.webPrice));
        this.D.onAdLoaded(this.F);
        MainPreloadService.IL1Iii(this.E);
    }

    @Override // zi.i
    public final void M(Activity activity, j.i.a aVar) {
        this.E = activity;
        this.D = aVar;
        try {
            if (StringUtil.isAppInstalled(activity, ((j.d) this).i.packageName)) {
                x();
            } else {
                Activity activity2 = this.E;
                String str = ((j.d) this).i.imgUrl;
                new PreloadDownloadHandler().start(activity2, str, String.valueOf(System.currentTimeMillis()), new l(this, activity2, str));
            }
        } catch (Exception e) {
            StringBuilder sbIL1Iii = I1I.IL1Iii("MainThirdBanner loadAd error, msg = ");
            sbIL1Iii.append(e.getMessage());
            AdLog.e(sbIL1Iii.toString(), e);
            v(e);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        s(this.E, 30);
        MainThirdBannerCallBack mainThirdBannerCallBack = this.D;
        if (mainThirdBannerCallBack != null) {
            mainThirdBannerCallBack.onAdClick();
        }
    }

    public static void S(h hVar, String str) {
        hVar.getClass();
        try {
            hVar.V(BitmapFactory.decodeStream(hVar.E.openFileInput(StringUtil.encryptToMD5(str))));
        } catch (Exception e) {
            b.d.a(e, I1I.IL1Iii("MainBanner initWH4Gif error, msg "), e);
        }
    }

    public static String U(h hVar, String str) {
        hVar.getClass();
        return str.substring(str.lastIndexOf("."));
    }

    public final void V(Bitmap bitmap) {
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
        int screenWidth = ScreenUtil.getScreenWidth(this.E);
        if (this.A == 0 && this.B == 0) {
            this.A = screenWidth;
            this.B = (height * screenWidth) / width;
        }
        if (this.A >= screenWidth) {
            this.A = screenWidth;
            this.B = (screenWidth * height) / width;
        }
        int screenHeight = ScreenUtil.getScreenHeight(this.E);
        if (this.B >= screenHeight) {
            this.B = screenHeight;
            this.A = (width * screenHeight) / height;
        }
    }
}
