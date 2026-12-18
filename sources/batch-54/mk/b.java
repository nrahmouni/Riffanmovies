package mk;

import gh.p;
import gh.t;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.Principal;
import java.security.cert.CRL;
import java.security.cert.X509Certificate;
import java.util.Collection;
import lk.l;
import nk.v;
import org.eclipse.jetty.security.ServerAuthException;
import org.eclipse.jetty.util.security.Password;

/* JADX INFO: compiled from: ClientCertAuthenticator.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class b extends e {
    public String d;
    public String e;
    public transient Password g;
    public boolean h;
    public String i;
    public String f = "JKS";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f28j = -1;
    public boolean k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f29l = false;

    @Override // lk.a
    public boolean a(p pVar, t tVar, boolean z, nk.d.h hVar) throws ServerAuthException {
        return true;
    }

    @Override // lk.a
    public String getAuthMethod() {
        return "CLIENT_CERT";
    }

    @Override // lk.a
    public nk.d c(p pVar, t tVar, boolean z) throws ServerAuthException {
        if (!z) {
            return new c(this);
        }
        hh.c cVar = (hh.c) tVar;
        X509Certificate[] x509CertificateArr = (X509Certificate[]) ((hh.a) pVar).getAttribute("javax.servlet.request.X509Certificate");
        try {
            if (x509CertificateArr != null && x509CertificateArr.length > 0) {
                if (this.h) {
                    String str = this.d;
                    String str2 = this.f;
                    String str3 = this.e;
                    Password password = this.g;
                    new xk.b(g(null, str, str2, str3, password == null ? null : password.toString()), h(this.i)).f(x509CertificateArr);
                }
                for (X509Certificate x509Certificate : x509CertificateArr) {
                    if (x509Certificate != null) {
                        Principal subjectDN = x509Certificate.getSubjectDN();
                        if (subjectDN == null) {
                            subjectDN = x509Certificate.getIssuerDN();
                        }
                        v vVarE = e(subjectDN == null ? "clientcert" : subjectDN.getName(), tk.d.e(x509Certificate.getSignature()), pVar);
                        if (vVarE != null) {
                            return new l(getAuthMethod(), vVarE);
                        }
                    }
                }
            }
            if (c.d(cVar)) {
                return nk.d.a8;
            }
            cVar.o(403);
            return nk.d.d8;
        } catch (Exception e) {
            throw new ServerAuthException(e.getMessage());
        }
    }

    public KeyStore g(InputStream inputStream, String str, String str2, String str3, String str4) throws Exception {
        return xk.a.a(inputStream, str, str2, str3, str4);
    }

    public Collection<? extends CRL> h(String str) throws Exception {
        return xk.a.b(str);
    }
}
