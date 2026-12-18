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
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.yk.e.I1I;
import com.yk.e.util.AdLog;
import com.yk.e.util.IDUtil;
import com.yk.e.util.ImageLoader;
import com.yk.e.util.ScreenUtil;
import java.util.ArrayList;

/* JADX INFO: compiled from: PangleNativeView.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class c {
    public Activity a;
    public a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f138d;
    public TextView e;
    public ImageView f;
    public ImageView g;
    public Button h;
    public RelativeLayout i;
    public LinearLayout j;
    public FrameLayout k;
    public int l;
    public int m;

    /* JADX INFO: compiled from: PangleNativeView.java */
    public interface a {
        void IL1Iii();

        void onAdClick();

        void onAdClose();

        void onAdLoaded(View view);

        void onVideoAdComplete();

        void onVideoAdPaused();

        void onVideoAdPlay();

        void onVideoError();
    }

    public final View a() {
        return this.f137c;
    }

    public final void e(e.a.b bVar) {
        this.b = bVar;
    }

    public final void f() {
        TextView textView = this.e;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public c(Activity activity) {
        this.a = activity;
    }

    public final void c(Activity activity) {
        View viewInflate = LayoutInflater.from(activity).inflate(IDUtil.getLayoutID(activity, "main_layout_native_pgl"), (ViewGroup) null);
        this.f137c = viewInflate;
        this.j = (LinearLayout) viewInflate.findViewById(IDUtil.getViewID(this.a, "main_pgl_native_content_ly"));
        this.f138d = (TextView) this.f137c.findViewById(IDUtil.getViewID(this.a, "main_pgl_tv_ad_title"));
        this.e = (TextView) this.f137c.findViewById(IDUtil.getViewID(this.a, "main_pgl_native_tv_ad_desc"));
        this.f = (ImageView) this.f137c.findViewById(IDUtil.getViewID(this.a, "main_pgl_native_im_icon"));
        this.g = (ImageView) this.f137c.findViewById(IDUtil.getViewID(this.a, "main_plg_native_im_dislike"));
        this.h = (Button) this.f137c.findViewById(IDUtil.getViewID(this.a, "main_pgl_native_btn_creative"));
        this.i = (RelativeLayout) this.f137c.findViewById(IDUtil.getViewID(this.a, "main_pgl_native_rl_ad_logo"));
        this.k = (FrameLayout) this.f137c.findViewById(IDUtil.getViewID(this.a, "main_pgl_native_fl_video"));
        this.g.setVisibility(4);
    }

    public final void d(PAGNativeAd pAGNativeAd, int i, int i2, int i3, int i4) {
        String buttonText;
        PAGNativeAdData nativeAdData = pAGNativeAd.getNativeAdData();
        this.f138d.setText(nativeAdData.getTitle());
        this.e.setText(nativeAdData.getDescription());
        PAGImageItem icon = nativeAdData.getIcon();
        if (icon != null && icon.getImageUrl() != null) {
            new ImageLoader().loadImg(this.a, icon.getImageUrl(), new f(this));
        }
        Button button = this.h;
        if (TextUtils.isEmpty(nativeAdData.getButtonText())) {
            buttonText = "Download";
        } else {
            buttonText = nativeAdData.getButtonText();
        }
        button.setText(buttonText);
        ImageView imageView = (ImageView) nativeAdData.getAdLogoView();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        this.i.removeAllViews();
        this.i.addView(imageView, layoutParams);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.e);
        arrayList.add(this.k);
        arrayList.add(this.h);
        pAGNativeAd.registerViewForInteraction((ViewGroup) this.f137c, arrayList, arrayList, this.g, new h(this));
        PAGMediaView mediaView = nativeAdData.getMediaView();
        if (mediaView != null) {
            mediaView.setVideoAdListener(new l(this));
            if (mediaView.getParent() == null) {
                this.k.removeAllViews();
                this.k.addView(mediaView);
            }
        }
        this.l = i3;
        this.m = i4;
        if (i3 == 0) {
            this.l = (i4 * i) / i2;
        } else if (i4 == 0) {
            this.m = (i3 * i2) / i;
        } else {
            this.l = (int) (i * (i4 / i2));
        }
        int screenWidth = ScreenUtil.getScreenWidth(this.a);
        if (this.l == 0 && this.m == 0) {
            this.l = screenWidth;
            this.m = (i2 * screenWidth) / i;
        }
        if (this.l >= screenWidth) {
            this.l = screenWidth;
            this.m = (screenWidth * i2) / i;
        }
        int screenHeight = ScreenUtil.getScreenHeight(this.a);
        if (this.m >= screenHeight) {
            this.m = screenHeight;
            this.l = (i * screenHeight) / i2;
        }
        StringBuilder sbIL1Iii = I1I.IL1Iii("expressWidth ");
        sbIL1Iii.append(this.l);
        AdLog.i("okt_pangle", "native, " + sbIL1Iii.toString());
        AdLog.i("okt_pangle", "native, " + ("expressHeight " + this.m));
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.j.getLayoutParams();
        layoutParams2.width = this.l;
        layoutParams2.height = this.m;
        this.f137c.setLayoutParams(layoutParams2);
        this.b.onAdLoaded(this.f137c);
    }
}
