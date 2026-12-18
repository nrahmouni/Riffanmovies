package yf;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class a implements View.OnApplyWindowInsetsListener {
    public final /* synthetic */ io.bidmachine.rendering.internal.view.privacy.b a;
    public final /* synthetic */ int b;

    public /* synthetic */ a(io.bidmachine.rendering.internal.view.privacy.b bVar, int i) {
        this.a = bVar;
        this.b = i;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        return io.bidmachine.rendering.internal.view.privacy.b.b(this.a, this.b, view, windowInsets);
    }
}
