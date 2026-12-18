package g8;

import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: SelectedManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a {
    public static final ArrayList<LocalMedia> a = new ArrayList<>();
    public static final ArrayList<LocalMedia> b = new ArrayList<>();
    public static final ArrayList<LocalMedia> c = new ArrayList<>();
    public static final ArrayList<LocalMediaFolder> d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static LocalMediaFolder f58e;

    public static void a(List<LocalMediaFolder> list) {
        if (list != null) {
            e();
            d.addAll(list);
        }
    }

    public static void b(ArrayList<LocalMedia> arrayList) {
        if (arrayList != null) {
            f();
            c.addAll(arrayList);
        }
    }

    public static synchronized void c(LocalMedia localMedia) {
        a.add(localMedia);
    }

    public static void e() {
        ArrayList<LocalMediaFolder> arrayList = d;
        if (arrayList.size() > 0) {
            arrayList.clear();
        }
    }

    public static void f() {
        ArrayList<LocalMedia> arrayList = c;
        if (arrayList.size() > 0) {
            arrayList.clear();
        }
    }

    public static void g() {
        ArrayList<LocalMedia> arrayList = b;
        if (arrayList.size() > 0) {
            arrayList.clear();
        }
    }

    public static synchronized void h() {
        ArrayList<LocalMedia> arrayList = a;
        if (arrayList.size() > 0) {
            arrayList.clear();
        }
    }

    public static ArrayList<LocalMediaFolder> i() {
        return d;
    }

    public static LocalMediaFolder j() {
        return f58e;
    }

    public static ArrayList<LocalMedia> k() {
        return c;
    }

    public static int l() {
        return a.size();
    }

    public static ArrayList<LocalMedia> m() {
        return b;
    }

    public static synchronized ArrayList<LocalMedia> n() {
        return a;
    }

    public static String o() {
        ArrayList<LocalMedia> arrayList = a;
        return arrayList.size() > 0 ? arrayList.get(0).q() : "";
    }

    public static void p(LocalMediaFolder localMediaFolder) {
        f58e = localMediaFolder;
    }

    public static void d(ArrayList<LocalMedia> arrayList) {
        g();
        b.addAll(arrayList);
    }
}
