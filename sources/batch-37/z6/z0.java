package z6;

import android.view.View;
import android.view.WindowInsets;
import com.inmobi.media.Ld;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class z0 implements View.OnApplyWindowInsetsListener {
    public final /* synthetic */ Ld a;

    public /* synthetic */ z0(Ld ld) {
        this.a = ld;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        return Ld.a(this.a, view, windowInsets);
    }
}
