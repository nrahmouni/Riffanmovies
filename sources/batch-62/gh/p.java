package gh;

import java.io.IOException;

/* JADX INFO: compiled from: ServletRequest.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface p {
    void a(String str, Object obj);

    m b() throws IOException;

    boolean c();

    h d(String str);

    String f();

    Object getAttribute(String str);

    String getContentType();

    String getParameter(String str);

    String getProtocol();

    k getServletContext();

    boolean h();

    a i();

    a q() throws IllegalStateException;

    String s();
}
