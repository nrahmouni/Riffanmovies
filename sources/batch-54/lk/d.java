package lk;

import nk.p;
import org.eclipse.jetty.security.authentication.DigestAuthenticator;

/* JADX INFO: compiled from: DefaultAuthenticatorFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class d implements a.b {
    @Override // lk.a.b
    public a a(p pVar, gh.k kVar, a.InterfaceC0009a interfaceC0009a, f fVar, g gVar) {
        a aVar;
        String authMethod = interfaceC0009a.getAuthMethod();
        if (authMethod != null && !"BASIC".equalsIgnoreCase(authMethod)) {
            if ("DIGEST".equalsIgnoreCase(authMethod)) {
                aVar = new DigestAuthenticator();
            } else if ("FORM".equalsIgnoreCase(authMethod)) {
                aVar = new mk.d();
            } else if ("SPNEGO".equalsIgnoreCase(authMethod)) {
                aVar = new mk.f();
            } else if ("NEGOTIATE".equalsIgnoreCase(authMethod)) {
                aVar = new mk.f("NEGOTIATE");
            } else {
                aVar = null;
            }
        } else {
            aVar = new mk.a();
        }
        if ("CLIENT_CERT".equalsIgnoreCase(authMethod) || "CLIENT-CERT".equalsIgnoreCase(authMethod)) {
            return new mk.b();
        }
        return aVar;
    }
}
