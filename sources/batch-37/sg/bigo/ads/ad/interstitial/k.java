package sg.bigo.ads.ad.interstitial;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.InterstitialAd;
import sg.bigo.ads.api.core.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class k<U extends sg.bigo.ads.api.core.c> extends sg.bigo.ads.ad.d<InterstitialAd, U> implements InterstitialAd {

    @Nullable
    public b w;
    private long x;

    public interface a<T extends k> {
        T getAdInstance(@NonNull sg.bigo.ads.api.core.g gVar);
    }

    public interface b {
        void C();

        void b(String str);
    }

    public k(@NonNull sg.bigo.ads.api.core.g gVar) {
        super(gVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v5, types: [android.app.Activity] */
    private void a(@Nullable Activity activity, boolean z) {
        sg.bigo.ads.api.a.h hVar;
        boolean z3 = false;
        a(activity == 0, z);
        if (activity != 0) {
            b(activity);
        }
        sg.bigo.ads.core.d.b.a(f());
        if (isExpired()) {
            b(AdError.ERROR_CODE_AD_EXPIRED, 1, "The ad is expired.");
            return;
        }
        if (((sg.bigo.ads.ad.c) this).h) {
            b(AdError.ERROR_CODE_AD_EXPIRED, 1, "The ad is destroyed.");
            return;
        }
        if (n()) {
            a(AdError.ERROR_CODE_FULLSCREEN_AD_FAILED_TO_SHOW, "This ad cannot be shown repeatedly");
            return;
        }
        try {
            sg.bigo.ads.api.core.c cVarF = f();
            if (cVarF instanceof sg.bigo.ads.api.core.o) {
                sg.bigo.ads.api.core.o oVar = (sg.bigo.ads.api.core.o) cVarF;
                if (oVar.aQ()) {
                    File file = new File(oVar.b(((sg.bigo.ads.ad.c) this).b.e));
                    if (file.exists() || new File(file.getParentFile(), sg.bigo.ads.common.utils.f.c(file.getName())).exists()) {
                        z3 = true;
                    }
                    if (!z3) {
                        sg.bigo.ads.core.d.b.a(cVarF, new AdError(2010, "resource clear."), true);
                    }
                }
            }
        } catch (Exception unused) {
        }
        if (activity != 0) {
            a(1);
        }
        if (activity == 0 && (hVar = sg.bigo.ads.api.a.i.a) != null && hVar.n().a(16)) {
            activity = sg.bigo.ads.common.f.b.b();
            a(2);
        }
        if (activity == 0) {
            activity = ((sg.bigo.ads.ad.c) this).b.e;
        }
        int iA = ((sg.bigo.ads.api.b.a) this).R.a();
        ((sg.bigo.ads.api.b.a) this).S = iA;
        sg.bigo.ads.api.b.a aVar = ((sg.bigo.ads.api.b.a) this).T;
        if (aVar != null) {
            aVar.c(iA);
        }
        a(activity);
    }

    public abstract Class<? extends sg.bigo.ads.controller.e.b<?>> A();

    @CallSuper
    public void a(int i, int i2) {
        k();
    }

    public final void a(int i, long j) {
        sg.bigo.ads.core.d.b.a(((sg.bigo.ads.ad.c) this).b.a, i, this.x > 0 ? SystemClock.elapsedRealtime() - this.x : 0L, j, this);
    }

    public void a(Context context) {
        if (sg.bigo.ads.controller.landing.d.a(context, A(), this, f() != null && f().ar())) {
            return;
        }
        a(AdError.ERROR_CODE_FULLSCREEN_AD_FAILED_TO_OPEN, "This ad cannot be open");
    }

    public final void a(b bVar) {
        this.w = bVar;
    }

    public final void a(@NonNull sg.bigo.ads.api.b.d.a<InterstitialAd> aVar) {
        super.a(aVar);
        b(aVar);
    }

    public void b(@NonNull Activity activity) {
    }

    public abstract void b(@NonNull sg.bigo.ads.api.b.d.a<InterstitialAd> aVar);

    public void destroyInMainThread() {
        super.destroyInMainThread();
        this.w = null;
    }

    @CallSuper
    public final void e(String str) {
        a(AdError.ERROR_CODE_FULLSCREEN_AD_FAILED_TO_SHOW, str);
    }

    public void show() {
        a((Activity) null, true);
    }

    public void show(@Nullable Activity activity) {
        a(activity, false);
    }

    public int x() {
        if (y()) {
            return ((sg.bigo.ads.ad.c) this).b.b.c();
        }
        return 0;
    }

    public abstract boolean y();

    @CallSuper
    public final void z() {
        t();
        j();
        this.x = SystemClock.elapsedRealtime();
        sg.bigo.ads.core.d.b.a(((sg.bigo.ads.ad.c) this).b.a, this);
    }
}
