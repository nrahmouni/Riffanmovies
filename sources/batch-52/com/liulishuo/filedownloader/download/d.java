package com.liulishuo.filedownloader.download;

import android.os.SystemClock;
import com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.liulishuo.filedownloader.exception.FileDownloadNetworkPolicyException;
import java.io.IOException;
import java.io.InputStream;
import t7.f;

/* JADX INFO: compiled from: FetchDataTask.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class d {
    public final m7.c a;
    public final int b;
    public final int c;
    public final c d;
    public final k7.b e;
    public final boolean f;
    public final long g;
    public final long h;
    public final long i;
    public final String j;
    public long k;
    public s7.a l;
    public volatile boolean m;
    public final l7.a n;
    public volatile long o;
    public volatile long p;

    /* JADX INFO: compiled from: FetchDataTask.java */
    public static class b {
        public c a;
        public k7.b b;
        public com.liulishuo.filedownloader.download.b c;
        public m7.c d;
        public String e;
        public Boolean f;
        public Integer g;
        public Integer h;

        public d a() throws IllegalArgumentException {
            k7.b bVar;
            com.liulishuo.filedownloader.download.b bVar2;
            Integer num;
            if (this.f == null || (bVar = this.b) == null || (bVar2 = this.c) == null || this.d == null || this.e == null || (num = this.h) == null || this.g == null) {
                throw new IllegalArgumentException();
            }
            return new d(bVar, bVar2, this.a, num.intValue(), this.g.intValue(), this.f.booleanValue(), this.d, this.e);
        }

        public b b(m7.c cVar) {
            this.d = cVar;
            return this;
        }

        public b c(k7.b bVar) {
            this.b = bVar;
            return this;
        }

        public b e(com.liulishuo.filedownloader.download.b bVar) {
            this.c = bVar;
            return this;
        }

        public b g(c cVar) {
            this.a = cVar;
            return this;
        }

        public b h(String str) {
            this.e = str;
            return this;
        }

        public b d(int i) {
            this.g = Integer.valueOf(i);
            return this;
        }

        public b f(int i) {
            this.h = Integer.valueOf(i);
            return this;
        }

        public b i(boolean z) {
            this.f = Boolean.valueOf(z);
            return this;
        }
    }

    public void b() {
        this.m = true;
    }

    public d(k7.b bVar, com.liulishuo.filedownloader.download.b bVar2, c cVar, int i, int i2, boolean z, m7.c cVar2, String str) {
        this.o = 0L;
        this.p = 0L;
        this.a = cVar2;
        this.j = str;
        this.e = bVar;
        this.f = z;
        this.d = cVar;
        this.c = i2;
        this.b = i;
        this.n = m7.a.j().f();
        this.g = bVar2.a;
        this.h = bVar2.c;
        this.k = bVar2.b;
        this.i = bVar2.d;
    }

    public void c() throws Throwable {
        Throwable th;
        s7.a aVarC;
        if (this.m) {
            return;
        }
        long jH = f.h(this.c, this.e);
        if (jH == -1) {
            jH = f.i(this.e);
        }
        char c = 1;
        int i = 0;
        if (jH == 0) {
            throw new FileDownloadGiveUpRetryException(f.o("there isn't any content need to download on %d-%d with the content-length is 0", new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.c)}));
        }
        long j = this.i;
        if (j > 0 && jH != j) {
            throw new FileDownloadGiveUpRetryException(f.o("require %s with contentLength(%d), but the backend response contentLength is %d on downloadId[%d]-connectionIndex[%d], please ask your backend dev to fix such problem.", new Object[]{this.h == -1 ? f.o("range[%d-)", new Object[]{Long.valueOf(this.k)}) : f.o("range[%d-%d)", new Object[]{Long.valueOf(this.k), Long.valueOf(this.h)}), Long.valueOf(this.i), Long.valueOf(jH), Integer.valueOf(this.b), Integer.valueOf(this.c)}));
        }
        long j2 = this.k;
        InputStream inputStreamB = null;
        try {
            boolean zM = m7.a.j().m();
            if (this.d != null && !zM) {
                throw new IllegalAccessException("can't using multi-download when the output stream can't support seek");
            }
            aVarC = f.c(this.j);
            try {
                this.l = aVarC;
                if (zM) {
                    aVarC.seek(this.k);
                }
                if (t7.d.a) {
                    t7.d.a(this, "start fetch(%d): range [%d, %d), seek to[%d]", new Object[]{Integer.valueOf(this.c), Long.valueOf(this.g), Long.valueOf(this.h), Long.valueOf(this.k)});
                }
                inputStreamB = this.e.b();
                byte[] bArr = new byte[4096];
                if (this.m) {
                    if (inputStreamB != null) {
                        try {
                            inputStreamB.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    if (aVarC != null) {
                        try {
                            d();
                        } catch (Throwable th2) {
                            try {
                                aVarC.close();
                                throw th2;
                            } catch (IOException e2) {
                                e2.printStackTrace();
                                throw th2;
                            }
                        }
                    }
                    if (aVarC != null) {
                        try {
                            aVarC.close();
                            return;
                        } catch (IOException e3) {
                            e3.printStackTrace();
                            return;
                        }
                    }
                    return;
                }
                while (true) {
                    int i2 = inputStreamB.read(bArr);
                    if (i2 == -1) {
                        try {
                            inputStreamB.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                        if (aVarC != null) {
                            try {
                                d();
                            } catch (Throwable th3) {
                                try {
                                    aVarC.close();
                                    throw th3;
                                } catch (IOException e5) {
                                    e5.printStackTrace();
                                    throw th3;
                                }
                            }
                        }
                        if (aVarC != null) {
                            try {
                                aVarC.close();
                            } catch (IOException e6) {
                                e6.printStackTrace();
                            }
                        }
                        long j3 = this.k - j2;
                        if (jH == -1 || jH == j3) {
                            this.a.c(this.d, this.g, this.h);
                            return;
                        }
                        Object[] objArr = new Object[6];
                        objArr[i] = Long.valueOf(j3);
                        objArr[c] = Long.valueOf(jH);
                        objArr[2] = Long.valueOf(this.g);
                        objArr[3] = Long.valueOf(this.h);
                        objArr[4] = Long.valueOf(this.k);
                        objArr[5] = Long.valueOf(j2);
                        throw new FileDownloadGiveUpRetryException(f.o("fetched length[%d] != content length[%d], range[%d, %d) offset[%d] fetch begin offset[%d]", objArr));
                    }
                    aVarC.write(bArr, i, i2);
                    long j4 = i2;
                    this.k += j4;
                    this.a.e(j4);
                    a();
                    if (this.m) {
                        try {
                            inputStreamB.close();
                        } catch (IOException e7) {
                            e7.printStackTrace();
                        }
                        try {
                            d();
                            try {
                                return;
                            } catch (IOException e8) {
                                return;
                            }
                        } finally {
                            try {
                                aVarC.close();
                            } catch (IOException e9) {
                                e9.printStackTrace();
                            }
                        }
                    }
                    if (this.f && f.M()) {
                        throw new FileDownloadNetworkPolicyException();
                    }
                    c = 1;
                    i = 0;
                }
            } catch (Throwable th4) {
                th = th4;
                if (inputStreamB != null) {
                    try {
                        inputStreamB.close();
                    } catch (IOException e10) {
                        e10.printStackTrace();
                    }
                }
                if (aVarC != null) {
                    try {
                        d();
                    } catch (Throwable th5) {
                        try {
                            aVarC.close();
                            throw th5;
                        } catch (IOException e11) {
                            e11.printStackTrace();
                            throw th5;
                        }
                    }
                }
                if (aVarC == null) {
                    throw th;
                }
                try {
                    aVarC.close();
                    throw th;
                } catch (IOException e12) {
                    e12.printStackTrace();
                    throw th;
                }
            }
        } catch (Throwable th6) {
            th = th6;
            aVarC = null;
        }
    }

    public final void a() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (f.L(this.k - this.o, jElapsedRealtime - this.p)) {
            d();
            this.o = this.k;
            this.p = jElapsedRealtime;
        }
    }

    public final void d() {
        boolean z;
        boolean z2;
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            this.l.flushAndSync();
            z = true;
        } catch (IOException e) {
            if (t7.d.a) {
                t7.d.a(this, "Because of the system cannot guarantee that all the buffers have been synchronized with physical media, or write to filefailed, we just not flushAndSync process to database too %s", new Object[]{e});
            }
            z = false;
        }
        if (z) {
            int i = this.c;
            if (i >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                this.n.c(this.b, i, this.k);
            } else {
                this.a.f();
            }
            if (t7.d.a) {
                t7.d.a(this, "require flushAndSync id[%d] index[%d] offset[%d], consume[%d]", new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.c), Long.valueOf(this.k), Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis)});
            }
        }
    }
}
