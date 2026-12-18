package l;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.vungle.ads.AdConfig;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.NativeAd;
import com.vungle.ads.VungleError;
import com.yk.e.I1I;

/* JADX INFO: compiled from: VungleNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class u implements InitializationListener {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ a0 b;

    public u(a0 a0Var, Activity activity) {
        this.b = a0Var;
        this.a = activity;
    }

    public final void onError(@NonNull VungleError vungleError) {
        StringBuilder sbIL1Iii = I1I.IL1Iii("Vungle init failed, InitCallback - onError: ");
        sbIL1Iii.append(vungleError.getLocalizedMessage());
        a0.Q(this.b, sbIL1Iii.toString());
    }

    public final void onSuccess() {
        NativeAd nativeAd = new NativeAd(this.a.getApplicationContext(), a0.O(this.b));
        new AdConfig();
        nativeAd.setAdListener(a0.R(this.b));
        nativeAd.load(null);
    }
}
