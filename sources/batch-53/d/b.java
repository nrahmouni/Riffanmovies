package d;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.nativead.NativeAd;
import com.yk.e.I1I;
import com.yk.e.adview.AdmobNativeMediaView;
import com.yk.e.adview.AdmobNativeSmallView;
import com.yk.e.util.AdLog;
import com.yk.e.util.IDUtil;
import com.yk.e.util.ScreenUtil;

/* JADX INFO: compiled from: AdmobNativeView.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b {
    public View a;
    public AdmobNativeSmallView b;
    public AdmobNativeMediaView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f59d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f60e;
    public boolean f;

    public final void a() {
        ImageView imageView;
        AdmobNativeMediaView admobNativeMediaView = this.c;
        if (admobNativeMediaView == null || (imageView = admobNativeMediaView.Ll丨1) == null) {
            return;
        }
        imageView.setVisibility(0);
    }

    public final View b() {
        return this.a;
    }

    public final void c(Activity activity, int i, int i2, int i3, int i4) {
        this.f59d = i3;
        this.f60e = i4;
        View view = this.f ? this.c : this.b;
        if (i3 == 0) {
            this.f59d = (i4 * i) / i2;
        } else if (i4 == 0) {
            this.f60e = (i3 * i2) / i;
        } else {
            this.f59d = (int) (i * (i4 / i2));
        }
        int screenWidth = ScreenUtil.getScreenWidth(activity);
        if (this.f59d == 0 && this.f60e == 0) {
            this.f59d = screenWidth;
            this.f60e = (i2 * screenWidth) / i;
        }
        if (this.f59d >= screenWidth) {
            this.f59d = screenWidth;
            this.f60e = (screenWidth * i2) / i;
        }
        int screenHeight = ScreenUtil.getScreenHeight(activity);
        if (this.f60e >= screenHeight) {
            this.f60e = screenHeight;
            this.f59d = (i * screenHeight) / i2;
        }
        StringBuilder sbIL1Iii = I1I.IL1Iii("expressWidth ");
        sbIL1Iii.append(this.f59d);
        AdLog.d(sbIL1Iii.toString());
        AdLog.d("expressHeight " + this.f60e);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = this.f59d;
        layoutParams.height = this.f60e;
        this.a.setLayoutParams(layoutParams);
    }

    public final void d(bn.d.b bVar) {
        AdmobNativeMediaView admobNativeMediaView = this.c;
        if (admobNativeMediaView != null) {
            admobNativeMediaView.setCloseImageViewClickListener(bVar);
        }
    }

    public final void e() {
        RelativeLayout relativeLayout;
        AdmobNativeMediaView admobNativeMediaView = this.c;
        if (admobNativeMediaView == null || (relativeLayout = admobNativeMediaView.lIi丨I) == null) {
            return;
        }
        relativeLayout.setVisibility(8);
    }

    public b(Activity activity, NativeAd nativeAd) {
        this.f = false;
        View viewInflate = LayoutInflater.from(activity).inflate(IDUtil.getLayoutID(activity, "main_layout_native_admob"), (ViewGroup) null);
        this.a = viewInflate;
        this.c = (AdmobNativeMediaView) viewInflate.findViewById(IDUtil.getViewID(activity, "main_admob_native_content_adv"));
        this.b = (AdmobNativeSmallView) this.a.findViewById(IDUtil.getViewID(activity, "main_admob_native_sm_content_adv"));
        this.f = true;
        i iVarB = new i.a().a(new ColorDrawable(-1)).b();
        AdLog.i("AdmobNativeView isShowMediaView true");
        this.c.setVisibility(0);
        this.b.setVisibility(8);
        this.c.setStyles(iVarB);
        this.c.setNativeAd(nativeAd);
    }
}
