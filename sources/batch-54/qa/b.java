package qa;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import wh.p;

/* JADX INFO: compiled from: ScaleYTransformer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b implements a {
    public final float a = 0.001f;

    @Override // qa.a
    public void a(View view, RecyclerView recyclerView) {
        p.g(view, "v");
        p.g(recyclerView, "parent");
        ViewCompat.setScaleY(view, 1.0f - (Math.abs((((int) view.getX()) - (((recyclerView.getWidth() * 0.9f) - (view.getWidth() * 0.9f)) / 2)) / 10) * this.a));
    }
}
