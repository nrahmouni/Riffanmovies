package sg.bigo.ads.common.h.b;

import android.content.Context;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.InputStream;
import java.io.RandomAccessFile;
import sg.bigo.ads.common.utils.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class d implements Runnable {
    private final a a;
    private InputStream b;
    private final File c;
    private final Context d;

    public d(Context context, a aVar) {
        this.d = context;
        this.a = aVar;
        sg.bigo.ads.common.h.a aVar2 = aVar.b;
        this.c = new File(aVar2.c, sg.bigo.ads.common.utils.f.c(aVar2.d));
    }

    /* JADX WARN: Code duplicated, block: B:84:0x0195 */
    /* JADX WARN: Code duplicated, block: B:86:0x019b */
    /* JADX WARN: Code duplicated, block: B:88:0x01a7 */
    /* JADX WARN: Code duplicated, block: B:94:0x01be */
    /* JADX WARN: Code duplicated, block: B:95:0x01c0 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    private void a() throws Throwable {
        Throwable th;
        boolean z;
        RandomAccessFile randomAccessFile;
        Exception e;
        ?? r2;
        ?? r3;
        int i;
        boolean z2;
        boolean z4;
        ?? r4;
        ?? r5 = "the download task error and download state is not loading.";
        String str = "the download stream has not been read completely.";
        a("startDownloadTask");
        if (this.b == null) {
            b("downloadStream is null");
            return;
        }
        this.a.e = h.d;
        f.a().a(this.a.a);
        BufferedInputStream bufferedInputStream = new BufferedInputStream(this.b);
        byte[] bArr = new byte[1048576];
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(this.c, "rwd");
            try {
                long j2 = this.a.b.g;
                randomAccessFile2.seek(j2);
                r5 = 3;
                sg.bigo.ads.common.t.a.a(0, 3, "DownloadTask", this.a.a + " startDownloadTask.");
                r5 = r5;
                while (true) {
                    int i3 = this.a.e;
                    i = h.d;
                    try {
                        if (i3 != i) {
                            z2 = false;
                            break;
                        }
                        int i4 = bufferedInputStream.read(bArr, 0, 1048576);
                        if (i4 == -1) {
                            z2 = true;
                            break;
                        }
                        randomAccessFile2.write(bArr, 0, i4);
                        ?? r15 = r5;
                        str = str;
                        j2 += (long) i4;
                        this.a.b(j2);
                        f.a().a(this.a.a);
                        r5 = r15;
                        str = str;
                        r5 = r15;
                        z = false;
                        randomAccessFile = randomAccessFile2;
                        r5 = r5;
                        try {
                            String message = e.getMessage();
                            if (!z) {
                                if (!q.a(message)) {
                                    r3 = message;
                                } else if (this.a.b.g <= 0 || this.c.length() <= 0) {
                                    r3 = "the download file has a invalid size.";
                                } else {
                                    r3 = this.a.e != h.d ? r5 : str;
                                }
                                b("Failed to download due to: ".concat(String.valueOf((Object) r3)));
                            }
                            sg.bigo.ads.common.utils.g.a(randomAccessFile);
                            sg.bigo.ads.common.utils.g.a(bufferedInputStream);
                            sg.bigo.ads.common.utils.g.a(this.b);
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            if (!z) {
                                if (!q.a("")) {
                                    r2 = "";
                                } else if (this.a.b.g > 0 || this.c.length() <= 0) {
                                    r2 = "the download file has a invalid size.";
                                } else {
                                    r2 = this.a.e != h.d ? r5 : str;
                                }
                                b("Failed to download due to: ".concat(r2));
                            }
                            sg.bigo.ads.common.utils.g.a(randomAccessFile);
                            sg.bigo.ads.common.utils.g.a(bufferedInputStream);
                            sg.bigo.ads.common.utils.g.a(this.b);
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        z = false;
                        randomAccessFile = randomAccessFile2;
                        r5 = r5;
                    } catch (Throwable th3) {
                        th = th3;
                        z = false;
                        randomAccessFile = randomAccessFile2;
                        if (!z) {
                            if (!q.a("")) {
                                r2 = "";
                            } else if (this.a.b.g > 0) {
                                r2 = "the download file has a invalid size.";
                            } else {
                                r2 = "the download file has a invalid size.";
                            }
                            b("Failed to download due to: ".concat(r2));
                        }
                        sg.bigo.ads.common.utils.g.a(randomAccessFile);
                        sg.bigo.ads.common.utils.g.a(bufferedInputStream);
                        sg.bigo.ads.common.utils.g.a(this.b);
                        throw th;
                    }
                }
                if (z2 && j2 > 0 && this.c.length() == j2 && this.a.e == i) {
                    File file = this.c;
                    sg.bigo.ads.common.h.a aVar = this.a.b;
                    file.renameTo(new File(aVar.c, aVar.d));
                    this.a.e = h.f;
                    try {
                        f.a().a(this.a.a);
                        a("download is over.");
                        z4 = true;
                    } catch (Exception e3) {
                        e = e3;
                        randomAccessFile = randomAccessFile2;
                        z = true;
                        r5 = r5;
                    } catch (Throwable th4) {
                        th = th4;
                        randomAccessFile = randomAccessFile2;
                        z = true;
                        if (!z) {
                            if (!q.a("")) {
                                r2 = "";
                            } else if (this.a.b.g > 0) {
                                r2 = "the download file has a invalid size.";
                            } else {
                                r2 = "the download file has a invalid size.";
                            }
                            b("Failed to download due to: ".concat(r2));
                        }
                        sg.bigo.ads.common.utils.g.a(randomAccessFile);
                        sg.bigo.ads.common.utils.g.a(bufferedInputStream);
                        sg.bigo.ads.common.utils.g.a(this.b);
                        throw th;
                    }
                } else {
                    z4 = false;
                }
                if (!z4) {
                    if (!q.a("")) {
                        r4 = "";
                    } else if (this.a.b.g <= 0 || this.c.length() <= 0) {
                        r4 = "the download file has a invalid size.";
                    } else {
                        r4 = this.a.e != i ? r5 : str;
                    }
                    b("Failed to download due to: ".concat(r4));
                }
                sg.bigo.ads.common.utils.g.a(randomAccessFile2);
                sg.bigo.ads.common.utils.g.a(bufferedInputStream);
                sg.bigo.ads.common.utils.g.a(this.b);
            } catch (Exception e4) {
                e = e4;
                r5 = r5;
                str = str;
            } catch (Throwable th5) {
                th = th5;
                r5 = r5;
                str = str;
            }
        } catch (Exception e5) {
            e = e5;
            r5 = "the download task error and download state is not loading.";
            str = "the download stream has not been read completely.";
            z = false;
            randomAccessFile = null;
        } catch (Throwable th6) {
            th = th6;
            r5 = "the download task error and download state is not loading.";
            str = "the download stream has not been read completely.";
            z = false;
            randomAccessFile = null;
        }
    }

    private void a(String str) {
        sg.bigo.ads.common.t.a.a(0, 3, "DownloadTask", str + ",taskId=" + this.a.a + ", downloadinfo = " + this.a.toString());
    }

    private void b(String str) {
        sg.bigo.ads.common.t.a.a(0, "DownloadTask", str + " , " + this.a.a + " has a error ! " + this.a.toString());
        a aVar = this.a;
        aVar.f = str;
        aVar.e = h.g;
        f.a().a(this.a.a);
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        boolean z;
        while (true) {
            sg.bigo.ads.common.u.b.a aVar = new sg.bigo.ads.common.u.b.a(sg.bigo.ads.common.y.a.a(), new sg.bigo.ads.common.u.b.d(this.a.b.b), this.a.b.q, this.d);
            ((sg.bigo.ads.common.u.b.c) aVar).k = sg.bigo.ads.common.u.a.e.h();
            String str = "bytes=" + this.a.b.g + "-";
            aVar.a("Range", str);
            a("Range = ".concat(String.valueOf(str)));
            sg.bigo.ads.common.u.c cVarA = sg.bigo.ads.common.u.g.a(aVar);
            sg.bigo.ads.common.u.c.c cVar = cVarA.a;
            if (cVar != null) {
                sg.bigo.ads.common.u.c.b bVarA = sg.bigo.ads.common.u.c.b.a(((sg.bigo.ads.common.u.c.a) cVar).a("Content-Range"));
                long jA = bVarA != null ? bVarA.b : 0L;
                if (jA <= 0) {
                    jA = ((sg.bigo.ads.common.u.c.a) cVarA.a).a();
                }
                this.a.a(jA);
                sg.bigo.ads.common.u.c.c cVar2 = cVarA.a;
                this.b = ((sg.bigo.ads.common.u.c.a) cVar2).b;
                this.a.b.p = ((sg.bigo.ads.common.u.c.a) cVar2).a("Content-Type");
                z = true;
                if (!this.c.exists()) {
                    break;
                }
                sg.bigo.ads.common.h.a aVar2 = this.a.b;
                long j2 = aVar2.g;
                long j3 = bVarA != null ? bVarA.a : 0L;
                if (j2 > 0 && j2 == j3) {
                    aVar2.o = true;
                    z = false;
                    break;
                }
                a("Delete tmp file.");
                if (!sg.bigo.ads.common.utils.f.a(this.c)) {
                    b("Failed to delete temp file.");
                    return;
                }
                this.a.b(0L);
                if (j3 <= 0) {
                    break;
                }
                sg.bigo.ads.common.utils.g.a(this.b);
                this.b = null;
            } else {
                String str2 = "Failed to request url.";
                if (cVarA.b != null) {
                    str2 = "Failed to request url. Error code: " + cVarA.b.a + ", error msg: " + cVarA.b.getMessage();
                }
                b(str2);
                return;
            }
        }
        if (z && !sg.bigo.ads.common.utils.f.c(this.c)) {
            b("Failed to create temp file.");
            return;
        }
        this.a.e = h.c;
        f.a().a(this.a.a);
        a();
    }
}
