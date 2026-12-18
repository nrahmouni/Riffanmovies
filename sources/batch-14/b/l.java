package b;

import android.view.KeyEvent;
import android.view.View;
import com.yk.e.activity.GameActivity;

/* JADX INFO: compiled from: GameActivity.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class l implements View.OnKeyListener {
    public final /* synthetic */ GameActivity a;

    public l(GameActivity gameActivity) {
        this.a = gameActivity;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && i == 4 && this.a.ILil.canGoBack()) {
            this.a.ILil.goBack();
            return true;
        }
        return false;
    }
}
