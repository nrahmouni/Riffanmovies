package lk;

import gh.t;
import nk.p;
import org.eclipse.jetty.security.ServerAuthException;

/* JADX INFO: compiled from: Authenticator.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface a {

    /* JADX INFO: renamed from: lk.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Authenticator.java */
    public interface InterfaceC0009a {
        boolean C();

        g T();

        f f();

        String getAuthMethod();

        String getInitParameter(String str);
    }

    /* JADX INFO: compiled from: Authenticator.java */
    public interface b {
        a a(p pVar, gh.k kVar, InterfaceC0009a interfaceC0009a, f fVar, g gVar);
    }

    boolean a(gh.p pVar, t tVar, boolean z, nk.d.h hVar) throws ServerAuthException;

    void b(InterfaceC0009a interfaceC0009a);

    nk.d c(gh.p pVar, t tVar, boolean z) throws ServerAuthException;

    String getAuthMethod();
}
