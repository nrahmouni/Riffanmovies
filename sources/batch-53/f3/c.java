package f3;

import android.content.Context;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.VungleAds;
import wh.p;

/* JADX INFO: compiled from: VungleSdkWrapper.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class c {
    public static final c a = new c();
    public static f3.a b = new a();

    /* JADX INFO: compiled from: VungleSdkWrapper.kt */
    public static final class a implements f3.a {
        @Override // f3.a
        public String a(Context context) {
            p.g(context, "context");
            return VungleAds.Companion.getBiddingToken(context);
        }

        @Override // f3.a
        public void b(Context context, String str, InitializationListener initializationListener) {
            p.g(context, "context");
            p.g(str, "appId");
            p.g(initializationListener, "initializationListener");
            VungleAds.Companion.init(context, str, initializationListener);
        }

        @Override // f3.a
        public String getSdkVersion() {
            return VungleAds.Companion.getSdkVersion();
        }

        @Override // f3.a
        public boolean isInitialized() {
            return VungleAds.Companion.isInitialized();
        }
    }
}
