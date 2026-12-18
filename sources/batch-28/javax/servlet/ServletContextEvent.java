package javax.servlet;

import gh.k;
import java.util.EventObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class ServletContextEvent extends EventObject {
    private static final long serialVersionUID = -7501701636134222423L;

    public ServletContextEvent(k kVar) {
        super(kVar);
    }

    public k getServletContext() {
        return (k) super.getSource();
    }
}
