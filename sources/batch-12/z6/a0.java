package z6;

import com.inmobi.media.Fd;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class a0 implements Callable {
    public final /* synthetic */ Fd a;
    public final /* synthetic */ String b;
    public final /* synthetic */ com.inmobi.media.f5 c;

    public /* synthetic */ a0(Fd fd, String str, com.inmobi.media.f5 f5Var) {
        this.a = fd;
        this.b = str;
        this.c = f5Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return Fd.a(this.a, this.b, this.c);
    }
}
