package z6;

import android.view.PixelCopy;
import com.inmobi.media.S9;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class y2 implements PixelCopy.OnPixelCopyFinishedListener {
    public final /* synthetic */ Ref.BooleanRef a;
    public final /* synthetic */ S9 b;

    public /* synthetic */ y2(Ref.BooleanRef booleanRef, S9 s9) {
        this.a = booleanRef;
        this.b = s9;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i) {
        S9.a(this.a, this.b, i);
    }
}
