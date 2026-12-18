package com.inmobi.media;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.text.Regex;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class s4 {
    public static final /* synthetic */ int a = 0;

    public static final ArrayList a(Context context) {
        File databasePath;
        wh.p.g(context, "context");
        ArrayList arrayList = new ArrayList();
        String[] strArrDatabaseList = context.databaseList();
        if (strArrDatabaseList != null && strArrDatabaseList.length != 0) {
            for (String str : strArrDatabaseList) {
                wh.p.d(str);
                if (new Regex("com\\.im_([0-9]+\\.){3}db").matches(str)) {
                    int i = u3.a;
                    if (!wh.p.b(str, "com.im_10.8.3.db") && (databasePath = context.getDatabasePath(str)) != null && databasePath.exists() && !context.deleteDatabase(str)) {
                        arrayList.add(str);
                    }
                }
            }
        }
        return arrayList;
    }

    public static final boolean b(Context context) {
        wh.p.g(context, "context");
        ConcurrentHashMap concurrentHashMap = e6.b;
        wh.p.g("carb_store", "fileKey");
        wh.p.g("aes_key_store", "fileKey");
        wh.p.g("mraid_js_store", "fileKey");
        wh.p.g("omid_js_store", "fileKey");
        wh.p.g("user_info_store", "fileKey");
        wh.p.g("coppa_store", "fileKey");
        wh.p.g("gesture_info_store", "fileKey");
        wh.p.g("display_info_store", "fileKey");
        wh.p.g("unified_id_info_store", "fileKey");
        wh.p.g("app_bundle_store", "fileKey");
        wh.p.g("pub_signals_store", "fileKey");
        wh.p.g("CrashSession-store", "fileKey");
        Iterator it = jh.s.k(new String[]{"com.im.keyValueStore.carb_store", "com.im.keyValueStore.aes_key_store", "com.im.keyValueStore.mraid_js_store", "com.im.keyValueStore.omid_js_store", "com.im.keyValueStore.user_info_store", "com.im.keyValueStore.coppa_store", "com.im.keyValueStore.gesture_info_store", "com.im.keyValueStore.display_info_store", "com.im.keyValueStore.unified_id_info_store", "com.im.keyValueStore.app_bundle_store", "com.im.keyValueStore.pub_signals_store", "com.im.keyValueStore.CrashSession-store"}).iterator();
        while (it.hasNext()) {
            context.deleteSharedPreferences((String) it.next());
        }
        return !a(context).isEmpty();
    }

    public static final void a(File file) {
        wh.p.g(file, "path");
        try {
            if (file.exists()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2.isDirectory()) {
                            wh.p.d(file2);
                            a(file2);
                        } else if (file2.delete()) {
                            wh.p.f("s4", "TAG");
                            file2.getName();
                        }
                    }
                }
                if (file.delete()) {
                    wh.p.f("s4", "TAG");
                    file.getName();
                }
            }
        } catch (Exception unused) {
            wh.p.f("s4", "TAG");
        }
    }
}
