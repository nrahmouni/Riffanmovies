package sg.bigo.ads.ad.b.a;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.List;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdOptionsView;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.a.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class e extends sg.bigo.ads.ad.b.d {
    private k w;

    public e(@NonNull sg.bigo.ads.api.core.g gVar) {
        super(gVar);
        k kVarX = gVar.b.x();
        this.w = kVarX;
        ((sg.bigo.ads.ad.b.c) this).H = kVarX.c();
    }

    public final void a(@NonNull ViewGroup viewGroup, MediaView mediaView, @Nullable View view, @Nullable AdOptionsView adOptionsView, @Nullable List<View> list, int i, @Nullable View... viewArr) {
        super.a(viewGroup, mediaView, view, adOptionsView, list, i, viewArr);
        if (this.w.b()) {
            sg.bigo.ads.ad.b.a.a(viewGroup, viewGroup, i, this, ((sg.bigo.ads.ad.b.c) this).H);
        }
        if (this.w.a() && mediaView != null) {
            mediaView.b().a(false);
        }
        sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.ad.b.a.e.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) e.this.f();
                    if (aVar.aQ()) {
                        File file = new File(aVar.b(((sg.bigo.ads.ad.c) e.this).b.e));
                        if (file.exists() || new File(file.getParentFile(), sg.bigo.ads.common.utils.f.c(file.getName())).exists()) {
                            return;
                        }
                        sg.bigo.ads.core.d.b.a(aVar, new AdError(2010, "resource clear."), true);
                    }
                } catch (Exception unused) {
                }
            }
        });
    }

    public final void destroyInMainThread() {
        super.destroyInMainThread();
        if (((sg.bigo.ads.ad.c) this).p) {
            return;
        }
        ((sg.bigo.ads.ad.c) this).p = true;
        sg.bigo.ads.core.d.b.a(f(), SystemClock.elapsedRealtime() - ((sg.bigo.ads.ad.c) this).j);
    }
}
