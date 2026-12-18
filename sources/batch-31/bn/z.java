package bn;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.vungle.ads.AdConfig;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.NativeAd;
import com.vungle.ads.VungleError;
import com.yk.e.I1I;

/* JADX INFO: compiled from: VunglePauseInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class z implements InitializationListener {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ a0 b;

    public z(a0 a0Var, Activity activity) {
        this.b = a0Var;
        this.a = activity;
    }

    public final void onError(@NonNull VungleError vungleError) {
        StringBuilder sbIL1Iii = I1I.IL1Iii("Vungle init failed, InitCallback - onError: ");
        sbIL1Iii.append(vungleError.getLocalizedMessage());
        this.b.D(sbIL1Iii.toString());
    }

    public final void onSuccess() {
        NativeAd nativeAd = new NativeAd(this.a.getApplicationContext(), this.b.I);
        new AdConfig();
        nativeAd.setAdListener(this.b.J);
        nativeAd.load(null);
    }
}
