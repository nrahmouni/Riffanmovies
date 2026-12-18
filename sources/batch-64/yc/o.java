package yc;

import android.app.Activity;
import android.os.Bundle;
import com.ironsource.mediationsdk.IronSource;
import com.yk.e.object.LifeListener;

/* JADX INFO: compiled from: IronSourceInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class o implements LifeListener {
    public final /* synthetic */ Activity a;

    public final void onCreate(Bundle bundle) {
    }

    public final void onDestroy() {
    }

    public final void onStart() {
    }

    public final void onStop() {
    }

    public o(Activity activity) {
        this.a = activity;
    }

    public final void onPause() {
        IronSource.onPause(this.a);
    }

    public final void onResume() {
        IronSource.onResume(this.a);
    }
}
