package e8;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import c8.s;
import c8.t;
import c8.u;
import c8.v;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.thread.PictureThreadUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import l8.j;
import l8.k;
import l8.l;
import l8.o;

/* JADX INFO: compiled from: LocalMediaPageLoader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class d extends e8.a {

    /* JADX INFO: compiled from: LocalMediaPageLoader.java */
    public class a extends PictureThreadUtils.d<a8.a> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ long f0h;
        public final /* synthetic */ int i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ int f1j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ u f2k;

        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public a8.a g() {
            String strG;
            ArrayList arrayListA;
            Cursor cursorQuery = null;
            try {
                try {
                    boolean z = true;
                    if (l.f()) {
                        String strT = d.this.t(this.f0h);
                        String[] strArrU = d.this.u(this.f0h);
                        int i = this.i;
                        cursorQuery = e8.c.a(d.this.getContext().getContentResolver(), e8.a.d, e8.a.e, j.a(strT, strArrU, i, (this.f1j - 1) * i, d.this.G()), null);
                    } else {
                        if (this.f1j == -1) {
                            strG = d.this.G();
                        } else {
                            strG = d.this.G() + " limit " + this.i + " offset " + ((this.f1j - 1) * this.i);
                        }
                        cursorQuery = d.this.getContext().getContentResolver().query(e8.a.d, e8.a.e, d.this.t(this.f0h), d.this.u(this.f0h), strG);
                    }
                    if (cursorQuery == null) {
                        if (cursorQuery != null && !cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                        return new a8.a();
                    }
                    ArrayList arrayList = new ArrayList();
                    if (cursorQuery.getCount() > 0) {
                        cursorQuery.moveToFirst();
                        do {
                            LocalMedia localMediaI = d.this.I(cursorQuery, false);
                            if (localMediaI != null) {
                                arrayList.add(localMediaI);
                            }
                        } while (cursorQuery.moveToNext());
                    }
                    if (this.f0h == -1 && this.f1j == 1 && (arrayListA = e.a(d.this.getContext(), d.this.a().Y)) != null) {
                        arrayList.addAll(arrayListA);
                        o.f(arrayList);
                    }
                    if (cursorQuery.getCount() <= 0) {
                        z = false;
                    }
                    a8.a aVar = new a8.a(z, arrayList);
                    if (!cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                    return aVar;
                } catch (Exception e) {
                    e.printStackTrace();
                    Log.i(e8.a.c, "loadMedia Page Data Error: " + e.getMessage());
                    a8.a aVar2 = new a8.a();
                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                    return aVar2;
                }
            } catch (Throwable th) {
                if (cursorQuery != null && !cursorQuery.isClosed()) {
                    cursorQuery.close();
                }
                throw th;
            }
        }

        public a(long j2, int i, int i2, u uVar) {
            this.f0h = j2;
            this.i = i;
            this.f1j = i2;
            this.f2k = uVar;
        }

        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void o(a8.a aVar) {
            PictureThreadUtils.d(this);
            u uVar = this.f2k;
            if (uVar != null) {
                ArrayList arrayList = aVar.b;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                uVar.a(arrayList, aVar.a);
            }
        }
    }

    /* JADX INFO: compiled from: LocalMediaPageLoader.java */
    public class b extends PictureThreadUtils.d<LocalMediaFolder> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ s f3h;

        public b(s sVar) {
            this.f3h = sVar;
        }

        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public LocalMediaFolder g() {
            return e.b(d.this.getContext(), d.this.a().Y);
        }

        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void o(LocalMediaFolder localMediaFolder) {
            PictureThreadUtils.d(this);
            s sVar = this.f3h;
            if (sVar != null) {
                sVar.a(localMediaFolder);
            }
        }
    }

    /* JADX INFO: compiled from: LocalMediaPageLoader.java */
    public class c extends PictureThreadUtils.d<List<LocalMediaFolder>> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ t f4h;

        public c(t tVar) {
            this.f4h = tVar;
        }

        /* JADX WARN: Code duplicated, block: B:111:0x00aa */
        /* JADX WARN: Code duplicated, block: B:112:0x00a9 */
        /* JADX WARN: Code duplicated, block: B:113:0x00cd */
        /* JADX WARN: Code duplicated, block: B:114:0x00cc */
        /* JADX WARN: Code duplicated, block: B:24:0x008a */
        /* JADX WARN: Code duplicated, block: B:25:0x008f */
        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public List<LocalMediaFolder> g() {
            int iG;
            String string;
            Context context;
            int i;
            long j2;
            Long l;
            long jValueOf;
            LocalMediaFolder localMediaFolder;
            String string2;
            String string3;
            Cursor cursorQuery = d.this.getContext().getContentResolver().query(e8.a.d, d.this.H() ? e8.a.e : e8.a.f, d.this.z(), d.this.A(), d.this.G());
            try {
                if (cursorQuery != null) {
                    try {
                        int count = cursorQuery.getCount();
                        ArrayList<LocalMediaFolder> arrayList = new ArrayList();
                        if (count > 0) {
                            String str = "bucket_id";
                            String str2 = "mime_type";
                            if (d.this.H()) {
                                HashMap map = new HashMap();
                                HashSet hashSet = new HashSet();
                                while (cursorQuery.moveToNext()) {
                                    if (d.this.a().E0) {
                                        LocalMedia localMediaI = d.this.I(cursorQuery, true);
                                        if (localMediaI != null) {
                                            localMediaI.M();
                                            j2 = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow(str));
                                            l = (Long) map.get(Long.valueOf(j2));
                                            if (l == null) {
                                                jValueOf = 1L;
                                            } else {
                                                jValueOf = Long.valueOf(l.longValue() + 1);
                                            }
                                            map.put(Long.valueOf(j2), jValueOf);
                                            if (hashSet.contains(Long.valueOf(j2))) {
                                                localMediaFolder = new LocalMediaFolder();
                                                localMediaFolder.j(j2);
                                                string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("bucket_display_name"));
                                                string3 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(str2));
                                                if (!map.containsKey(Long.valueOf(j2))) {
                                                    long jLongValue = ((Long) map.get(Long.valueOf(j2))).longValue();
                                                    String str3 = str;
                                                    long j4 = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id"));
                                                    localMediaFolder.o(string2);
                                                    localMediaFolder.p(l8.s.c(Long.valueOf(jLongValue)));
                                                    localMediaFolder.m(j.k(j4, string3));
                                                    localMediaFolder.n(string3);
                                                    arrayList.add(localMediaFolder);
                                                    hashSet.add(Long.valueOf(j2));
                                                    str = str3;
                                                    str2 = str2;
                                                }
                                            }
                                        }
                                    } else {
                                        j2 = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow(str));
                                        l = (Long) map.get(Long.valueOf(j2));
                                        if (l == null) {
                                            jValueOf = 1L;
                                        } else {
                                            jValueOf = Long.valueOf(l.longValue() + 1);
                                        }
                                        map.put(Long.valueOf(j2), jValueOf);
                                        if (hashSet.contains(Long.valueOf(j2))) {
                                            localMediaFolder = new LocalMediaFolder();
                                            localMediaFolder.j(j2);
                                            string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("bucket_display_name"));
                                            string3 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(str2));
                                            if (!map.containsKey(Long.valueOf(j2))) {
                                                long jLongValue2 = ((Long) map.get(Long.valueOf(j2))).longValue();
                                                String str4 = str;
                                                long j5 = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id"));
                                                localMediaFolder.o(string2);
                                                localMediaFolder.p(l8.s.c(Long.valueOf(jLongValue2)));
                                                localMediaFolder.m(j.k(j5, string3));
                                                localMediaFolder.n(string3);
                                                arrayList.add(localMediaFolder);
                                                hashSet.add(Long.valueOf(j2));
                                                str = str4;
                                                str2 = str2;
                                            }
                                        }
                                    }
                                }
                                iG = 0;
                                for (LocalMediaFolder localMediaFolder2 : arrayList) {
                                    int iC = l8.s.c(map.get(Long.valueOf(localMediaFolder2.a())));
                                    localMediaFolder2.p(iC);
                                    iG += iC;
                                }
                            } else {
                                String str5 = "bucket_id";
                                String str6 = "mime_type";
                                cursorQuery.moveToFirst();
                                int i2 = 0;
                                while (true) {
                                    String string4 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                                    String string5 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("bucket_display_name"));
                                    String str7 = str6;
                                    String string6 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(str7));
                                    String str8 = str5;
                                    long j6 = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow(str8));
                                    int i3 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("count"));
                                    LocalMediaFolder localMediaFolder3 = new LocalMediaFolder();
                                    localMediaFolder3.j(j6);
                                    localMediaFolder3.m(string4);
                                    localMediaFolder3.o(string5);
                                    localMediaFolder3.n(string6);
                                    localMediaFolder3.p(i3);
                                    arrayList.add(localMediaFolder3);
                                    i2 += i3;
                                    if (!cursorQuery.moveToNext()) {
                                        break;
                                    }
                                    str6 = str7;
                                    str5 = str8;
                                }
                                iG = i2;
                            }
                            LocalMediaFolder localMediaFolder4 = new LocalMediaFolder();
                            LocalMediaFolder localMediaFolderB = e.b(d.this.getContext(), d.this.a().Y);
                            if (localMediaFolderB != null) {
                                arrayList.add(localMediaFolderB);
                                long jLastModified = new File(localMediaFolderB.d()).lastModified();
                                iG += localMediaFolderB.g();
                                localMediaFolder4.l(new ArrayList());
                                if (cursorQuery.moveToFirst()) {
                                    localMediaFolder4.m(l.e() ? d.r(cursorQuery) : d.s(cursorQuery));
                                    localMediaFolder4.n(d.q(cursorQuery));
                                    if (jLastModified > (x7.d.c(localMediaFolder4.d()) ? new File(k.h(d.this.getContext(), Uri.parse(localMediaFolder4.d()))).lastModified() : new File(localMediaFolder4.d()).lastModified())) {
                                        localMediaFolder4.m(localMediaFolderB.d());
                                        localMediaFolder4.n(localMediaFolderB.e());
                                    }
                                }
                            } else if (cursorQuery.moveToFirst()) {
                                localMediaFolder4.m(l.e() ? d.r(cursorQuery) : d.s(cursorQuery));
                                localMediaFolder4.n(d.q(cursorQuery));
                            }
                            if (iG == 0) {
                                if (!cursorQuery.isClosed()) {
                                    cursorQuery.close();
                                }
                                return arrayList;
                            }
                            o.e(arrayList);
                            localMediaFolder4.p(iG);
                            localMediaFolder4.j(-1L);
                            if (TextUtils.isEmpty(d.this.a().c0)) {
                                if (d.this.a().a == x7.e.b()) {
                                    context = d.this.getContext();
                                    i = R.string.ps_all_audio;
                                } else {
                                    context = d.this.getContext();
                                    i = R.string.ps_camera_roll;
                                }
                                string = context.getString(i);
                            } else {
                                string = d.this.a().c0;
                            }
                            localMediaFolder4.o(string);
                            arrayList.add(0, localMediaFolder4);
                            if (d.this.a().m0 && d.this.a().a == x7.e.a()) {
                                d.this.J(arrayList);
                            }
                            if (!cursorQuery.isClosed()) {
                                cursorQuery.close();
                            }
                            return arrayList;
                        }
                        if (cursorQuery != null && !cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Log.i(e8.a.c, "loadAllMedia Data Error: " + e.getMessage());
                        if (!cursorQuery.isClosed()) {
                        }
                        return new ArrayList();
                    }
                } else if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return new ArrayList();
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
            LocalMedia.b();
            t tVar = this.f4h;
            if (tVar != null) {
                tVar.a(list);
            }
        }
    }

    public LocalMedia I(Cursor cursor, boolean z) {
        String str;
        int i;
        String[] strArr = e8.a.e;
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
        String string = cursor.getString(columnIndexOrThrow3);
        String string2 = cursor.getString(columnIndexOrThrow2);
        String strK = l.e() ? j.k(j2, string) : string2;
        if (TextUtils.isEmpty(string)) {
            string = x7.d.r();
        }
        if (a().f0) {
            if (x7.d.h(string)) {
                if (!TextUtils.isEmpty(string2) && !k.n(string2)) {
                    return null;
                }
            } else if (!k.l(string2)) {
                return null;
            }
        }
        if (string.endsWith("image/*")) {
            string = j.i(string2);
            str = strK;
            if (!a().E && x7.d.f(string)) {
                return null;
            }
        } else {
            str = strK;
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
        int i2 = cursor.getInt(columnIndexOrThrow4);
        int i3 = cursor.getInt(columnIndexOrThrow5);
        int i5 = cursor.getInt(columnIndexOrThrow12);
        if (i5 == 90 || i5 == 270) {
            i = cursor.getInt(columnIndexOrThrow5);
            i3 = cursor.getInt(columnIndexOrThrow4);
        } else {
            i = i2;
        }
        long j4 = cursor.getLong(columnIndexOrThrow6);
        long j5 = cursor.getLong(columnIndexOrThrow7);
        String string3 = cursor.getString(columnIndexOrThrow8);
        String string4 = cursor.getString(columnIndexOrThrow9);
        long j6 = cursor.getLong(columnIndexOrThrow10);
        long j9 = cursor.getLong(columnIndexOrThrow11);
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
            j9 = j9;
        }
        LocalMedia localMediaL = z ? LocalMedia.L() : LocalMedia.a();
        localMediaL.g0(j2);
        localMediaL.N(j6);
        localMediaL.n0(str);
        localMediaL.p0(string2);
        localMediaL.d0(string4);
        localMediaL.m0(string3);
        localMediaL.b0(j4);
        localMediaL.P(a().a);
        localMediaL.i0(string);
        localMediaL.u0(i);
        localMediaL.f0(i3);
        localMediaL.r0(j5);
        localMediaL.a0(j9);
        v vVar = PictureSelectionConfig.g1;
        if (vVar == null || !vVar.a(localMediaL)) {
            return localMediaL;
        }
        return null;
    }

    public final void J(List<LocalMediaFolder> list) throws Throwable {
        for (int i = 0; i < list.size(); i++) {
            LocalMediaFolder localMediaFolder = list.get(i);
            if (localMediaFolder != null) {
                String strP = p(localMediaFolder.a());
                if (!TextUtils.isEmpty(strP)) {
                    localMediaFolder.m(strP);
                }
            }
        }
    }

    public String p(long j2) throws Throwable {
        Throwable th;
        Exception e;
        Cursor cursor;
        Cursor cursorQuery;
        Cursor cursor2 = null;
        try {
            if (l.f()) {
                cursorQuery = e8.c.a(getContext().getContentResolver(), e8.a.d, new String[]{"_id", "mime_type", "_data"}, j.a(t(j2), u(j2), 1, 0, G()), null);
            } else {
                cursorQuery = getContext().getContentResolver().query(e8.a.d, new String[]{"_id", "mime_type", "_data"}, t(j2), u(j2), G() + " limit 1 offset 0");
            }
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        if (!cursorQuery.moveToFirst()) {
                            if (!cursorQuery.isClosed()) {
                                cursorQuery.close();
                            }
                            return null;
                        }
                        String strK = l.e() ? j.k(cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id")), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("mime_type"))) : cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                        if (!cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                        return strK;
                    }
                } catch (Exception e2) {
                    cursor = cursorQuery;
                    e = e2;
                    try {
                        e.printStackTrace();
                        if (cursor != null && !cursor.isClosed()) {
                            cursor.close();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor2 = cursor;
                        if (cursor2 != null && !cursor2.isClosed()) {
                            cursor2.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    cursor2 = cursorQuery;
                    th = th3;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null && !cursorQuery.isClosed()) {
                cursorQuery.close();
            }
        } catch (Exception e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th4) {
            th = th4;
        }
        return null;
    }

    public static String[] E(int i, long j2) {
        return j2 == -1 ? new String[]{String.valueOf(i)} : new String[]{String.valueOf(i), l8.s.g(Long.valueOf(j2))};
    }

    public static String q(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndexOrThrow("mime_type"));
    }

    public static String r(Cursor cursor) {
        return j.k(cursor.getLong(cursor.getColumnIndexOrThrow("_id")), cursor.getString(cursor.getColumnIndexOrThrow("mime_type")));
    }

    public static String s(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndexOrThrow("_data"));
    }

    public static String v(long j2, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str);
        sb.append(" OR ");
        sb.append("media_type");
        sb.append("=? AND ");
        sb.append(str2);
        sb.append(") AND ");
        if (j2 == -1) {
            sb.append(str3);
            return sb.toString();
        }
        sb.append("bucket_id");
        sb.append("=? AND ");
        sb.append(str3);
        return sb.toString();
    }

    public static String w(long j2, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str);
        sb.append(" AND ");
        sb.append(str2);
        sb.append(") AND ");
        if (j2 == -1) {
            sb.append(str3);
            return sb.toString();
        }
        sb.append("bucket_id");
        sb.append("=? AND ");
        sb.append(str3);
        return sb.toString();
    }

    public static String x(long j2, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        if (j2 == -1) {
            sb.append(str);
            sb.append(") AND ");
            sb.append(str2);
            return sb.toString();
        }
        sb.append(str);
        sb.append(") AND ");
        sb.append("bucket_id");
        sb.append("=? AND ");
        sb.append(str2);
        return sb.toString();
    }

    public static String y(long j2, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str);
        sb.append(" AND ");
        sb.append(str2);
        sb.append(") AND ");
        if (j2 == -1) {
            sb.append(str3);
            return sb.toString();
        }
        sb.append("bucket_id");
        sb.append("=? AND ");
        sb.append(str3);
        return sb.toString();
    }

    public final String B(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str3);
        sb.append(" OR ");
        sb.append("media_type");
        sb.append("=? AND ");
        sb.append(str);
        sb.append(") AND ");
        sb.append(str2);
        if (H()) {
            return sb.toString();
        }
        sb.append(")");
        sb.append(" GROUP BY (bucket_id");
        return sb.toString();
    }

    public final String C(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (H()) {
            sb.append("media_type");
            sb.append("=?");
            sb.append(str2);
            sb.append(" AND ");
            sb.append(str);
            return sb.toString();
        }
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str2);
        sb.append(") AND ");
        sb.append(str);
        sb.append(")");
        sb.append(" GROUP BY (bucket_id");
        return sb.toString();
    }

    public final String D(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (H()) {
            sb.append("media_type");
            sb.append("=?");
            sb.append(str2);
            sb.append(" AND ");
            sb.append(str);
            return sb.toString();
        }
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str2);
        sb.append(") AND ");
        sb.append(str);
        sb.append(")");
        sb.append(" GROUP BY (bucket_id");
        return sb.toString();
    }

    public final String F(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (H()) {
            sb.append("media_type");
            sb.append("=?");
            sb.append(str2);
            sb.append(" AND ");
            sb.append(str);
            return sb.toString();
        }
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str2);
        sb.append(") AND ");
        sb.append(str);
        sb.append(")");
        sb.append(" GROUP BY (bucket_id");
        return sb.toString();
    }

    public void f(t<LocalMediaFolder> tVar) {
        PictureThreadUtils.h(new c(tVar));
    }

    public void g(s<LocalMediaFolder> sVar) {
        PictureThreadUtils.h(new b(sVar));
    }

    public void h(long j2, int i, int i2, u<LocalMedia> uVar) {
        PictureThreadUtils.h(new a(j2, i2, i, uVar));
    }

    public String[] A() {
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

    public String G() {
        if (TextUtils.isEmpty(a().b0)) {
            return "date_modified DESC";
        }
        return a().b0;
    }

    public final boolean H() {
        if (l.e()) {
            return true;
        }
        return a().E0;
    }

    public final String t(long j2) {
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
                    return w(j2, strD, strB, strC);
                }
                return y(j2, strD, strB, strC);
            }
            return x(j2, strD, strC);
        }
        return v(j2, strD, strB, strC);
    }

    public final String[] u(long j2) {
        int i = a().a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return E(2, j2);
                }
                return E(3, j2);
            }
            return E(1, j2);
        }
        if (j2 == -1) {
            return new String[]{String.valueOf(1), String.valueOf(3)};
        }
        return new String[]{String.valueOf(1), String.valueOf(3), l8.s.g(Long.valueOf(j2))};
    }

    public String z() {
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
                    return C(strB, strD);
                }
                return F(strB, strD);
            }
            return D(strC, strD);
        }
        return B(strB, strC, strD);
    }
}
