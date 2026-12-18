package org.eclipse.jetty.security.authentication;

import gh.t;
import io.bidmachine.media3.exoplayer.analytics.AnalyticsListener;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.BitSet;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import lk.l;
import mk.e;
import nk.d;
import nk.n;
import nk.v;
import org.eclipse.jetty.security.ServerAuthException;
import org.eclipse.jetty.util.security.Constraint;
import org.eclipse.jetty.util.security.Credential;
import tk.m;
import tk.p;
import vk.b;
import vk.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class DigestAuthenticator extends e {
    public static final c i = b.a(DigestAuthenticator.class);
    public SecureRandom d = new SecureRandom();
    public long e = 60000L;
    public int f = AnalyticsListener.EVENT_DRM_SESSION_MANAGER_ERROR;
    public ConcurrentMap<String, a> g = new ConcurrentHashMap();
    public Queue<a> h = new ConcurrentLinkedQueue();

    public static class Digest extends Credential {
        private static final long serialVersionUID = -2484639019549527724L;
        public final String method;
        public String username = "";
        public String realm = "";
        public String nonce = "";
        public String nc = "";
        public String cnonce = "";
        public String qop = "";
        public String uri = "";
        public String response = "";

        public boolean check(Object obj) {
            byte[] bArrDigest;
            if (obj instanceof char[]) {
                obj = new String((char[]) obj);
            }
            String string = obj instanceof String ? (String) obj : obj.toString();
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                if (obj instanceof Credential.MD5) {
                    bArrDigest = ((Credential.MD5) obj).getDigest();
                } else {
                    messageDigest.update(this.username.getBytes("ISO-8859-1"));
                    messageDigest.update((byte) 58);
                    messageDigest.update(this.realm.getBytes("ISO-8859-1"));
                    messageDigest.update((byte) 58);
                    messageDigest.update(string.getBytes("ISO-8859-1"));
                    bArrDigest = messageDigest.digest();
                }
                messageDigest.reset();
                messageDigest.update(this.method.getBytes("ISO-8859-1"));
                messageDigest.update((byte) 58);
                messageDigest.update(this.uri.getBytes("ISO-8859-1"));
                byte[] bArrDigest2 = messageDigest.digest();
                messageDigest.update(p.j(bArrDigest, 16).getBytes("ISO-8859-1"));
                messageDigest.update((byte) 58);
                messageDigest.update(this.nonce.getBytes("ISO-8859-1"));
                messageDigest.update((byte) 58);
                messageDigest.update(this.nc.getBytes("ISO-8859-1"));
                messageDigest.update((byte) 58);
                messageDigest.update(this.cnonce.getBytes("ISO-8859-1"));
                messageDigest.update((byte) 58);
                messageDigest.update(this.qop.getBytes("ISO-8859-1"));
                messageDigest.update((byte) 58);
                messageDigest.update(p.j(bArrDigest2, 16).getBytes("ISO-8859-1"));
                return p.j(messageDigest.digest(), 16).equalsIgnoreCase(this.response);
            } catch (Exception e) {
                DigestAuthenticator.i.e(e);
                return false;
            }
        }

        public String toString() {
            return this.username + "," + this.response;
        }

        public Digest(String str) {
            this.method = str;
        }
    }

    public boolean a(gh.p pVar, t tVar, boolean z, d.h hVar) throws ServerAuthException {
        return true;
    }

    public String getAuthMethod() {
        return Constraint.__DIGEST_AUTH;
    }

    public static class a {
        public final String a;
        public final long b;
        public final BitSet c;

        public boolean a(int i) {
            synchronized (this) {
                if (i >= this.c.size()) {
                    return true;
                }
                boolean z = this.c.get(i);
                this.c.set(i);
                return z;
            }
        }

        public a(String str, long j2, int i) {
            this.a = str;
            this.b = j2;
            this.c = new BitSet(i);
        }
    }

    public d c(gh.p pVar, t tVar, boolean z) throws ServerAuthException {
        if (!z) {
            return new mk.c(this);
        }
        hh.a aVar = (hh.a) pVar;
        hh.c cVar = (hh.c) tVar;
        String strM = aVar.m("Authorization");
        boolean z2 = true;
        try {
            if (strM != null) {
                c cVar2 = i;
                if (cVar2.f()) {
                    cVar2.i("Credentials: " + strM, new Object[0]);
                }
                m mVar = new m(strM, "=, ", true, false);
                Digest digest = new Digest(aVar.getMethod());
                String str = null;
                String str2 = null;
                while (mVar.hasMoreTokens()) {
                    String strNextToken = mVar.nextToken();
                    char cCharAt = strNextToken.length() == 1 ? strNextToken.charAt(0) : (char) 0;
                    if (cCharAt != ' ') {
                        if (cCharAt != ',') {
                            if (cCharAt == '=') {
                                str2 = str;
                            } else if (str2 != null) {
                                if ("username".equalsIgnoreCase(str2)) {
                                    digest.username = strNextToken;
                                } else if ("realm".equalsIgnoreCase(str2)) {
                                    digest.realm = strNextToken;
                                } else if ("nonce".equalsIgnoreCase(str2)) {
                                    digest.nonce = strNextToken;
                                } else if ("nc".equalsIgnoreCase(str2)) {
                                    digest.nc = strNextToken;
                                } else if ("cnonce".equalsIgnoreCase(str2)) {
                                    digest.cnonce = strNextToken;
                                } else if ("qop".equalsIgnoreCase(str2)) {
                                    digest.qop = strNextToken;
                                } else if ("uri".equalsIgnoreCase(str2)) {
                                    digest.uri = strNextToken;
                                } else if ("response".equalsIgnoreCase(str2)) {
                                    digest.response = strNextToken;
                                }
                                str2 = null;
                            }
                            str = strNextToken;
                        } else {
                            str2 = null;
                        }
                    }
                }
                int iH = h(digest, (n) aVar);
                if (iH > 0) {
                    v vVarE = e(digest.username, digest, pVar);
                    if (vVarE != null) {
                        return new l(getAuthMethod(), vVarE);
                    }
                } else if (iH == 0) {
                }
                z2 = false;
            } else {
                z2 = false;
            }
            if (mk.c.d(cVar)) {
                return d.a8;
            }
            String strG = aVar.g();
            if (strG == null) {
                strG = "/";
            }
            cVar.j("WWW-Authenticate", "Digest realm=\"" + ((e) this).a.getName() + "\", domain=\"" + strG + "\", nonce=\"" + i((n) aVar) + "\", algorithm=MD5, qop=\"auth\", stale=" + z2);
            cVar.o(401);
            return d.c8;
        } catch (IOException e) {
            throw new ServerAuthException(e);
        }
    }

    public String i(n nVar) {
        a aVar;
        do {
            byte[] bArr = new byte[24];
            this.d.nextBytes(bArr);
            aVar = new a(new String(tk.d.e(bArr)), nVar.T(), this.f);
        } while (this.g.putIfAbsent(aVar.a, aVar) != null);
        this.h.add(aVar);
        return aVar.a;
    }

    public void b(lk.a.a aVar) {
        super.b(aVar);
        String initParameter = aVar.getInitParameter("maxNonceAge");
        if (initParameter != null) {
            this.e = Long.valueOf(initParameter).longValue();
        }
    }

    public final int h(Digest digest, n nVar) {
        long jT = nVar.T() - this.e;
        a aVarPeek = this.h.peek();
        while (aVarPeek != null && aVarPeek.b < jT) {
            this.h.remove(aVarPeek);
            this.g.remove(aVarPeek.a);
            aVarPeek = this.h.peek();
        }
        try {
            a aVar = this.g.get(digest.nonce);
            if (aVar == null) {
                return 0;
            }
            long j2 = Long.parseLong(digest.nc, 16);
            if (j2 >= this.f) {
                return 0;
            }
            if (aVar.a((int) j2)) {
                return -1;
            }
            return 1;
        } catch (Exception e) {
            i.h(e);
            return -1;
        }
    }
}
