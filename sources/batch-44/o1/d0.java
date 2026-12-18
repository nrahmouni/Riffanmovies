package o1;

import android.os.Handler;
import com.facebook.GraphRequest;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ProgressNoopOutputStream.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class d0 extends OutputStream implements g0 {
    public final Handler a;
    public final Map<GraphRequest, i0> b = new HashMap();
    public GraphRequest c;
    public i0 d;
    public int e;

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        wh.p.g(bArr, "buffer");
        f(bArr.length);
    }

    public void a(GraphRequest graphRequest) {
        this.c = graphRequest;
        this.d = graphRequest != null ? this.b.get(graphRequest) : null;
    }

    public final void f(long j2) {
        GraphRequest graphRequest = this.c;
        if (graphRequest == null) {
            return;
        }
        if (this.d == null) {
            i0 i0Var = new i0(this.a, graphRequest);
            this.d = i0Var;
            this.b.put(graphRequest, i0Var);
        }
        i0 i0Var2 = this.d;
        if (i0Var2 != null) {
            i0Var2.c(j2);
        }
        this.e += (int) j2;
    }

    public final int h() {
        return this.e;
    }

    public final Map<GraphRequest, i0> k() {
        return this.b;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        wh.p.g(bArr, "buffer");
        f(i2);
    }

    public d0(Handler handler) {
        this.a = handler;
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        f(1L);
    }
}
