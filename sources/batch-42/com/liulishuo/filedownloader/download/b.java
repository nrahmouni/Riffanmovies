package com.liulishuo.filedownloader.download;

import java.net.ProtocolException;
import t7.e;
import t7.f;

/* JADX INFO: compiled from: ConnectionProfile.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class b {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final boolean f;

    /* JADX INFO: renamed from: com.liulishuo.filedownloader.download.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConnectionProfile.java */
    public static class C0014b {
        public static b a(long j) {
            return new b(0L, 0L, -1L, j);
        }

        public static b b(long j, long j2, long j3, long j4) {
            return new b(j, j2, j3, j4);
        }

        public static b c(long j, long j2, long j3) {
            return new b(j, j2, -1L, j3);
        }

        public static b d() {
            return new b();
        }

        public static b e() {
            return new b(0L, 0L, 0L, 0L, true);
        }
    }

    public String toString() {
        return f.o("range[%d, %d) current offset[%d]", new Object[]{Long.valueOf(this.a), Long.valueOf(this.c), Long.valueOf(this.b)});
    }

    public void a(k7.b bVar) throws ProtocolException {
        if (this.e) {
            return;
        }
        if (this.f && e.a().h) {
            bVar.h("HEAD");
        }
        bVar.c("Range", this.c == -1 ? f.o("bytes=%d-", new Object[]{Long.valueOf(this.b)}) : f.o("bytes=%d-%d", new Object[]{Long.valueOf(this.b), Long.valueOf(this.c)}));
    }

    public b() {
        this.a = 0L;
        this.b = 0L;
        this.c = 0L;
        this.d = 0L;
        this.e = false;
        this.f = true;
    }

    public b(long j, long j2, long j3, long j4) {
        this(j, j2, j3, j4, false);
    }

    public b(long j, long j2, long j3, long j4, boolean z) {
        if ((j == 0 && j3 == 0) || !z) {
            this.a = j;
            this.b = j2;
            this.c = j3;
            this.d = j4;
            this.e = z;
            this.f = false;
            return;
        }
        throw new IllegalArgumentException();
    }
}
