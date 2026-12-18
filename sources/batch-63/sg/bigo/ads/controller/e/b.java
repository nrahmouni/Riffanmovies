package sg.bigo.ads.controller.e;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.ad.c;
import sg.bigo.ads.api.core.BaseAdActivityImpl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class b<T extends sg.bigo.ads.ad.c<?, ?>> extends BaseAdActivityImpl {

    @Nullable
    public T K;

    public b(@NonNull Activity activity) {
        super(activity);
        try {
            this.K = (T) sg.bigo.ads.controller.landing.d.b(((BaseAdActivityImpl) this).I.getIntent().getIntExtra("ad_identifier", -1));
        } catch (Exception unused) {
        }
    }

    public void N() {
    }

    public void U() {
    }

    public void V() {
    }

    public void W() {
    }

    @CallSuper
    public void X() {
        if (this.K != null) {
            sg.bigo.ads.controller.landing.d.a();
        }
    }

    public final void a(int i, int i2, Intent intent) {
    }
}
