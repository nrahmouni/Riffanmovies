package com.ironsource;

import android.net.Uri;
import android.util.Log;
import android.util.Pair;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class vg {
    private static final String a = "POST";
    private static final String b = "GET";
    private static final String c = "ISHttpService";

    public static class a {
        private static final int h = 15000;
        private static final int i = 15000;
        private static final String j = "UTF-8";
        public final String a;
        public final String b;
        public final String c;
        public final int d;
        public final int e;
        public final String f;
        public ArrayList<Pair<String, String>> g;

        /* JADX INFO: renamed from: com.ironsource.vg$a$a, reason: collision with other inner class name */
        public static class C0010a {
            public String b;
            public String d;
            public List<Pair<String, String>> a = new ArrayList();
            public String c = vg.a;
            public int e = 15000;
            public int f = 15000;
            public String g = "UTF-8";

            public C0010a a(int i) {
                this.e = i;
                return this;
            }

            public C0010a a(Pair<String, String> pair) {
                this.a.add(pair);
                return this;
            }

            public C0010a a(String str) {
                this.d = str;
                return this;
            }

            public C0010a a(List<Pair<String, String>> list) {
                this.a.addAll(list);
                return this;
            }

            public a a() {
                return new a(this);
            }

            public C0010a b(int i) {
                this.f = i;
                return this;
            }

            public C0010a b(String str) {
                this.g = str;
                return this;
            }

            public C0010a c(String str) {
                this.b = str;
                return this;
            }

            public C0010a d(String str) {
                this.c = str;
                return this;
            }
        }

        public a(C0010a c0010a) {
            this.a = c0010a.b;
            this.b = c0010a.c;
            this.c = c0010a.d;
            this.g = new ArrayList<>(c0010a.a);
            this.d = c0010a.e;
            this.e = c0010a.f;
            this.f = c0010a.g;
        }

        public boolean a() {
            return vg.a.equals(this.b);
        }
    }

    public static jq a(String str, String str2, List<Pair<String, String>> list) throws Exception {
        Uri uriBuild = Uri.parse(str).buildUpon().encodedQuery(str2).build();
        a.C0010a c0010a = new a.C0010a();
        c0010a.c(uriBuild.toString()).a(str2).d(b).a(list);
        return b(c0010a.a());
    }

    private static HttpURLConnection a(a aVar) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(aVar.a).openConnection();
        httpURLConnection.setConnectTimeout(aVar.d);
        httpURLConnection.setReadTimeout(aVar.e);
        httpURLConnection.setRequestMethod(aVar.b);
        return httpURLConnection;
    }

    private static void a(HttpURLConnection httpURLConnection, a aVar) throws Exception {
        if (aVar.a()) {
            byte[] bytes = aVar.c.getBytes(aVar.f);
            httpURLConnection.setRequestProperty("Content-Length", Integer.toString(bytes.length));
            a(httpURLConnection, bytes);
        }
    }

    private static void a(HttpURLConnection httpURLConnection, List<Pair<String, String>> list) throws ProtocolException {
        for (Pair<String, String> pair : list) {
            httpURLConnection.setRequestProperty((String) pair.first, (String) pair.second);
        }
    }

    private static void a(HttpURLConnection httpURLConnection, byte[] bArr) throws Exception {
        httpURLConnection.setDoOutput(true);
        DataOutputStream dataOutputStream = new DataOutputStream(IronSourceNetworkBridge.urlConnectionGetOutputStream(httpURLConnection));
        try {
            dataOutputStream.write(bArr);
            dataOutputStream.flush();
        } finally {
            dataOutputStream.close();
        }
    }

    private static boolean a(String str, String str2) {
        return (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) ? false : true;
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00a0: MOVE (r8 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:42:0x00a0 */
    public static jq b(a aVar) throws Exception {
        Throwable th;
        HttpURLConnection httpURLConnectionA;
        IOException e;
        InputStream inputStream;
        Throwable e2;
        InputStream inputStream2;
        if (!a(aVar.a, aVar.c)) {
            throw new InvalidParameterException("not valid params");
        }
        jq jqVar = new jq();
        InputStream inputStreamUrlConnectionGetInputStream = null;
        inputStreamUrlConnectionGetInputStream = null;
        inputStreamUrlConnectionGetInputStream = null;
        inputStreamUrlConnectionGetInputStream = null;
        inputStreamUrlConnectionGetInputStream = null;
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                httpURLConnectionA = a(aVar);
                try {
                    a(httpURLConnectionA, aVar.g);
                    a(httpURLConnectionA, aVar);
                    inputStreamUrlConnectionGetInputStream = IronSourceNetworkBridge.urlConnectionGetInputStream(httpURLConnectionA);
                    jqVar.a = IronSourceNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnectionA);
                    if (inputStreamUrlConnectionGetInputStream != null) {
                        jqVar.b = qv.a(inputStreamUrlConnectionGetInputStream);
                    }
                    if (inputStreamUrlConnectionGetInputStream != null) {
                        inputStreamUrlConnectionGetInputStream.close();
                    }
                } catch (InterruptedIOException e3) {
                    e2 = e3;
                    Log.d(c, "Failed post to " + aVar.a + " exception: " + e2.getMessage());
                    throw e2;
                } catch (SSLException e4) {
                    e2 = e4;
                    Log.d(c, "Failed post to " + aVar.a + " exception: " + e2.getMessage());
                    throw e2;
                } catch (IOException e5) {
                    e = e5;
                    inputStream = inputStreamUrlConnectionGetInputStream;
                    httpURLConnection = httpURLConnectionA;
                    n9.d().a(e);
                    if (httpURLConnection != null && httpURLConnection.getHeaderFields().isEmpty()) {
                        throw new ko(e);
                    }
                    if (httpURLConnection != null) {
                        int iHttpUrlConnectionGetResponseCode = IronSourceNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
                        jqVar.a = iHttpUrlConnectionGetResponseCode;
                        if (iHttpUrlConnectionGetResponseCode >= 400) {
                            Log.d(c, "Failed post to " + aVar.a + " StatusCode: " + jqVar.a);
                            if (inputStream != null) {
                                InputStream inputStream3 = inputStream;
                                httpURLConnectionA = httpURLConnection;
                                inputStreamUrlConnectionGetInputStream = inputStream3;
                                inputStreamUrlConnectionGetInputStream.close();
                            } else {
                                httpURLConnectionA = httpURLConnection;
                            }
                        }
                    }
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    if (inputStreamUrlConnectionGetInputStream != null) {
                        inputStreamUrlConnectionGetInputStream.close();
                    }
                    if (httpURLConnectionA != null) {
                        IronSourceNetworkBridge.httpUrlConnectionDisconnect(httpURLConnectionA);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                httpURLConnectionA = null;
                inputStreamUrlConnectionGetInputStream = inputStream2;
            }
        } catch (InterruptedIOException e6) {
            e2 = e6;
            Log.d(c, "Failed post to " + aVar.a + " exception: " + e2.getMessage());
            throw e2;
        } catch (SSLException e7) {
            e2 = e7;
            Log.d(c, "Failed post to " + aVar.a + " exception: " + e2.getMessage());
            throw e2;
        } catch (IOException e8) {
            e = e8;
            inputStream = null;
        } catch (Throwable th4) {
            th = th4;
            httpURLConnectionA = null;
        }
        IronSourceNetworkBridge.httpUrlConnectionDisconnect(httpURLConnectionA);
        return jqVar;
    }

    public static jq b(String str, String str2, List<Pair<String, String>> list) throws Exception {
        a.C0010a c0010a = new a.C0010a();
        c0010a.c(str).a(str2).d(a).a(list);
        return b(c0010a.a());
    }
}
