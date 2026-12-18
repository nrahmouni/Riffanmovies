package m7;

import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import r7.i;
import t7.d;
import t7.f;

/* JADX INFO: compiled from: CustomComponentHolder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class a {
    public r7.c a;
    public t7.c.a b;
    public t7.c.b c;
    public t7.c.e d;
    public l7.a e;
    public t7.c.d f;
    public i g;

    /* JADX INFO: renamed from: m7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CustomComponentHolder.java */
    public static final class C0006a {
        public static final a a = new a();
    }

    public void o(r7.c.a aVar) {
        synchronized (this) {
            this.a = new r7.c(aVar);
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0053 */
    /* JADX WARN: Code duplicated, block: B:39:0x00c3 */
    /* JADX WARN: Code duplicated, block: B:79:0x019b */
    public static void n(l7.a.a aVar) throws Throwable {
        Throwable th2;
        long jG;
        boolean z;
        String str = "refreshed data count: %d , delete data count: %d, reset id count: %d. consume %d";
        Iterator it = aVar.iterator();
        t7.c.d dVarI = j().i();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        while (it.hasNext()) {
            try {
                FileDownloadModel fileDownloadModel = (FileDownloadModel) it.next();
                String str2 = str;
                try {
                    if (fileDownloadModel.h() == 3 || fileDownloadModel.h() == 2 || fileDownloadModel.h() == -1) {
                        fileDownloadModel.y((byte) -2);
                    } else if (fileDownloadModel.h() == 1) {
                        jG = fileDownloadModel.g();
                        if (jG > 0) {
                            fileDownloadModel.y((byte) -2);
                        }
                    }
                    String strI = fileDownloadModel.i();
                    try {
                        if (strI == null) {
                            jG = jCurrentTimeMillis;
                            j = j;
                            z = true;
                        } else {
                            File file = new File(strI);
                            if (fileDownloadModel.h() == -2) {
                                jG = jCurrentTimeMillis;
                                try {
                                    if (f.I(fileDownloadModel.e(), fileDownloadModel, fileDownloadModel.f(), null)) {
                                        File file2 = new File(fileDownloadModel.j());
                                        if (!file2.exists() && file.exists()) {
                                            boolean zRenameTo = file.renameTo(file2);
                                            if (d.a) {
                                                d.a(l7.a.class, "resume from the old no-temp-file architecture [%B], [%s]->[%s]", new Object[]{Boolean.valueOf(zRenameTo), file.getPath(), file2.getPath()});
                                            }
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    j = j;
                                    str = str2;
                                    f.N(t7.c.a());
                                    aVar.k();
                                    if (d.a) {
                                        d.a(l7.a.class, str, new Object[]{Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(System.currentTimeMillis() - jG)});
                                    }
                                    throw th2;
                                }
                            } else {
                                jG = jCurrentTimeMillis;
                            }
                            if (fileDownloadModel.h() == 1 && fileDownloadModel.g() <= 0) {
                                z = true;
                            } else if (f.G(fileDownloadModel.e(), fileDownloadModel) && !file.exists()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        if (z) {
                            it.remove();
                            aVar.b(fileDownloadModel);
                            j2++;
                            j = j;
                        } else {
                            int iE = fileDownloadModel.e();
                            int iB = dVarI.b(iE, fileDownloadModel.l(), fileDownloadModel.f(), fileDownloadModel.p());
                            if (iB != iE) {
                                if (d.a) {
                                    d.a(l7.a.class, "the id is changed on restoring from db: old[%d] -> new[%d]", new Object[]{Integer.valueOf(iE), Integer.valueOf(iB)});
                                }
                                fileDownloadModel.v(iB);
                                aVar.d(iE, fileDownloadModel);
                                j3++;
                            }
                            aVar.a(fileDownloadModel);
                            j++;
                        }
                        str = str2;
                        jCurrentTimeMillis = jG;
                    } catch (Throwable th4) {
                        th2 = th4;
                        str = str2;
                        f.N(t7.c.a());
                        aVar.k();
                        if (d.a) {
                            d.a(l7.a.class, str, new Object[]{Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(System.currentTimeMillis() - jG)});
                        }
                        throw th2;
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    jG = jCurrentTimeMillis;
                }
            } catch (Throwable th6) {
                th2 = th6;
                jG = jCurrentTimeMillis;
                j = j;
            }
        }
        String str3 = str;
        long j4 = jCurrentTimeMillis;
        long j5 = j;
        f.N(t7.c.a());
        aVar.k();
        if (d.a) {
            d.a(l7.a.class, str3, new Object[]{Long.valueOf(j5), Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(System.currentTimeMillis() - j4)});
        }
    }

    public final t7.c.a d() {
        t7.c.a aVar = this.b;
        if (aVar != null) {
            return aVar;
        }
        synchronized (this) {
            if (this.b == null) {
                this.b = g().a();
            }
        }
        return this.b;
    }

    public final t7.c.b e() {
        t7.c.b bVar = this.c;
        if (bVar != null) {
            return bVar;
        }
        synchronized (this) {
            if (this.c == null) {
                this.c = g().b();
            }
        }
        return this.c;
    }

    public l7.a f() {
        l7.a aVar = this.e;
        if (aVar != null) {
            return aVar;
        }
        synchronized (this) {
            if (this.e == null) {
                l7.a aVarC = g().c();
                this.e = aVarC;
                n(aVarC.f());
            }
        }
        return this.e;
    }

    public final r7.c g() {
        r7.c cVar = this.a;
        if (cVar != null) {
            return cVar;
        }
        synchronized (this) {
            if (this.a == null) {
                this.a = new r7.c();
            }
        }
        return this.a;
    }

    public i h() {
        i iVar = this.g;
        if (iVar != null) {
            return iVar;
        }
        synchronized (this) {
            if (this.g == null) {
                this.g = g().j();
            }
        }
        return this.g;
    }

    public t7.c.d i() {
        t7.c.d dVar = this.f;
        if (dVar != null) {
            return dVar;
        }
        synchronized (this) {
            if (this.f == null) {
                this.f = g().k();
            }
        }
        return this.f;
    }

    public final t7.c.e l() {
        t7.c.e eVar = this.d;
        if (eVar != null) {
            return eVar;
        }
        synchronized (this) {
            if (this.d == null) {
                this.d = g().l();
            }
        }
        return this.d;
    }

    public static a j() {
        return C0006a.a;
    }

    public k7.b a(String str) throws IOException {
        return e().create(str);
    }

    public s7.a b(File file) throws IOException {
        return l().b(file);
    }

    public int c(int i, String str, String str2, long j) {
        return d().a(i, str, str2, j);
    }

    public int k() {
        return g().n();
    }

    public boolean m() {
        return l().a();
    }
}
