package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SameFileTool.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class m0 extends u {
    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, int i) {
        try {
            if (d(new File(str)) > i * 1048576) {
                f(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } catch (Throwable unused) {
            o0.b("SameFileTool", "clean memory failed");
        }
    }

    public static File[] c(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                return file.listFiles();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static String d(String str) {
        return !TextUtils.isEmpty(str) ? SameMD5.getMD5(z0.b(str.trim())) : "";
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004a */
    /* JADX WARN: Code duplicated, block: B:29:0x004f */
    /* JADX WARN: Code duplicated, block: B:40:0x0055 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    public static String e(File file) throws Throwable {
        Throwable th;
        IOException e;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            if (file == 0) {
                return null;
            }
            try {
                bufferedReader = new BufferedReader(new FileReader(file));
                try {
                    try {
                        file = new StringBuffer();
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                file.append(line + "\n");
                            } catch (IOException e2) {
                                e = e2;
                                try {
                                    e.printStackTrace();
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                        file = file;
                                    }
                                    if (file != 0) {
                                        return file.toString();
                                    }
                                    return null;
                                } catch (Throwable th2) {
                                    th = th2;
                                    bufferedReader2 = bufferedReader;
                                    bufferedReader = bufferedReader2;
                                    if (bufferedReader != null) {
                                        try {
                                            bufferedReader.close();
                                        } catch (IOException unused) {
                                        }
                                    }
                                    throw th;
                                }
                            }
                        }
                        bufferedReader.close();
                        file = file;
                    } catch (Throwable th3) {
                        th = th3;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException e3) {
                    e = e3;
                    file = 0;
                }
            } catch (IOException e4) {
                e = e4;
                file = 0;
                bufferedReader = null;
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = bufferedReader2;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        } catch (IOException unused4) {
        }
        if (file != 0) {
            return file.toString();
        }
        return null;
    }

    /* JADX INFO: compiled from: SameFileTool.java */
    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                com.mbridge.msdk.setting.g gVarD = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
                if (gVarD == null) {
                    gVarD = com.mbridge.msdk.setting.h.b().a();
                }
                m0.b(com.mbridge.msdk.foundation.same.directory.e.b(com.mbridge.msdk.foundation.same.directory.c.j), gVarD.N());
                m0.a(System.currentTimeMillis() - ((long) (gVarD.e() * 1000)));
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: compiled from: SameFileTool.java */
    public class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    m0.b(com.mbridge.msdk.foundation.same.directory.e.b(com.mbridge.msdk.foundation.same.directory.c.c));
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: compiled from: SameFileTool.java */
    public class c implements FileFilter {
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            if (!file.isHidden() || file.isDirectory()) {
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: SameFileTool.java */
    public class d implements Comparator<File> {
        @Override // java.util.Comparator
        public boolean equals(Object obj) {
            return true;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public int compare(File file, File file2) {
            long jLastModified = file.lastModified() - file2.lastModified();
            if (jLastModified > 0) {
                return 1;
            }
            if (jLastModified == 0) {
                return 0;
            }
            return -1;
        }
    }

    public static void a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            com.mbridge.msdk.setting.g gVarD = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
            if (gVarD == null) {
                gVarD = com.mbridge.msdk.setting.h.b().a();
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - ((long) (gVarD.e() * 1000));
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2.lastModified() + jCurrentTimeMillis < jCurrentTimeMillis2) {
                            a(file2);
                            try {
                                File file3 = new File(str + ".zip");
                                if (file3.exists() && file3.isFile()) {
                                    a(file3);
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            }
        } catch (Exception unused2) {
        }
    }

    public static void f(String str) {
        try {
            ArrayList<File> arrayListB = b(new File(str));
            Collections.sort(arrayListB, new d());
            int size = (arrayListB.size() - 1) / 2;
            for (int i = 0; i < size; i++) {
                File file = arrayListB.get(i);
                if (file.exists() && file.isFile()) {
                    file.delete();
                }
            }
        } catch (Exception unused) {
            o0.b("SameFileTool", "del memory failed");
        }
    }

    private static long c(File file) throws Exception {
        Throwable th;
        FileInputStream fileInputStream;
        Exception e;
        long jAvailable = 0;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    if (file.exists()) {
                        fileInputStream = new FileInputStream(file);
                        try {
                            jAvailable = fileInputStream.available();
                            fileInputStream2 = fileInputStream;
                        } catch (Exception e2) {
                            e = e2;
                            fileInputStream2 = fileInputStream;
                            e.printStackTrace();
                            if (fileInputStream2 != null) {
                                fileInputStream2.close();
                            }
                            return jAvailable;
                        } catch (Throwable th2) {
                            th = th2;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Exception e3) {
                                    e3.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } else {
                        file.createNewFile();
                        o0.b("获取文件大小", "文件不存在!");
                    }
                    if (fileInputStream2 != null) {
                        fileInputStream2.close();
                    }
                } catch (Exception e4) {
                    e = e4;
                }
                return jAvailable;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
            }
        } catch (Exception e5) {
            e5.printStackTrace();
        }
    }

    private static long d(File file) throws Exception {
        long jC;
        File[] fileArrListFiles = file.listFiles();
        long j = 0;
        if (fileArrListFiles != null) {
            for (int i = 0; i < fileArrListFiles.length; i++) {
                if (fileArrListFiles[i].isDirectory()) {
                    jC = d(fileArrListFiles[i]);
                } else {
                    jC = c(fileArrListFiles[i]);
                }
                j += jC;
            }
        }
        return j;
    }

    public static void b() {
        new Thread(new b()).start();
    }

    public static void b(String str) {
        try {
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                for (File file2 : c(str)) {
                    if (file2.exists() && file2.isFile()) {
                        file2.delete();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean e(String str) {
        if (com.mbridge.msdk.foundation.same.image.e.a(str)) {
            return false;
        }
        File file = new File(str);
        return file.exists() && file.isFile();
    }

    private static ArrayList<File> b(File file) {
        ArrayList<File> arrayList = new ArrayList<>();
        for (File file2 : file.listFiles(new c())) {
            if (!file2.isDirectory()) {
                arrayList.add(file2);
            } else {
                arrayList.addAll(b(file2));
            }
        }
        return arrayList;
    }

    public static void a() {
        a aVar = new a();
        if (com.mbridge.msdk.foundation.controller.d.a().e()) {
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(aVar);
        } else {
            aVar.run();
        }
    }

    public static void a(long j) {
        try {
            for (File file : b(new File(com.mbridge.msdk.foundation.same.directory.e.b(com.mbridge.msdk.foundation.same.directory.c.j)))) {
                if (file.lastModified() < j && file.exists() && file.isFile()) {
                    file.delete();
                }
            }
        } catch (Throwable th) {
            o0.b("SameFileTool", th.getMessage(), th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0151 */
    /* JADX WARN: Code duplicated, block: B:147:0x0176 */
    /* JADX WARN: Code duplicated, block: B:161:0x0164 */
    /* JADX WARN: Code duplicated, block: B:165:0x0180 */
    /* JADX WARN: Code duplicated, block: B:171:0x015a */
    /* JADX WARN: Code duplicated, block: B:197:? */
    public static String b(String str, String str2) throws Throwable {
        Throwable th;
        InputStream inputStream;
        IOException iOException;
        InputStream inputStream2;
        FileOutputStream fileOutputStreamFileOutputStreamCtor;
        IOException e;
        Throwable th2;
        if (str == null || str2 == null) {
            return "unzip srcFile or destDir is null ";
        }
        if (!str2.endsWith("/")) {
            str2 = str2 + "/";
        }
        File file = new File(str);
        if (!file.exists()) {
            return "unzip file not exists";
        }
        FileOutputStream fileOutputStream = null;
        InputStream inputStream3 = null;
        FileOutputStream fileOutputStream2 = null;
        try {
            ZipFile zipFile = new ZipFile(file);
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            FileOutputStream fileOutputStream3 = null;
            while (true) {
                try {
                    try {
                        String canonicalPath = "";
                        if (enumerationEntries.hasMoreElements()) {
                            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                            if (zipEntryNextElement == null) {
                                if (inputStream3 != null) {
                                    try {
                                        inputStream3.close();
                                    } catch (IOException e2) {
                                        o0.b("SameFileTool", "unzip error", e2);
                                    }
                                }
                                if (fileOutputStream3 != null) {
                                    try {
                                        fileOutputStream3.close();
                                    } catch (IOException e3) {
                                        o0.b("SameFileTool", "unzip error", e3);
                                    }
                                }
                                return "unzip zipEntry is null";
                            }
                            String name = zipEntryNextElement.getName();
                            if (!TextUtils.isEmpty(name) && !name.startsWith("..") && !name.startsWith("../")) {
                                File file2 = new File(str2 + name);
                                try {
                                    canonicalPath = file2.getCanonicalPath();
                                } catch (IOException unused) {
                                }
                                if (!TextUtils.isEmpty(canonicalPath) && canonicalPath.startsWith(str2) && !canonicalPath.startsWith("..") && !canonicalPath.startsWith("../")) {
                                    if (zipEntryNextElement.isDirectory()) {
                                        file2.mkdirs();
                                    } else {
                                        if (file2.getParentFile() != null && !file2.getParentFile().exists()) {
                                            file2.getParentFile().mkdirs();
                                        }
                                        fileOutputStreamFileOutputStreamCtor = MintegralFilesBridge.fileOutputStreamCtor(file2);
                                        try {
                                            inputStream3 = zipFile.getInputStream(zipEntryNextElement);
                                            byte[] bArr = new byte[1024];
                                            while (true) {
                                                int i = inputStream3.read(bArr, 0, 1024);
                                                if (i == -1) {
                                                    break;
                                                }
                                                fileOutputStreamFileOutputStreamCtor.write(bArr, 0, i);
                                                fileOutputStreamFileOutputStreamCtor.flush();
                                            }
                                            fileOutputStream3 = fileOutputStreamFileOutputStreamCtor;
                                        } catch (IOException e4) {
                                            e = e4;
                                            try {
                                                if (MBridgeConstans.DEBUG) {
                                                    o0.b("SameFileTool", "unzip error", e);
                                                }
                                                String message = e.getMessage();
                                                if (inputStream3 != null) {
                                                    try {
                                                        inputStream3.close();
                                                    } catch (IOException e5) {
                                                        o0.b("SameFileTool", "unzip error", e5);
                                                    }
                                                }
                                                if (fileOutputStreamFileOutputStreamCtor != null) {
                                                    try {
                                                        fileOutputStreamFileOutputStreamCtor.close();
                                                    } catch (IOException e6) {
                                                        o0.b("SameFileTool", "unzip error", e6);
                                                    }
                                                }
                                                return message;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                inputStream = inputStream3;
                                                fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                                                fileOutputStreamFileOutputStreamCtor = fileOutputStream;
                                                inputStream3 = inputStream;
                                                th2 = th;
                                                if (inputStream3 != null) {
                                                    try {
                                                        inputStream3.close();
                                                    } catch (IOException e7) {
                                                        o0.b("SameFileTool", "unzip error", e7);
                                                    }
                                                }
                                                if (fileOutputStreamFileOutputStreamCtor != null) {
                                                    try {
                                                        fileOutputStreamFileOutputStreamCtor.close();
                                                        throw th2;
                                                    } catch (IOException e8) {
                                                        o0.b("SameFileTool", "unzip error", e8);
                                                        throw th2;
                                                    }
                                                }
                                                throw th2;
                                            }
                                        } catch (Throwable th4) {
                                            th2 = th4;
                                        }
                                    }
                                }
                                if (inputStream3 != null) {
                                    try {
                                        inputStream3.close();
                                    } catch (IOException e9) {
                                        o0.b("SameFileTool", "unzip error", e9);
                                    }
                                }
                                if (fileOutputStream3 != null) {
                                    try {
                                        fileOutputStream3.close();
                                    } catch (IOException e10) {
                                        o0.b("SameFileTool", "unzip error", e10);
                                    }
                                }
                                return "unzip zipEntry canonicalPath is not available";
                            }
                            if (inputStream3 != null) {
                                try {
                                    inputStream3.close();
                                } catch (IOException e11) {
                                    o0.b("SameFileTool", "unzip error", e11);
                                }
                            }
                            if (fileOutputStream3 != null) {
                                try {
                                    fileOutputStream3.close();
                                } catch (IOException e12) {
                                    o0.b("SameFileTool", "unzip error", e12);
                                }
                            }
                            return "unzip zipEntry name is not available";
                        }
                        zipFile.close();
                        if (inputStream3 != null) {
                            try {
                                inputStream3.close();
                            } catch (IOException e13) {
                                o0.b("SameFileTool", "unzip error", e13);
                            }
                        }
                        if (fileOutputStream3 != null) {
                            try {
                                fileOutputStream3.close();
                            } catch (IOException e14) {
                                o0.b("SameFileTool", "unzip error", e14);
                            }
                        }
                        return "";
                    } catch (Throwable th5) {
                        th = th5;
                        inputStream = inputStream3;
                        fileOutputStream = fileOutputStream3;
                        fileOutputStreamFileOutputStreamCtor = fileOutputStream;
                        inputStream3 = inputStream;
                        th2 = th;
                    }
                } catch (IOException e15) {
                    iOException = e15;
                    inputStream2 = inputStream3;
                    fileOutputStream2 = fileOutputStream3;
                    fileOutputStreamFileOutputStreamCtor = fileOutputStream2;
                    inputStream3 = inputStream2;
                    e = iOException;
                    try {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("SameFileTool", "unzip error", e);
                        }
                        String message2 = e.getMessage();
                        if (inputStream3 != null) {
                            try {
                                inputStream3.close();
                            } catch (IOException e16) {
                                o0.b("SameFileTool", "unzip error", e16);
                            }
                        }
                        if (fileOutputStreamFileOutputStreamCtor != null) {
                            try {
                                fileOutputStreamFileOutputStreamCtor.close();
                            } catch (IOException e17) {
                                o0.b("SameFileTool", "unzip error", e17);
                            }
                        }
                        return message2;
                    } catch (Throwable th6) {
                        th = th6;
                        inputStream = inputStream3;
                        fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                        fileOutputStreamFileOutputStreamCtor = fileOutputStream;
                        inputStream3 = inputStream;
                        th2 = th;
                        if (inputStream3 != null) {
                            try {
                                inputStream3.close();
                            } catch (IOException e18) {
                                o0.b("SameFileTool", "unzip error", e18);
                            }
                        }
                        if (fileOutputStreamFileOutputStreamCtor != null) {
                            try {
                                fileOutputStreamFileOutputStreamCtor.close();
                                throw th2;
                            } catch (IOException e19) {
                                o0.b("SameFileTool", "unzip error", e19);
                                throw th2;
                            }
                        }
                        throw th2;
                    }
                }
                if (inputStream3 != null) {
                    try {
                        inputStream3.close();
                    } catch (IOException e110) {
                        o0.b("SameFileTool", "unzip error", e110);
                    }
                }
                if (fileOutputStreamFileOutputStreamCtor != null) {
                    try {
                        fileOutputStreamFileOutputStreamCtor.close();
                        throw th2;
                    } catch (IOException e111) {
                        o0.b("SameFileTool", "unzip error", e111);
                        throw th2;
                    }
                }
                throw th2;
            }
        } catch (IOException e20) {
            iOException = e20;
            inputStream2 = null;
        } catch (Throwable th7) {
            th = th7;
            inputStream = null;
        }
    }

    public static String a(File file) {
        try {
            if (file.isFile()) {
                file.delete();
                return "";
            }
            if (!file.isDirectory()) {
                return "";
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                for (File file2 : fileArrListFiles) {
                    a(file2);
                }
                file.delete();
                return "";
            }
            file.delete();
            return "";
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public static List<String> a(String str, String str2) throws Throwable {
        ArrayList arrayList = new ArrayList();
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                File file = new File(str + File.separator + "template_config.json");
                if (file.isFile() && file.exists()) {
                    String strE = e(file);
                    if (TextUtils.isEmpty(strE)) {
                        return arrayList;
                    }
                    try {
                        JSONArray jSONArray = new JSONArray(strE);
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            if (jSONObject != null && str2.equals(jSONObject.optString("xml_type"))) {
                                arrayList.add(str + File.separator + jSONObject.optString("name"));
                                if (jSONObject.has("ext_template")) {
                                    jSONObject.put("folder_dir", str);
                                    arrayList.add(jSONObject.toString());
                                } else {
                                    continue;
                                }
                            }
                        }
                    } catch (JSONException e) {
                        o0.b("SameFileTool", e.getMessage());
                        return arrayList;
                    }
                    return arrayList;
                }
                arrayList.add(str);
            }
            return arrayList;
        } catch (Exception e2) {
            o0.b("SameFileTool", e2.getMessage());
        }
    }

    public static boolean a(byte[] bArr, File file) throws Throwable {
        Throwable th;
        FileOutputStream fileOutputStreamFileOutputStreamCtor;
        Exception e;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                if (file.getParentFile() != null && !file.exists()) {
                    file.getParentFile().mkdirs();
                }
                fileOutputStreamFileOutputStreamCtor = MintegralFilesBridge.fileOutputStreamCtor(file);
                try {
                    fileOutputStreamFileOutputStreamCtor.write(bArr);
                    try {
                        fileOutputStreamFileOutputStreamCtor.close();
                        return true;
                    } catch (IOException e2) {
                        e2.printStackTrace();
                        return true;
                    }
                } catch (Exception e3) {
                    e = e3;
                    fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                    e.printStackTrace();
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    if (fileOutputStreamFileOutputStreamCtor != null) {
                        try {
                            fileOutputStreamFileOutputStreamCtor.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Exception e6) {
                e = e6;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStreamFileOutputStreamCtor = fileOutputStream;
        }
    }
}
