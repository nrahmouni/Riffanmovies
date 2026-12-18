package com.safedk.android.internal;

import android.support.annotation.NonNull;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class g extends OutputStream implements c {
    private static final String a = "SafeDKOutputStream";
    private String b;
    private OutputStream c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f29d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ByteArrayOutputStream f30e = new ByteArrayOutputStream();
    private c f = this;

    public g(String str, String str2, OutputStream outputStream) {
        this.b = str;
        this.f29d = str2;
        this.c = outputStream;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        this.c.write(i);
        if (i >= 0) {
            try {
                this.f30e.write(i);
            } catch (Throwable th) {
                try {
                    Logger.e(a, th.getMessage());
                } catch (Throwable th2) {
                }
            }
        }
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] b) throws IOException {
        this.c.write(b);
        a(b, 0, b.length);
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] b, int off, int len) throws IOException {
        this.c.write(b, off, len);
        a(b, off, len);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.c.close();
        String string = this.f30e.toString();
        Logger.d(a, "closing output stream");
        this.f.a(this.b, this.f29d, string);
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.c.flush();
    }

    private void a(byte[] bArr, int i, int i2) {
        if (i2 > 0) {
            try {
                this.f30e.write(bArr, i, i2);
            } catch (Throwable th) {
                try {
                    Logger.e(a, th.getMessage());
                } catch (Throwable th2) {
                }
            }
        }
    }

    public void a(c cVar) {
        this.f = cVar;
    }

    @Override // com.safedk.android.internal.c
    public void a(String str, String str2, String str3) {
        Logger.d(a, "onStreamClose " + this + " sdkPackageName: " + str);
        CreativeInfoManager.c(str, str2, str3);
    }
}
