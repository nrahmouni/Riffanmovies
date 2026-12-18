package e;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.vungle.ads.AdConfig;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.NativeAd;
import com.vungle.ads.VungleError;
import com.yk.e.I1I;

/* JADX INFO: compiled from: VungleWorldNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class t implements InitializationListener {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ z b;

    public t(z zVar, Activity activity) {
        this.b = zVar;
        this.a = activity;
    }

    public final void onError(@NonNull VungleError vungleError) {
        StringBuilder sbIL1Iii = I1I.IL1Iii("Vungle init failed, InitCallback - onError: ");
        sbIL1Iii.append(vungleError.getLocalizedMessage());
        z.Z(this.b, sbIL1Iii.toString());
    }

    public final void onSuccess() {
        NativeAd nativeAd = new NativeAd(this.a.getApplicationContext(), z.Y(this.b));
        new AdConfig();
        nativeAd.setAdListener(z.a0(this.b));
        nativeAd.load(null);
    }
}
