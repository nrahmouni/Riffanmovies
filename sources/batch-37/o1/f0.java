package o1;

import android.os.Handler;
import com.facebook.GraphRequest;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: ProgressOutputStream.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class f0 extends FilterOutputStream implements g0 {
    public final y a;
    public final Map<GraphRequest, i0> b;
    public final long c;
    public final long d;
    public long e;
    public long f;
    public i0 g;

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        wh.p.g(bArr, "buffer");
        ((FilterOutputStream) this).out.write(bArr);
        f(bArr.length);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(OutputStream outputStream, y yVar, Map<GraphRequest, i0> map, long j) {
        super(outputStream);
        wh.p.g(outputStream, "out");
        wh.p.g(yVar, "requests");
        wh.p.g(map, "progressMap");
        this.a = yVar;
        this.b = map;
        this.c = j;
        this.d = t.A();
    }

    public static final void m(y.a aVar, f0 f0Var) {
        wh.p.g(aVar, "$callback");
        wh.p.g(f0Var, "this$0");
        ((y.c) aVar).b(f0Var.a, f0Var.h(), f0Var.k());
    }

    @Override // o1.g0
    public void a(GraphRequest graphRequest) {
        this.g = graphRequest != null ? this.b.get(graphRequest) : null;
    }

    public final void f(long j) {
        i0 i0Var = this.g;
        if (i0Var != null) {
            i0Var.b(j);
        }
        long j2 = this.e + j;
        this.e = j2;
        if (j2 >= this.f + this.d || j2 >= this.c) {
            l();
        }
    }

    public final long h() {
        return this.e;
    }

    public final long k() {
        return this.c;
    }

    public final void l() {
        if (this.e > this.f) {
            for (final y.a aVar : this.a.p()) {
                if (aVar instanceof y.c) {
                    Handler handlerO = this.a.o();
                    if ((handlerO == null ? null : Boolean.valueOf(handlerO.post(new Runnable() { // from class: o1.e0
                        @Override // java.lang.Runnable
                        public final void run() {
                            f0.m(aVar, this);
                        }
                    }))) == null) {
                        ((y.c) aVar).b(this.a, this.e, this.c);
                    }
                }
            }
            this.f = this.e;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        Iterator<i0> it = this.b.values().iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        l();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        wh.p.g(bArr, "buffer");
        ((FilterOutputStream) this).out.write(bArr, i, i2);
        f(i2);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i) throws IOException {
        ((FilterOutputStream) this).out.write(i);
        f(1L);
    }
}
