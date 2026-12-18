package s2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.listeners.VideoEventListener;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: InMobiNativeWrapper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class n {
    public final InMobiNative a;

    @Nullable
    public String a() {
        return this.a.getAdCtaText();
    }

    @Nullable
    public String b() {
        return this.a.getAdDescription();
    }

    @Nullable
    public String c() {
        return this.a.getAdIconUrl();
    }

    @Nullable
    public String d() {
        return this.a.getAdLandingPageUrl();
    }

    @Nullable
    public String e() {
        return this.a.getAdTitle();
    }

    @Nullable
    public JSONObject f() {
        return this.a.getCustomAdContent();
    }

    @Nullable
    public View g(Context context, View view, ViewGroup viewGroup, Integer num) {
        return this.a.getPrimaryViewOfWidth(context, view, viewGroup, num.intValue());
    }

    @Nullable
    public Boolean h() {
        return this.a.isVideo();
    }

    public void i() {
        this.a.load();
    }

    public void j(byte[] bArr) {
        this.a.load(bArr);
    }

    public void k() {
        this.a.pause();
    }

    public void l() {
        this.a.reportAdClickAndOpenLandingPage();
    }

    public void m() {
        this.a.resume();
    }

    public void n(Map<String, String> map) {
        this.a.setExtras(map);
    }

    public void o(String str) {
        this.a.setKeywords(str);
    }

    public void p(VideoEventListener videoEventListener) {
        this.a.setVideoEventListener(videoEventListener);
    }

    public n(InMobiNative inMobiNative) {
        this.a = inMobiNative;
    }
}
