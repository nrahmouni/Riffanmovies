package sg.bigo.ads.ad.interstitial;

import androidx.annotation.CallSuper;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class e {
    public boolean a = false;
    public a b;
    private sg.bigo.ads.common.utils.n c;

    public interface a {
        boolean a(Runnable runnable);
    }

    public final void a() {
        this.a = true;
        sg.bigo.ads.common.utils.n nVar = this.c;
        if (nVar != null) {
            nVar.b();
        }
    }

    public final void a(int i, final Runnable runnable) {
        sg.bigo.ads.common.utils.n nVar = this.c;
        if (nVar != null) {
            nVar.b();
        }
        this.a = false;
        sg.bigo.ads.common.utils.n nVar2 = new sg.bigo.ads.common.utils.n(((long) i) * 1000) { // from class: sg.bigo.ads.ad.interstitial.e.1
            public final void a() {
                Runnable runnable2;
                e eVar = e.this;
                if (eVar.a || (runnable2 = runnable) == null) {
                    return;
                }
                a aVar = eVar.b;
                if (aVar != null) {
                    aVar.a(runnable2);
                } else {
                    runnable2.run();
                }
            }

            public final void a(long j) {
            }
        };
        this.c = nVar2;
        nVar2.c();
    }

    @CallSuper
    public void b() {
        sg.bigo.ads.common.utils.n nVar;
        if (this.a || (nVar = this.c) == null || nVar.i) {
            return;
        }
        nVar.c();
    }

    @CallSuper
    public void c() {
        sg.bigo.ads.common.utils.n nVar;
        if (this.a || (nVar = this.c) == null || nVar.i) {
            return;
        }
        nVar.d();
    }
}
