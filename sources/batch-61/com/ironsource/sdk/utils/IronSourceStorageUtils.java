package com.ironsource.sdk.utils;

import android.content.Context;
import android.os.Build;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.n9;
import com.ironsource.qm;
import com.ironsource.rf;
import com.ironsource.rh;
import com.ironsource.wt;
import com.safedk.android.internal.partials.IronSourceFilesBridge;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class IronSourceStorageUtils {
    private static final String a = "supersonicads";
    private static wt b;
    private static boolean c;

    private static void a(Context context) {
        wt wtVar = b;
        if (wtVar != null && wtVar.b()) {
            deleteCacheDirectories(context);
        }
        wt wtVar2 = b;
        if (wtVar2 == null || !wtVar2.c()) {
            return;
        }
        deleteFilesDirectories(context);
    }

    private static void a(File file) {
        if (file != null) {
            deleteFolder(b(file).getPath());
        }
    }

    private static boolean a() {
        wt wtVar;
        return Build.VERSION.SDK_INT > 29 && (wtVar = b) != null && wtVar.a();
    }

    private static File b(Context context) {
        rf rfVarF = qm.S().f();
        wt wtVar = b;
        return (wtVar == null || !wtVar.d()) ? rfVarF.u(context) : rfVarF.e(context);
    }

    private static File b(File file) {
        StringBuilder sb = new StringBuilder();
        sb.append(file.getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append(a);
        sb.append(str);
        return new File(sb.toString());
    }

    public static String buildAbsolutePathToDirInCache(String str, String str2) {
        if (str2 == null) {
            return str;
        }
        return str + File.separator + str2;
    }

    public static JSONObject buildFilesMap(String str, String str2) {
        String name;
        File file = new File(str, str2);
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                try {
                    Object objC = c(file2);
                    if (objC instanceof JSONArray) {
                        name = "files";
                        jSONObjectJsonObjectInit.put(name, c(file2));
                    } else if (objC instanceof JSONObject) {
                        name = file2.getName();
                        jSONObjectJsonObjectInit.put(name, c(file2));
                    }
                } catch (JSONException e) {
                    n9.d().a(e);
                    IronLog.INTERNAL.error(e.toString());
                }
            }
        }
        return jSONObjectJsonObjectInit;
    }

    public static JSONObject buildFilesMapOfDirectory(rh rhVar, JSONObject jSONObject) throws Exception {
        String name;
        JSONObject jSONObjectBuildFilesMapOfDirectory;
        if (rhVar == null || !rhVar.isDirectory()) {
            return IronSourceVideoBridge.jsonObjectInit();
        }
        File[] fileArrListFiles = rhVar.listFiles();
        if (fileArrListFiles == null) {
            return IronSourceVideoBridge.jsonObjectInit();
        }
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        for (File file : fileArrListFiles) {
            rh rhVar2 = new rh(file.getPath());
            if (rhVar2.isFile()) {
                name = rhVar2.getName();
                jSONObjectBuildFilesMapOfDirectory = rhVar2.a();
                if (jSONObject.has(name)) {
                    jSONObjectBuildFilesMapOfDirectory = SDKUtils.mergeJSONObjects(jSONObjectBuildFilesMapOfDirectory, jSONObject.getJSONObject(name));
                }
            } else {
                if (rhVar2.isDirectory()) {
                    name = rhVar2.getName();
                    jSONObjectBuildFilesMapOfDirectory = buildFilesMapOfDirectory(rhVar2, jSONObject);
                }
            }
            jSONObjectJsonObjectInit.put(name, jSONObjectBuildFilesMapOfDirectory);
        }
        return jSONObjectJsonObjectInit;
    }

    private static File c(Context context) {
        rf rfVarF = qm.S().f();
        wt wtVar = b;
        return (wtVar == null || !wtVar.d()) ? rfVarF.x(context) : rfVarF.k(context);
    }

    private static Object c(File file) {
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        JSONArray jSONArray = new JSONArray();
        try {
            if (file.isFile()) {
                jSONArray.put(file.getName());
                return jSONArray;
            }
            for (File file2 : file.listFiles()) {
                if (file2.isDirectory()) {
                    jSONObjectJsonObjectInit.put(file2.getName(), c(file2));
                } else {
                    jSONArray.put(file2.getName());
                    jSONObjectJsonObjectInit.put("files", jSONArray);
                }
            }
            return jSONObjectJsonObjectInit;
        } catch (JSONException e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    public static void deleteCacheDirectories(Context context) {
        rf rfVarF = qm.S().f();
        a(rfVarF.e(context));
        a(rfVarF.k(context));
    }

    public static synchronized boolean deleteFile(rh rhVar) {
        if (!rhVar.exists()) {
            return false;
        }
        return rhVar.delete();
    }

    public static void deleteFilesDirectories(Context context) {
        rf rfVarF = qm.S().f();
        a(rfVarF.u(context));
        a(rfVarF.x(context));
    }

    public static synchronized boolean deleteFolder(String str) {
        File file;
        file = new File(str);
        return deleteFolderContentRecursive(file) && file.delete();
    }

    public static boolean deleteFolderContentRecursive(File file) {
        File[] fileArrListFiles = file.listFiles();
        boolean zDeleteFolderContentRecursive = true;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    zDeleteFolderContentRecursive &= deleteFolderContentRecursive(file2);
                }
                if (!file2.delete()) {
                    zDeleteFolderContentRecursive = false;
                }
            }
        }
        return zDeleteFolderContentRecursive;
    }

    public static void ensurePathSafety(File file, String str) throws Exception {
        wt wtVar = b;
        if (wtVar == null || !wtVar.e()) {
            String canonicalPath = new File(str).getCanonicalPath();
            String canonicalPath2 = file.getCanonicalPath();
            if (canonicalPath2.startsWith(canonicalPath)) {
                return;
            }
            throw new Exception("illegal path access" + canonicalPath2);
        }
    }

    public static String getCachedFilesMap(String str, String str2) {
        JSONObject jSONObjectBuildFilesMap = buildFilesMap(str, str2);
        try {
            jSONObjectBuildFilesMap.put("path", str2);
        } catch (JSONException e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        return jSONObjectBuildFilesMap.toString();
    }

    public static String getDiskCacheDirPath(Context context) {
        File fileB;
        if (!a() || !SDKUtils.isExternalStorageAvailable() || (fileB = b(context)) == null || !fileB.canWrite()) {
            return c(context).getPath();
        }
        c = true;
        return fileB.getPath();
    }

    public static ArrayList<rh> getFilesInFolderRecursive(rh rhVar) {
        if (rhVar == null || !rhVar.isDirectory()) {
            return new ArrayList<>();
        }
        ArrayList<rh> arrayList = new ArrayList<>();
        File[] fileArrListFiles = rhVar.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                rh rhVar2 = new rh(file.getPath());
                if (rhVar2.isDirectory()) {
                    arrayList.addAll(getFilesInFolderRecursive(rhVar2));
                }
                if (rhVar2.isFile()) {
                    arrayList.add(rhVar2);
                }
            }
        }
        return arrayList;
    }

    public static String getNetworkStorageDir(Context context) {
        File fileB = b(new File(getDiskCacheDirPath(context)));
        if (!fileB.exists()) {
            fileB.mkdir();
        }
        return fileB.getPath();
    }

    public static long getTotalSizeOfDir(rh rhVar) {
        long totalSizeOfDir;
        long j = 0;
        if (rhVar != null && rhVar.isDirectory()) {
            File[] fileArrListFiles = rhVar.listFiles();
            if (fileArrListFiles == null) {
                return 0L;
            }
            for (File file : fileArrListFiles) {
                rh rhVar2 = new rh(file.getPath());
                if (rhVar2.isFile()) {
                    totalSizeOfDir = rhVar2.length();
                } else {
                    if (rhVar2.isDirectory()) {
                        totalSizeOfDir = getTotalSizeOfDir(rhVar2);
                    }
                }
                j += totalSizeOfDir;
            }
        }
        return j;
    }

    public static void initializeCacheDirectory(Context context, wt wtVar) {
        b = wtVar;
        a(context);
    }

    public static boolean isPathExist(String str, String str2) {
        return new File(str, str2).exists();
    }

    public static boolean isUxt() {
        return c;
    }

    public static String makeDir(String str) {
        File file = new File(str);
        if (file.exists() || file.mkdirs()) {
            return file.getPath();
        }
        return null;
    }

    public static String readFile(rh rhVar) throws Exception {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new FileReader(rhVar));
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                return sb.toString();
            }
            sb.append(line);
            sb.append('\n');
        }
    }

    public static boolean renameFile(String str, String str2) throws Exception {
        return new File(str).renameTo(new File(str2));
    }

    public static int saveFile(byte[] bArr, String str) throws Exception {
        FileOutputStream fileOutputStreamFileOutputStreamCtor = IronSourceFilesBridge.fileOutputStreamCtor(new File(str));
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            byte[] bArr2 = new byte[102400];
            int i = 0;
            while (true) {
                int i2 = byteArrayInputStream.read(bArr2);
                if (i2 == -1) {
                    fileOutputStreamFileOutputStreamCtor.close();
                    byteArrayInputStream.close();
                    return i;
                }
                fileOutputStreamFileOutputStreamCtor.write(bArr2, 0, i2);
                i += i2;
            }
        } catch (Throwable th) {
            fileOutputStreamFileOutputStreamCtor.close();
            byteArrayInputStream.close();
            throw th;
        }
    }
}
