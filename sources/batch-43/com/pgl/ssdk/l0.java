package com.pgl.ssdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URL;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class l0 {
    public static String a;
    private Context c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f90d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f91e;
    private byte[] f;
    private HttpURLConnection b = null;
    private int g = -1;
    private byte[] h = null;
    private int i = 10000;
    private int j = 0;
    private int k = 2;
    private boolean l = true;
    private Runnable m = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (l0.this.c() || l0.this.j >= l0.this.k) {
                return;
            }
            l0.c(l0.this);
            q0.a(this);
        }
    }

    public static /* synthetic */ int c(l0 l0Var) {
        int i = l0Var.j;
        l0Var.j = i + 1;
        return i;
    }

    public abstract String a();

    public abstract void a(int i, byte[] bArr);

    public static synchronized void a(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(a)) {
            a = str;
        }
    }

    private void b() {
        Object obj;
        if (this.b == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(a)) {
                jSONObject.put("ipv6", a);
            }
            if (!TextUtils.isEmpty(com.pgl.ssdk.ces.b.f())) {
                jSONObject.put("gaid", com.pgl.ssdk.ces.b.f());
            }
            jSONObject.put("region", m0.a());
            Pair<Integer, String> pairA = p0.a(jSONObject.toString());
            if (pairA == null || (obj = pairA.first) == null || pairA.second == null) {
                return;
            }
            this.b.addRequestProperty("cypher", String.valueOf(obj));
            this.b.addRequestProperty("transfer-param", (String) pairA.second);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x00b6 */
    public boolean c() {
        InputStream inputStream;
        try {
            String strA = m0.a(this.c);
            if (TextUtils.isEmpty(strA)) {
                m0.b(this.c);
                HttpURLConnection httpURLConnection = this.b;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                    this.b = null;
                }
                return false;
            }
            String strConcat = strA + a();
            if (!strConcat.startsWith("https://") && !strConcat.startsWith("http://")) {
                strConcat = "https://".concat(strConcat);
            }
            URL url = new URL(strConcat);
            if (this.l) {
                this.b = (HttpURLConnection) url.openConnection(Proxy.NO_PROXY);
            } else {
                this.b = (HttpURLConnection) url.openConnection();
            }
            this.b.setConnectTimeout(this.i);
            this.b.setReadTimeout(this.i);
            a(this.f90d);
            b(this.f91e);
            byte[] bArr = this.f;
            if (bArr != null && bArr.length > 0) {
                this.b.setDoOutput(true);
                OutputStream outputStream = this.b.getOutputStream();
                outputStream.write(this.f);
                outputStream.flush();
                outputStream.close();
            }
            this.b.connect();
            try {
                this.g = this.b.getResponseCode();
                inputStream = this.b.getInputStream();
                try {
                    this.h = a(inputStream);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (Throwable unused) {
                    if (inputStream != null) {
                        inputStream.close();
                    }
                }
            } catch (Throwable unused2) {
                inputStream = null;
            }
            a(this.g, this.h);
            HttpURLConnection httpURLConnection2 = this.b;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
                this.b = null;
            }
            return true;
        } catch (Throwable unused3) {
            HttpURLConnection httpURLConnection3 = this.b;
            if (httpURLConnection3 != null) {
                httpURLConnection3.disconnect();
                this.b = null;
            }
            m0.b(this.c);
            return false;
        }
    }

    public l0(Context context) {
        this.c = context;
    }

    private void a(int i) throws ProtocolException {
        String str;
        if (i == 1) {
            str = "POST";
        } else if (i == 3) {
            str = "PUT";
        } else if (i == 4) {
            str = "DELETE";
        } else if (i != 5) {
            str = i != 6 ? "GET" : "TRACE";
        } else {
            str = "HEAD";
        }
        this.b.setRequestMethod(str);
    }

    private byte[] a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr, 0, 1024);
            if (i > 0) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    public void a(int i, int i2, byte[] bArr) {
        b(i, i2, bArr);
        q0.a(this.m);
    }

    private void b(int i) {
        String str;
        if (i != 1) {
            str = i != 2 ? "" : "application/octet-stream";
        } else {
            str = "application/json; charset=utf-8";
        }
        if (!str.isEmpty()) {
            this.b.addRequestProperty("Content-Type", str);
        }
        String strB = m0.b();
        if (strB != null) {
            this.b.addRequestProperty("x-pangle-target-idc", strB);
        }
        b();
        try {
            String language = Locale.getDefault().getLanguage();
            if (language.equalsIgnoreCase("zh")) {
                this.b.addRequestProperty("Accept-Language", Locale.getDefault().toString() + "," + language + ";q=0.9");
                return;
            }
            this.b.addRequestProperty("Accept-Language", Locale.getDefault().toString() + "," + language + ";q=0.9,en-US;q=0.6,en;q=0.4");
        } catch (Throwable unused) {
        }
    }

    private void b(int i, int i2, byte[] bArr) {
        this.f90d = i;
        this.f91e = i2;
        this.f = bArr;
    }
}
