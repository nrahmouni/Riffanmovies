package mk;

import gh.p;
import gh.t;
import java.io.IOException;
import lk.l;
import nk.v;
import org.eclipse.jetty.security.ServerAuthException;

/* JADX INFO: compiled from: BasicAuthenticator.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class a extends e {
    @Override // lk.a
    public boolean a(p pVar, t tVar, boolean z, nk.d.h hVar) throws ServerAuthException {
        return true;
    }

    @Override // lk.a
    public String getAuthMethod() {
        return "BASIC";
    }

    @Override // lk.a
    public nk.d c(p pVar, t tVar, boolean z) throws ServerAuthException {
        int iIndexOf;
        String strA;
        int iIndexOf2;
        v vVarE;
        hh.a aVar = (hh.a) pVar;
        hh.c cVar = (hh.c) tVar;
        String strM = aVar.m("Authorization");
        try {
            if (!z) {
                return new c(this);
            }
            if (strM != null && (iIndexOf = strM.indexOf(32)) > 0 && "basic".equalsIgnoreCase(strM.substring(0, iIndexOf)) && (iIndexOf2 = (strA = tk.d.a(strM.substring(iIndexOf + 1), "ISO-8859-1")).indexOf(58)) > 0 && (vVarE = e(strA.substring(0, iIndexOf2), strA.substring(iIndexOf2 + 1), aVar)) != null) {
                return new l(getAuthMethod(), vVarE);
            }
            if (c.d(cVar)) {
                return nk.d.a8;
            }
            cVar.j("WWW-Authenticate", "basic realm=\"" + this.a.getName() + '\"');
            cVar.o(401);
            return nk.d.c8;
        } catch (IOException e) {
            throw new ServerAuthException(e);
        }
    }
}
