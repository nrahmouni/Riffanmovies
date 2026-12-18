package s2;

import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: InMobiAdViewHolder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class d {
    public final FrameLayout a;

    public void a(f fVar) {
        this.a.addView(fVar.a());
    }

    public FrameLayout b() {
        return this.a;
    }

    public void c(ViewGroup.LayoutParams layoutParams) {
        this.a.setLayoutParams(layoutParams);
    }

    public d(FrameLayout frameLayout) {
        this.a = frameLayout;
    }
}
