package t7;

import android.annotation.SuppressLint;
import android.content.Context;
import com.liulishuo.filedownloader.exception.PathConflictException;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import j7.z;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: FileDownloadHelper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class c {

    @SuppressLint({"StaticFieldLeak"})
    public static Context a;

    /* JADX INFO: compiled from: FileDownloadHelper.java */
    public interface a {
        int a(int i, String str, String str2, long j2);
    }

    /* JADX INFO: compiled from: FileDownloadHelper.java */
    public interface b {
        k7.b create(String str) throws IOException;
    }

    /* JADX INFO: renamed from: t7.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FileDownloadHelper.java */
    public interface InterfaceC0034c {
        l7.a a();
    }

    /* JADX INFO: compiled from: FileDownloadHelper.java */
    public interface d {
        int a(String str, String str2, boolean z);

        int b(int i, String str, String str2, boolean z);
    }

    /* JADX INFO: compiled from: FileDownloadHelper.java */
    public interface e {
        boolean a();

        s7.a b(File file) throws IOException;
    }

    public static boolean d(int i, String str, boolean z, boolean z2) {
        if (!z && str != null) {
            File file = new File(str);
            if (file.exists()) {
                p7.c.a().b(com.liulishuo.filedownloader.message.a.a(i, file, z2));
                return true;
            }
        }
        return false;
    }

    public static Context a() {
        return a;
    }

    public static void b(Context context) {
        a = context;
    }

    public static boolean c(int i, long j2, String str, String str2, z zVar) {
        int iB;
        if (str2 == null || str == null || (iB = zVar.b(str, i)) == 0) {
            return false;
        }
        p7.c.a().b(com.liulishuo.filedownloader.message.a.b(i, j2, new PathConflictException(iB, str, str2)));
        return true;
    }

    public static boolean e(int i, FileDownloadModel fileDownloadModel, z zVar, boolean z) {
        if (zVar.a(fileDownloadModel)) {
            p7.c.a().b(com.liulishuo.filedownloader.message.a.c(i, fileDownloadModel.g(), fileDownloadModel.k(), z));
            return true;
        }
        return false;
    }
}
