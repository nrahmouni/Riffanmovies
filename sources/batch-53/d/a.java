package d;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bn.n;
import com.yk.e.I1I;
import com.yk.e.util.AdLog;
import com.yk.e.util.IDUtil;
import com.yk.e.util.ScreenUtil;
import java.util.Arrays;
import sg.bigo.ads.api.AdOptionsView;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.VideoController;

/* JADX INFO: compiled from: BigoNativeView.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a {
    public Activity a;
    public int b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f57d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ImageView f58e;
    public MediaView f;

    public final void a() {
        ImageView imageView = this.f58e;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }

    public final View b() {
        return this.f57d;
    }

    public final void c(Activity activity, int i, int i2, int i3, int i4) {
        this.b = i3;
        this.c = i4;
        if (i3 == 0) {
            this.b = (i4 * i) / i2;
        } else if (i4 == 0) {
            this.c = (i3 * i2) / i;
        } else {
            this.b = (int) (i * (i4 / i2));
        }
        int screenWidth = ScreenUtil.getScreenWidth(activity);
        if (this.b == 0 && this.c == 0) {
            this.b = screenWidth;
            this.c = (i2 * screenWidth) / i;
        }
        if (this.b >= screenWidth) {
            this.b = screenWidth;
            this.c = (screenWidth * i2) / i;
        }
        int screenHeight = ScreenUtil.getScreenHeight(activity);
        if (this.c >= screenHeight) {
            this.c = screenHeight;
            this.b = (i * screenHeight) / i2;
        }
        StringBuilder sbIL1Iii = I1I.IL1Iii("expressWidth ");
        sbIL1Iii.append(this.b);
        AdLog.d("BigoNativeView", sbIL1Iii.toString());
        AdLog.d("BigoNativeView", "expressHeight " + this.c);
        RelativeLayout relativeLayout = (RelativeLayout) this.f57d.findViewById(IDUtil.getViewID(this.a, "main_bigo_native_root_rl"));
        if (relativeLayout == null) {
            AdLog.e("BigoNativeView", "BigoNativeView contentLayout == null");
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) relativeLayout.getLayoutParams();
        layoutParams.width = this.b;
        layoutParams.height = this.c;
        this.f57d.setLayoutParams(layoutParams);
    }

    public final void d(Activity activity, NativeAd nativeAd) {
        View viewInflate = activity.getLayoutInflater().inflate(IDUtil.getLayoutID(activity, "main_layout_native_bigo"), (ViewGroup) null);
        this.f57d = viewInflate;
        this.f58e = (ImageView) viewInflate.findViewById(IDUtil.getViewID(this.a, "main_bigo_native_im_close"));
        LinearLayout linearLayout = (LinearLayout) this.f57d.findViewById(IDUtil.getViewID(this.a, "native_ad_view"));
        this.f = (MediaView) this.f57d.findViewById(IDUtil.getViewID(this.a, "native_media_view"));
        ImageView imageView = (ImageView) this.f57d.findViewById(IDUtil.getViewID(this.a, "native_icon_view"));
        AdOptionsView adOptionsView = (AdOptionsView) this.f57d.findViewById(IDUtil.getViewID(this.a, "native_option_view"));
        TextView textView = (TextView) this.f57d.findViewById(IDUtil.getViewID(this.a, "native_title"));
        textView.setTag(2);
        textView.setText(nativeAd.getTitle());
        TextView textView2 = (TextView) this.f57d.findViewById(IDUtil.getViewID(this.a, "native_description"));
        textView2.setTag(6);
        textView2.setText(nativeAd.getDescription());
        Button button = (Button) this.f57d.findViewById(IDUtil.getViewID(this.a, "native_cta"));
        button.setTag(7);
        button.setText(nativeAd.getCallToAction());
        TextView textView3 = (TextView) this.f57d.findViewById(IDUtil.getViewID(this.a, "native_warning"));
        textView3.setTag(8);
        textView3.setText(nativeAd.getWarning());
        if (nativeAd.getCreativeType() == NativeAd.CreativeType.VIDEO) {
            VideoController videoController = nativeAd.getVideoController();
            if (videoController == null) {
                return;
            } else {
                videoController.mute(true);
            }
        }
        nativeAd.registerViewForInteraction(linearLayout, this.f, imageView, adOptionsView, Arrays.asList(textView, textView2, button));
    }

    public final void e(n.a aVar) {
        ImageView imageView = this.f58e;
        if (imageView != null) {
            imageView.setOnClickListener(aVar);
        }
    }

    public final void f() {
        MediaView mediaView = this.f;
        if (mediaView != null) {
            mediaView.setVisibility(8);
        }
    }

    public a(Activity activity, NativeAd nativeAd) {
        this.a = activity;
        d(activity, nativeAd);
    }
}
