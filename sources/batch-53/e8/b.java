package e8;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import c8.s;
import c8.t;
import c8.u;
import c8.v;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.thread.PictureThreadUtils;
import java.util.ArrayList;
import java.util.List;
import l8.j;
import l8.l;
import l8.o;

/* JADX INFO: compiled from: LocalMediaLoader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b extends e8.a {

    /* JADX INFO: compiled from: LocalMediaLoader.java */
    public class a extends PictureThreadUtils.d<List<LocalMediaFolder>> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ t f96h;

        public a(t tVar) {
            this.f96h = tVar;
        }

        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public List<LocalMediaFolder> g() {
            String string;
            Context context;
            int i;
            ArrayList arrayList = new ArrayList();
            Cursor cursorQuery = b.this.getContext().getContentResolver().query(e8.a.f94d, e8.a.f95e, b.this.k(), b.this.l(), b.this.q());
            try {
                if (cursorQuery != null) {
                    try {
                        LocalMediaFolder localMediaFolder = new LocalMediaFolder();
                        ArrayList arrayList2 = new ArrayList();
                        if (cursorQuery.getCount() > 0) {
                            cursorQuery.moveToFirst();
                            do {
                                LocalMedia localMediaR = b.this.r(cursorQuery, false);
                                if (localMediaR != null) {
                                    LocalMediaFolder localMediaFolderJ = b.this.j(localMediaR.u(), localMediaR.q(), localMediaR.t(), arrayList);
                                    localMediaFolderJ.j(localMediaR.e());
                                    localMediaFolderJ.c().add(localMediaR);
                                    localMediaFolderJ.p(localMediaFolderJ.g() + 1);
                                    localMediaFolderJ.j(localMediaR.e());
                                    arrayList2.add(localMediaR);
                                    localMediaFolder.p(localMediaFolder.g() + 1);
                                }
                            } while (cursorQuery.moveToNext());
                            LocalMediaFolder localMediaFolderB = e.b(b.this.getContext(), b.this.a().Y);
                            if (localMediaFolderB != null) {
                                arrayList.add(localMediaFolderB);
                                localMediaFolder.p(localMediaFolder.g() + localMediaFolderB.g());
                                localMediaFolder.l(localMediaFolderB.c());
                                arrayList2.addAll(0, localMediaFolderB.c());
                                if (60 > localMediaFolderB.g()) {
                                    if (arrayList2.size() > 60) {
                                        o.f(arrayList2.subList(0, 60));
                                    } else {
                                        o.f(arrayList2);
                                    }
                                }
                            }
                            if (arrayList2.size() > 0) {
                                o.e(arrayList);
                                arrayList.add(0, localMediaFolder);
                                localMediaFolder.m(((LocalMedia) arrayList2.get(0)).u());
                                localMediaFolder.n(((LocalMedia) arrayList2.get(0)).q());
                                if (TextUtils.isEmpty(b.this.a().c0)) {
                                    if (b.this.a().a == x7.e.b()) {
                                        context = b.this.getContext();
                                        i = R.string.ps_all_audio;
                                    } else {
                                        context = b.this.getContext();
                                        i = R.string.ps_camera_roll;
                                    }
                                    string = context.getString(i);
                                } else {
                                    string = b.this.a().c0;
                                }
                                localMediaFolder.o(string);
                                localMediaFolder.j(-1L);
                                localMediaFolder.l(arrayList2);
                            }
                        }
                        if (cursorQuery != null && !cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        if (!cursorQuery.isClosed()) {
                        }
                        return arrayList;
                    }
                } else if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return arrayList;
            } catch (Throwable th) {
                if (!cursorQuery.isClosed()) {
                    cursorQuery.close();
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void o(List<LocalMediaFolder> list) {
            PictureThreadUtils.d(this);
            t tVar = this.f96h;
            if (tVar != null) {
                tVar.a(list);
            }
        }
    }

    /* JADX INFO: renamed from: e8.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LocalMediaLoader.java */
    public class C0004b extends PictureThreadUtils.d<LocalMediaFolder> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ s f97h;

        public C0004b(s sVar) {
            this.f97h = sVar;
        }

        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public LocalMediaFolder g() {
            return e.b(b.this.getContext(), b.this.a().Y);
        }

        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void o(LocalMediaFolder localMediaFolder) {
            PictureThreadUtils.d(this);
            s sVar = this.f97h;
            if (sVar != null) {
                sVar.a(localMediaFolder);
            }
        }
    }

    @Override // e8.a
    public void h(long j, int i, int i2, u<LocalMedia> uVar) {
    }

    public static String m(String str, String str2, String str3) {
        return "(media_type=?" + str3 + " OR media_type=? AND " + str + ") AND " + str2;
    }

    public static String n(String str, String str2) {
        return "media_type=?" + str2 + " AND " + str;
    }

    public static String o(String str, String str2) {
        return "media_type=?" + str2 + " AND " + str;
    }

    public static String p(String str, String str2) {
        return "media_type=?" + str2 + " AND " + str;
    }

    @Override // e8.a
    public void f(t<LocalMediaFolder> tVar) {
        PictureThreadUtils.h(new a(tVar));
    }

    @Override // e8.a
    public void g(s<LocalMediaFolder> sVar) {
        PictureThreadUtils.h(new C0004b(sVar));
    }

    public LocalMedia r(Cursor cursor, boolean z) {
        long j;
        String[] strArr = e8.a.f95e;
        int columnIndexOrThrow = cursor.getColumnIndexOrThrow(strArr[0]);
        int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow(strArr[1]);
        int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow(strArr[2]);
        int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow(strArr[3]);
        int columnIndexOrThrow5 = cursor.getColumnIndexOrThrow(strArr[4]);
        int columnIndexOrThrow6 = cursor.getColumnIndexOrThrow(strArr[5]);
        int columnIndexOrThrow7 = cursor.getColumnIndexOrThrow(strArr[6]);
        int columnIndexOrThrow8 = cursor.getColumnIndexOrThrow(strArr[7]);
        int columnIndexOrThrow9 = cursor.getColumnIndexOrThrow(strArr[8]);
        int columnIndexOrThrow10 = cursor.getColumnIndexOrThrow(strArr[9]);
        int columnIndexOrThrow11 = cursor.getColumnIndexOrThrow(strArr[10]);
        int columnIndexOrThrow12 = cursor.getColumnIndexOrThrow(strArr[11]);
        long j2 = cursor.getLong(columnIndexOrThrow);
        long j3 = cursor.getLong(columnIndexOrThrow11);
        String string = cursor.getString(columnIndexOrThrow3);
        String string2 = cursor.getString(columnIndexOrThrow2);
        String strK = l.e() ? j.k(j2, string) : string2;
        if (TextUtils.isEmpty(string)) {
            string = x7.d.r();
        }
        if (string.endsWith("image/*")) {
            string = j.i(string2);
            j = j3;
            if (!a().E && x7.d.f(string)) {
                return null;
            }
        } else {
            j = j3;
        }
        if (string.endsWith("image/*")) {
            return null;
        }
        if (!a().F && string.startsWith(x7.d.s())) {
            return null;
        }
        if (!a().G && x7.d.e(string)) {
            return null;
        }
        int i = cursor.getInt(columnIndexOrThrow4);
        int i2 = cursor.getInt(columnIndexOrThrow5);
        int i3 = cursor.getInt(columnIndexOrThrow12);
        if (i3 == 90 || i3 == 270) {
            i = cursor.getInt(columnIndexOrThrow5);
            i2 = cursor.getInt(columnIndexOrThrow4);
        }
        long j4 = cursor.getLong(columnIndexOrThrow6);
        long j5 = cursor.getLong(columnIndexOrThrow7);
        String string3 = cursor.getString(columnIndexOrThrow8);
        String string4 = cursor.getString(columnIndexOrThrow9);
        int i4 = i;
        long j6 = cursor.getLong(columnIndexOrThrow10);
        if (TextUtils.isEmpty(string4)) {
            string4 = x7.d.b(string2);
        }
        if (a().D0 && j5 > 0 && j5 < 1024) {
            return null;
        }
        if (x7.d.i(string) || x7.d.d(string)) {
            if (a().r > 0 && j4 < a().r) {
                return null;
            }
            if (a().q > 0 && j4 > a().q) {
                return null;
            }
            if (a().D0 && j4 <= 0) {
                return null;
            }
        } else {
            j5 = j5;
        }
        LocalMedia localMediaA = LocalMedia.a();
        localMediaA.g0(j2);
        localMediaA.N(j6);
        localMediaA.n0(strK);
        localMediaA.p0(string2);
        localMediaA.d0(string4);
        localMediaA.m0(string3);
        localMediaA.b0(j4);
        localMediaA.P(a().a);
        localMediaA.i0(string);
        localMediaA.u0(i4);
        localMediaA.f0(i2);
        localMediaA.r0(j5);
        localMediaA.a0(j);
        v vVar = PictureSelectionConfig.g1;
        if (vVar == null || !vVar.a(localMediaA)) {
            return localMediaA;
        }
        return null;
    }

    public final LocalMediaFolder j(String str, String str2, String str3, List<LocalMediaFolder> list) {
        for (LocalMediaFolder localMediaFolder : list) {
            String strF = localMediaFolder.f();
            if (!TextUtils.isEmpty(strF) && TextUtils.equals(strF, str3)) {
                return localMediaFolder;
            }
        }
        LocalMediaFolder localMediaFolder2 = new LocalMediaFolder();
        localMediaFolder2.o(str3);
        localMediaFolder2.m(str);
        localMediaFolder2.n(str2);
        list.add(localMediaFolder2);
        return localMediaFolder2;
    }

    public String k() {
        String strB = b();
        String strC = c();
        String strD = d();
        int i = a().a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return n(strB, strD);
                }
                return p(strB, strD);
            }
            return o(strC, strD);
        }
        return m(strB, strC, strD);
    }

    public String[] l() {
        int i = a().a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return new String[]{String.valueOf(2)};
                }
                return new String[]{String.valueOf(3)};
            }
            return new String[]{String.valueOf(1)};
        }
        return new String[]{String.valueOf(1), String.valueOf(3)};
    }

    public String q() {
        if (TextUtils.isEmpty(a().b0)) {
            return "date_modified DESC";
        }
        return a().b0;
    }
}
