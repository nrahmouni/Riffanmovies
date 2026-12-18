package l7;

import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.util.List;

/* JADX INFO: compiled from: FileDownloadDatabase.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface a {

    /* JADX INFO: renamed from: l7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FileDownloadDatabase.java */
    public interface InterfaceC0003a extends Iterable<FileDownloadModel> {
        void a(FileDownloadModel fileDownloadModel);

        void b(FileDownloadModel fileDownloadModel);

        void d(int i, FileDownloadModel fileDownloadModel);

        void k();
    }

    void a(int i, Throwable th);

    void b(int i, String str, long j2, long j4, int i2);

    void c(int i, int i2, long j2);

    void clear();

    void d(int i);

    void e(int i);

    InterfaceC0003a f();

    void g(int i, long j2);

    void h(int i);

    void i(int i, Throwable th, long j2);

    void insert(FileDownloadModel fileDownloadModel);

    void j(int i, long j2);

    void k(int i, long j2, String str, String str2);

    List<q7.a> l(int i);

    FileDownloadModel m(int i);

    void n(int i, int i2);

    void o(int i, long j2);

    void p(q7.a aVar);

    boolean remove(int i);

    void update(FileDownloadModel fileDownloadModel);
}
