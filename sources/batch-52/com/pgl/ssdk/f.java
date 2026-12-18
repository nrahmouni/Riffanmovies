package com.pgl.ssdk;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import com.pgl.ssdk.ces.out.PglSSCallBack;
import com.pgl.ssdk.ces.out.PglSSManager;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class f {
    public static long a = 28800;
    public static int b = 5;

    public static long a(long j, InputStream inputStream) throws IOException {
        if (j != -1) {
            return j;
        }
        long j2 = 0;
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return j2;
            }
            j2 += (long) i;
        }
    }

    public static void a(JSONObject jSONObject, String str, List<String> list, boolean z) {
        if (jSONObject == null || list == null || list.isEmpty()) {
            return;
        }
        try {
            if (z) {
                jSONObject.put(str + "_size", list.size());
            }
            jSONObject.put(str, n.a(list));
        } catch (JSONException unused) {
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static synchronized void c() {
        try {
            if (d()) {
                String strC = v.c();
                if (TextUtils.isEmpty(strC)) {
                    return;
                }
                File file = new File(strC);
                if (file.exists()) {
                    JSONObject jSONObjectA = a(file, true);
                    jSONObjectA.put("apk_info", v.b());
                    jSONObjectA.put("app_name", b0.d(z.b()));
                    PglSSManager pglSSManager = PglSSManager.getInstance();
                    if (pglSSManager == null) {
                        t0.a(String.valueOf(jSONObjectA));
                        return;
                    }
                    PglSSCallBack pglCallBack = pglSSManager.getPglCallBack();
                    if (pglCallBack != null) {
                        pglCallBack.reportSoftDecData("detailed_app_info", jSONObjectA.toString());
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static boolean e() {
        boolean z = b == 100;
        if (z) {
            return z;
        }
        return ((int) ((Math.random() * 100.0d) + 1.0d)) <= b;
    }

    public static long b() {
        Context contextB = z.b();
        if (contextB == null) {
            return 0L;
        }
        long jA = w0.a(contextB, "pgl_frt", 0L);
        if (jA == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            w0.b(contextB, "pgl_frt", jCurrentTimeMillis);
            return jCurrentTimeMillis;
        }
        return jA;
    }

    private static boolean d() {
        int iA = w0.a(z.b(), "pgl_is_hit", 0);
        t0.a("hitsTimes " + iA);
        if (iA > 0) {
            return false;
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - b();
        t0.a("runningTime ".concat(String.valueOf(jCurrentTimeMillis)));
        if (jCurrentTimeMillis < a) {
            return false;
        }
        w0.b(z.b(), "pgl_is_hit", 1);
        return e();
    }

    private static JSONObject a(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (String str : list) {
            if (str.endsWith(".png")) {
                arrayList2.add(str.substring(0, str.lastIndexOf(".png")));
            } else if (str.endsWith(".xml")) {
                arrayList.add(str.substring(0, str.lastIndexOf(".xml")));
            } else {
                arrayList3.add(str);
            }
        }
        a(jSONObject, "xml", arrayList, true);
        a(jSONObject, "png", arrayList2, true);
        a(jSONObject, "other", arrayList3, true);
        return jSONObject;
    }

    public static JSONObject a() throws JSONException {
        String[] strArr;
        Context contextB = z.b();
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (contextB == null) {
            return jSONObject;
        }
        ApplicationInfo applicationInfo = contextB.getApplicationInfo();
        String str = applicationInfo.nativeLibraryDir;
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                    for (File file2 : fileArrListFiles) {
                        arrayList.add(file2.getName());
                    }
                }
                if ("arm64".equals(file.getName())) {
                    a(jSONObject2, "v8a", arrayList, false);
                } else {
                    a(jSONObject2, "v7a", arrayList, false);
                }
                if (jSONObject2.length() > 0) {
                    jSONObject.put("lib", jSONObject2);
                }
            }
        }
        if (!arrayList.isEmpty() || (strArr = applicationInfo.splitPublicSourceDirs) == null) {
            return jSONObject;
        }
        for (String str2 : strArr) {
            if (str2.endsWith("armeabi-v7a.apk") || str2.endsWith("arm64_v8a.apk")) {
                File file3 = new File(str2);
                return file3.exists() ? a(file3, false) : jSONObject;
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008e */
    /* JADX WARN: Code duplicated, block: B:28:0x0096 */
    /* JADX WARN: Code duplicated, block: B:44:0x00ef */
    /* JADX WARN: Code duplicated, block: B:46:0x00f7 */
    /* JADX WARN: Code duplicated, block: B:49:0x0106 */
    /* JADX WARN: Code duplicated, block: B:51:0x010e */
    /* JADX WARN: Code duplicated, block: B:54:0x011d */
    /* JADX WARN: Code duplicated, block: B:56:0x0125 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static JSONObject a(File file, boolean z) {
        ZipFile zipFile;
        ?? A;
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ?? arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        JSONObject jSONObject3 = new JSONObject();
        try {
            zipFile = new ZipFile(file);
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                while (enumerationEntries.hasMoreElements()) {
                    try {
                        ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                        if (zipEntryNextElement != null) {
                            String name = zipEntryNextElement.getName();
                            if (!TextUtils.isEmpty(name) || !zipEntryNextElement.isDirectory()) {
                                String[] strArrSplit = name.split("/");
                                long size = zipEntryNextElement.getSize();
                                Enumeration<? extends ZipEntry> enumeration = enumerationEntries;
                                if (name.startsWith("res/drawable/")) {
                                    jSONObject = jSONObject2;
                                    if (name.length() > 13) {
                                        arrayList2.add(strArrSplit[2]);
                                    } else if (!name.startsWith("res/") && strArrSplit.length == 2) {
                                        arrayList3.add(strArrSplit[1]);
                                    } else if (!name.startsWith("assets/") && strArrSplit.length >= 2) {
                                        arrayList.add(strArrSplit[1]);
                                        if (name.startsWith("assets/assets/resources/native/") && strArrSplit.length >= 6 && jSONObject3.length() < 10) {
                                            if (!TextUtils.isEmpty(strArrSplit[4]) && !jSONObject3.has(strArrSplit[4])) {
                                                jSONObject3.put(strArrSplit[4], a(size, zipFile.getInputStream(zipEntryNextElement)));
                                            } else if (jSONObject3.has(strArrSplit[4])) {
                                                jSONObject3.put(strArrSplit[4], jSONObject3.getLong(strArrSplit[4]) + a(size, zipFile.getInputStream(zipEntryNextElement)));
                                            }
                                        }
                                    } else if (!name.startsWith("lib/armeabi/") && name.length() > 12) {
                                        arrayList4.add(strArrSplit[2]);
                                    } else if (!name.startsWith("lib/armeabi-v7a/") && name.length() > 16) {
                                        arrayList5.add(strArrSplit[2]);
                                    } else if (name.startsWith("lib/arm64-v8a/") && name.length() > 14) {
                                        arrayList6.add(strArrSplit[2]);
                                    }
                                } else {
                                    jSONObject = jSONObject2;
                                    if (!name.startsWith("res/")) {
                                        if (!name.startsWith("assets/")) {
                                            if (!name.startsWith("lib/armeabi/")) {
                                                if (!name.startsWith("lib/armeabi-v7a/")) {
                                                    if (name.startsWith("lib/arm64-v8a/")) {
                                                        arrayList6.add(strArrSplit[2]);
                                                    }
                                                } else if (name.startsWith("lib/arm64-v8a/")) {
                                                    arrayList6.add(strArrSplit[2]);
                                                }
                                            } else if (!name.startsWith("lib/armeabi-v7a/")) {
                                                if (name.startsWith("lib/arm64-v8a/")) {
                                                    arrayList6.add(strArrSplit[2]);
                                                }
                                            } else if (name.startsWith("lib/arm64-v8a/")) {
                                                arrayList6.add(strArrSplit[2]);
                                            }
                                        } else if (!name.startsWith("lib/armeabi/")) {
                                            if (!name.startsWith("lib/armeabi-v7a/")) {
                                                if (name.startsWith("lib/arm64-v8a/")) {
                                                    arrayList6.add(strArrSplit[2]);
                                                }
                                            } else if (name.startsWith("lib/arm64-v8a/")) {
                                                arrayList6.add(strArrSplit[2]);
                                            }
                                        } else if (!name.startsWith("lib/armeabi-v7a/")) {
                                            if (name.startsWith("lib/arm64-v8a/")) {
                                                arrayList6.add(strArrSplit[2]);
                                            }
                                        } else if (name.startsWith("lib/arm64-v8a/")) {
                                            arrayList6.add(strArrSplit[2]);
                                        }
                                    } else if (!name.startsWith("assets/")) {
                                        if (!name.startsWith("lib/armeabi/")) {
                                            if (!name.startsWith("lib/armeabi-v7a/")) {
                                                if (name.startsWith("lib/arm64-v8a/")) {
                                                    arrayList6.add(strArrSplit[2]);
                                                }
                                            } else if (name.startsWith("lib/arm64-v8a/")) {
                                                arrayList6.add(strArrSplit[2]);
                                            }
                                        } else if (!name.startsWith("lib/armeabi-v7a/")) {
                                            if (name.startsWith("lib/arm64-v8a/")) {
                                                arrayList6.add(strArrSplit[2]);
                                            }
                                        } else if (name.startsWith("lib/arm64-v8a/")) {
                                            arrayList6.add(strArrSplit[2]);
                                        }
                                    } else if (!name.startsWith("lib/armeabi/")) {
                                        if (!name.startsWith("lib/armeabi-v7a/")) {
                                            if (name.startsWith("lib/arm64-v8a/")) {
                                                arrayList6.add(strArrSplit[2]);
                                            }
                                        } else if (name.startsWith("lib/arm64-v8a/")) {
                                            arrayList6.add(strArrSplit[2]);
                                        }
                                    } else if (!name.startsWith("lib/armeabi-v7a/")) {
                                        if (name.startsWith("lib/arm64-v8a/")) {
                                            arrayList6.add(strArrSplit[2]);
                                        }
                                    } else if (name.startsWith("lib/arm64-v8a/")) {
                                        arrayList6.add(strArrSplit[2]);
                                    }
                                }
                                enumerationEntries = enumeration;
                                jSONObject2 = jSONObject;
                            }
                        }
                    } catch (Throwable unused) {
                        arrayList5 = jSONObject;
                    }
                }
                jSONObject = jSONObject2;
                JSONObject jSONObject4 = new JSONObject();
                a(jSONObject4, "eabi", arrayList4, false);
                a(jSONObject4, "v7a", arrayList5, false);
                a(jSONObject4, "v8a", arrayList6, false);
                try {
                    if (jSONObject4.length() > 0) {
                        JSONObject jSONObject5 = jSONObject;
                        jSONObject5.put("lib", jSONObject4);
                        arrayList5 = jSONObject5;
                    } else {
                        arrayList5 = jSONObject;
                    }
                    A = (!z || jSONObject4.length() > 0) ? arrayList5 : a();
                    try {
                        if (jSONObject3.length() > 0) {
                            A.put("cocos", jSONObject3);
                        }
                        a(A, "assets", arrayList, false);
                        JSONObject jSONObjectA = a(arrayList2);
                        if (jSONObjectA != null && jSONObjectA.length() > 0) {
                            A.put("drawable", jSONObjectA);
                        }
                        JSONObject jSONObjectA2 = a(arrayList3);
                        if (jSONObjectA2 != null && jSONObjectA2.length() > 0) {
                            A.put("res", jSONObjectA2);
                        }
                    } catch (Throwable unused2) {
                        if (zipFile != null) {
                        }
                        return A;
                    }
                } catch (Throwable unused3) {
                    A = arrayList5;
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (IOException unused4) {
                        }
                    }
                    return A;
                }
            } catch (Throwable unused5) {
                arrayList5 = jSONObject2;
            }
        } catch (Throwable unused6) {
            arrayList5 = jSONObject2;
            zipFile = null;
        }
        try {
            zipFile.close();
        } catch (IOException unused7) {
        }
        return A;
    }
}
