package z6;

import android.view.View;
import com.inmobi.media.D7;
import com.inmobi.media.d8;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class s4 implements View.OnClickListener {
    public final /* synthetic */ d8 a;
    public final /* synthetic */ D7 b;

    public /* synthetic */ s4(d8 d8Var, D7 d7) {
        this.a = d8Var;
        this.b = d7;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        d8.a(this.a, this.b, view);
    }
}
