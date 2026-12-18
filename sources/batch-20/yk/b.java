package yk;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.security.Security;
import java.security.cert.CRL;
import java.security.cert.CertStore;
import java.security.cert.Certificate;
import java.security.cert.CollectionCertStoreParameters;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.net.ssl.CertPathTrustManagerParameters;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509KeyManager;
import javax.net.ssl.X509TrustManager;
import org.eclipse.jetty.util.security.Password;
import tk.j;
import vk.c;

/* JADX INFO: compiled from: SslContextFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class b extends uk.a {
    public static final TrustManager[] T = {new a()};
    public static final c U = vk.b.a(b.class);
    public static final String V;
    public static final String W;
    public static final String X;
    public transient Password A;
    public transient Password B;
    public String C;
    public String E;
    public boolean H;
    public boolean I;
    public String K;
    public String N;
    public KeyStore O;
    public KeyStore P;
    public SSLContext R;
    public String n;
    public String o;
    public InputStream q;
    public String r;
    public String s;
    public String t;
    public InputStream v;
    public transient Password z;
    public final Set<String> j = new LinkedHashSet();
    public Set<String> k = new LinkedHashSet();
    public final Set<String> l = new LinkedHashSet();
    public Set<String> m = new LinkedHashSet();
    public String p = "JKS";
    public String u = "JKS";
    public boolean w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f0x = false;
    public boolean y = true;
    public String D = "TLS";
    public String F = V;
    public String G = W;
    public int J = -1;
    public boolean L = false;
    public boolean M = false;
    public boolean Q = true;
    public boolean S = true;

    /* JADX INFO: compiled from: SslContextFactory.java */
    public static class a implements X509TrustManager {
        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    static {
        V = Security.getProperty("ssl.KeyManagerFactory.algorithm") == null ? "SunX509" : Security.getProperty("ssl.KeyManagerFactory.algorithm");
        W = Security.getProperty("ssl.TrustManagerFactory.algorithm") != null ? Security.getProperty("ssl.TrustManagerFactory.algorithm") : "SunX509";
        X = System.getProperty("user.home") + File.separator + ".keystore";
    }

    public KeyManager[] o0(KeyStore keyStore) throws Exception {
        KeyManager[] keyManagers = null;
        if (keyStore != null) {
            KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(this.F);
            Password password = this.A;
            keyManagerFactory.init(keyStore, (password == null && (password = this.z) == null) ? null : password.toString().toCharArray());
            keyManagers = keyManagerFactory.getKeyManagers();
            if (this.r != null) {
                for (int i = 0; i < keyManagers.length; i++) {
                    if (keyManagers[i] instanceof X509KeyManager) {
                        keyManagers[i] = new yk.a(this.r, (X509KeyManager) keyManagers[i]);
                    }
                }
            }
        }
        return keyManagers;
    }

    public String toString() {
        return String.format("%s@%x(%s,%s)", getClass().getSimpleName(), Integer.valueOf(hashCode()), this.n, this.s);
    }

    public String[] A0(String[] strArr, String[] strArr2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (this.m.isEmpty()) {
            linkedHashSet.addAll(Arrays.asList(strArr));
        } else {
            for (String str : this.m) {
                if (Arrays.asList(strArr2).contains(str)) {
                    linkedHashSet.add(str);
                }
            }
        }
        Set<String> set = this.l;
        if (set != null) {
            linkedHashSet.removeAll(set);
        }
        return (String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]);
    }

    public String[] B0(String[] strArr, String[] strArr2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (this.k.isEmpty()) {
            linkedHashSet.addAll(Arrays.asList(strArr));
        } else {
            for (String str : this.k) {
                if (Arrays.asList(strArr2).contains(str)) {
                    linkedHashSet.add(str);
                }
            }
        }
        Set<String> set = this.j;
        if (set != null) {
            linkedHashSet.removeAll(set);
        }
        return (String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]);
    }

    public void d0() throws Exception {
        String str;
        TrustManager[] trustManagerArr;
        if (this.R == null) {
            if (this.O == null && this.q == null && this.n == null && this.P == null && this.v == null && this.s == null) {
                if (this.S) {
                    U.i("No keystore or trust store configured.  ACCEPTING UNTRUSTED CERTIFICATES!!!!!", new Object[0]);
                    trustManagerArr = T;
                } else {
                    trustManagerArr = null;
                }
                String str2 = this.E;
                SecureRandom secureRandom = str2 == null ? null : SecureRandom.getInstance(str2);
                String str3 = this.C;
                SSLContext sSLContext = str3 == null ? SSLContext.getInstance(this.D) : SSLContext.getInstance(this.D, str3);
                this.R = sSLContext;
                sSLContext.init(null, trustManagerArr, secureRandom);
                return;
            }
            m0();
            KeyStore keyStoreV0 = v0();
            KeyStore keyStoreW0 = w0();
            Collection<? extends CRL> collectionU0 = u0(this.K);
            if (this.H && keyStoreV0 != null) {
                if (this.r == null) {
                    ArrayList list = Collections.list(keyStoreV0.aliases());
                    this.r = list.size() == 1 ? (String) list.get(0) : null;
                }
                String str4 = this.r;
                Certificate certificate = str4 == null ? null : keyStoreV0.getCertificate(str4);
                if (certificate == null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("No certificate found in the keystore");
                    if (this.r == null) {
                        str = "";
                    } else {
                        str = " for alias " + this.r;
                    }
                    sb.append(str);
                    throw new Exception(sb.toString());
                }
                xk.b bVar = new xk.b(keyStoreW0, collectionU0);
                bVar.c(this.J);
                bVar.a(this.L);
                bVar.b(this.M);
                bVar.d(this.N);
                bVar.e(keyStoreV0, certificate);
            }
            KeyManager[] keyManagerArrO0 = o0(keyStoreV0);
            TrustManager[] trustManagerArrR0 = r0(keyStoreW0, collectionU0);
            String str5 = this.E;
            SecureRandom secureRandom2 = str5 != null ? SecureRandom.getInstance(str5) : null;
            String str6 = this.C;
            SSLContext sSLContext2 = str6 == null ? SSLContext.getInstance(this.D) : SSLContext.getInstance(this.D, str6);
            this.R = sSLContext2;
            sSLContext2.init(keyManagerArrO0, trustManagerArrR0, secureRandom2);
            SSLEngine sSLEngineX0 = x0();
            c cVar = U;
            cVar.k("Enabled Protocols {} of {}", new Object[]{Arrays.asList(sSLEngineX0.getEnabledProtocols()), Arrays.asList(sSLEngineX0.getSupportedProtocols())});
            if (cVar.f()) {
                cVar.i("Enabled Ciphers   {} of {}", new Object[]{Arrays.asList(sSLEngineX0.getEnabledCipherSuites()), Arrays.asList(sSLEngineX0.getSupportedCipherSuites())});
            }
        }
    }

    public void m0() {
        if (this.R != null) {
            return;
        }
        KeyStore keyStore = this.O;
        if (keyStore == null && this.q == null && this.n == null) {
            throw new IllegalStateException("SSL doesn't have a valid keystore");
        }
        if (this.P == null && this.v == null && this.s == null) {
            this.P = keyStore;
            this.s = this.n;
            this.v = this.q;
            this.u = this.p;
            this.t = this.o;
            this.B = this.z;
            this.G = this.F;
        }
        InputStream inputStream = this.q;
        if (inputStream == null || inputStream != this.v) {
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            j.c(this.q, byteArrayOutputStream);
            this.q.close();
            this.q = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
            this.v = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    public boolean q0() {
        return this.w;
    }

    public TrustManager[] r0(KeyStore keyStore, Collection<? extends CRL> collection) throws Exception {
        if (keyStore == null) {
            return null;
        }
        if (!this.I || !this.G.equalsIgnoreCase("PKIX")) {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(this.G);
            trustManagerFactory.init(keyStore);
            return trustManagerFactory.getTrustManagers();
        }
        PKIXBuilderParameters pKIXBuilderParameters = new PKIXBuilderParameters(keyStore, new X509CertSelector());
        pKIXBuilderParameters.setMaxPathLength(this.J);
        pKIXBuilderParameters.setRevocationEnabled(true);
        if (collection != null && !collection.isEmpty()) {
            pKIXBuilderParameters.addCertStore(CertStore.getInstance("Collection", new CollectionCertStoreParameters(collection)));
        }
        if (this.L) {
            System.setProperty("com.sun.security.enableCRLDP", "true");
        }
        if (this.M) {
            Security.setProperty("ocsp.enable", "true");
            String str = this.N;
            if (str != null) {
                Security.setProperty("ocsp.responderURL", str);
            }
        }
        TrustManagerFactory trustManagerFactory2 = TrustManagerFactory.getInstance(this.G);
        trustManagerFactory2.init(new CertPathTrustManagerParameters(pKIXBuilderParameters));
        return trustManagerFactory2.getTrustManagers();
    }

    public boolean s0() {
        return this.f0x;
    }

    public boolean t0() {
        return this.Q;
    }

    public KeyStore v0() throws Exception {
        KeyStore keyStore = this.O;
        if (keyStore != null) {
            return keyStore;
        }
        InputStream inputStream = this.q;
        String str = this.n;
        String str2 = this.p;
        String str3 = this.o;
        Password password = this.z;
        return p0(inputStream, str, str2, str3, password == null ? null : password.toString());
    }

    public KeyStore w0() throws Exception {
        KeyStore keyStore = this.P;
        if (keyStore != null) {
            return keyStore;
        }
        InputStream inputStream = this.v;
        String str = this.s;
        String str2 = this.u;
        String str3 = this.t;
        Password password = this.B;
        return p0(inputStream, str, str2, str3, password == null ? null : password.toString());
    }

    public SSLEngine x0() {
        SSLEngine sSLEngineCreateSSLEngine = this.R.createSSLEngine();
        n0(sSLEngineCreateSSLEngine);
        return sSLEngineCreateSSLEngine;
    }

    public SSLSocket z0() throws IOException {
        SSLSocket sSLSocket = (SSLSocket) this.R.getSocketFactory().createSocket();
        if (s0()) {
            sSLSocket.setWantClientAuth(s0());
        }
        if (q0()) {
            sSLSocket.setNeedClientAuth(q0());
        }
        sSLSocket.setEnabledCipherSuites(A0(sSLSocket.getEnabledCipherSuites(), sSLSocket.getSupportedCipherSuites()));
        sSLSocket.setEnabledProtocols(B0(sSLSocket.getEnabledProtocols(), sSLSocket.getSupportedProtocols()));
        return sSLSocket;
    }

    public void n0(SSLEngine sSLEngine) {
        if (s0()) {
            sSLEngine.setWantClientAuth(s0());
        }
        if (q0()) {
            sSLEngine.setNeedClientAuth(q0());
        }
        sSLEngine.setEnabledCipherSuites(A0(sSLEngine.getEnabledCipherSuites(), sSLEngine.getSupportedCipherSuites()));
        sSLEngine.setEnabledProtocols(B0(sSLEngine.getEnabledProtocols(), sSLEngine.getSupportedProtocols()));
    }

    @Deprecated
    public KeyStore p0(InputStream inputStream, String str, String str2, String str3, String str4) throws Exception {
        return xk.a.a(inputStream, str, str2, str3, str4);
    }

    public Collection<? extends CRL> u0(String str) throws Exception {
        return xk.a.b(str);
    }

    public SSLEngine y0(String str, int i) {
        SSLEngine sSLEngineCreateSSLEngine;
        if (t0()) {
            sSLEngineCreateSSLEngine = this.R.createSSLEngine(str, i);
        } else {
            sSLEngineCreateSSLEngine = this.R.createSSLEngine();
        }
        n0(sSLEngineCreateSSLEngine);
        return sSLEngineCreateSSLEngine;
    }
}
