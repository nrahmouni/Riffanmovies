package ea;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import com.kc.openset.ad._native.OSETNative;
import com.kc.openset.ad.listener.OSETNativeListener;
import com.mgs.carparking.netbean.AdInfoDetailEntry;

/* JADX INFO: compiled from: InfomationAD.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class b {
    public String a = b.class.getName();
    public Activity b;

    /* JADX INFO: compiled from: InfomationAD.java */
    public class a implements OSETNativeListener {
        public final /* synthetic */ AdInfoDetailEntry a;
        public final /* synthetic */ int b;
        public final /* synthetic */ FrameLayout c;

        public a(AdInfoDetailEntry adInfoDetailEntry, int i, FrameLayout frameLayout) {
            this.a = adInfoDetailEntry;
            this.b = i;
            this.c = frameLayout;
        }

        public void onClick(View view) {
            f9.b.d(b.this.a, "onClick");
            da.c.c(3, this.a.getAd_type(), this.a.getAd_source_id(), this.b, this.a.getAd_id(), 1, 0, 0);
        }

        public void onClose(View view) {
            f9.b.d(b.this.a, "onClose");
        }

        public void onError(String str, String str2) {
            f9.b.d(b.this.a, "onError:code" + str + "---------------message:" + str2);
            this.c.removeAllViews();
            da.c.c(1, this.a.getAd_type(), this.a.getAd_source_id(), this.b, this.a.getAd_id(), 0, 0, 0);
            da.c.b("adposition:" + this.b + " Ad_source_id:" + this.a.getAd_source_id() + " +s:" + str + " s1:" + str2);
        }

        public void onLoad(View view) {
            f9.b.d(b.this.a, "loadSuccess");
            this.c.removeAllViews();
            this.c.addView(view);
            da.c.c(2, this.a.getAd_type(), this.a.getAd_source_id(), this.b, this.a.getAd_id(), 1, 0, 0);
        }

        public void onRenderFail(View view) {
            f9.b.d(b.this.a, "onRenderFail");
            this.c.removeView(view);
        }

        public void onRenderSuccess(View view) {
            f9.b.d(b.this.a, "onRenderSuccess");
        }

        public void onShow(View view) {
            f9.b.d(b.this.a, "onShow");
        }
    }

    public void b(FrameLayout frameLayout, AdInfoDetailEntry adInfoDetailEntry, int i) {
        try {
            da.c.c(7, adInfoDetailEntry.getAd_type(), adInfoDetailEntry.getAd_source_id(), i, adInfoDetailEntry.getAd_id(), 0, 0, 0);
            ((OSETNative) ((OSETNative) OSETNative.getInstance().setContext(this.b)).setPosId(adInfoDetailEntry.getSdk_ad_id())).loadAd(this.b, new a(adInfoDetailEntry, i, frameLayout));
        } catch (Exception unused) {
        }
    }

    public b(Activity activity) {
        this.b = activity;
    }
}
