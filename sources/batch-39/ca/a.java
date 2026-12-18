package ca;

import android.view.View;
import com.mgs.carparking.ui.web.WebActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class a implements View.OnClickListener {
    public final /* synthetic */ WebActivity a;

    public /* synthetic */ a(WebActivity webActivity) {
        this.a = webActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        WebActivity.i(this.a, view);
    }
}
