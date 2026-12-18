package vl;

import org.fourthline.cling.model.message.b;
import org.fourthline.cling.model.message.c;
import org.fourthline.cling.transport.RouterException;

/* JADX INFO: compiled from: SendingSync.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class g<IN extends org.fourthline.cling.model.message.b, OUT extends org.fourthline.cling.model.message.c> extends f {
    public final IN c;
    public OUT d;

    public abstract OUT d() throws RouterException;

    public IN e() {
        return this.c;
    }

    public OUT f() {
        return this.d;
    }

    @Override // vl.f
    public String toString() {
        return "(" + getClass().getSimpleName() + ")";
    }

    public g(bl.b bVar, IN in) {
        super(bVar);
        this.c = in;
    }

    @Override // vl.f
    public final void a() throws RouterException {
        this.d = (OUT) d();
    }
}
