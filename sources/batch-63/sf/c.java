package sf;

import android.content.Context;
import android.net.Uri;
import io.bidmachine.rendering.internal.l;
import io.bidmachine.util.Executable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ l a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ Uri c;
    public final /* synthetic */ Executable d;

    public /* synthetic */ c(l lVar, Context context, Uri uri, Executable executable) {
        this.a = lVar;
        this.b = context;
        this.c = uri;
        this.d = executable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l.b(this.a, this.b, this.c, this.d);
    }
}
