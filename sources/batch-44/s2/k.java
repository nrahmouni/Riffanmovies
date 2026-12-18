package s2;

import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.WatermarkData;
import java.util.Map;

/* JADX INFO: compiled from: InMobiInterstitialWrapper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class k {
    public final InMobiInterstitial a;

    public Boolean a() {
        return Boolean.valueOf(this.a.isReady());
    }

    public void b() {
        this.a.load();
    }

    public void c(byte[] bArr) {
        this.a.load(bArr);
    }

    public void d(Map<String, String> map) {
        this.a.setExtras(map);
    }

    public void e(String str) {
        this.a.setKeywords(str);
    }

    public void f(WatermarkData watermarkData) {
        this.a.setWatermarkData(watermarkData);
    }

    public void g() {
        this.a.show();
    }

    public k(InMobiInterstitial inMobiInterstitial) {
        this.a = inMobiInterstitial;
    }
}
