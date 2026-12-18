package b;

import android.view.KeyEvent;
import android.view.View;
import com.yk.e.activity.WebActivity;

/* JADX INFO: compiled from: WebActivity.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class a implements View.OnKeyListener {
    public final /* synthetic */ WebActivity a;

    public a(WebActivity webActivity) {
        this.a = webActivity;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && i == 4 && this.a.IL1Iii.canGoBack()) {
            this.a.IL1Iii.goBack();
            return true;
        }
        return false;
    }
}
