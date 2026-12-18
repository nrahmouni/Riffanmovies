package sg.bigo.ads.ad.b.a;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import sg.bigo.ads.api.AdOptionsView;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.a.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class d extends sg.bigo.ads.ad.b.c {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private k f44w;

    public d(@NonNull sg.bigo.ads.api.core.g gVar) {
        super(gVar);
        k kVarX = gVar.b.x();
        this.f44w = kVarX;
        ((sg.bigo.ads.ad.b.c) this).H = kVarX.c();
    }

    public final void a(@NonNull ViewGroup viewGroup, MediaView mediaView, @Nullable View view, @Nullable AdOptionsView adOptionsView, @Nullable List<View> list, int i, @Nullable View... viewArr) {
        super.a(viewGroup, mediaView, view, adOptionsView, list, i, viewArr);
        if (this.f44w.b()) {
            sg.bigo.ads.ad.b.a.a(viewGroup, viewGroup, i, this, ((sg.bigo.ads.ad.b.c) this).H);
        }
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
