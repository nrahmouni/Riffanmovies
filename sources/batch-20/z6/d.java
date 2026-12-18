package z6;

import android.widget.RelativeLayout;
import com.inmobi.media.C1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ C1 a;
    public final /* synthetic */ RelativeLayout b;

    public /* synthetic */ d(C1 c1, RelativeLayout relativeLayout) {
        this.a = c1;
        this.b = relativeLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1.a(this.a, this.b);
    }
}
