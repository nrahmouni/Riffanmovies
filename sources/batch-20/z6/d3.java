package z6;

import android.view.KeyEvent;
import android.view.View;
import com.inmobi.media.Ua;
import com.inmobi.media.Ya;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class d3 implements View.OnKeyListener {
    public final /* synthetic */ Ya a;
    public final /* synthetic */ Ua b;

    public /* synthetic */ d3(Ya ya, Ua ua) {
        this.a = ya;
        this.b = ua;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        return Ua.a(this.a, this.b, view, i, keyEvent);
    }
}
