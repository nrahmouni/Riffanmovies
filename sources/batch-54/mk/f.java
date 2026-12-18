package mk;

import gh.p;
import gh.t;
import java.io.IOException;
import lk.l;
import nk.v;
import org.eclipse.jetty.security.ServerAuthException;

/* JADX INFO: compiled from: SpnegoAuthenticator.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class f extends e {
    public static final vk.c e = vk.b.a(f.class);
    public String d;

    public f() {
        this.d = "SPNEGO";
    }

    @Override // lk.a
    public boolean a(p pVar, t tVar, boolean z, nk.d.h hVar) throws ServerAuthException {
        return true;
    }

    @Override // lk.a
    public nk.d c(p pVar, t tVar, boolean z) throws ServerAuthException {
        v vVarE;
        hh.c cVar = (hh.c) tVar;
        String strM = ((hh.a) pVar).m("Authorization");
        if (!z) {
            return new c(this);
        }
        if (strM != null) {
            return (!strM.startsWith("Negotiate") || (vVarE = e(null, strM.substring(10), pVar)) == null) ? nk.d.a8 : new l(getAuthMethod(), vVarE);
        }
        try {
            if (c.d(cVar)) {
                return nk.d.a8;
            }
            e.i("SpengoAuthenticator: sending challenge", new Object[0]);
            cVar.j("WWW-Authenticate", "Negotiate");
            cVar.o(401);
            return nk.d.c8;
        } catch (IOException e2) {
            throw new ServerAuthException(e2);
        }
    }

    @Override // lk.a
    public String getAuthMethod() {
        return this.d;
    }

    public f(String str) {
        this.d = str;
    }
}
