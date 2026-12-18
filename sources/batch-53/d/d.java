package d;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.MaxNativeAdViewBinder;
import com.yk.e.I1I;
import com.yk.e.util.AdLog;
import com.yk.e.util.IDUtil;
import com.yk.e.util.ScreenUtil;

/* JADX INFO: compiled from: ApplovinNativeView.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class d {
    public Activity a;
    public MaxNativeAdView b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f61d;

    public final int a(String str) {
        return IDUtil.getViewID(this.a, str);
    }

    public final MaxNativeAdView b() {
        return this.b;
    }

    public final void c(Activity activity, int i, int i2, int i3, int i4) {
        this.c = i3;
        this.f61d = i4;
        if (i3 == 0) {
            this.c = (i4 * i) / i2;
        } else if (i4 == 0) {
            this.f61d = (i3 * i2) / i;
        } else {
            this.c = (int) (i * (i4 / i2));
        }
        int screenWidth = ScreenUtil.getScreenWidth(activity);
        if (this.c == 0 && this.f61d == 0) {
            this.c = screenWidth;
            this.f61d = (i2 * screenWidth) / i;
        }
        if (this.c >= screenWidth) {
            this.c = screenWidth;
            this.f61d = (screenWidth * i2) / i;
        }
        int screenHeight = ScreenUtil.getScreenHeight(activity);
        if (this.f61d >= screenHeight) {
            this.f61d = screenHeight;
            this.c = (i * screenHeight) / i2;
        }
        StringBuilder sbIL1Iii = I1I.IL1Iii("expressWidth ");
        sbIL1Iii.append(this.c);
        AdLog.d("ApplovinNativeView", sbIL1Iii.toString());
        AdLog.d("ApplovinNativeView", "expressHeight " + this.f61d);
        LinearLayout linearLayout = (LinearLayout) this.b.findViewById(IDUtil.getViewID(this.a, "main_applovin_native_content_ly"));
        if (linearLayout == null) {
            AdLog.e("ApplovinNativeView", "ApplovinNativeView contentLayout == null");
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        layoutParams.width = this.c;
        layoutParams.height = this.f61d;
        this.b.setLayoutParams(layoutParams);
    }

    public final void d(View.OnClickListener onClickListener) {
        MaxNativeAdView maxNativeAdView = this.b;
        if (maxNativeAdView == null) {
            AdLog.e("ApplovinNativeView", "setCloseImageViewClickListener maxNativeAdView is null");
            return;
        }
        ImageView imageView = (ImageView) maxNativeAdView.findViewById(IDUtil.getViewID(this.a, "main_al_native_im_close"));
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
    }

    public final void e() {
        MaxNativeAdView maxNativeAdView = this.b;
        if (maxNativeAdView == null) {
            AdLog.e("ApplovinNativeView", "showCloseImageView maxNativeAdView is null");
            return;
        }
        ImageView imageView = (ImageView) maxNativeAdView.findViewById(IDUtil.getViewID(this.a, "main_al_native_im_close"));
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }

    public d(Activity activity, int i, int i2, int i3, int i4) {
        this.a = activity;
        int layoutID = IDUtil.getLayoutID(activity, "main_layout_native_applovin_view");
        LayoutInflater.from(activity).inflate(layoutID, (ViewGroup) null);
        this.b = new MaxNativeAdView(new MaxNativeAdViewBinder.Builder(layoutID).setTitleTextViewId(a("title_text_view")).setBodyTextViewId(a("body_text_view")).setAdvertiserTextViewId(a("advertiser_text_view")).setIconImageViewId(a("icon_image_view")).setMediaContentViewGroupId(a("media_view_container")).setOptionsContentViewGroupId(a("options_view")).setCallToActionButtonId(a("cta_button")).build(), activity);
        c(activity, i, i2, i3, i4);
    }
}
