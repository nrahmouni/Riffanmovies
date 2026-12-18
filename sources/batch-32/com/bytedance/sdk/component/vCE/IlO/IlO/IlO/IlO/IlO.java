package com.bytedance.sdk.component.vCE.IlO.IlO.IlO.IlO;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.sdk.component.vCE.IlO.lEW;
import com.safedk.android.internal.partials.PangleVideoBridge;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class IlO extends EO {
    private final Context EO;
    public List<String> IlO;
    private com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO tV;

    public byte EO() {
        return (byte) 2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0024 */
    public int IlO() {
        int i = 0;
        Cursor cursorIlO = null;
        try {
            cursorIlO = com.bytedance.sdk.component.vCE.IlO.IlO.IlO.EO.IlO(Cc(), MY(), new String[]{"count(1)"}, null, null, null, null, null);
            if (cursorIlO != null) {
                cursorIlO.moveToFirst();
                i = cursorIlO.getInt(0);
            }
        } catch (Exception unused) {
        } finally {
            if (cursorIlO != null) {
                try {
                    cursorIlO.close();
                } catch (Exception unused2) {
                }
            }
        }
        return i;
    }

    public String MY() {
        com.bytedance.sdk.component.vCE.IlO.IlO.Cc ccTV = lEW.Bc().tV();
        if (ccTV != null) {
            return ccTV.MY();
        }
        return null;
    }

    public byte tV() {
        return (byte) 0;
    }

    public IlO(Context context, com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO ilO) {
        super(context);
        this.IlO = new ArrayList();
        this.EO = context;
        this.tV = ilO;
        if (ilO == null) {
            this.tV = com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO.EO();
        }
    }

    public void MY(List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        for (com.bytedance.sdk.component.vCE.IlO.tV.IlO ilO : list) {
            linkedList.add(ilO.EO());
            com.bytedance.sdk.component.vCE.IlO.EO.IlO.NV(ilO);
        }
        MY();
        linkedList.size();
        com.bytedance.sdk.component.vCE.IlO.IlO.IlO.EO.IlO(Cc(), "DELETE FROM " + MY() + " WHERE " + IlO("id", linkedList, 1000, true));
        EO(linkedList);
    }

    public List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> IlO(int i, String str) {
        String str2;
        String[] strArr;
        String str3;
        String str4;
        Cursor cursorIlO;
        Throwable th;
        long jIlO = com.bytedance.sdk.component.vCE.IlO.MY.IlO.IlO(i, Cc());
        MY();
        if (jIlO <= 0) {
            jIlO = 1;
        } else if (jIlO > 100) {
            jIlO = 100;
        }
        String str5 = str + " DESC limit " + jIlO;
        ArrayList arrayList = new ArrayList();
        this.IlO.clear();
        long jCl = lEW.Bc().cl();
        if (jCl > 0) {
            strArr = new String[]{String.valueOf(System.currentTimeMillis() - jCl)};
            str2 = "gen_time>?";
        } else {
            str2 = null;
            strArr = null;
        }
        if (com.bytedance.sdk.component.vCE.IlO.EO.IlO.tV() && tV() == 3) {
            str3 = "id";
            str4 = "value";
            cursorIlO = com.bytedance.sdk.component.vCE.IlO.IlO.IlO.EO.IlO(Cc(), MY(), new String[]{"id", "value", "encrypt", "channel"}, str2, strArr, null, null, str5);
        } else {
            str3 = "id";
            str4 = "value";
            cursorIlO = com.bytedance.sdk.component.vCE.IlO.IlO.IlO.EO.IlO(Cc(), MY(), new String[]{str3, str4, "encrypt"}, str2, strArr, null, null, str5);
        }
        Cursor cursor = cursorIlO;
        if (cursor != null) {
            try {
                com.bytedance.sdk.component.vCE.IlO.Cc ccZPa = lEW.Bc().zPa();
                while (cursor.moveToNext()) {
                    try {
                        String string = cursor.getString(cursor.getColumnIndex(str3));
                        String string2 = cursor.getString(cursor.getColumnIndex(str4));
                        int i2 = cursor.getInt(cursor.getColumnIndex("encrypt"));
                        int i3 = (com.bytedance.sdk.component.vCE.IlO.EO.IlO.tV() && tV() == 3) ? cursor.getInt(cursor.getColumnIndex("channel")) : 0;
                        try {
                            if (i2 == 1) {
                                string2 = ccZPa.IlO(string2);
                            }
                            if (TextUtils.isEmpty(string2)) {
                                this.IlO.add(string);
                            } else {
                                if (arrayList.size() > 100) {
                                    break;
                                }
                                JSONObject jSONObjectJsonObjectInit = PangleVideoBridge.jsonObjectInit(string2);
                                com.bytedance.sdk.component.vCE.IlO.tV.IlO.IlO ilO = new com.bytedance.sdk.component.vCE.IlO.tV.IlO.IlO(string, jSONObjectJsonObjectInit);
                                ilO.IlO(tV());
                                ilO.MY(EO());
                                if (com.bytedance.sdk.component.vCE.IlO.EO.IlO.tV() && tV() == 3) {
                                    ilO.IlO(i3);
                                }
                                com.bytedance.sdk.component.vCE.IlO.EO.IlO.IlO(jSONObjectJsonObjectInit, ilO);
                                arrayList.add(ilO);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            th.getMessage();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                try {
                    cursor.close();
                    if (!this.IlO.isEmpty()) {
                        IlO(this.IlO);
                        this.IlO.clear();
                    }
                } catch (Exception unused) {
                }
            } catch (Throwable th4) {
                try {
                    cursor.close();
                    if (!this.IlO.isEmpty()) {
                        IlO(this.IlO);
                        this.IlO.clear();
                    }
                } catch (Exception unused2) {
                }
                throw th4;
            }
        }
        MY();
        arrayList.size();
        return arrayList;
    }

    private void MY(int i, long j) {
        if (j > 0 || i > 0) {
            com.bytedance.sdk.component.vCE.IlO.IlO.IlO.EO.IlO(Cc(), MY(), "gen_time <? OR retry >?", new String[]{String.valueOf(System.currentTimeMillis() - j), String.valueOf(i)});
            MY();
        }
    }

    public static String MY(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    public List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> IlO(String str) {
        com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO ilO = this.tV;
        if (ilO == null) {
            return new ArrayList();
        }
        return IlO(ilO.MY(), str);
    }

    public void IlO(List<String> list) {
        MY();
        list.size();
        com.bytedance.sdk.component.vCE.IlO.IlO.IlO.EO.IlO(Cc(), "DELETE FROM " + MY() + " WHERE " + IlO("id", list, 1000, true));
        com.bytedance.sdk.component.vCE.IlO.EO.MY.IlO(com.bytedance.sdk.component.vCE.IlO.MY.tV.tV.wD(), list.size());
        EO(list);
    }

    public void IlO(int i, long j) {
        MY(i, j);
    }

    public boolean IlO(int i) {
        if (this.tV == null) {
            return false;
        }
        int iIlO = IlO();
        int iIlO2 = this.tV.IlO();
        MY();
        if (com.bytedance.sdk.component.vCE.IlO.EO.IlO.EO() && (i == 1 || i == 2)) {
            return iIlO > 0;
        }
        return iIlO >= iIlO2;
    }

    private static String IlO(String str, List<?> list, int i, boolean z) {
        int i2;
        String str2 = z ? " IN " : " NOT IN ";
        String str3 = z ? " OR " : " AND ";
        int iMin = Math.min(i, 1000);
        int size = list.size();
        if (size % iMin == 0) {
            i2 = size / iMin;
        } else {
            i2 = (size / iMin) + 1;
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 * iMin;
            String strIlO = IlO(TextUtils.join("','", list.subList(i4, Math.min(i4 + iMin, size))), "");
            if (i3 != 0) {
                sb.append(str3);
            }
            sb.append(str);
            sb.append(str2);
            sb.append("('");
            sb.append(strIlO);
            sb.append("')");
        }
        return IlO(sb.toString(), str + str2 + "('')");
    }

    private static String IlO(String str, String str2) {
        return !TextUtils.isEmpty(str) ? str : str2;
    }
}
