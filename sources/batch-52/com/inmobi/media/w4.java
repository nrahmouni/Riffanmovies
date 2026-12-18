package com.inmobi.media;

import android.graphics.Canvas;
import android.graphics.Movie;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.File;
import java.io.FileInputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class w4 implements v4 {
    public final Movie a;
    public int b;
    public long c;
    public volatile boolean d;
    public x4 e;

    @Override // com.inmobi.media.v4
    public final void a(boolean z) {
        this.d = z;
        if (!this.d) {
            this.c = SystemClock.uptimeMillis() - ((long) this.b);
        }
        x4 x4Var = this.e;
        if (x4Var != null) {
            wh.p.d(x4Var);
            x4Var.invalidate();
        }
    }

    @Override // com.inmobi.media.v4
    public final void start() {
    }

    public w4(String str) {
        wh.p.g(str, "filePath");
        File file = new File(str);
        byte[] bArr = new byte[(int) file.length()];
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            int i = fileInputStream.read(bArr);
            p9.a(fileInputStream);
            Movie movieDecodeByteArray = Movie.decodeByteArray(bArr, 0, i);
            this.a = movieDecodeByteArray;
            if (movieDecodeByteArray == null) {
                throw new IllegalStateException("Cannot decode gif byte array");
            }
        } catch (Throwable th) {
            p9.a(fileInputStream);
            throw th;
        }
    }

    @Override // com.inmobi.media.v4
    public final boolean c() {
        return !this.d;
    }

    @Override // com.inmobi.media.v4
    public final int d() {
        Movie movie = this.a;
        if (movie != null) {
            return movie.width();
        }
        return 0;
    }

    public final void e() {
        new Handler(Looper.getMainLooper()).post(new z6.a7(this));
    }

    @Override // com.inmobi.media.v4
    public final void b() {
        int iDuration;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.c == 0) {
            this.c = jUptimeMillis;
        }
        Movie movie = this.a;
        if (movie != null) {
            iDuration = movie.duration();
        } else {
            iDuration = 0;
        }
        if (iDuration == 0) {
            iDuration = 1000;
        }
        int i = (int) ((jUptimeMillis - this.c) % ((long) iDuration));
        this.b = i;
        Movie movie2 = this.a;
        if (movie2 != null) {
            movie2.setTime(i);
        }
    }

    @Override // com.inmobi.media.v4
    public final int a() {
        Movie movie = this.a;
        if (movie != null) {
            return movie.height();
        }
        return 0;
    }

    @Override // com.inmobi.media.v4
    public final void a(Canvas canvas, float f, float f2) {
        Movie movie = this.a;
        if (movie != null) {
            movie.draw(canvas, f, f2);
        }
        Movie movie2 = this.a;
        if (this.b + 20 >= (movie2 != null ? movie2.duration() : 0)) {
            e();
        }
    }

    public static final void a(w4 w4Var) {
        wh.p.g(w4Var, "this$0");
        w4Var.b = 0;
        w4Var.a(false);
    }

    @Override // com.inmobi.media.v4
    public final void a(x4 x4Var) {
        this.e = x4Var;
    }
}
