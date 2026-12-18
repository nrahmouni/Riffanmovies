package sg.bigo.ads.ad.interstitial;

import android.app.Activity;
import android.os.SystemClock;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.k;
import sg.bigo.ads.api.core.BaseAdActivityImpl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class i<T extends k<?>> extends sg.bigo.ads.controller.e.b<T> implements k.b {
    public AdCountDownButton A;
    public final AtomicBoolean B;
    private final AtomicBoolean a;
    private long b;
    private long c;
    public T y;
    public ViewGroup z;

    public i(@NonNull Activity activity) {
        super(activity);
        this.a = new AtomicBoolean(false);
        this.B = new AtomicBoolean(true);
        this.b = 0L;
        this.c = 0L;
    }

    private void b() {
        AdCountDownButton adCountDownButton = (AdCountDownButton) o(R.id.inter_btn_close);
        this.A = adCountDownButton;
        if (adCountDownButton != null) {
            adCountDownButton.setOnCloseListener(new AdCountDownButton.a() { // from class: sg.bigo.ads.ad.interstitial.i.1
                public final void a() {
                    i.this.d(true);
                }
            });
        }
    }

    public int B() {
        return 1;
    }

    @Override // sg.bigo.ads.ad.interstitial.k.b
    public void C() {
    }

    public void D() {
        sg.bigo.ads.common.utils.n nVar;
        AdCountDownButton adCountDownButton = this.A;
        if (adCountDownButton != null && (nVar = adCountDownButton.b) != null) {
            nVar.b();
        }
        if (this.y != null && this.a.compareAndSet(false, true)) {
            this.y.a(B(), 2);
        }
        T t3 = this.y;
        if (t3 != null) {
            t3.destroy();
        }
    }

    public void N() {
        super.N();
        try {
            T t3 = (T) ((sg.bigo.ads.controller.e.b) this).K;
            this.y = t3;
            if (t3 == null) {
                ap();
                return;
            }
            ao();
            if (O()) {
                int i = R.layout.bigo_ad_activity_popup;
                int i2 = ((BaseAdActivityImpl) this).I.getResources().getDisplayMetrics().widthPixels;
                int iC = sg.bigo.ads.common.utils.e.c(((BaseAdActivityImpl) this).I);
                ((BaseAdActivityImpl) this).I.setContentView(sg.bigo.ads.common.utils.a.a(((BaseAdActivityImpl) this).I, i, null, false), new ViewGroup.LayoutParams(i2, iC));
            } else {
                n(R.layout.bigo_ad_activity_interstitial);
            }
            if (f()) {
                return;
            }
            Q();
        } catch (Exception unused) {
            a("Illegal InterstitialAd.");
        }
    }

    public boolean O() {
        return false;
    }

    public final boolean P() {
        return O();
    }

    public final void Q() {
        m();
        this.z = (ViewGroup) o(R.id.inter_main);
        int iR = R();
        Activity activity = ((BaseAdActivityImpl) this).I;
        ViewGroup viewGroup = this.z;
        sg.bigo.ads.common.utils.a.a(activity, iR, viewGroup, viewGroup != null);
        b();
        g(iR);
        this.y.a(this);
        this.y.z();
    }

    @LayoutRes
    public abstract int R();

    public abstract boolean S();

    public final void T() {
        if (this.y != null && !this.a.get()) {
            this.b += SystemClock.elapsedRealtime() - this.c;
            this.y.a(B(), this.b);
            this.b = 0L;
        }
        ap();
    }

    public final void U() {
        if (g() && this.B.compareAndSet(true, false)) {
            h();
        }
    }

    public final void V() {
        if (i() && this.B.compareAndSet(false, true)) {
            j();
        }
    }

    public void W() {
    }

    public void X() {
    }

    public final void a(String str) {
        T t3 = this.y;
        if (t3 != null) {
            t3.e(str);
        }
        ap();
    }

    @Override // sg.bigo.ads.ad.interstitial.k.b
    public void b(String str) {
    }

    public void d(boolean z) {
        T();
    }

    public abstract boolean f();

    public abstract void g(@LayoutRes int i);

    public final void g(boolean z) {
        if (z) {
            ao();
        }
    }

    public boolean g() {
        return true;
    }

    @CallSuper
    public void h() {
        h(false);
        AdCountDownButton adCountDownButton = this.A;
        if (adCountDownButton == null || adCountDownButton.c) {
            return;
        }
        adCountDownButton.c();
    }

    public final void h(boolean z) {
        this.B.set(z);
        if (z) {
            this.b += SystemClock.elapsedRealtime() - this.c;
        } else {
            this.c = SystemClock.elapsedRealtime();
        }
    }

    public boolean i() {
        return true;
    }

    @CallSuper
    public void j() {
        h(true);
        AdCountDownButton adCountDownButton = this.A;
        if (adCountDownButton == null || adCountDownButton.c) {
            return;
        }
        adCountDownButton.b();
    }

    public final void j(@DrawableRes int i) {
        AdCountDownButton adCountDownButton = this.A;
        if (adCountDownButton != null) {
            adCountDownButton.setCloseImageResource(i);
        }
    }

    public abstract void m();
}
