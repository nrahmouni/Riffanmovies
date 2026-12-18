package androidx.appcompat.app;

import android.view.KeyEvent;
import androidx.core.view.KeyEventDispatcher;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class d implements KeyEventDispatcher.Component {
    public final /* synthetic */ AppCompatDialog a;

    public /* synthetic */ d(AppCompatDialog appCompatDialog) {
        this.a = appCompatDialog;
    }

    public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
        return this.a.superDispatchKeyEvent(keyEvent);
    }
}
