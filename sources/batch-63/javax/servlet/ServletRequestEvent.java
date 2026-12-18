package javax.servlet;

import gh.k;
import gh.p;
import java.util.EventObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ServletRequestEvent extends EventObject {
    private static final long serialVersionUID = -7467864054698729101L;
    public final transient p a;

    public p getServletRequest() {
        return this.a;
    }

    public ServletRequestEvent(k kVar, p pVar) {
        super(kVar);
        this.a = pVar;
    }

    public k getServletContext() {
        return (k) super.getSource();
    }
}
