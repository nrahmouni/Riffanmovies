package d;

import android.app.Activity;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.inmobi.ads.InMobiNative;
import com.yk.e.I1I;
import com.yk.e.util.AdLog;
import com.yk.e.util.IDUtil;
import com.yk.e.util.ImageLoader;
import com.yk.e.util.ScreenUtil;
import org.json.JSONObject;

/* JADX INFO: compiled from: InmobiNativeView.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class e {
    public Activity a;
    public View b;
    public InMobiNative c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RelativeLayout f62d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f63e;
    public int f;
    public ImageView g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f64h = new b();

    /* JADX INFO: compiled from: InmobiNativeView.java */
    public class a implements Runnable {
        public final /* synthetic */ FrameLayout a;
        public final /* synthetic */ InMobiNative b;
        public final /* synthetic */ Activity c;

        public a(FrameLayout frameLayout, InMobiNative inMobiNative, Activity activity) {
            this.a = frameLayout;
            this.b = inMobiNative;
            this.c = activity;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.getWidth();
            int height = this.a.getHeight();
            double dA = e.a(e.this, this.b.getCustomAdContent());
            if (dA == 0.0d) {
                this.a.setVisibility(8);
                return;
            }
            int i = (int) (((double) height) * dA);
            View primaryViewOfWidth = this.b.getPrimaryViewOfWidth(this.c, this.a, e.this.f62d, i);
            if (primaryViewOfWidth == null) {
                AdLog.d("inmobi native mediaView is null!");
                return;
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, height);
            layoutParams.gravity = 17;
            layoutParams.rightMargin = this.c.getResources().getDimensionPixelOffset(IDUtil.getDimen(this.c, "dp_6"));
            primaryViewOfWidth.setLayoutParams(layoutParams);
            this.a.addView(primaryViewOfWidth);
        }
    }

    /* JADX INFO: compiled from: InmobiNativeView.java */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (e.this.c != null) {
                e.this.c.reportAdClickAndOpenLandingPage();
            }
        }
    }

    public static double a(e eVar, JSONObject jSONObject) {
        eVar.getClass();
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("screenshots");
            if (jSONObjectOptJSONObject != null) {
                return jSONObjectOptJSONObject.optDouble("aspectRatio", 0.0d);
            }
            return 0.0d;
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
            return 0.0d;
        }
    }

    public final View b() {
        return this.b;
    }

    public final void d(int i, int i2, int i3, int i4) {
        this.f63e = i3;
        this.f = i4;
        if (i3 == 0) {
            this.f63e = (i4 * i) / i2;
        } else if (i4 == 0) {
            this.f = (i3 * i2) / i;
        } else {
            this.f63e = (int) (i * (i4 / i2));
        }
        int screenWidth = ScreenUtil.getScreenWidth(this.a);
        if (this.f63e == 0 && this.f == 0) {
            this.f63e = screenWidth;
            this.f = (i2 * screenWidth) / i;
        }
        if (this.f63e >= screenWidth) {
            this.f63e = screenWidth;
            this.f = (screenWidth * i2) / i;
        }
        int screenHeight = ScreenUtil.getScreenHeight(this.a);
        if (this.f >= screenHeight) {
            this.f = screenHeight;
            this.f63e = (i * screenHeight) / i2;
        }
        StringBuilder sbIL1Iii = I1I.IL1Iii("expressWidth ");
        sbIL1Iii.append(this.f63e);
        AdLog.d(sbIL1Iii.toString());
        AdLog.d("expressHeight " + this.f);
        RelativeLayout relativeLayout = this.f62d;
        if (relativeLayout == null) {
            AdLog.e("InmobiNativeView", "InmobiNativeView contentLayout == null");
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) relativeLayout.getLayoutParams();
        layoutParams.width = this.f63e;
        layoutParams.height = this.f;
        this.b.setLayoutParams(layoutParams);
    }

    public final void e(Activity activity, InMobiNative inMobiNative) {
        this.a = activity;
        this.c = inMobiNative;
        View viewInflate = activity.getLayoutInflater().inflate(IDUtil.getLayoutID(activity, "main_layout_native_inmobi"), (ViewGroup) null);
        this.b = viewInflate;
        this.f62d = (RelativeLayout) viewInflate.findViewById(IDUtil.getViewID(this.a, "main_inmobi_native_root_rl"));
        ImageView imageView = (ImageView) this.b.findViewById(IDUtil.getViewID(this.a, "adIcon"));
        TextView textView = (TextView) this.b.findViewById(IDUtil.getViewID(this.a, "adTitle"));
        TextView textView2 = (TextView) this.b.findViewById(IDUtil.getViewID(this.a, "adDescription"));
        Button button = (Button) this.b.findViewById(IDUtil.getViewID(this.a, "adAction"));
        FrameLayout frameLayout = (FrameLayout) this.b.findViewById(IDUtil.getViewID(this.a, "adContent"));
        RatingBar ratingBar = (RatingBar) this.b.findViewById(IDUtil.getViewID(this.a, "adRating"));
        this.g = (ImageView) this.b.findViewById(IDUtil.getViewID(this.a, "native_ad_close"));
        new ImageLoader().loadImg(activity, inMobiNative.getAdIconUrl(), new k(imageView));
        textView.setText(inMobiNative.getAdTitle());
        textView2.setText(inMobiNative.getAdDescription());
        button.setText(inMobiNative.getAdCtaText());
        textView.setOnClickListener(this.f64h);
        button.setOnClickListener(this.f64h);
        textView2.setOnClickListener(this.f64h);
        activity.getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
        frameLayout.post(new a(frameLayout, inMobiNative, activity));
        float adRating = inMobiNative.getAdRating();
        if (adRating != 0.0f) {
            ratingBar.setRating(adRating);
        }
        ratingBar.setVisibility(adRating != 0.0f ? 0 : 8);
    }

    public e(Activity activity, InMobiNative inMobiNative) {
        e(activity, inMobiNative);
    }
}
