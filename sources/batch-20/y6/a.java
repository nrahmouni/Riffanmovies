package y6;

import android.view.MotionEvent;
import android.view.View;
import com.inmobi.ads.rendering.InMobiAdActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class a implements View.OnTouchListener {
    public final /* synthetic */ InMobiAdActivity a;

    public /* synthetic */ a(InMobiAdActivity inMobiAdActivity) {
        this.a = inMobiAdActivity;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return InMobiAdActivity.a(this.a, view, motionEvent);
    }
}
