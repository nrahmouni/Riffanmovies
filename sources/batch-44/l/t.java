package l;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import android.view.ViewGroup;
import com.yk.e.I1I;
import com.yk.e.callBack.MainNativeAdCallBack;
import com.yk.e.pl.PreloadDownloadHandler;
import com.yk.e.subad.NativeView;
import com.yk.e.util.AdLog;
import com.yk.e.util.LogUtil;
import com.yk.e.util.MainPreloadService;
import com.yk.e.util.ScreenUtil;
import com.yk.e.util.StringUtil;

/* JADX INFO: compiled from: MainNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class t extends r implements View.OnClickListener {
    public MainNativeAdCallBack A;
    public Activity B;
    public int C;
    public int D;
    public NativeView E;

    public final boolean C() {
        return false;
    }

    public static void S(t tVar, Object obj) {
        if (tVar.E != null) {
            LogUtil.info("destroyNativeView");
            aj.w.a(tVar.E);
            tVar.E = null;
        }
        NativeView nativeView = new NativeView(tVar.B);
        tVar.E = nativeView;
        nativeView.setNativeCallBack(new w(tVar));
        LogUtil.info("expressWidth = " + tVar.C);
        LogUtil.info("expressHeight = " + tVar.D);
        tVar.E.IL1Iii(obj, tVar.C, tVar.D);
        tVar.E.setLayoutParams(new ViewGroup.LayoutParams(tVar.C, tVar.D));
        tVar.E.setOnClickListener(tVar);
    }

    public final void K() {
        p(aj.l.w(((j.d) this).i.webPrice));
        MainNativeAdCallBack mainNativeAdCallBack = this.A;
        if (mainNativeAdCallBack == null) {
            h("adCallBack 为空！");
        } else {
            mainNativeAdCallBack.onAdLoaded(this.E);
            MainPreloadService.IL1Iii(this.B);
        }
    }

    @Override // l.r
    public final void L(Activity activity, int i, int i2, j.j.a aVar) {
        this.B = activity;
        this.C = i;
        this.D = i2;
        this.A = aVar;
        try {
            if (StringUtil.isAppInstalled(activity, ((j.d) this).i.packageName)) {
                x();
            } else {
                Activity activity2 = this.B;
                String str = ((j.d) this).i.imgUrl;
                new PreloadDownloadHandler().start(activity2, str, String.valueOf(System.currentTimeMillis()), new m(this, activity2, str));
            }
        } catch (Exception e) {
            StringBuilder sbIL1Iii = I1I.IL1Iii("MainNative loadAd error, msg = ");
            sbIL1Iii.append(e.getMessage());
            AdLog.e(sbIL1Iii.toString(), e);
            v(e);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        s(this.B, 4);
        MainNativeAdCallBack mainNativeAdCallBack = this.A;
        if (mainNativeAdCallBack != null) {
            mainNativeAdCallBack.onAdClick();
        }
    }

    public static void N(t tVar, String str) {
        tVar.getClass();
        try {
            tVar.Q(BitmapFactory.decodeStream(tVar.B.openFileInput(StringUtil.encryptToMD5(str))));
        } catch (Exception e) {
            b.d.a(e, I1I.IL1Iii("MainNative initWH4Gif error, msg "), e);
        }
    }

    public static String P(t tVar, String str) {
        tVar.getClass();
        return str.substring(str.lastIndexOf("."));
    }

    public final void Q(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = this.C;
        if (i == 0) {
            this.C = (this.D * width) / height;
            StringBuilder sbIL1Iii = I1I.IL1Iii("自动适应的宽度 = ");
            sbIL1Iii.append(this.C);
            LogUtil.info(sbIL1Iii.toString());
        } else {
            int i2 = this.D;
            if (i2 == 0) {
                this.D = (i * height) / width;
                StringBuilder sbIL1Iii2 = I1I.IL1Iii("自动适应的高度 = ");
                sbIL1Iii2.append(this.D);
                LogUtil.info(sbIL1Iii2.toString());
            } else {
                this.C = (int) (width * (i2 / height));
            }
        }
        int screenWidth = ScreenUtil.getScreenWidth(this.B);
        if (this.C == 0 && this.D == 0) {
            this.C = screenWidth;
            this.D = (height * screenWidth) / width;
        }
        LogUtil.info("ScreenWidth = " + screenWidth);
        if (this.C >= screenWidth) {
            this.C = screenWidth;
            StringBuilder sbIL1Iii3 = I1I.IL1Iii("宽度太宽，适应之后宽度 = ");
            sbIL1Iii3.append(this.C);
            LogUtil.info(sbIL1Iii3.toString());
            this.D = (this.C * height) / width;
            StringBuilder sbIL1Iii4 = I1I.IL1Iii("宽度太宽，适应之后高度 = ");
            sbIL1Iii4.append(this.D);
            LogUtil.info(sbIL1Iii4.toString());
        }
        int screenHeight = ScreenUtil.getScreenHeight(this.B);
        LogUtil.info("ScreenHeight = " + screenHeight);
        if (this.D >= screenHeight) {
            this.D = screenHeight;
            this.C = (width * screenHeight) / height;
            StringBuilder sbIL1Iii5 = I1I.IL1Iii("高度太高，适应之后宽度 = ");
            sbIL1Iii5.append(this.C);
            LogUtil.info(sbIL1Iii5.toString());
            LogUtil.info("高度太高，适应之后高度 = " + this.D);
        }
    }
}
