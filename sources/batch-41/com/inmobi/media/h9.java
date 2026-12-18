package com.inmobi.media;

import com.safedk.android.internal.partials.InMobiNetworkBridge;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class h9 {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: Code duplicated, block: B:82:0x0188 */
    /* JADX WARN: Code duplicated, block: B:85:0x018f */
    /* JADX WARN: Code duplicated, block: B:89:0x0196 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.net.HttpURLConnection] */
    public static qb a(mb mbVar, vh.p pVar) {
        Throwable th;
        SocketTimeoutException e;
        HttpURLConnection httpURLConnectionA;
        Error e2;
        OutOfMemoryError e3;
        Exception e4;
        IOException e5;
        qb qbVar;
        boolean z;
        qb qbVarA;
        boolean z2;
        c4 c4VarA;
        int i;
        lb lbVar;
        wh.p.g(mbVar, "request");
        String str = "REQUEST START, Attempt:" + (mbVar.m + 1) + ", Time:" + System.currentTimeMillis();
        wh.p.g(mbVar, "<this>");
        wh.p.g(str, "msg");
        mbVar.toString();
        c4 c4VarA2 = p9.a(false);
        ?? r5 = 0;
        try {
            if (c4VarA2 != null) {
                qbVarA = new qb();
                qbVarA.a = new i9(c4VarA2, "Network not reachable currently. Please try again.");
            } else {
                try {
                    httpURLConnectionA = a(mbVar, j9.a(mbVar.a, mbVar.d));
                    try {
                        httpURLConnectionA.setInstanceFollowRedirects(mbVar.g);
                        if (mbVar.b == jb.POST) {
                            a(mbVar.e, httpURLConnectionA, j9.a(mbVar));
                        }
                        qbVarA = a(mbVar, httpURLConnectionA);
                        p9.a(httpURLConnectionA);
                        z2 = false;
                    } catch (IOException e6) {
                        e5 = e6;
                        qbVar = new qb();
                        qbVar.a = new i9(c4.f, e5.getLocalizedMessage());
                        p9.a(httpURLConnectionA);
                        z = true;
                        qbVarA = qbVar;
                        z2 = z;
                    } catch (OutOfMemoryError e7) {
                        e3 = e7;
                        qbVar = new qb();
                        qbVar.a = new i9(c4.g, e3.getLocalizedMessage());
                        p9.a(httpURLConnectionA);
                        z = false;
                        qbVarA = qbVar;
                        z2 = z;
                    } catch (Error e8) {
                        e2 = e8;
                        qbVar = new qb();
                        qbVar.a = new i9(c4.e, e2.getLocalizedMessage());
                        p9.a(httpURLConnectionA);
                        z = false;
                        qbVarA = qbVar;
                        z2 = z;
                    } catch (SocketTimeoutException e9) {
                        e = e9;
                        qbVar = new qb();
                        qbVar.a = new i9(c4.z, e.getLocalizedMessage());
                        p9.a(httpURLConnectionA);
                        z = false;
                        qbVarA = qbVar;
                        z2 = z;
                    } catch (Exception e10) {
                        e4 = e10;
                        qbVar = new qb();
                        qbVar.a = new i9(c4.e, e4.getLocalizedMessage());
                        p9.a(httpURLConnectionA);
                        z = false;
                        qbVarA = qbVar;
                        z2 = z;
                    }
                } catch (IOException e11) {
                    e5 = e11;
                    httpURLConnectionA = null;
                } catch (Exception e12) {
                    e4 = e12;
                    httpURLConnectionA = null;
                } catch (OutOfMemoryError e13) {
                    e3 = e13;
                    httpURLConnectionA = null;
                } catch (Error e14) {
                    e2 = e14;
                    httpURLConnectionA = null;
                } catch (SocketTimeoutException e15) {
                    e = e15;
                    httpURLConnectionA = null;
                } catch (Throwable th2) {
                    th = th2;
                    p9.a((HttpURLConnection) r5);
                    throw th;
                }
                if (z2) {
                    try {
                        if (p9.a && (c4VarA = p9.a(true)) != null) {
                            qbVarA.a = new i9(c4VarA, "Network request failed because of internet. Please try again");
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            wh.p.g(mbVar, "<this>");
            wh.p.g("RESPONSE RECEIVED", "msg");
            wh.p.g(qbVarA, "response");
            mbVar.toString();
            qbVarA.toString();
            Integer num = qbVarA.d;
            if (num != null && num.intValue() == 200) {
                return qbVarA;
            }
            Integer num2 = qbVarA.d;
            if ((num2 != null && num2.intValue() == 401) || (num2 != null && num2.intValue() == 403)) {
                i = mbVar.m;
                lbVar = mbVar.h;
                if (lbVar == null || i >= lbVar.a) {
                    return qbVarA;
                }
                if (pVar != null) {
                    pVar.invoke(mbVar, Long.valueOf((long) (Math.pow(1.0d, i) * ((double) lbVar.b))));
                }
                mbVar.m++;
                qbVarA.a = new i9(c4.m, "Retry Attempted");
            } else {
                ci.g gVar = new ci.g(500, 599);
                if (num2 != null && gVar.j(num2.intValue())) {
                    i = mbVar.m;
                    lbVar = mbVar.h;
                    if (lbVar == null) {
                        if (pVar != null) {
                            pVar.invoke(mbVar, Long.valueOf((long) (Math.pow(1.0d, i) * ((double) lbVar.b))));
                        }
                        mbVar.m++;
                        qbVarA.a = new i9(c4.m, "Retry Attempted");
                    }
                    return qbVarA;
                }
                i9 i9Var = qbVarA.a;
                if ((i9Var != null ? i9Var.a : null) == c4.z) {
                    i = mbVar.m;
                    lbVar = mbVar.h;
                    if (lbVar == null) {
                        if (pVar != null) {
                            pVar.invoke(mbVar, Long.valueOf((long) (Math.pow(1.0d, i) * ((double) lbVar.b))));
                        }
                        mbVar.m++;
                        qbVarA.a = new i9(c4.m, "Retry Attempted");
                    }
                    return qbVarA;
                }
                List listK = jh.s.k(new c4[]{c4.f, c4.x, c4.y, c4.v});
                i9 i9Var2 = qbVarA.a;
                if (jh.b0.L(listK, i9Var2 != null ? i9Var2.a : null)) {
                    i = mbVar.m;
                    lbVar = mbVar.h;
                    if (lbVar == null) {
                        if (pVar != null) {
                            pVar.invoke(mbVar, Long.valueOf((long) (Math.pow(1.0d, i) * ((double) lbVar.b))));
                        }
                        mbVar.m++;
                        qbVarA.a = new i9(c4.m, "Retry Attempted");
                    }
                    return qbVarA;
                }
            }
            return qbVarA;
        } catch (Throwable th3) {
            th = th3;
            r5 = c4VarA2;
        }
    }

    static {
        wh.p.f(h9.class.getSimpleName(), "getSimpleName(...)");
    }

    public static HttpURLConnection a(mb mbVar, String str) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
        wh.p.e(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setConnectTimeout(mbVar.i);
        httpURLConnection.setReadTimeout(mbVar.j);
        httpURLConnection.setUseCaches(false);
        HashMap map = mbVar.c;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
        }
        httpURLConnection.setRequestMethod(mbVar.b.name());
        if (jb.GET != mbVar.b) {
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
        }
        return httpURLConnection;
    }

    public static void a(String str, HttpURLConnection httpURLConnection, boolean z) {
        OutputStream bufferedOutputStream;
        OutputStream outputStream = null;
        try {
            if (z) {
                bufferedOutputStream = new GZIPOutputStream(InMobiNetworkBridge.urlConnectionGetOutputStream(httpURLConnection), 4096);
            } else {
                bufferedOutputStream = new BufferedOutputStream(InMobiNetworkBridge.urlConnectionGetOutputStream(httpURLConnection));
            }
            outputStream = bufferedOutputStream;
            byte[] bytes = str.getBytes(fi.c.b);
            wh.p.f(bytes, "this as java.lang.String).getBytes(charset)");
            outputStream.write(bytes);
            outputStream.flush();
            p9.a(outputStream);
        } catch (Throwable th) {
            p9.a(outputStream);
            throw th;
        }
    }

    public static qb a(mb mbVar, HttpURLConnection httpURLConnection) {
        c4 c4Var;
        qb qbVar = new qb();
        int iHttpUrlConnectionGetResponseCode = InMobiNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
        qbVar.d = Integer.valueOf(iHttpUrlConnectionGetResponseCode);
        qbVar.b = httpURLConnection.getHeaderFields();
        qbVar.e = httpURLConnection.getContentLength();
        if (mbVar.k) {
            return qbVar;
        }
        if (iHttpUrlConnectionGetResponseCode == 200) {
            InputStream inputStreamUrlConnectionGetInputStream = InMobiNetworkBridge.urlConnectionGetInputStream(httpURLConnection);
            wh.p.f(inputStreamUrlConnectionGetInputStream, "getInputStream(...)");
            a(qbVar, inputStreamUrlConnectionGetInputStream);
        } else {
            c4.b.getClass();
            if (400 <= iHttpUrlConnectionGetResponseCode && 500 > iHttpUrlConnectionGetResponseCode) {
                c4Var = c4.i;
            } else if (200 < iHttpUrlConnectionGetResponseCode && 300 > iHttpUrlConnectionGetResponseCode) {
                c4Var = c4.k;
            } else {
                c4Var = (c4) c4.c.get(iHttpUrlConnectionGetResponseCode);
                if (c4Var == null) {
                    c4Var = c4.e;
                }
            }
            if (c4Var == c4.i) {
                InputStream errorStream = httpURLConnection.getErrorStream();
                wh.p.f(errorStream, "getErrorStream(...)");
                a(qbVar, errorStream);
                String string = null;
                try {
                    JSONObject jSONObject = new JSONObject(j9.a(qbVar.c));
                    if (jSONObject.has("errorMessage")) {
                        string = jSONObject.getString("errorMessage");
                    }
                } catch (JSONException unused) {
                }
                qbVar.a = new i9(c4Var, string);
            } else {
                qbVar.a = new i9(c4Var, "HTTP:" + iHttpUrlConnectionGetResponseCode);
            }
        }
        return qbVar;
    }

    public static void a(qb qbVar, InputStream inputStream) {
        byte[] bArrA = p9.a(inputStream);
        p9.a((Closeable) inputStream);
        if (bArrA != null) {
            if (!(bArrA.length == 0)) {
                wh.p.g(qbVar, "<this>");
                Map map = qbVar.b;
                List list = map != null ? (List) map.get("Content-Encoding") : null;
                if (wh.p.b(list != null ? (String) list.get(0) : null, "gzip") && (bArrA = p9.a(bArrA)) == null) {
                    qbVar.a = new i9(c4.h, "Failed to uncompress gzip response");
                }
                if (bArrA != null) {
                    qbVar.c = bArrA;
                }
            }
        }
    }
}
