package com.bytedance.sdk.openadsdk.multipro.IlO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.vCE.IlO.vCE;
import com.bytedance.sdk.openadsdk.core.Cc;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.multipro.tV;
import com.bytedance.sdk.openadsdk.utils.zLG;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class IlO {
    public static vCE IlO;
    private static final ConcurrentHashMap<String, Object> MY = new ConcurrentHashMap<>();

    public static vCE IlO(Context context) {
        try {
            if (context == null) {
                cl.IlO();
            }
            if (IlO == null) {
                if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
                    IlO = vCE.IlO.IlO(com.bytedance.sdk.openadsdk.multipro.aidl.IlO.IlO().IlO(5));
                } else {
                    IlO = com.bytedance.sdk.openadsdk.multipro.aidl.IlO.vCE.MY();
                }
            }
        } catch (Throwable unused) {
            zLG.lEW("binder error");
        }
        return IlO;
    }

    private static String IlO() {
        return tV.MY + "/t_db/ttopensdk.db/";
    }

    public static void IlO(Context context, String str, ContentValues contentValues) {
        if (contentValues == null || TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (IlO(str)) {
            try {
                try {
                    if (!com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
                        Cc.IlO(context).IlO().IlO(str, null, contentValues);
                        return;
                    }
                    vCE vceIlO = IlO(context);
                    if (vceIlO != null) {
                        vceIlO.IlO(Uri.parse(IlO() + str), contentValues);
                    }
                } catch (Throwable unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static int IlO(Context context, String str, String str2, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        synchronized (IlO(str)) {
            try {
                try {
                    if (!com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
                        return Cc.IlO(context).IlO().IlO(str, str2, strArr);
                    }
                    vCE vceIlO = IlO(context);
                    if (vceIlO != null) {
                        return vceIlO.IlO(Uri.parse(IlO() + str), str2, strArr);
                    }
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static int IlO(Context context, String str, ContentValues contentValues, String str2, String[] strArr) {
        if (contentValues != null && !TextUtils.isEmpty(str)) {
            synchronized (IlO(str)) {
                try {
                    try {
                        if (!com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
                            return Cc.IlO(context).IlO().IlO(str, contentValues, str2, strArr);
                        }
                        vCE vceIlO = IlO(context);
                        if (vceIlO != null) {
                            return vceIlO.IlO(Uri.parse(IlO() + str), contentValues, str2, strArr);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return 0;
    }

    public static Map<String, List<String>> IlO(Context context, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (IlO(str)) {
            try {
                try {
                    if (!com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
                        return IlO(Cc.IlO(context).IlO().IlO(str, strArr, str2, strArr2, str3, str4, str5));
                    }
                    vCE vceIlO = IlO(context);
                    if (vceIlO != null) {
                        return vceIlO.IlO(Uri.parse(IlO() + str), strArr, str2, strArr2, str5);
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static Map<String, List<String>> IlO(Cursor cursor) {
        HashMap map = new HashMap();
        if (cursor != null) {
            try {
                String[] columnNames = cursor.getColumnNames();
                while (cursor.getCount() > 0 && cursor.moveToNext()) {
                    for (String str : columnNames) {
                        if (!map.containsKey(str)) {
                            map.put(str, new LinkedList());
                        }
                        ((List) map.get(str)).add(cursor.getString(cursor.getColumnIndex(str)));
                    }
                }
            } catch (Throwable unused) {
            }
            cursor.close();
        }
        return map;
    }

    private static Object IlO(String str) {
        Object obj;
        ConcurrentHashMap<String, Object> concurrentHashMap = MY;
        Object obj2 = concurrentHashMap.get(str);
        if (obj2 != null) {
            return obj2;
        }
        synchronized (IlO.class) {
            obj = concurrentHashMap.get(str);
            if (obj == null) {
                obj = new Object();
                concurrentHashMap.put(str, obj);
            }
        }
        return obj;
    }
}
