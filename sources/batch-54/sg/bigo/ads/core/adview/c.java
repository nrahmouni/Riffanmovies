package sg.bigo.ads.core.adview;

import android.view.View;
import androidx.annotation.NonNull;
import sg.bigo.ads.common.utils.u;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class c {

    @NonNull
    public final sg.bigo.ads.api.a<?> a;

    public c(@NonNull sg.bigo.ads.api.a<?> aVar) {
        this.a = aVar;
    }

    public final void a(int i) {
        this.a.setTag(Integer.valueOf(i));
    }

    public void a(View view) {
        u.a(view, this.a, null, -1);
    }

    public boolean a(int i, int i2) {
        return u.a(this.a, i, i2);
    }
}
