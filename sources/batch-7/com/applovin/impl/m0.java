package com.applovin.impl;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.util.Consumer;
import androidx.webkit.WebViewAssetLoader;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.net.MalformedURLException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class m0 {
    private static final List e = Arrays.asList("5.0/i", "4.0/ad", "1.0/mediate");
    private final com.applovin.impl.sdk.k a;
    private final com.applovin.impl.sdk.o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q3 f61c;
    private d d;

    public static class b {
        private long a;
        private long b;

        public long a() {
            return this.a;
        }

        public long b() {
            return this.b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(long j) {
            this.a = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(long j) {
            this.b = j;
        }
    }

    public class c implements Consumer {
        private final String a;
        private final com.applovin.impl.sdk.network.a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f62c;
        private final Object d;
        private final boolean e;
        private final b f;
        private final e g;

        private c(String str, com.applovin.impl.sdk.network.a aVar, String str2, Object obj, boolean z, b bVar, e eVar) {
            this.a = str;
            this.b = aVar;
            this.f62c = str2;
            this.d = obj;
            this.e = z;
            this.f = bVar;
            this.g = eVar;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void accept(q3.d dVar) {
            MalformedURLException e;
            int i;
            String str;
            long jE = dVar.e();
            Object objA = null;
            try {
                try {
                    int iC = dVar.c();
                    try {
                        if (iC <= 0) {
                            m0.this.a(this.f62c, this.a, iC, jE, (Throwable) null);
                            this.g.a(this.a, iC, null, null);
                            return;
                        }
                        if (iC >= 200 && iC < 400) {
                            b bVar = this.f;
                            if (bVar != null) {
                                bVar.a(jE);
                            }
                            m0.this.a(this.f62c, this.a, iC, jE);
                            byte[] bArrD = dVar.d();
                            if (a7.f(com.applovin.impl.sdk.k.o()) && (!this.e || i4.b(bArrD) != i4.a.V2)) {
                                String string = "";
                                if (bArrD == null) {
                                    str = "";
                                } else {
                                    str = new String(dVar.d(), Charset.forName("UTF-8"));
                                }
                                if (this.b.b() != null) {
                                    string = this.b.b().toString();
                                }
                                m0.this.a.u().a(str, this.a, string);
                            }
                            if (bArrD != null) {
                                String str2 = new String(dVar.d(), Charset.forName("UTF-8"));
                                b bVar2 = this.f;
                                if (bVar2 != null) {
                                    bVar2.b(bArrD.length);
                                    if (this.b.r()) {
                                        m0.this.d = new d(this.b.f(), bArrD.length, jE);
                                    }
                                }
                                if (this.e) {
                                    String strB = i4.b(bArrD, m0.this.a.i0(), m0.this.a);
                                    if (strB == null) {
                                        HashMap map = new HashMap(2);
                                        map.put("request", StringUtils.getHostAndPath(this.a));
                                        map.put("response", str2);
                                        m0.this.a.G().trackEvent("rdf", map);
                                    }
                                    str2 = strB;
                                }
                                try {
                                    this.g.a(this.a, m0.this.a(str2, this.d), iC);
                                    return;
                                } catch (Throwable th) {
                                    String str3 = "Unable to parse response from " + StringUtils.getHostAndPath(this.a) + " because of " + th.getClass().getName() + " : " + th.getMessage();
                                    com.applovin.impl.sdk.o unused = m0.this.b;
                                    if (com.applovin.impl.sdk.o.a()) {
                                        m0.this.b.a("ConnectionManager", str3, th);
                                    }
                                    m0.this.a.E().a("ConnectionManager", "failedToParseResponse", th, CollectionUtils.hashMap("url", StringUtils.getHostAndPath(this.a)));
                                    this.g.a(this.a, -800, str3, null);
                                    return;
                                }
                            }
                            this.g.a(this.a, this.d, iC);
                            return;
                        }
                        this.g.a(this.a, iC, null, null);
                    } catch (MalformedURLException e2) {
                        e = e2;
                        i = iC;
                        if (this.d == null) {
                            m0.this.a(this.f62c, this.a, i, jE);
                            this.g.a(this.a, this.d, -901);
                        } else {
                            m0.this.a(this.f62c, this.a, i, jE, e);
                            this.g.a(this.a, -901, e.getMessage(), null);
                        }
                    }
                } catch (Throwable th2) {
                    int iB = dVar.b();
                    try {
                        byte[] bArrF = dVar.f();
                        String str4 = new String(bArrF);
                        if (bArrF != null) {
                            if (this.e) {
                                str4 = i4.b(bArrF, m0.this.a.i0(), m0.this.a);
                            }
                            objA = m0.this.a(str4, this.d);
                        }
                    } catch (Throwable unused2) {
                    }
                    m0.this.a(this.f62c, this.a, iB, jE, th2);
                    this.g.a(this.a, iB, th2.getMessage(), objA);
                }
            } catch (MalformedURLException e3) {
                e = e3;
                i = 0;
            }
        }
    }

    public static class d {
        private final long a = System.currentTimeMillis();
        private final String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f63c;
        private final long d;

        public boolean a(Object obj) {
            return obj instanceof d;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (!dVar.a(this) || c() != dVar.c() || b() != dVar.b() || a() != dVar.a()) {
                return false;
            }
            String strD = d();
            String strD2 = dVar.d();
            return strD != null ? strD.equals(strD2) : strD2 == null;
        }

        public long a() {
            return this.d;
        }

        public long b() {
            return this.f63c;
        }

        public long c() {
            return this.a;
        }

        public String d() {
            return this.b;
        }

        public String toString() {
            return "ConnectionManager.RequestMeasurement(timestampMillis=" + c() + ", urlHostAndPathString=" + d() + ", responseSizeBytes=" + b() + ", connectionTimeMillis=" + a() + ")";
        }

        public d(String str, long j, long j2) {
            this.b = str;
            this.f63c = j;
            this.d = j2;
        }

        public int hashCode() {
            int iHashCode;
            long jC = c();
            long jB = b();
            int i = ((((int) (jC ^ (jC >>> 32))) + 59) * 59) + ((int) (jB ^ (jB >>> 32)));
            long jA = a();
            String strD = d();
            int i2 = ((i * 59) + ((int) ((jA >>> 32) ^ jA))) * 59;
            if (strD == null) {
                iHashCode = 43;
            } else {
                iHashCode = strD.hashCode();
            }
            return i2 + iHashCode;
        }
    }

    public interface e {
        void a(String str, int i, String str2, Object obj);

        void a(String str, Object obj, int i);
    }

    public m0(com.applovin.impl.sdk.k kVar) {
        this.a = kVar;
        this.b = kVar.O();
        q3 q3Var = new q3(kVar);
        this.f61c = q3Var;
        q3Var.a();
    }

    public void a(com.applovin.impl.sdk.network.a aVar, b bVar, e eVar) {
        Throwable th;
        byte[] bytes;
        byte[] bArrA;
        if (aVar != null) {
            String strF = aVar.f();
            String strH = aVar.h();
            if (strF == null) {
                throw new IllegalArgumentException("No endpoint specified");
            }
            if (strH == null) {
                throw new IllegalArgumentException("No method specified");
            }
            if (eVar != null) {
                if (!strF.toLowerCase().startsWith(WebViewAssetLoader.PathMatcher.HTTP_SCHEME)) {
                    String str = "Requested postback submission to non HTTP endpoint " + strF + "; skipping...";
                    com.applovin.impl.sdk.o.h("ConnectionManager", str);
                    eVar.a(strF, -900, str, null);
                    return;
                }
                String httpsString = StringUtils.toHttpsString(strF);
                HashMap map = new HashMap(2);
                boolean zM = aVar.m();
                i4.a aVarA = ((Boolean) this.a.a(l4.P4)).booleanValue() ? i4.a.a(((Integer) this.a.a(l4.M4)).intValue()) : aVar.e();
                long jA = a7.a(this.a);
                if ((aVar.i() != null && !aVar.i().isEmpty()) || aVar.c() > 0) {
                    Map mapI = aVar.i();
                    Boolean bool = (Boolean) this.a.a(l4.a3);
                    if (mapI != null && aVar.c() > 0) {
                        mapI.put("current_retry_attempt", String.valueOf(aVar.c()));
                    }
                    if (zM) {
                        String strA = a7.a(mapI, bool.booleanValue());
                        String strB = i4.b(strA, jA, aVarA, this.a.i0(), this.a);
                        if (StringUtils.isValidString(strA) && TextUtils.isEmpty(strB)) {
                            map.put("query", strA);
                        }
                        httpsString = StringUtils.appendQueryParameter(httpsString, "p", strB);
                    } else {
                        httpsString = StringUtils.appendQueryParameters(httpsString, mapI, bool.booleanValue());
                    }
                }
                String str2 = httpsString;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    Boolean boolEndsWith = StringUtils.endsWith(StringUtils.getHostAndPath(str2), e);
                    if (com.applovin.impl.sdk.o.a()) {
                        com.applovin.impl.sdk.o oVar = this.b;
                        StringBuilder sb = new StringBuilder();
                        sb.append("Sending ");
                        sb.append(strH);
                        sb.append(" request to id=#");
                        sb.append(str2.hashCode());
                        sb.append(" \"");
                        sb.append(boolEndsWith.booleanValue() ? str2 : StringUtils.getHostAndPath(str2));
                        sb.append("\"...");
                        oVar.d("ConnectionManager", sb.toString());
                    }
                    q3.c.a aVarA2 = new q3.c.a().a(str2).b(strH).a(aVar.g()).a(aVar.l());
                    if (aVar.b() != null) {
                        if (zM) {
                            bytes = i4.a(aVar.b().toString(), jA, aVarA, this.a.i0(), this.a);
                            if (bytes == null) {
                                map.put("body", aVar.b().toString());
                            }
                        } else {
                            bytes = aVar.b().toString().getBytes("UTF-8");
                        }
                        byte[] bArr = bytes;
                        if (!(zM && aVarA == i4.a.V2) && aVar.o() && bArr != null && bArr.length > ((Integer) this.a.a(l4.j5)).intValue()) {
                            try {
                                bArrA = a7.a(bArr);
                            } catch (Throwable th2) {
                                if (com.applovin.impl.sdk.o.a()) {
                                    this.b.a("ConnectionManager", "Failed to gzip POST body for request " + a(str2), th2);
                                }
                                this.a.E().a("ConnectionManager", "gzip", th2, CollectionUtils.hashMap("url", StringUtils.getHostAndPath(str2)));
                                bArrA = null;
                            }
                        } else {
                            bArrA = null;
                        }
                        aVarA2.a("Content-Type", "application/json; charset=utf-8");
                        if (aVar.o() && bArrA != null) {
                            aVarA2.a("Content-Encoding", "gzip");
                            aVarA2.a(bArrA);
                        } else if (bArr != null) {
                            aVarA2.a(bArr);
                        }
                    }
                    if (!map.isEmpty()) {
                        map.put("request", StringUtils.getHostAndPath(str2));
                        this.a.G().trackEvent("ref", map);
                    }
                    try {
                        this.f61c.a(aVarA2.a(new c(str2, aVar, strH, aVar.d(), zM, bVar, eVar)).a(this.a.q0().c()).a());
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        a(strH, httpsString, 0, SystemClock.elapsedRealtime() - jElapsedRealtime, th);
                        eVar.a(httpsString, 0, th.getMessage(), null);
                        return;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    a(strH, httpsString, 0, SystemClock.elapsedRealtime() - jElapsedRealtime, th);
                    eVar.a(httpsString, 0, th.getMessage(), null);
                    return;
                }
            }
            throw new IllegalArgumentException("No callback specified");
        }
        throw new IllegalArgumentException("No request specified");
    }

    public d a() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object a(String str, Object obj) {
        if (obj == null) {
            return str;
        }
        if (str != null && str.length() >= 3) {
            if (obj instanceof JSONObject) {
                return new JSONObject(str);
            }
            if (obj instanceof c8) {
                return d8.a(str, this.a);
            }
            if (obj instanceof String) {
                return str;
            }
            if (com.applovin.impl.sdk.o.a()) {
                this.b.b("ConnectionManager", "Failed to process response of type '" + obj.getClass().getName() + "'");
            }
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, int i, long j) {
        if (com.applovin.impl.sdk.o.a()) {
            this.b.d("ConnectionManager", "Successful " + str + " returned " + i + " in " + (j / 1000.0f) + " s over " + n0.g(this.a) + " to " + a(str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, int i, long j, Throwable th) {
        if (com.applovin.impl.sdk.o.a()) {
            this.b.a("ConnectionManager", "Failed " + str + " returned " + i + " in " + (j / 1000.0f) + " s over " + n0.g(this.a) + " to " + a(str2), th);
        }
    }

    private String a(String str) {
        return "#" + str.hashCode() + " \"" + StringUtils.getHostAndPath(str) + "\"";
    }
}
