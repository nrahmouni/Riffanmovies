package dg;

import io.bidmachine.util.Executable;
import io.bidmachine.util.appintents.IntentUtilsKt;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ Executable a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ b(Executable executable, boolean z) {
        this.a = executable;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IntentUtilsKt.a(this.a, this.b);
    }
}
