package s2;

import android.view.ViewGroup;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.listeners.BannerAdEventListener;
import java.util.Map;

/* JADX INFO: compiled from: InMobiBannerWrapper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class f {
    public final InMobiBanner a;

    public InMobiBanner a() {
        return this.a;
    }

    public void b() {
        this.a.load();
    }

    public void c(byte[] bArr) {
        this.a.load(bArr);
    }

    public void d(InMobiBanner.AnimationType animationType) {
        this.a.setAnimationType(animationType);
    }

    public void e(Boolean bool) {
        this.a.setEnableAutoRefresh(bool.booleanValue());
    }

    public void f(Map<String, String> map) {
        this.a.setExtras(map);
    }

    public void g(String str) {
        this.a.setKeywords(str);
    }

    public void h(ViewGroup.LayoutParams layoutParams) {
        this.a.setLayoutParams(layoutParams);
    }

    public void i(BannerAdEventListener bannerAdEventListener) {
        this.a.setListener(bannerAdEventListener);
    }

    public void j(WatermarkData watermarkData) {
        this.a.setWatermarkData(watermarkData);
    }

    public f(InMobiBanner inMobiBanner) {
        this.a = inMobiBanner;
    }
}
