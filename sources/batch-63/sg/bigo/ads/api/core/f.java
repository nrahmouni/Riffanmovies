package sg.bigo.ads.api.core;

import androidx.annotation.NonNull;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdLoadListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class f<T extends Ad> implements AdLoadListener<T> {
    private AdLoadListener<T> a;

    public f() {
    }

    public f(AdLoadListener<T> adLoadListener) {
        this.a = adLoadListener;
    }

    public final void onAdLoaded(@NonNull final T t) {
        if (this.a != null) {
            sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.api.core.f.2
                @Override // java.lang.Runnable
                public final void run() {
                    f.this.a.onAdLoaded(t);
                }
            });
        }
    }

    public final void onError(@NonNull final AdError adError) {
        if (this.a != null) {
            sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.api.core.f.1
                @Override // java.lang.Runnable
                public final void run() {
                    f.this.a.onError(adError);
                }
            });
        }
    }
}
