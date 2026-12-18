package com.safedk.android.internal;

import android.support.annotation.NonNull;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.NetworkBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.k;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class f extends InputStream {
    private static final String a = "SafeDKInputStream";
    private final boolean b;
    private final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f26d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InputStream f27e;
    private Map<String, List<String>> i;
    private HttpURLConnection k;
    private boolean g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f28h = 0;
    private ByteArrayOutputStream j = new ByteArrayOutputStream();
    private final long f = System.currentTimeMillis();

    public f(String str, String str2, InputStream inputStream, Map<String, List<String>> map, boolean z) {
        this.c = str;
        this.f26d = str2;
        this.f27e = inputStream;
        this.i = map;
        this.b = z;
    }

    public void a(HttpURLConnection httpURLConnection) {
        this.k = httpURLConnection;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f27e != null) {
            int i = this.f27e.read();
            if (i >= 0) {
                try {
                    this.j.write(i);
                    return i;
                } catch (Throwable th) {
                    try {
                        Logger.e(a, th.getMessage());
                        return i;
                    } catch (Throwable th2) {
                        return i;
                    }
                }
            }
            return i;
        }
        return 0;
    }

    @Override // java.io.InputStream
    public int read(@NonNull byte[] b) throws IOException {
        if (this.f27e == null) {
            return 0;
        }
        int i = this.f27e.read(b);
        a(b, 0, i);
        return i;
    }

    @Override // java.io.InputStream
    public int read(@NonNull byte[] b, int off, int len) throws IOException {
        if (this.f27e == null) {
            return 0;
        }
        int i = this.f27e.read(b, off, len);
        a(b, off, i);
        return i;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        if (this.f27e != null) {
            return this.f27e.available();
        }
        return 0;
    }

    @Override // java.io.InputStream
    public long skip(long n) throws IOException {
        if (this.f27e != null) {
            return this.f27e.skip(n);
        }
        return 0L;
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        if (this.f27e != null) {
            this.f27e.reset();
        }
    }

    private int a(ByteArrayOutputStream byteArrayOutputStream) {
        if (byteArrayOutputStream != null) {
            return byteArrayOutputStream.size();
        }
        return 0;
    }

    private void b() {
        int i;
        do {
            try {
                i = this.f27e.read();
                if (i > 0) {
                    this.j.write(i);
                }
            } catch (Exception e2) {
                Logger.d(a, "read all before close - exception= " + e2);
                return;
            }
        } while (i > 0);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            if (this.f27e != null) {
                b();
                int iA = a(this.j);
                int iC = c(this.i);
                if (iC == iA) {
                    Logger.d(a, "closing the stream, " + this + ", with amount read: " + iA);
                    this.f27e.close();
                } else if (iC > -1) {
                    Logger.d(a, "Attempt to close the stream, " + this + ", before reading all of it has been made! amount read: " + iA + ", content size: " + iC + " sdk: " + this.c);
                }
            }
        } catch (Throwable th) {
            Logger.d(a, "Exception closing input stream : " + th.getMessage(), th);
        } finally {
            a("sc");
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        if (this.f27e != null) {
            return this.f27e.markSupported();
        }
        return false;
    }

    public void a() {
        if (!this.g) {
            a("cd");
        }
    }

    private void a(byte[] bArr, int i, int i2) {
        try {
            Logger.d(a, "handle stream read started. " + this + ", off=" + i + ", res=" + i2);
            if (i2 > 0 && this.j != null) {
                this.j.write(bArr, i, i2);
            }
            if (b(this.i) && i2 == -1) {
                a("sr-lc");
            }
            if (this.b && this.j != null) {
                int iC = c(this.i);
                int size = this.j.size();
                if (iC > -1) {
                    Logger.d(a, "handle stream read, " + this + ", header content size: " + iC + ", current buffer size: " + size);
                    if (iC == size) {
                        Logger.d(a, "handle stream read, " + this + ", header content size == current buffer size, calling handleClose");
                        a("sr-cs");
                    }
                } else if (a(this.i)) {
                    Logger.d(a, "handle stream read, " + this + ", header content size is -1, read bytes: " + i2 + ", previous: " + this.f28h);
                    if (i2 < this.f28h) {
                        Logger.d(a, "handle stream read, " + this + ", read bytes < previous read bytes, calling handleClose");
                        a("sr-rb");
                    }
                }
                this.f28h = i2;
            }
        } catch (Throwable th) {
            try {
                Logger.e(a, th.getMessage(), th);
            } catch (Throwable th2) {
            }
        }
    }

    public void a(String str) {
        String string;
        try {
            if (!b(this.i) && this.j != null && this.j.size() == 0) {
                Logger.d(a, "handle close, " + this + ", streamData.size()=0, exiting.");
                return;
            }
            if (this.g) {
                Logger.d(a, "handle close, " + this + ", already closed, exiting.");
                return;
            }
            this.g = true;
            com.safedk.android.analytics.brandsafety.creatives.a aVarI = CreativeInfoManager.i(this.c);
            boolean zB = aVarI != null ? aVarI.b(AdNetworkConfiguration.SUPPORTS_GZIP_CONTENT) : false;
            Logger.d(a, "handle close, " + this + ", sdk " + this.c + " configuration item SUPPORTS_GZIP_CONTENT is " + zB);
            if (zB && a(this.i)) {
                Logger.d(a, "handle close, " + this + ", gzip content detected");
                string = com.safedk.android.utils.c.a(this.j.toByteArray());
                k.b(a, "handle close, gzipped content (" + (string != null ? string.length() : 0) + ") is " + string);
                if (string == null) {
                    Logger.d(a, "handle close, " + this + ", failed to unzip content, exiting");
                    this.g = false;
                    return;
                }
            } else {
                string = this.j.toString();
            }
            boolean z = string == null || string.length() == 0;
            if (!this.c.equals(com.safedk.android.utils.g.p) || !z) {
                String str2 = this.f + ";" + str + ";" + (System.currentTimeMillis() - this.f);
                Logger.d(a, "handle close, " + this + ", calling onAdFetched, content size is " + string.length() + ", stream close data: (" + str2 + ")");
                CreativeInfoManager.a(this.c, this.f26d, string, this.i, str2);
            } else {
                Logger.d(a, "handle close, " + this + ", Fyber url with empty body, skipping");
            }
            this.j = null;
            this.i = null;
            if (this.k != null) {
                NetworkBridge.disposeOfConnectionToStreamMapping(this.k);
            }
        } catch (Throwable th) {
            try {
                Logger.e(a, th.getMessage());
            } catch (Throwable th2) {
            }
        }
    }

    private static boolean a(Map<String, List<String>> map) {
        if (map == null) {
            return false;
        }
        List<String> list = map.get("Content-Encoding");
        Logger.d(a, "get response content encoding: " + list);
        return list != null && list.contains("gzip");
    }

    private static boolean b(Map<String, List<String>> map) {
        if (map == null) {
            return false;
        }
        List<String> list = map.get("Transfer-Encoding");
        Logger.d(a, "get response transfer encoding: " + list);
        return list != null && list.contains("chunked");
    }

    private static int c(Map<String, List<String>> map) {
        if (map != null) {
            Logger.d(a, "get header content size, headers: " + map);
            List<String> list = map.get("Content-Length");
            Logger.d(a, "get header content size: " + list);
            if (list != null) {
                return Integer.parseInt(list.get(0));
            }
        }
        return -1;
    }
}
