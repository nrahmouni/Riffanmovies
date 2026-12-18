package ea;

import android.app.Activity;
import com.kc.openset.ad.intestitial.OSETInterstitial;
import com.kc.openset.ad.listener.OSETInterstitialListener;
import com.mgs.carparking.netbean.AdInfoDetailEntry;

/* JADX INFO: compiled from: OsetInterstAD.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class d {
    public Activity a;

    /* JADX INFO: compiled from: OsetInterstAD.java */
    public class a implements OSETInterstitialListener {
        public final /* synthetic */ AdInfoDetailEntry a;
        public final /* synthetic */ int b;

        public void onClose() {
        }

        public a(AdInfoDetailEntry adInfoDetailEntry, int i) {
            this.a = adInfoDetailEntry;
            this.b = i;
        }

        public void onClick() {
            da.c.c(3, this.a.getAd_type(), this.a.getAd_source_id(), this.b, this.a.getAd_id(), 1, 0, 0);
        }

        public void onError(String str, String str2) {
            da.c.c(1, this.a.getAd_type(), this.a.getAd_source_id(), this.b, this.a.getAd_id(), 0, 0, 0);
            da.c.b("adposition:" + this.b + " Ad_source_id:" + this.a.getAd_source_id() + " +s:" + str + " s1:" + str2);
        }

        public void onShow() {
            da.c.c(2, this.a.getAd_type(), this.a.getAd_source_id(), this.b, this.a.getAd_id(), 1, 0, 0);
        }
    }

    public void a(AdInfoDetailEntry adInfoDetailEntry, int i) {
        try {
            da.c.c(7, adInfoDetailEntry.getAd_type(), adInfoDetailEntry.getAd_source_id(), i, adInfoDetailEntry.getAd_id(), 0, 0, 0);
            ((com.kc.openset.ad.intestitial.a) ((com.kc.openset.ad.intestitial.a) OSETInterstitial.getInstance().setContext(this.a)).setPosId(adInfoDetailEntry.getSdk_ad_id())).showAd(this.a, new a(adInfoDetailEntry, i));
        } catch (Exception unused) {
        }
    }

    public d(Activity activity) {
        this.a = activity;
    }
}
