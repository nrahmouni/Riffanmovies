package l7;

import android.util.SparseArray;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: NoDatabaseImpl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class b implements l7.a {
    public final SparseArray<FileDownloadModel> a = new SparseArray<>();
    public final SparseArray<List<q7.a>> b = new SparseArray<>();

    /* JADX INFO: compiled from: NoDatabaseImpl.java */
    public class a implements l7.a.a {
        public void a(FileDownloadModel fileDownloadModel) {
        }

        public void b(FileDownloadModel fileDownloadModel) {
        }

        public void d(int i, FileDownloadModel fileDownloadModel) {
        }

        public void k() {
        }

        public a() {
        }

        @Override // java.lang.Iterable
        public Iterator<FileDownloadModel> iterator() {
            return b.this.new C0010b();
        }
    }

    /* JADX INFO: renamed from: l7.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NoDatabaseImpl.java */
    public class C0010b implements Iterator<FileDownloadModel> {
        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public FileDownloadModel next() {
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
        }

        public C0010b() {
        }
    }

    public void a(int i, Throwable th) {
    }

    public void b(int i, String str, long j2, long j5, int i2) {
    }

    public void e(int i) {
    }

    public void h(int i) {
    }

    public void i(int i, Throwable th, long j2) {
    }

    public void j(int i, long j2) {
    }

    public void k(int i, long j2, String str, String str2) {
    }

    public void n(int i, int i2) {
    }

    public void o(int i, long j2) {
    }

    public void c(int i, int i2, long j2) {
        synchronized (this.b) {
            List<q7.a> list = this.b.get(i);
            if (list == null) {
                return;
            }
            for (q7.a aVar : list) {
                if (aVar.d() == i2) {
                    aVar.g(j2);
                    return;
                }
            }
        }
    }

    public void clear() {
        synchronized (this.a) {
            this.a.clear();
        }
    }

    public void d(int i) {
        synchronized (this.b) {
            this.b.remove(i);
        }
    }

    public l7.a.a f() {
        return new a();
    }

    public void insert(FileDownloadModel fileDownloadModel) {
        synchronized (this.a) {
            this.a.put(fileDownloadModel.e(), fileDownloadModel);
        }
    }

    public List<q7.a> l(int i) {
        List<q7.a> list;
        ArrayList arrayList = new ArrayList();
        synchronized (this.b) {
            list = this.b.get(i);
        }
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    public FileDownloadModel m(int i) {
        FileDownloadModel fileDownloadModel;
        synchronized (this.a) {
            fileDownloadModel = this.a.get(i);
        }
        return fileDownloadModel;
    }

    public boolean remove(int i) {
        synchronized (this.a) {
            this.a.remove(i);
        }
        return true;
    }

    public void update(FileDownloadModel fileDownloadModel) {
        if (fileDownloadModel == null) {
            t7.d.i(this, "update but model == null!", new Object[0]);
            return;
        }
        if (m(fileDownloadModel.e()) == null) {
            insert(fileDownloadModel);
            return;
        }
        synchronized (this.a) {
            this.a.remove(fileDownloadModel.e());
            this.a.put(fileDownloadModel.e(), fileDownloadModel);
        }
    }

    public void g(int i, long j2) {
        remove(i);
    }

    public void p(q7.a aVar) {
        int iC = aVar.c();
        synchronized (this.b) {
            List<q7.a> arrayList = this.b.get(iC);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.b.put(iC, arrayList);
            }
            arrayList.add(aVar);
        }
    }
}
