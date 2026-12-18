package b;

import android.view.View;
import com.yk.e.activity.WebActivity;

/* JADX INFO: compiled from: WebActivity.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class x implements View.OnClickListener {
    public final /* synthetic */ WebActivity a;

    public x(WebActivity webActivity) {
        this.a = webActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.a.IL1Iii.reload();
    }
}
