package okio;

import ih.d;
import java.io.Closeable;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: Okio.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
final /* synthetic */ class Okio__OkioKt {
    public static final BufferedSource buffer(Source source) {
        p.g(source, "<this>");
        return new RealBufferedSource(source);
    }

    public static final Sink blackhole() {
        return new BlackholeSink();
    }

    public static final BufferedSink buffer(Sink sink) {
        p.g(sink, "<this>");
        return new RealBufferedSink(sink);
    }

    public static final <T extends Closeable, R> R use(T t, l<? super T, ? extends R> lVar) throws Throwable {
        R r;
        p.g(lVar, "block");
        Throwable th = null;
        try {
            r = (R) lVar.invoke(t);
        } catch (Throwable th2) {
            th = th2;
            r = null;
        }
        if (t != null) {
            try {
                t.close();
            } catch (Throwable th3) {
                if (th == null) {
                    th = th3;
                } else {
                    d.a(th, th3);
                }
            }
        }
        if (th != null) {
            throw th;
        }
        p.d(r);
        return r;
    }
}
