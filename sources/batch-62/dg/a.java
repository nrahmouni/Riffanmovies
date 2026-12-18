package dg;

import android.content.Context;
import io.bidmachine.util.Executable;
import io.bidmachine.util.appintents.IntentUtilsKt;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Executable c;

    public /* synthetic */ a(Context context, String str, Executable executable) {
        this.a = context;
        this.b = str;
        this.c = executable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IntentUtilsKt.b(this.a, this.b, this.c);
    }
}
