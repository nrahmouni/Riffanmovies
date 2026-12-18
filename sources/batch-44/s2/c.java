package s2;

import android.content.Context;
import android.widget.FrameLayout;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import com.inmobi.ads.listeners.NativeAdEventListener;

/* JADX INFO: compiled from: InMobiAdFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class c {
    public d a(Context context) {
        return new d(new FrameLayout(context));
    }

    public f b(Context context, Long l2) {
        return new f(new InMobiBanner(context, l2.longValue()));
    }

    public k c(Context context, Long l2, InterstitialAdEventListener interstitialAdEventListener) {
        return new k(new InMobiInterstitial(context, l2.longValue(), interstitialAdEventListener));
    }

    public n d(Context context, Long l2, NativeAdEventListener nativeAdEventListener) {
        return new n(new InMobiNative(context, l2.longValue(), nativeAdEventListener));
    }

    public n e(InMobiNative inMobiNative) {
        return new n(inMobiNative);
    }
}
