package d;

import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bn.a0;
import com.vungle.ads.NativeAd;
import com.vungle.ads.NativeAdOptionsView;
import com.vungle.ads.internal.ui.view.MediaView;
import com.yk.e.I1I;
import com.yk.e.util.AdLog;
import com.yk.e.util.IDUtil;
import com.yk.e.util.ScreenUtil;
import io.bidmachine.ads.networks.gam.BuildConfig;
import java.util.ArrayList;

/* JADX INFO: compiled from: VungleNativeView.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class j {
    public Activity a;
    public View b;
    public LinearLayout c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public LinearLayout f66d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ImageView f67e;
    public int f;
    public int g;

    public final View a() {
        return this.b;
    }

    public final void b(Activity activity, NativeAd nativeAd, int i, int i2) {
        Exception e2;
        String strValueOf;
        Exception e4;
        View viewInflate = LayoutInflater.from(activity).inflate(IDUtil.getLayoutID(activity, "main_layout_native_vungle"), (ViewGroup) null);
        this.b = viewInflate;
        this.c = (LinearLayout) viewInflate.findViewById(IDUtil.getViewID(this.a, "main_vungle_native_content_ly"));
        this.f66d = (LinearLayout) this.b.findViewById(IDUtil.getViewID(this.a, "main_vungle_native_title_ly"));
        this.f67e = (ImageView) this.b.findViewById(IDUtil.getViewID(this.a, "main_vungle_native_im_close"));
        FrameLayout frameLayout = (NativeAdOptionsView) this.b.findViewById(IDUtil.getViewID(this.a, "native_ad_container"));
        ImageView imageView = (ImageView) frameLayout.findViewById(IDUtil.getViewID(this.a, "main_vungle_native_ad_icon"));
        TextView textView = (TextView) frameLayout.findViewById(IDUtil.getViewID(this.a, "main_vungle_native_ad_title"));
        MediaView mediaView = (MediaView) frameLayout.findViewById(IDUtil.getViewID(this.a, "main_vungle_native_ad_media"));
        TextView textView2 = (TextView) frameLayout.findViewById(IDUtil.getViewID(this.a, "main_vungle_native_rateTV"));
        TextView textView3 = (TextView) frameLayout.findViewById(IDUtil.getViewID(this.a, "main_vungle_native_ad_body"));
        Button button = (Button) frameLayout.findViewById(IDUtil.getViewID(this.a, "main_vungle_native_ad_call_to_action"));
        this.f67e.setVisibility(8);
        String adTitle = nativeAd.getAdTitle();
        String str = "";
        if (TextUtils.isEmpty(adTitle)) {
            adTitle = "";
        }
        textView.setText(adTitle);
        String adBodyText = nativeAd.getAdBodyText();
        if (TextUtils.isEmpty(adBodyText)) {
            adBodyText = "";
        }
        textView3.setText(adBodyText);
        try {
            strValueOf = String.valueOf(nativeAd.getAdStarRating());
            try {
                if (BuildConfig.ADAPTER_SDK_VERSION_NAME.equals(strValueOf)) {
                    strValueOf = "";
                }
            } catch (Exception e6) {
                e2 = e6;
                AdLog.e(e2.getMessage(), e2);
            }
        } catch (Exception e7) {
            e2 = e7;
            strValueOf = "";
        }
        textView2.setText(strValueOf);
        button.setVisibility(nativeAd.hasCallToAction() ? 0 : 4);
        String adCallToActionText = nativeAd.getAdCallToActionText();
        if (TextUtils.isEmpty(adCallToActionText)) {
            adCallToActionText = "";
        }
        button.setText(adCallToActionText);
        try {
            String strValueOf2 = String.valueOf(nativeAd.getAdStarRating());
            try {
                if (!BuildConfig.ADAPTER_SDK_VERSION_NAME.equals(strValueOf2)) {
                    str = strValueOf2;
                }
            } catch (Exception e9) {
                e4 = e9;
                str = strValueOf2;
                AdLog.e(e4.getMessage(), e4);
            }
        } catch (Exception e10) {
            e4 = e10;
        }
        if (TextUtils.isEmpty(str)) {
            textView2.setVisibility(8);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(textView);
        arrayList.add(button);
        arrayList.add(mediaView);
        arrayList.add(this.f66d);
        nativeAd.registerViewForInteraction(frameLayout, mediaView, imageView, arrayList);
        int i3 = this.f;
        if (i3 == 0) {
            this.f = (this.g * i) / i2;
        } else {
            int i4 = this.g;
            if (i4 == 0) {
                this.g = (i3 * i2) / i;
            } else {
                this.f = (int) (i * (i4 / i2));
            }
        }
        int screenWidth = ScreenUtil.getScreenWidth(this.a);
        if (this.f == 0 && this.g == 0) {
            this.f = screenWidth;
            this.g = (i2 * screenWidth) / i;
        }
        if (this.f >= screenWidth) {
            this.f = screenWidth;
            this.g = (screenWidth * i2) / i;
        }
        int screenHeight = ScreenUtil.getScreenHeight(this.a);
        if (this.g >= screenHeight) {
            this.g = screenHeight;
            this.f = (i * screenHeight) / i2;
        }
        StringBuilder sbIL1Iii = I1I.IL1Iii("expressHeight ");
        sbIL1Iii.append(this.g);
        AdLog.i(sbIL1Iii.toString());
        AdLog.i("expressWidth " + this.f);
        ImageView imageView2 = this.f67e;
        int i5 = this.f;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        int dimensionPixelSize = this.a.getResources().getDimensionPixelSize(IDUtil.getDimen(this.a, "dp_18"));
        int i6 = (int) (((double) i5) / 17.8d);
        int iMax = Math.max(i6, dimensionPixelSize);
        int iMax2 = Math.max(i6, dimensionPixelSize);
        ((ViewGroup.MarginLayoutParams) layoutParams).width = iMax;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = iMax2;
        int i8 = (int) (((double) i6) / 3.0d);
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = i8;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i8;
        imageView2.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams2.width = this.f;
        layoutParams2.height = this.g;
        this.b.setLayoutParams(layoutParams2);
    }

    public final void c(a0.b bVar) {
        ImageView imageView = this.f67e;
        if (imageView != null) {
            imageView.setOnClickListener(bVar);
        }
    }

    public final void d() {
        ImageView imageView = this.f67e;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }

    public j(Activity activity, NativeAd nativeAd, int i, int i2, int i3, int i4) {
        this.a = activity;
        this.f = i3;
        this.g = i4;
        b(activity, nativeAd, i, i2);
    }
}
