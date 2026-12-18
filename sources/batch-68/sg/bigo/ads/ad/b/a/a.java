package sg.bigo.ads.ad.b.a;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import sg.bigo.ads.api.AdOptionsView;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.common.utils.u;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class a extends sg.bigo.ads.ad.b.c {
    public a(@NonNull sg.bigo.ads.api.core.g gVar) {
        super(gVar);
    }

    public final void a(@NonNull ViewGroup viewGroup, MediaView mediaView, @Nullable View view, @Nullable AdOptionsView adOptionsView, @Nullable List<View> list, int i, @Nullable View... viewArr) {
        super.a(viewGroup, mediaView, view, adOptionsView, list, i, viewArr);
        u.a(((sg.bigo.ads.ad.c) this).c, ((sg.bigo.ads.ad.b.c) this).B);
    }

    public final void a(@Nullable MediaView mediaView) {
        super.a(mediaView);
    }

    public final boolean a(@NonNull ViewGroup viewGroup, View view, int i) {
        sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) f();
        if (view == null || aVar == null) {
            return false;
        }
        view.setTag(1);
        sg.bigo.ads.ad.b.c.a(viewGroup, view);
        sg.bigo.ads.ad.b.a.a(viewGroup, view, i, this, ((sg.bigo.ads.ad.b.c) this).H);
        return true;
    }

    public final void h() {
        if (((sg.bigo.ads.ad.b.c) this).z > 0) {
            a("attach_render_cost", Long.valueOf(SystemClock.elapsedRealtime() - ((sg.bigo.ads.ad.b.c) this).z));
        }
        super.h();
    }

    public final String i() {
        View view = ((sg.bigo.ads.ad.c) this).c;
        if (view == null) {
            return "";
        }
        return view.getWidth() > ((sg.bigo.ads.ad.c) this).c.getHeight() * 2 ? "320x50" : "300x250";
    }
}
