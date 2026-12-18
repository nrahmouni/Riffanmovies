package l7;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.SparseArray;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import t7.f;

/* JADX INFO: compiled from: SqliteDatabaseImpl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class d implements l7.a {
    public final SQLiteDatabase a = new e(t7.c.a()).getWritableDatabase();

    /* JADX INFO: compiled from: SqliteDatabaseImpl.java */
    public class a implements l7.a.InterfaceC0003a {
        public final SparseArray<FileDownloadModel> a;
        public b b;
        public final SparseArray<FileDownloadModel> c;
        public final SparseArray<List<q7.a>> d;

        public a(d dVar) {
            this(null, null);
        }

        @Override // l7.a.InterfaceC0003a
        public void b(FileDownloadModel fileDownloadModel) {
        }

        public a(SparseArray<FileDownloadModel> sparseArray, SparseArray<List<q7.a>> sparseArray2) {
            this.a = new SparseArray<>();
            this.c = sparseArray;
            this.d = sparseArray2;
        }

        @Override // l7.a.InterfaceC0003a
        public void a(FileDownloadModel fileDownloadModel) {
            SparseArray<FileDownloadModel> sparseArray = this.c;
            if (sparseArray != null) {
                sparseArray.put(fileDownloadModel.e(), fileDownloadModel);
            }
        }

        @Override // l7.a.InterfaceC0003a
        public void d(int i, FileDownloadModel fileDownloadModel) {
            this.a.put(i, fileDownloadModel);
        }

        @Override // java.lang.Iterable
        public Iterator<FileDownloadModel> iterator() {
            b bVar = d.this.new b();
            this.b = bVar;
            return bVar;
        }

        @Override // l7.a.InterfaceC0003a
        public void k() {
            b bVar = this.b;
            if (bVar != null) {
                bVar.b();
            }
            int size = this.a.size();
            if (size < 0) {
                return;
            }
            d.this.a.beginTransaction();
            for (int i = 0; i < size; i++) {
                try {
                    int iKeyAt = this.a.keyAt(i);
                    FileDownloadModel fileDownloadModel = this.a.get(iKeyAt);
                    d.this.a.delete("filedownloader", "_id = ?", new String[]{String.valueOf(iKeyAt)});
                    d.this.a.insert("filedownloader", null, fileDownloadModel.B());
                    if (fileDownloadModel.a() > 1) {
                        List<q7.a> listL = d.this.l(iKeyAt);
                        if (listL.size() > 0) {
                            d.this.a.delete("filedownloaderConnection", "id = ?", new String[]{String.valueOf(iKeyAt)});
                            for (q7.a aVar : listL) {
                                aVar.i(fileDownloadModel.e());
                                d.this.a.insert("filedownloaderConnection", null, aVar.l());
                            }
                        }
                    }
                } catch (Throwable th) {
                    d.this.a.endTransaction();
                    throw th;
                }
            }
            SparseArray<FileDownloadModel> sparseArray = this.c;
            if (sparseArray != null && this.d != null) {
                int size2 = sparseArray.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    int iE = this.c.valueAt(i2).e();
                    List<q7.a> listL2 = d.this.l(iE);
                    if (listL2 != null && listL2.size() > 0) {
                        this.d.put(iE, listL2);
                    }
                }
            }
            d.this.a.setTransactionSuccessful();
            d.this.a.endTransaction();
        }
    }

    /* JADX INFO: compiled from: SqliteDatabaseImpl.java */
    public class b implements Iterator<FileDownloadModel> {
        public final Cursor a;
        public final List<Integer> b = new ArrayList();
        public int c;

        public b() {
            this.a = d.this.a.rawQuery("SELECT * FROM filedownloader", null);
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public FileDownloadModel next() {
            FileDownloadModel fileDownloadModelS = d.s(this.a);
            this.c = fileDownloadModelS.e();
            return fileDownloadModelS;
        }

        public void b() {
            this.a.close();
            if (this.b.isEmpty()) {
                return;
            }
            String strJoin = TextUtils.join(", ", this.b);
            if (t7.d.a) {
                t7.d.a(this, "delete %s", new Object[]{strJoin});
            }
            d.this.a.execSQL(f.o("DELETE FROM %s WHERE %s IN (%s);", new Object[]{"filedownloader", "_id", strJoin}));
            d.this.a.execSQL(f.o("DELETE FROM %s WHERE %s IN (%s);", new Object[]{"filedownloaderConnection", kf.b.ATTR_ID, strJoin}));
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.moveToNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.b.add(Integer.valueOf(this.c));
        }
    }

    @Override // l7.a
    public void e(int i) {
    }

    @Override // l7.a
    public void h(int i) {
    }

    @Override // l7.a
    public FileDownloadModel m(int i) throws Throwable {
        Throwable th;
        Cursor cursorRawQuery;
        try {
            cursorRawQuery = this.a.rawQuery(f.o("SELECT * FROM %s WHERE %s = ?", new Object[]{"filedownloader", "_id"}), new String[]{Integer.toString(i)});
            try {
                if (!cursorRawQuery.moveToNext()) {
                    cursorRawQuery.close();
                    return null;
                }
                FileDownloadModel fileDownloadModelS = s(cursorRawQuery);
                cursorRawQuery.close();
                return fileDownloadModelS;
            } catch (Throwable th2) {
                th = th2;
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            cursorRawQuery = null;
        }
    }

    @Override // l7.a
    public void update(FileDownloadModel fileDownloadModel) {
        if (fileDownloadModel == null) {
            t7.d.i(this, "update but model == null!", new Object[0]);
        } else if (m(fileDownloadModel.e()) == null) {
            insert(fileDownloadModel);
        } else {
            this.a.update("filedownloader", fileDownloadModel.B(), "_id = ? ", new String[]{String.valueOf(fileDownloadModel.e())});
        }
    }

    public static FileDownloadModel s(Cursor cursor) {
        FileDownloadModel fileDownloadModel = new FileDownloadModel();
        fileDownloadModel.v(cursor.getInt(cursor.getColumnIndex("_id")));
        fileDownloadModel.A(cursor.getString(cursor.getColumnIndex("url")));
        fileDownloadModel.w(cursor.getString(cursor.getColumnIndex("path")), cursor.getShort(cursor.getColumnIndex("pathAsDirectory")) == 1);
        fileDownloadModel.y((byte) cursor.getShort(cursor.getColumnIndex("status")));
        fileDownloadModel.x(cursor.getLong(cursor.getColumnIndex("sofar")));
        fileDownloadModel.z(cursor.getLong(cursor.getColumnIndex("total")));
        fileDownloadModel.t(cursor.getString(cursor.getColumnIndex("errMsg")));
        fileDownloadModel.s(cursor.getString(cursor.getColumnIndex("etag")));
        fileDownloadModel.u(cursor.getString(cursor.getColumnIndex("filename")));
        fileDownloadModel.r(cursor.getInt(cursor.getColumnIndex("connectionCount")));
        return fileDownloadModel;
    }

    @Override // l7.a
    public void a(int i, Throwable th) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("errMsg", th.toString());
        contentValues.put("status", (Byte) (byte) 5);
        update(i, contentValues);
    }

    @Override // l7.a
    public void b(int i, String str, long j2, long j4, int i2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("sofar", Long.valueOf(j2));
        contentValues.put("total", Long.valueOf(j4));
        contentValues.put("etag", str);
        contentValues.put("connectionCount", Integer.valueOf(i2));
        update(i, contentValues);
    }

    @Override // l7.a
    public void c(int i, int i2, long j2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("currentOffset", Long.valueOf(j2));
        this.a.update("filedownloaderConnection", contentValues, "id = ? AND connectionIndex = ?", new String[]{Integer.toString(i), Integer.toString(i2)});
    }

    @Override // l7.a
    public void clear() {
        this.a.delete("filedownloader", null, null);
        this.a.delete("filedownloaderConnection", null, null);
    }

    @Override // l7.a
    public void d(int i) {
        this.a.execSQL("DELETE FROM filedownloaderConnection WHERE id = " + i);
    }

    @Override // l7.a
    public l7.a.InterfaceC0003a f() {
        return new a(this);
    }

    @Override // l7.a
    public void i(int i, Throwable th, long j2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("errMsg", th.toString());
        contentValues.put("status", (Byte) (byte) -1);
        contentValues.put("sofar", Long.valueOf(j2));
        update(i, contentValues);
    }

    @Override // l7.a
    public void insert(FileDownloadModel fileDownloadModel) {
        this.a.insert("filedownloader", null, fileDownloadModel.B());
    }

    @Override // l7.a
    public void j(int i, long j2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Byte) (byte) 3);
        contentValues.put("sofar", Long.valueOf(j2));
        update(i, contentValues);
    }

    @Override // l7.a
    public void k(int i, long j2, String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Byte) (byte) 2);
        contentValues.put("total", Long.valueOf(j2));
        contentValues.put("etag", str);
        contentValues.put("filename", str2);
        update(i, contentValues);
    }

    @Override // l7.a
    public List<q7.a> l(int i) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = this.a.rawQuery(f.o("SELECT * FROM %s WHERE %s = ?", new Object[]{"filedownloaderConnection", kf.b.ATTR_ID}), new String[]{Integer.toString(i)});
            while (cursorRawQuery.moveToNext()) {
                q7.a aVar = new q7.a();
                aVar.i(i);
                aVar.j(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("connectionIndex")));
                aVar.k(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("startOffset")));
                aVar.g(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("currentOffset")));
                aVar.h(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("endOffset")));
                arrayList.add(aVar);
            }
            cursorRawQuery.close();
            return arrayList;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    @Override // l7.a
    public void n(int i, int i2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("connectionCount", Integer.valueOf(i2));
        this.a.update("filedownloader", contentValues, "_id = ? ", new String[]{Integer.toString(i)});
    }

    @Override // l7.a
    public void o(int i, long j2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Byte) (byte) -2);
        contentValues.put("sofar", Long.valueOf(j2));
        update(i, contentValues);
    }

    @Override // l7.a
    public void p(q7.a aVar) {
        this.a.insert("filedownloaderConnection", null, aVar.l());
    }

    @Override // l7.a
    public boolean remove(int i) {
        return this.a.delete("filedownloader", "_id = ?", new String[]{String.valueOf(i)}) != 0;
    }

    public l7.a.InterfaceC0003a t(SparseArray<FileDownloadModel> sparseArray, SparseArray<List<q7.a>> sparseArray2) {
        return new a(sparseArray, sparseArray2);
    }

    @Override // l7.a
    public void g(int i, long j2) {
        remove(i);
    }

    private void update(int i, ContentValues contentValues) {
        this.a.update("filedownloader", contentValues, "_id = ? ", new String[]{String.valueOf(i)});
    }
}
