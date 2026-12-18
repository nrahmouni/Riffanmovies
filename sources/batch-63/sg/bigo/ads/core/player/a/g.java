package sg.bigo.ads.core.player.a;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class g {
    public HttpURLConnection a;
    public InputStream b;
    public String c;

    public g(String str) {
        this.c = str;
    }

    public final int a(byte[] bArr) {
        Object e;
        StringBuilder sb;
        String str;
        InputStream inputStream = this.b;
        if (inputStream == null) {
            sg.bigo.ads.common.t.a.a(0, "ProxyCache", "Error reading data from " + this.c + ": connection is absent!");
            return 0;
        }
        try {
            return inputStream.read(bArr, 0, bArr.length);
        } catch (InterruptedIOException e2) {
            e = e2;
            sb = new StringBuilder("Reading source ");
            sb.append(this.c);
            str = " is interrupted, error message is : ";
            sb.append(str);
            sb.append(e.toString());
            sg.bigo.ads.common.t.a.a(0, "ProxyCache", sb.toString());
            return 0;
        } catch (IOException e3) {
            e = e3;
            sb = new StringBuilder("Error reading data from ");
            sb.append(this.c);
            str = ", error message is : ";
            sb.append(str);
            sb.append(e.toString());
            sg.bigo.ads.common.t.a.a(0, "ProxyCache", sb.toString());
            return 0;
        }
    }

    public final void a() {
        Object e;
        HttpURLConnection httpURLConnection = this.a;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException e2) {
                sg.bigo.ads.common.t.a.a(0, "ProxyCache", "Error closing connection correctly, the error message is : " + e2.toString());
            } catch (IllegalArgumentException e3) {
                e = e3;
                sg.bigo.ads.common.t.a.a(0, "ProxyCache", "connection disconnect error..., the error message is : " + e.toString());
            } catch (NullPointerException e4) {
                e = e4;
                sg.bigo.ads.common.t.a.a(0, "ProxyCache", "connection disconnect error..., the error message is : " + e.toString());
            }
        }
    }

    public final HttpURLConnection b() {
        IOException e;
        String headerField = this.c;
        HttpURLConnection httpURLConnection = null;
        int i = 0;
        while (true) {
            try {
                sg.bigo.ads.common.t.a.a(0, 3, "ProxyCache", "Open connection " + kf.b.ANONYMOUS_REGION_ID + " to " + headerField);
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(headerField).openConnection();
                if (httpURLConnection2 == null) {
                    return httpURLConnection2;
                }
                try {
                    int responseCode = httpURLConnection2.getResponseCode();
                    boolean z = responseCode == 301 || responseCode == 302 || responseCode == 303;
                    if (z) {
                        headerField = httpURLConnection2.getHeaderField("Location");
                        i++;
                        httpURLConnection2.disconnect();
                    }
                    if (i > 5) {
                        sg.bigo.ads.common.t.a.a(0, "ProxyCache", "Too many redirects: ".concat(String.valueOf(i)));
                    }
                    if (!z) {
                        return httpURLConnection2;
                    }
                    httpURLConnection = httpURLConnection2;
                } catch (IOException e2) {
                    e = e2;
                    httpURLConnection = httpURLConnection2;
                    sg.bigo.ads.common.t.a.a(0, "ProxyCache", "PingHttpUrlSource#openConnection, error message is : " + e.toString());
                    return httpURLConnection;
                }
            } catch (IOException e3) {
                e = e3;
            }
        }
    }
}
