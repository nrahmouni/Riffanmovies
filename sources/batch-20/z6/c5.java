package z6;

import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class c5 implements View.OnKeyListener {
    public final /* synthetic */ com.inmobi.media.f7 a;

    public /* synthetic */ c5(com.inmobi.media.f7 f7Var) {
        this.a = f7Var;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        return com.inmobi.media.f7.a(this.a, view, i, keyEvent);
    }
}
