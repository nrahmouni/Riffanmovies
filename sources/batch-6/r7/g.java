package r7;

import android.text.TextUtils;
import com.liulishuo.filedownloader.download.DownloadLaunchRunnable;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import j7.c0;
import j7.z;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: FileDownloadManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class g implements z {
    public final l7.a a;
    public final h b;

    public boolean a(FileDownloadModel fileDownloadModel) {
        if (fileDownloadModel == null) {
            return false;
        }
        boolean zG = this.b.g(fileDownloadModel.e());
        if (q7.b.e(fileDownloadModel.h())) {
            if (!zG) {
                return false;
            }
        } else if (!zG) {
            t7.d.b(this, "%d status is[%s](not finish) & but not in the pool", new Object[]{Integer.valueOf(fileDownloadModel.e()), Byte.valueOf(fileDownloadModel.h())});
            return false;
        }
        return true;
    }

    public boolean d(int i) {
        if (i == 0) {
            t7.d.i(this, "The task[%d] id is invalid, can't clear it.", new Object[]{Integer.valueOf(i)});
            return false;
        }
        if (h(i)) {
            t7.d.i(this, "The task[%d] is downloading, can't clear it.", new Object[]{Integer.valueOf(i)});
            return false;
        }
        this.a.remove(i);
        this.a.d(i);
        return true;
    }

    public synchronized boolean m(int i) {
        return this.b.h(i);
    }

    public int b(String str, int i) {
        return this.b.e(str, i);
    }

    public void c() {
        this.a.clear();
    }

    public long e(int i) {
        FileDownloadModel fileDownloadModelM = this.a.m(i);
        if (fileDownloadModelM == null) {
            return 0L;
        }
        int iA = fileDownloadModelM.a();
        if (iA <= 1) {
            return fileDownloadModelM.g();
        }
        List listL = this.a.l(i);
        if (listL == null || listL.size() != iA) {
            return 0L;
        }
        return q7.a.f(listL);
    }

    public byte f(int i) {
        FileDownloadModel fileDownloadModelM = this.a.m(i);
        if (fileDownloadModelM == null) {
            return (byte) 0;
        }
        return fileDownloadModelM.h();
    }

    public long g(int i) {
        FileDownloadModel fileDownloadModelM = this.a.m(i);
        if (fileDownloadModelM == null) {
            return 0L;
        }
        return fileDownloadModelM.k();
    }

    public boolean h(int i) {
        return a(this.a.m(i));
    }

    public boolean j() {
        return this.b.b() <= 0;
    }

    public boolean k(int i) {
        if (t7.d.a) {
            t7.d.a(this, "request pause the task %d", new Object[]{Integer.valueOf(i)});
        }
        FileDownloadModel fileDownloadModelM = this.a.m(i);
        if (fileDownloadModelM == null) {
            return false;
        }
        fileDownloadModelM.y((byte) -2);
        this.b.a(i);
        return true;
    }

    public void l() {
        List<Integer> listF = this.b.f();
        if (t7.d.a) {
            t7.d.a(this, "pause all tasks %d", new Object[]{Integer.valueOf(listF.size())});
        }
        Iterator<Integer> it = listF.iterator();
        while (it.hasNext()) {
            k(it.next().intValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:81:0x0184 */
    public synchronized void n(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) {
        FileDownloadModel fileDownloadModel;
        List<q7.a> listL;
        boolean z4 = false;
        if (t7.d.a) {
            t7.d.a(this, "request start the task with url(%s) path(%s) isDirectory(%B)", new Object[]{str, str2, Boolean.valueOf(z)});
        }
        c0.a();
        int iS = t7.f.s(str, str2, z);
        FileDownloadModel fileDownloadModelM = this.a.m(iS);
        if (z || fileDownloadModelM != null) {
            fileDownloadModel = fileDownloadModelM;
            listL = null;
        } else {
            int iS2 = t7.f.s(str, t7.f.A(str2), true);
            FileDownloadModel fileDownloadModelM2 = this.a.m(iS2);
            if (fileDownloadModelM2 == null || !str2.equals(fileDownloadModelM2.i())) {
                listL = null;
            } else {
                if (t7.d.a) {
                    t7.d.a(this, "task[%d] find model by dirCaseId[%d]", new Object[]{Integer.valueOf(iS), Integer.valueOf(iS2)});
                }
                listL = this.a.l(iS2);
            }
            fileDownloadModel = fileDownloadModelM2;
        }
        if (t7.c.e(iS, fileDownloadModel, this, true)) {
            if (t7.d.a) {
                t7.d.a(this, "has already started download %d", new Object[]{Integer.valueOf(iS)});
            }
            return;
        }
        String strI = fileDownloadModel != null ? fileDownloadModel.i() : t7.f.B(str2, z, null);
        if (t7.c.d(iS, strI, z2, true)) {
            if (t7.d.a) {
                t7.d.a(this, "has already completed downloading %d", new Object[]{Integer.valueOf(iS)});
            }
            return;
        }
        if (t7.c.c(iS, fileDownloadModel != null ? fileDownloadModel.g() : 0L, fileDownloadModel != null ? fileDownloadModel.j() : t7.f.C(strI), strI, this)) {
            if (t7.d.a) {
                t7.d.a(this, "there is an another task with the same target-file-path %d %s", new Object[]{Integer.valueOf(iS), strI});
            }
            if (fileDownloadModel != null) {
                this.a.remove(iS);
                this.a.d(iS);
            }
            return;
        }
        if (fileDownloadModel == null || !(fileDownloadModel.h() == -2 || fileDownloadModel.h() == -1 || fileDownloadModel.h() == 1 || fileDownloadModel.h() == 6 || fileDownloadModel.h() == 2)) {
            if (fileDownloadModel == null) {
                fileDownloadModel = new FileDownloadModel();
            }
            fileDownloadModel.A(str);
            fileDownloadModel.w(str2, z);
            fileDownloadModel.v(iS);
            fileDownloadModel.x(0L);
            fileDownloadModel.z(0L);
            fileDownloadModel.y((byte) 1);
            fileDownloadModel.r(1);
        } else {
            if (fileDownloadModel.e() == iS) {
                if (!TextUtils.equals(str, fileDownloadModel.l())) {
                    fileDownloadModel.A(str);
                }
                if (z4) {
                    this.a.update(fileDownloadModel);
                }
                this.b.c(new DownloadLaunchRunnable.b().g(fileDownloadModel).d(fileDownloadHeader).h(this).f(Integer.valueOf(i2)).b(Integer.valueOf(i)).c(Boolean.valueOf(z2)).i(Boolean.valueOf(z3)).e(Integer.valueOf(i3)).a());
            }
            this.a.remove(fileDownloadModel.e());
            this.a.d(fileDownloadModel.e());
            fileDownloadModel.v(iS);
            fileDownloadModel.w(str2, z);
            if (listL != null) {
                for (q7.a aVar : listL) {
                    aVar.i(iS);
                    this.a.p(aVar);
                }
            }
        }
        z4 = true;
        if (z4) {
            this.a.update(fileDownloadModel);
        }
        this.b.c(new DownloadLaunchRunnable.b().g(fileDownloadModel).d(fileDownloadHeader).h(this).f(Integer.valueOf(i2)).b(Integer.valueOf(i)).c(Boolean.valueOf(z2)).i(Boolean.valueOf(z3)).e(Integer.valueOf(i3)).a());
    }

    public g() {
        m7.a aVarJ = m7.a.j();
        this.a = aVarJ.f();
        this.b = new h(aVarJ.k());
    }

    public boolean i(String str, String str2) {
        return h(t7.f.r(str, str2));
    }
}
