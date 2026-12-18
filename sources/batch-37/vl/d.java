package vl;

import java.util.logging.Logger;
import org.fourthline.cling.model.message.b;
import org.fourthline.cling.model.message.c;
import org.fourthline.cling.transport.RouterException;

/* JADX INFO: compiled from: ReceivingSync.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class d<IN extends org.fourthline.cling.model.message.b, OUT extends org.fourthline.cling.model.message.c> extends c<IN> {
    public static final Logger f = Logger.getLogger(bl.b.class.getName());
    public final rl.c d;
    public OUT e;

    public abstract OUT f() throws RouterException;

    public void i(Throwable th2) {
    }

    public void l(org.fourthline.cling.model.message.c cVar) {
    }

    public OUT g() {
        return this.e;
    }

    public rl.c h() {
        return this.d;
    }

    @Override // vl.c
    public String toString() {
        return "(" + getClass().getSimpleName() + ")";
    }

    public d(bl.b bVar, IN in) {
        super(bVar, in);
        this.d = new rl.c(in);
    }

    @Override // vl.c
    public final void a() throws RouterException {
        OUT out = (OUT) f();
        this.e = out;
        if (out != null && h().d().size() > 0) {
            f.fine("Setting extra headers on response message: " + h().d().size());
            this.e.j().putAll(h().d());
        }
    }
}
