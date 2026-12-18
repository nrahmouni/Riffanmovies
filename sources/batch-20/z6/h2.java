package z6;

import android.view.MotionEvent;
import android.view.View;
import com.inmobi.media.Q3;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class h2 implements View.OnTouchListener {
    public final /* synthetic */ Q3 a;

    public /* synthetic */ h2(Q3 q3) {
        this.a = q3;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return Q3.b(this.a, view, motionEvent);
    }
}
