package e;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.yk.e.I1I;
import com.yk.e.adview.WorldNativeView;
import com.yk.e.callBack.MainWdNativeAdCallback;
import com.yk.e.object.MainParams;
import com.yk.e.object.WorldNativeImgParams;
import com.yk.e.pl.PreloadDownloadHandler;
import com.yk.e.util.AdLog;
import com.yk.e.util.LogUtil;
import com.yk.e.util.ScreenUtil;
import com.yk.e.util.StringUtil;

/* JADX INFO: compiled from: MainWorldNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class s extends q {
    public MainWdNativeAdCallback K;
    public Activity L;
    public WorldNativeView M;
    public int N;
    public int O;

    public final boolean C() {
        return false;
    }

    public static void c0(s sVar, MainParams mainParams, Object obj) {
        sVar.M.setTitle(mainParams.adTitle);
        sVar.M.setDes(mainParams.adDes);
        sVar.M.setContent(mainParams.adContent);
        sVar.M.setTags(mainParams.adTags);
        sVar.M.IL1Iii(obj, sVar.N, sVar.O);
        sVar.M.setTagTvParams(sVar.J);
        sVar.M.setCenterLyParams(sVar.H);
        sVar.M.setTagLyParams(sVar.I);
        sVar.M.setContentLyParams(sVar.G);
        sVar.M.setDetailsParams(sVar.E);
        sVar.M.setTitle2Params(sVar.D);
        sVar.M.setTitleParams(sVar.C);
        sVar.M.setIconImageParams(sVar.F);
        sVar.M.IL1Iii();
    }

    public final void K() {
        if (this.K == null || this.M == null) {
            h("adCallBack 为空！");
        } else {
            p(aj.l.w(((j.d) this).i.webPrice));
            this.K.onAdLoaded(this.M);
        }
    }

    @Override // e.q
    public final void O(Activity activity, j.n.a aVar) {
        this.L = activity;
        this.K = aVar;
        try {
            if (StringUtil.isAppInstalled(activity, ((j.d) this).i.packageName)) {
                x();
                return;
            }
            if (this.M != null) {
                LogUtil.info("destroyBannerView");
                aj.w.a(this.M);
                this.M = null;
            }
            WorldNativeView worldNativeView = new WorldNativeView(this.L);
            this.M = worldNativeView;
            worldNativeView.setViewCallback(new v(this));
            Activity activity2 = this.L;
            String str = ((j.d) this).i.imgUrl;
            new PreloadDownloadHandler().start(activity2, str, String.valueOf(System.currentTimeMillis()), new l(this, str, activity2));
        } catch (Exception e3) {
            StringBuilder sbIL1Iii = I1I.IL1Iii("MainWorldNative load error, msg = ");
            sbIL1Iii.append(e3.getMessage());
            AdLog.e(sbIL1Iii.toString(), e3);
            v(e3);
        }
    }

    public final void Z(Bitmap bitmap) {
        AdLog.d("initIconSize");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        double d = ((double) width) / ((double) height);
        AdLog.i("bWidth = " + width);
        AdLog.i("bHeight = " + height);
        WorldNativeImgParams worldNativeImgParams = this.F;
        if (worldNativeImgParams != null) {
            this.N = worldNativeImgParams.getWidth();
            this.O = this.F.getHeight();
        }
        StringBuilder sbIL1Iii = I1I.IL1Iii("iconWidth = ");
        sbIL1Iii.append(this.N);
        AdLog.i(sbIL1Iii.toString());
        AdLog.i("iconHeight = " + this.O);
        int screenWidth = (ScreenUtil.getScreenWidth(this.L) / 5) * 4;
        int itemDefHeight = this.M.getItemDefHeight();
        int iconDefWidth = this.N;
        if (iconDefWidth == 0) {
            iconDefWidth = this.M.getIconDefWidth();
        }
        this.N = iconDefWidth;
        int itemDefHeight2 = this.O;
        if (itemDefHeight2 == 0) {
            itemDefHeight2 = this.M.getItemDefHeight();
        }
        this.O = itemDefHeight2;
        this.N = Math.min(this.N, screenWidth);
        int iMin = Math.min(this.O, itemDefHeight);
        this.O = iMin;
        if (Math.abs((((double) this.N) / ((double) iMin)) - d) > 0.06d) {
            AdLog.e("MainWorldNative Icon 参数比例失真");
            int iconDefWidth2 = this.M.getIconDefWidth();
            this.N = iconDefWidth2;
            this.O = (int) (((double) iconDefWidth2) / d);
        }
        StringBuilder sbIL1Iii2 = I1I.IL1Iii("adp iconWidth = ");
        sbIL1Iii2.append(this.N);
        AdLog.i(sbIL1Iii2.toString());
        AdLog.i("adp iconHeight = " + this.O);
    }

    public static void X(s sVar, String str) {
        sVar.getClass();
        try {
            sVar.Z(BitmapFactory.decodeStream(sVar.L.openFileInput(StringUtil.encryptToMD5(str))));
        } catch (Exception e3) {
            b.d.a(e3, I1I.IL1Iii("MainWorldNative initWH4Gif error, msg "), e3);
        }
    }

    public static String Y(s sVar, String str) {
        sVar.getClass();
        return str.substring(str.lastIndexOf("."));
    }
}
