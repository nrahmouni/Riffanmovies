package com.liulishuo.filedownloader.download;

import android.os.Process;
import com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.io.IOException;
import java.net.SocketException;
import t7.f;

/* JADX INFO: compiled from: DownloadRunnable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class c implements Runnable {
    public final com.liulishuo.filedownloader.download.a a;
    public final m7.c b;
    public final String c;
    public final boolean d;
    public d e;
    public volatile boolean f;
    public final int g;
    public final int h;

    /* JADX INFO: compiled from: DownloadRunnable.java */
    public static class b {
        public final com.liulishuo.filedownloader.download.a.b a = new com.liulishuo.filedownloader.download.a.b();
        public m7.c b;
        public String c;
        public Boolean d;
        public Integer e;

        public c a() {
            if (this.b == null || this.c == null || this.d == null || this.e == null) {
                throw new IllegalArgumentException(f.o("%s %s %B", new Object[]{this.b, this.c, this.d}));
            }
            com.liulishuo.filedownloader.download.a aVarA = this.a.a();
            return new c(aVarA.a, this.e.intValue(), aVarA, this.b, this.d.booleanValue(), this.c);
        }

        public b b(m7.c cVar) {
            this.b = cVar;
            return this;
        }

        public b c(Integer num) {
            this.e = num;
            return this;
        }

        public b d(com.liulishuo.filedownloader.download.b bVar) {
            this.a.b(bVar);
            return this;
        }

        public b e(String str) {
            this.a.d(str);
            return this;
        }

        public b f(FileDownloadHeader fileDownloadHeader) {
            this.a.e(fileDownloadHeader);
            return this;
        }

        public b g(int i) {
            this.a.c(i);
            return this;
        }

        public b h(String str) {
            this.c = str;
            return this;
        }

        public b i(String str) {
            this.a.f(str);
            return this;
        }

        public b j(boolean z) {
            this.d = Boolean.valueOf(z);
            return this;
        }
    }

    public void d() {
        this.f = true;
        d dVar = this.e;
        if (dVar != null) {
            dVar.b();
        }
    }

    public c(int i, int i2, com.liulishuo.filedownloader.download.a aVar, m7.c cVar, boolean z, String str) {
        this.g = i;
        this.h = i2;
        this.f = false;
        this.b = cVar;
        this.c = str;
        this.a = aVar;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z;
        Exception e;
        Process.setThreadPriority(10);
        long j = this.a.f().b;
        k7.b bVarC = null;
        boolean z2 = false;
        while (!this.f) {
            try {
                try {
                    try {
                        bVarC = this.a.c();
                        int responseCode = bVarC.getResponseCode();
                        if (t7.d.a) {
                            t7.d.a(this, "the connection[%d] for %d, is connected %s with code[%d]", new Object[]{Integer.valueOf(this.h), Integer.valueOf(this.g), this.a.f(), Integer.valueOf(responseCode)});
                        }
                        if (responseCode != 206 && responseCode != 200) {
                            throw new SocketException(f.o("Connection failed with request[%s] response[%s] http-state[%d] on task[%d-%d], which is changed after verify connection, so please try again.", new Object[]{this.a.g(), bVarC.e(), Integer.valueOf(responseCode), Integer.valueOf(this.g), Integer.valueOf(this.h)}));
                        }
                        try {
                            d.b bVar = new d.b();
                            if (this.f) {
                                bVarC.a();
                                return;
                            }
                            d dVarA = bVar.f(this.g).d(this.h).b(this.b).g(this).i(this.d).c(bVarC).e(this.a.f()).h(this.c).a();
                            this.e = dVarA;
                            dVarA.c();
                            if (this.f) {
                                this.e.b();
                            }
                        } catch (FileDownloadGiveUpRetryException | IOException | IllegalAccessException | IllegalArgumentException e2) {
                            e = e2;
                            z = true;
                            if (!this.b.a(e)) {
                                this.b.onError(e);
                                if (bVarC == null) {
                                    return;
                                }
                            } else if (z && this.e == null) {
                                t7.d.i(this, "it is valid to retry and connection is valid but create fetch-data-task failed, so give up directly with %s", new Object[]{e});
                                this.b.onError(e);
                                if (bVarC == null) {
                                    return;
                                }
                            } else {
                                if (this.e != null) {
                                    long jC = c();
                                    if (jC > 0) {
                                        this.a.i(jC);
                                    }
                                }
                                this.b.d(e);
                                if (bVarC != null) {
                                    bVarC.a();
                                }
                                z2 = z;
                            }
                        }
                    } catch (FileDownloadGiveUpRetryException | IOException | IllegalAccessException | IllegalArgumentException e3) {
                        e = e3;
                        z = false;
                    }
                } catch (Throwable th) {
                    if (bVarC != null) {
                        bVarC.a();
                    }
                    throw th;
                }
            } catch (FileDownloadGiveUpRetryException | IOException | IllegalAccessException | IllegalArgumentException e4) {
                z = z2;
                e = e4;
            }
            bVarC.a();
            return;
        }
        if (bVarC != null) {
            bVarC.a();
        }
    }

    public void a() {
        d();
    }

    public final long c() {
        l7.a aVarF = m7.a.j().f();
        if (this.h >= 0) {
            for (q7.a aVar : aVarF.l(this.g)) {
                if (aVar.d() == this.h) {
                    return aVar.a();
                }
            }
            return 0L;
        }
        FileDownloadModel fileDownloadModelM = aVarF.m(this.g);
        if (fileDownloadModelM != null) {
            return fileDownloadModelM.g();
        }
        return 0L;
    }
}
