package b;

import android.view.View;
import com.yk.e.activity.GameActivity;

/* JADX INFO: compiled from: GameActivity.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class j implements View.OnClickListener {
    public final /* synthetic */ GameActivity a;

    public j(GameActivity gameActivity) {
        this.a = gameActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.a.ILil.loadUrl("javascript:window.location.reload( true )");
    }
}
