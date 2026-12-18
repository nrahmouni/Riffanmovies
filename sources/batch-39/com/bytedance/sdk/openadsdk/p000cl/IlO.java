package com.bytedance.sdk.openadsdk.p000cl;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.bytedance.sdk.openadsdk.BusMonitorDependWrapper;
import com.bytedance.sdk.openadsdk.cl.MY;
import com.bytedance.sdk.openadsdk.cl.tV;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class IlO {
    private static final long Cc = System.currentTimeMillis();
    private static Context tV;
    private Boolean EO;
    private MY IlO;
    private com.bytedance.sdk.openadsdk.cl.EO.IlO MY;
    private int vCE = 0;
    private final ArrayList<tV> Bc = new ArrayList<>();
    private Runnable lEW = new Runnable() { // from class: com.bytedance.sdk.openadsdk.cl.IlO.2
        @Override // java.lang.Runnable
        public void run() {
            IlO ilO = IlO.this;
            ilO.EO = Boolean.valueOf(ilO.IlO.isMonitorOpen());
            if (IlO.this.EO.booleanValue()) {
                IlO ilO2 = IlO.this;
                ilO2.IlO(ilO2.Bc);
                IlO.this.Bc.clear();
            }
        }
    };
    private Runnable DmF = new Runnable() { // from class: com.bytedance.sdk.openadsdk.cl.IlO.4
        @Override // java.lang.Runnable
        public void run() {
            Throwable th;
            String str;
            AnonymousClass4 anonymousClass4 = this;
            String str2 = "is_init";
            try {
                SQLiteDatabase sQLiteDatabaseMY = com.bytedance.sdk.openadsdk.cl.IlO.IlO.MY();
                if (sQLiteDatabaseMY != null) {
                    String[] strArr = {"_id", "sdk_version", "scene", "start_count", "success_count", "fail_count", "rit", "tag", "label", "timestamp", "mediation", "is_init", "extra"};
                    try {
                        String str3 = "extra";
                        String[] strArr2 = {String.valueOf(IlO.Cc)};
                        int iMax = Math.max(10, IlO.this.IlO.getOnceLogCount());
                        int i = iMax > 100 ? 10 : iMax;
                        Cursor cursorQuery = sQLiteDatabaseMY.query("monitor_table", strArr, "timestamp <= ?", strArr2, null, null, null, String.valueOf(i));
                        if (cursorQuery != null) {
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            while (cursorQuery.moveToNext()) {
                                try {
                                    int i2 = i;
                                    com.bytedance.sdk.openadsdk.cl.MY.IlO ilO = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                                    if (cursorQuery.getColumnIndex("_id") >= 0) {
                                        long j2 = cursorQuery.getLong(cursorQuery.getColumnIndex("_id"));
                                        ilO.IlO(j2);
                                        arrayList2.add(String.valueOf(j2));
                                    }
                                    if (cursorQuery.getColumnIndex("sdk_version") >= 0) {
                                        ilO.IlO(cursorQuery.getString(cursorQuery.getColumnIndex("sdk_version")));
                                    }
                                    if (cursorQuery.getColumnIndex("scene") >= 0) {
                                        ilO.MY(cursorQuery.getString(cursorQuery.getColumnIndex("scene")));
                                    }
                                    if (cursorQuery.getColumnIndex("start_count") >= 0) {
                                        ilO.IlO(cursorQuery.getInt(cursorQuery.getColumnIndex("start_count")));
                                    }
                                    if (cursorQuery.getColumnIndex("success_count") >= 0) {
                                        ilO.MY(cursorQuery.getInt(cursorQuery.getColumnIndex("success_count")));
                                    }
                                    if (cursorQuery.getColumnIndex("fail_count") >= 0) {
                                        ilO.EO(cursorQuery.getInt(cursorQuery.getColumnIndex("fail_count")));
                                    }
                                    if (cursorQuery.getColumnIndex("rit") >= 0) {
                                        ilO.EO(cursorQuery.getString(cursorQuery.getColumnIndex("rit")));
                                    }
                                    if (cursorQuery.getColumnIndex("tag") >= 0) {
                                        ilO.tV(cursorQuery.getString(cursorQuery.getColumnIndex("tag")));
                                    }
                                    if (cursorQuery.getColumnIndex("label") >= 0) {
                                        ilO.Cc(cursorQuery.getString(cursorQuery.getColumnIndex("label")));
                                    }
                                    if (cursorQuery.getColumnIndex("mediation") >= 0) {
                                        ilO.vCE(cursorQuery.getString(cursorQuery.getColumnIndex("mediation")));
                                    }
                                    String str4 = str2;
                                    if (cursorQuery.getColumnIndex(str4) >= 0) {
                                        ilO.tV(cursorQuery.getInt(cursorQuery.getColumnIndex(str4)));
                                    }
                                    String str5 = str3;
                                    if (cursorQuery.getColumnIndex(str5) >= 0) {
                                        ilO.Bc(cursorQuery.getString(cursorQuery.getColumnIndex(str5)));
                                    }
                                    arrayList.add(ilO);
                                    anonymousClass4 = this;
                                    str3 = str5;
                                    i = i2;
                                    str2 = str2;
                                } catch (Throwable th2) {
                                    th = th2;
                                    str = "BusMonitorCenter";
                                    Log.e(str, th.getMessage());
                                }
                            }
                            int i3 = i;
                            cursorQuery.close();
                            str = "BusMonitorCenter";
                            try {
                                Log.i(str, "exec upload ...");
                                if (arrayList.isEmpty()) {
                                    return;
                                }
                                try {
                                    IlO.this.IlO.onMonitorUpload(arrayList);
                                    SQLiteDatabase sQLiteDatabaseIlO = com.bytedance.sdk.openadsdk.cl.IlO.IlO.IlO();
                                    if (sQLiteDatabaseIlO != null && sQLiteDatabaseIlO.isOpen()) {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("_id IN (");
                                        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                            sb.append("?");
                                            if (i4 < arrayList2.size() - 1) {
                                                sb.append(",");
                                            }
                                        }
                                        sb.append(")");
                                        sQLiteDatabaseIlO.delete("monitor_table", sb.toString(), (String[]) arrayList2.toArray(new String[0]));
                                        if (IlO.this.MY != null) {
                                            IlO.this.MY.IlO(IlO.Cc);
                                        }
                                    }
                                    if (arrayList.size() < i3 || IlO.this.vCE > 1000) {
                                        return;
                                    }
                                    IlO.this.IlO(false);
                                } catch (Throwable th3) {
                                    th = th3;
                                    Log.e(str, th.getMessage());
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                str = "BusMonitorCenter";
            }
        }
    };

    private boolean EO() {
        if (this.EO == null) {
            MY my = this.IlO;
            if (my != null && my.getContext() != null && this.IlO.getHandler() != null) {
                return true;
            }
        } else {
            MY my2 = this.IlO;
            if (my2 != null && my2.getContext() != null && this.IlO.isMonitorOpen() && this.IlO.getHandler() != null) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ int tV(IlO ilO) {
        int i = ilO.vCE;
        ilO.vCE = i + 1;
        return i;
    }

    private IlO(MY my) {
        try {
            this.IlO = new BusMonitorDependWrapper(my);
            this.MY = new com.bytedance.sdk.openadsdk.cl.EO.IlO(my.getContext());
            tV = my.getContext();
        } catch (Throwable th) {
            Log.e("BusMonitorCenter", th.getMessage());
        }
    }

    public static IlO IlO(MY my) {
        return new IlO(my);
    }

    public static Context IlO() {
        Context context = tV;
        return context != null ? context : BusMonitorDependWrapper.getReflectContext();
    }

    public void IlO(final tV tVVar) {
        if (tVVar == null || !EO()) {
            return;
        }
        this.IlO.getHandler().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.cl.IlO.1
            @Override // java.lang.Runnable
            public void run() {
                IlO ilO = IlO.this;
                ilO.EO = Boolean.valueOf(ilO.IlO.isMonitorOpen());
                if (IlO.this.EO.booleanValue()) {
                    IlO.this.Bc.add(tVVar);
                    if (IlO.this.Bc.size() >= 10) {
                        IlO ilO2 = IlO.this;
                        ilO2.IlO(ilO2.Bc);
                        IlO.this.Bc.clear();
                    }
                }
            }
        });
        this.IlO.getHandler().removeCallbacks(this.lEW);
        this.IlO.getHandler().postDelayed(this.lEW, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x010b */
    public void IlO(List<tV> list) {
        Throwable th;
        com.bytedance.sdk.openadsdk.cl.MY.IlO ilOGeneratorModel;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            if (list != null) {
                try {
                    if (!list.isEmpty()) {
                        SQLiteDatabase sQLiteDatabaseIlO = com.bytedance.sdk.openadsdk.cl.IlO.IlO.IlO();
                        if (sQLiteDatabaseIlO != null) {
                            try {
                                sQLiteDatabaseIlO.beginTransaction();
                                char c2 = 0;
                                int i = 0;
                                while (i < list.size()) {
                                    tV tVVar = list.get(i);
                                    if (tVVar == null || (ilOGeneratorModel = tVVar.generatorModel()) == null) {
                                        i = i;
                                    } else {
                                        String string = new StringBuilder("sdk_version = ? AND scene = ? AND rit = ? AND tag = ? AND label = ? AND mediation = ? AND is_init = ? AND extra = ?").toString();
                                        String[] strArr = new String[8];
                                        strArr[c2] = ilOGeneratorModel.MY();
                                        strArr[1] = ilOGeneratorModel.EO();
                                        strArr[2] = ilOGeneratorModel.Bc();
                                        strArr[3] = ilOGeneratorModel.lEW();
                                        strArr[4] = ilOGeneratorModel.DmF();
                                        strArr[5] = ilOGeneratorModel.EV();
                                        strArr[6] = String.valueOf(ilOGeneratorModel.rp());
                                        strArr[7] = ilOGeneratorModel.hp();
                                        Cursor cursorQuery = sQLiteDatabaseIlO.query("monitor_table", new String[]{"_id", "sdk_version", "scene", "start_count", "success_count", "fail_count", "rit", "tag", "label", "timestamp", "mediation", "is_init", "extra"}, string, strArr, null, null, null);
                                        if (cursorQuery != null) {
                                            if (cursorQuery.moveToNext()) {
                                                int columnIndex = cursorQuery.getColumnIndex("_id");
                                                if (columnIndex >= 0) {
                                                    ilOGeneratorModel.IlO(cursorQuery.getLong(columnIndex));
                                                }
                                                int columnIndex2 = cursorQuery.getColumnIndex("start_count");
                                                if (columnIndex2 >= 0) {
                                                    ilOGeneratorModel.IlO(cursorQuery.getInt(columnIndex2) + ilOGeneratorModel.tV());
                                                }
                                                int columnIndex3 = cursorQuery.getColumnIndex("success_count");
                                                if (columnIndex3 >= 0) {
                                                    ilOGeneratorModel.MY(cursorQuery.getInt(columnIndex3) + ilOGeneratorModel.Cc());
                                                }
                                                int columnIndex4 = cursorQuery.getColumnIndex("fail_count");
                                                if (columnIndex4 >= 0) {
                                                    ilOGeneratorModel.EO(cursorQuery.getInt(columnIndex4) + ilOGeneratorModel.vCE());
                                                }
                                                int columnIndex5 = cursorQuery.getColumnIndex("timestamp");
                                                if (columnIndex5 >= 0) {
                                                    ilOGeneratorModel.MY(Math.min(cursorQuery.getLong(columnIndex5), ilOGeneratorModel.NV()));
                                                }
                                            }
                                            cursorQuery.close();
                                        } else {
                                            i = i;
                                        }
                                        ContentValues contentValues = new ContentValues();
                                        if (ilOGeneratorModel.IlO() > 0) {
                                            contentValues.put("_id", Long.valueOf(ilOGeneratorModel.IlO()));
                                        }
                                        contentValues.put("sdk_version", ilOGeneratorModel.MY());
                                        contentValues.put("scene", ilOGeneratorModel.EO());
                                        contentValues.put("start_count", Integer.valueOf(ilOGeneratorModel.tV()));
                                        contentValues.put("success_count", Integer.valueOf(ilOGeneratorModel.Cc()));
                                        contentValues.put("fail_count", Integer.valueOf(ilOGeneratorModel.vCE()));
                                        contentValues.put("rit", ilOGeneratorModel.Bc());
                                        contentValues.put("tag", ilOGeneratorModel.lEW());
                                        contentValues.put("label", ilOGeneratorModel.DmF());
                                        contentValues.put("timestamp", Long.valueOf(ilOGeneratorModel.NV()));
                                        contentValues.put("mediation", ilOGeneratorModel.EV());
                                        contentValues.put("is_init", Integer.valueOf(ilOGeneratorModel.rp()));
                                        contentValues.put("extra", ilOGeneratorModel.hp());
                                        sQLiteDatabaseIlO.insertWithOnConflict("monitor_table", null, contentValues, 5);
                                    }
                                    i++;
                                    c2 = 0;
                                }
                                Log.i("BusMonitorCenter", "exec save size = " + list.size());
                                sQLiteDatabaseIlO.setTransactionSuccessful();
                            } catch (Throwable th2) {
                                th = th2;
                                sQLiteDatabase = sQLiteDatabaseIlO;
                                try {
                                    Log.e("BusMonitorCenter", th.getMessage());
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.endTransaction();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th3) {
                                    if (sQLiteDatabase != null) {
                                        try {
                                            sQLiteDatabase.endTransaction();
                                            throw th3;
                                        } catch (Throwable th4) {
                                            Log.e("BusMonitorCenter", th4.getMessage());
                                            throw th3;
                                        }
                                    }
                                    throw th3;
                                }
                            }
                        }
                        sQLiteDatabase = sQLiteDatabaseIlO;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            }
            if (sQLiteDatabase != null) {
                sQLiteDatabase.endTransaction();
            }
        } catch (Throwable th6) {
            Log.e("BusMonitorCenter", th6.getMessage());
        }
    }

    public void IlO(final boolean z) {
        MY my = this.IlO;
        if (my == null || my.getHandler() == null || this.IlO.getContext() == null || this.MY == null || !this.IlO.isMonitorOpen()) {
            return;
        }
        this.IlO.getHandler().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.cl.IlO.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    IlO.tV(IlO.this);
                    if (z) {
                        long jIlO = IlO.this.MY.IlO();
                        if (jIlO == 0) {
                            IlO.this.MY.IlO(System.currentTimeMillis());
                            return;
                        } else if (IlO.Cc - jIlO < IlO.this.IlO.getUploadIntervalTime()) {
                            return;
                        }
                    }
                    if (IlO.this.IlO.getHandler() != null) {
                        IlO.this.IlO.getHandler().post(IlO.this.DmF);
                    }
                } catch (Throwable th) {
                    Log.e("BusMonitorCenter", th.getMessage());
                }
            }
        }, Math.max(this.IlO.getOnceLogInterval(), 10000));
    }
}
