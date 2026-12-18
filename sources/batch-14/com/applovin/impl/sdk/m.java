package com.applovin.impl.sdk;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import androidx.core.util.AtomicFile;
import com.applovin.impl.a7;
import com.applovin.impl.f6;
import com.applovin.impl.l4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.w4;
import com.applovin.impl.y1;
import com.safedk.android.internal.partials.AppLovinFilesBridge;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f224c;
    private final boolean f;
    private final String a = "FileManager";
    private final Object d = new Object();
    private final Set e = new HashSet();

    private boolean e(File file) {
        if (file == null) {
            return false;
        }
        String absolutePath = file.getAbsolutePath();
        synchronized (this.d) {
            if (this.e.contains(absolutePath)) {
                return false;
            }
            d(file);
            return true;
        }
    }

    public File a(String str, Context context) {
        return a(str, true, context);
    }

    public void b(Context context) {
        if (this.f223b.E0()) {
            if (o.a()) {
                this.f224c.a("FileManager", "Compacting cache...");
            }
            a(a(context), context);
        }
    }

    public void c(com.applovin.impl.sdk.ad.b bVar, Context context) {
        this.f223b.q0().a((w4) new f6(this.f223b, false, "removeCachedResourcesForAd", new y0(this, bVar, context)), r5.b.CACHING);
    }

    public void d(com.applovin.impl.sdk.ad.b bVar, Context context) {
        this.f223b.q0().a((w4) new f6(this.f223b, false, "removeCachedVideoResourceForAd", new z0(this, bVar, context)), r5.b.CACHING);
    }

    private File a(String str, boolean z, Context context) {
        if (!StringUtils.isValidString(str)) {
            if (o.a()) {
                this.f224c.a("FileManager", "Nothing to look up, skipping...");
            }
            return null;
        }
        if (o.a()) {
            this.f224c.a("FileManager", "Looking up cached resource: " + str);
        }
        if (str.contains("icon")) {
            str = str.replace("/", "_").replace(".", "_");
        }
        File fileD = d(context);
        File file = new File(fileD, str);
        if (z) {
            try {
                fileD.mkdirs();
            } catch (Throwable th) {
                if (o.a()) {
                    this.f224c.a("FileManager", "Unable to make cache directory at " + fileD, th);
                }
                this.f223b.E().a("FileManager", "createCacheDir", th);
                return null;
            }
        }
        return file;
    }

    private boolean c(File file) {
        boolean zContains;
        String absolutePath = file.getAbsolutePath();
        synchronized (this.d) {
            zContains = this.e.contains(absolutePath);
        }
        return zContains;
    }

    private void d(File file) {
        String absolutePath = file.getAbsolutePath();
        synchronized (this.d) {
            boolean zAdd = this.e.add(absolutePath);
            while (!zAdd) {
                try {
                    this.d.wait();
                    zAdd = this.e.add(absolutePath);
                } catch (InterruptedException e) {
                    if (o.a()) {
                        this.f224c.a("FileManager", "Lock '" + absolutePath + "' interrupted", e);
                    }
                    throw new RuntimeException(e);
                }
            }
        }
    }

    private boolean g(File file) {
        if (o.a()) {
            this.f224c.a("FileManager", "Removing file " + file.getName() + " from filesystem...");
        }
        try {
            d(file);
            boolean zDelete = file.delete();
            if (!zDelete) {
                HashMap mapHashMap = CollectionUtils.hashMap("path", file.getAbsolutePath());
                mapHashMap.put("details", b(file));
                this.f223b.E().a(y1.v0, "removeFile", mapHashMap);
            }
            h(file);
            return zDelete;
        } catch (Throwable th) {
            try {
                if (o.a()) {
                    this.f224c.a("FileManager", "Failed to remove file " + file.getName() + " from filesystem!", th);
                }
                this.f223b.E().a("FileManager", "removeFile", th);
                return false;
            } finally {
                h(file);
            }
        }
    }

    public String f(File file) throws Throwable {
        Throwable th;
        if (file == null) {
            return null;
        }
        if (o.a()) {
            this.f224c.a("FileManager", "Reading resource from filesystem: " + file.getName());
        }
        boolean z = true;
        try {
            try {
                try {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            d(file);
                            String strA = a(fileInputStream);
                            boolean z2 = strA == null;
                            fileInputStream.close();
                            if (z2 && ((Boolean) this.f223b.a(l4.J0)).booleanValue()) {
                                a(file, "removeFileAfterReadFail");
                            }
                            h(file);
                            return strA;
                        } catch (Throwable th2) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        z = false;
                        if (z && ((Boolean) this.f223b.a(l4.J0)).booleanValue()) {
                            a(file, "removeFileAfterReadFail");
                        }
                        h(file);
                        throw th;
                    }
                } catch (Throwable th5) {
                    if (o.a()) {
                        this.f224c.a("FileManager", "Unknown failure to read file.", th5);
                    }
                    this.f224c.a("FileManager", th5);
                    this.f223b.E().a("FileManager", "readFile", th5);
                    if (((Boolean) this.f223b.a(l4.J0)).booleanValue()) {
                        a(file, "removeFileAfterReadFail");
                    }
                    h(file);
                    return null;
                }
            } catch (FileNotFoundException e) {
                if (o.a()) {
                    this.f224c.d("FileManager", "File not found. " + e);
                }
                this.f224c.a("FileManager", e);
                this.f223b.E().a("FileManager", "readFileNotFound", e);
                if (0 != 0 && ((Boolean) this.f223b.a(l4.J0)).booleanValue()) {
                    a(file, "removeFileAfterReadFail");
                }
                h(file);
                return null;
            } catch (IOException e2) {
                if (o.a()) {
                    this.f224c.a("FileManager", "Failed to read file: " + file.getName() + e2);
                }
                this.f224c.a("FileManager", e2);
                this.f223b.E().a("FileManager", "readFileIO", e2);
                if (((Boolean) this.f223b.a(l4.J0)).booleanValue()) {
                    a(file, "removeFileAfterReadFail");
                }
                h(file);
                return null;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    public m(k kVar) {
        this.f223b = kVar;
        this.f224c = kVar.O();
        this.f = ((Boolean) kVar.a(l4.R0)).booleanValue();
    }

    private void h(File file) {
        String absolutePath = file.getAbsolutePath();
        synchronized (this.d) {
            if (!this.e.remove(absolutePath)) {
                this.f223b.E().a(y1.v0, "unlockFile", CollectionUtils.hashMap("path", absolutePath));
            }
            this.d.notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(com.applovin.impl.sdk.ad.b bVar, Context context) {
        if (bVar.w0() == null) {
            return;
        }
        g(a(bVar.w0().getLastPathSegment(), context));
    }

    private List c(Context context) {
        File[] fileArrListFiles;
        File fileD = d(context);
        if (fileD.isDirectory() && (fileArrListFiles = fileD.listFiles()) != null) {
            return Arrays.asList(fileArrListFiles);
        }
        return Collections.emptyList();
    }

    public void e(Context context) {
        try {
            a(".nomedia", context);
            File file = new File(d(context), ".nomedia");
            if (a(file)) {
                return;
            }
            if (o.a()) {
                this.f224c.a("FileManager", "Creating .nomedia file at " + file.getAbsolutePath());
            }
            if (file.createNewFile()) {
                return;
            }
            if (o.a()) {
                this.f224c.b("FileManager", "Failed to create .nomedia file");
            }
            this.f223b.E().a(y1.v0, "createNoMediaFile");
        } catch (IOException e) {
            if (o.a()) {
                this.f224c.a("FileManager", "Failed to create .nomedia file", e);
            }
        }
    }

    private String b(File file) {
        try {
            boolean zExists = file.exists();
            boolean zIsDirectory = file.isDirectory();
            String[] list = file.list();
            boolean z = true;
            boolean z2 = zIsDirectory && list != null && list.length == 0;
            File parentFile = file.getParentFile();
            boolean z3 = parentFile != null && parentFile.exists();
            if (!z3 || !parentFile.canWrite()) {
                z = false;
            }
            return "fileExists: " + zExists + "\nisDirectory: " + zIsDirectory + "\nisEmptyDirectory: " + z2 + "\nparentDirectoryExists: " + z3 + "\nisParentDirectoryWritable: " + z;
        } catch (Throwable th) {
            return "Error retrieving file deletion failure reason: " + th;
        }
    }

    private File d(Context context) {
        return new File(context.getFilesDir(), "al");
    }

    public boolean c(String str, Context context) {
        if (this.f) {
            return b(str, context);
        }
        boolean z = false;
        File fileA = a(str, false, context);
        if (!e(fileA)) {
            return false;
        }
        if (fileA.exists() && !fileA.isDirectory()) {
            z = true;
        }
        h(fileA);
        return z;
    }

    public String a(InputStream inputStream) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = inputStream.read(bArr, 0, 8192);
                    if (i >= 0) {
                        byteArrayOutputStream.write(bArr, 0, i);
                    } else {
                        String string = byteArrayOutputStream.toString("UTF-8");
                        byteArrayOutputStream.close();
                        return string;
                    }
                    this.f224c.a("FileManager", th);
                    this.f223b.E().a("FileManager", "readInputStreamAsString", th);
                    return null;
                }
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            this.f224c.a("FileManager", th3);
            this.f223b.E().a("FileManager", "readInputStreamAsString", th3);
            return null;
        }
    }

    public boolean b(String str, Context context) {
        return a(a(str, false, context));
    }

    public boolean a(InputStream inputStream, File file, boolean z) {
        return a(inputStream, file, z, false);
    }

    /* JADX WARN: Code duplicated, block: B:122:0x01cb */
    /* JADX WARN: Code duplicated, block: B:125:0x01db */
    /* JADX WARN: Code duplicated, block: B:127:0x01e0 */
    /* JADX WARN: Code duplicated, block: B:176:? */
    private boolean a(InputStream inputStream, File file, boolean z, boolean z2) throws Throwable {
        Throwable th;
        FileOutputStream fileOutputStream;
        boolean z3;
        Throwable th2;
        Throwable th3;
        boolean z4;
        Throwable th4;
        Throwable th5;
        if (o.a()) {
            this.f224c.a("FileManager", "Writing resource to filesystem: " + file.getName());
        }
        boolean z5 = true;
        if (!this.f) {
            if (!z2) {
                d(file);
            }
            if (((Boolean) this.f223b.a(l4.N0)).booleanValue() && !z && file.exists()) {
                if (o.a()) {
                    this.f224c.a("FileManager", "Overwrite not allowed for local resource: " + file.getName() + " - aborting write.");
                }
                this.f223b.E().a(y1.v0, "cacheResourceOverwriteAttempted", CollectionUtils.hashMap("path", file.getAbsolutePath()));
                return true;
            }
            try {
                FileOutputStream fileOutputStreamFileOutputStreamCtor = AppLovinFilesBridge.fileOutputStreamCtor(file);
                int i = 8192;
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i2 = inputStream.read(bArr, 0, i);
                        if (i2 < 0) {
                            break;
                        }
                        try {
                            fileOutputStreamFileOutputStreamCtor.write(bArr, 0, i2);
                            i = 8192;
                        } catch (Throwable th6) {
                            if (o.a()) {
                                this.f224c.a("FileManager", "Failed to write next buffer to file", th6);
                            }
                            try {
                                this.f223b.E().a("FileManager", "writeResourceStream", th6);
                                try {
                                    fileOutputStreamFileOutputStreamCtor.close();
                                    a(file, "removeFileAfterCacheFail");
                                    if (z2) {
                                        return false;
                                    }
                                    h(file);
                                    return false;
                                } catch (Throwable th7) {
                                    th3 = th7;
                                    z4 = true;
                                }
                            } catch (Throwable th8) {
                                th5 = th8;
                                z4 = true;
                                try {
                                    try {
                                        fileOutputStreamFileOutputStreamCtor.close();
                                        throw th5;
                                    } catch (Throwable th9) {
                                        th5.addSuppressed(th9);
                                        throw th5;
                                    }
                                } catch (Throwable th10) {
                                    th3 = th10;
                                }
                            }
                        }
                        try {
                            if (o.a()) {
                                this.f224c.a("FileManager", "Unknown failure to write file.", th3);
                            }
                            this.f224c.a("FileManager", th3);
                            try {
                                this.f223b.E().a("FileManager", "writeResource", th3);
                                a(file, "removeFileAfterCacheFail");
                                if (z2) {
                                    return false;
                                }
                                h(file);
                                return false;
                            } catch (Throwable th11) {
                                th4 = th11;
                                if (z5) {
                                    a(file, "removeFileAfterCacheFail");
                                }
                                if (!z2) {
                                    h(file);
                                }
                                throw th4;
                            }
                        } catch (Throwable th12) {
                            th4 = th12;
                            z5 = z4;
                        }
                    }
                    fileOutputStreamFileOutputStreamCtor.close();
                    if (!z2) {
                        h(file);
                    }
                    return true;
                } catch (Throwable th13) {
                    th5 = th13;
                    z4 = false;
                    try {
                        try {
                            fileOutputStreamFileOutputStreamCtor.close();
                            throw th5;
                        } catch (Throwable th14) {
                            th5.addSuppressed(th14);
                            throw th5;
                        }
                    } catch (Throwable th15) {
                        th3 = th15;
                    }
                }
            } catch (Throwable th16) {
                th3 = th16;
                z4 = false;
            }
        } else {
            AtomicFile atomicFile = null;
            FileOutputStream fileOutputStreamStartWrite = null;
            try {
                if (!z2) {
                    d(file);
                }
                if (((Boolean) this.f223b.a(l4.N0)).booleanValue() && !z && file.exists()) {
                    if (o.a()) {
                        this.f224c.a("FileManager", "Overwrite not allowed for local resource: " + file.getName() + " - aborting write.");
                    }
                    this.f223b.E().a(y1.v0, "cacheResourceOverwriteAttempted", CollectionUtils.hashMap("path", file.getAbsolutePath()));
                    if (!z2) {
                        h(file);
                    }
                    return true;
                }
                AtomicFile atomicFile2 = new AtomicFile(file);
                try {
                    fileOutputStreamStartWrite = atomicFile2.startWrite();
                    byte[] bArr2 = new byte[8192];
                    while (true) {
                        int i3 = inputStream.read(bArr2, 0, 8192);
                        if (i3 < 0) {
                            break;
                        }
                        try {
                            fileOutputStreamStartWrite.write(bArr2, 0, i3);
                        } catch (Throwable th17) {
                            if (o.a()) {
                                this.f224c.a("FileManager", "Failed to write next buffer to file", th17);
                            }
                            try {
                                this.f223b.E().a("FileManager", "writeResourceStream", th17);
                                atomicFile2.failWrite(fileOutputStreamStartWrite);
                                if (z2) {
                                    return false;
                                }
                                h(file);
                                return false;
                            } catch (Throwable th18) {
                                th = th18;
                                z3 = true;
                                fileOutputStream = fileOutputStreamStartWrite;
                                atomicFile = atomicFile2;
                                try {
                                    if (o.a()) {
                                        this.f224c.a("FileManager", "Unknown failure to write file.", th);
                                    }
                                    try {
                                        this.f223b.E().a("FileManager", "writeResource", th);
                                        if (atomicFile != null) {
                                            atomicFile.failWrite(fileOutputStream);
                                        }
                                        if (!z2) {
                                            return false;
                                        }
                                        h(file);
                                        return false;
                                    } catch (Throwable th19) {
                                        th2 = th19;
                                        if (atomicFile != null) {
                                            if (z5) {
                                                atomicFile.failWrite(fileOutputStream);
                                            } else {
                                                atomicFile.finishWrite(fileOutputStream);
                                            }
                                        }
                                        if (!z2) {
                                            h(file);
                                        }
                                        throw th2;
                                    }
                                } catch (Throwable th20) {
                                    th2 = th20;
                                    z5 = z3;
                                }
                            }
                        }
                    }
                    atomicFile2.finishWrite(fileOutputStreamStartWrite);
                    if (!z2) {
                        h(file);
                    }
                    return true;
                } catch (Throwable th21) {
                    th = th21;
                    z3 = false;
                    fileOutputStream = fileOutputStreamStartWrite;
                    atomicFile = atomicFile2;
                    try {
                        if (o.a()) {
                            this.f224c.a("FileManager", "Unknown failure to write file.", th);
                        }
                        try {
                            this.f223b.E().a("FileManager", "writeResource", th);
                            if (atomicFile != null) {
                                atomicFile.failWrite(fileOutputStream);
                            }
                            if (!z2) {
                                return false;
                            }
                            h(file);
                            return false;
                        } catch (Throwable th110) {
                            th2 = th110;
                            if (atomicFile != null) {
                                if (z5) {
                                    atomicFile.failWrite(fileOutputStream);
                                } else {
                                    atomicFile.finishWrite(fileOutputStream);
                                }
                            }
                            if (!z2) {
                                h(file);
                            }
                            throw th2;
                        }
                    } catch (Throwable th22) {
                        th2 = th22;
                        z5 = z3;
                    }
                }
            } catch (Throwable th23) {
                th = th23;
                fileOutputStream = null;
                z3 = false;
            }
        }
    }

    public boolean a(File file, String str, List list, int i, String str2, Map map) {
        return a(file, str, list, true, i, str2, map);
    }

    private boolean a(File file, String str, List list, boolean z, int i, String str2, Map map) {
        HashMap mapHashMap = CollectionUtils.hashMap("url", str);
        mapHashMap.putAll(map);
        this.f223b.g().d(y1.x, mapHashMap);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i2 = 1; i2 <= i; i2++) {
            if (a(file, str, list, z, str2, map)) {
                a(true, str, i2, jElapsedRealtime, map);
                return true;
            }
        }
        a(false, str, i, jElapsedRealtime, map);
        return false;
    }

    private boolean a(File file, String str, List list, boolean z, String str2, Map map) {
        Boolean bool = (Boolean) this.f223b.a(l4.S0);
        if (bool.booleanValue()) {
            d(file);
        }
        if (a(file)) {
            if (o.a()) {
                this.f224c.a("FileManager", "File exists for " + str);
            }
            HashMap mapHashMap = CollectionUtils.hashMap("url", str);
            mapHashMap.putAll(map);
            this.f223b.g().d(y1.y, mapHashMap);
            if (!bool.booleanValue()) {
                return true;
            }
            h(file);
            return true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            InputStream inputStreamA = a(str, list, z, map);
            try {
                if (o.a()) {
                    this.f224c.a("FileManager", "Caching " + file.getAbsolutePath() + "...");
                }
                boolean zA = a(inputStreamA, file, false, bool.booleanValue());
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (zA) {
                    if (o.a()) {
                        this.f224c.a("FileManager", "Caching completed for " + file);
                    }
                    double d = a7.d(jElapsedRealtime2);
                    double dC = a7.c(file.length());
                    long j = (long) (dC / d);
                    Map mapA = a(file, str, jElapsedRealtime2, map);
                    CollectionUtils.putObjectToStringIfValid("network_throughput_kbps", Long.valueOf(j), mapA);
                    CollectionUtils.putObjectToStringIfValid("details", Double.valueOf(dC), mapA);
                    this.f223b.g().d(y1.C, mapA);
                    if (StringUtils.isValidString(str2) && str.endsWith(str2)) {
                        this.f223b.B().a(Long.valueOf(j));
                    }
                } else {
                    if (o.a()) {
                        this.f224c.b("FileManager", "Unable to cache " + file.getAbsolutePath());
                    }
                    this.f223b.g().d(y1.D, a(file, str, jElapsedRealtime2, map));
                }
                if (inputStreamA != null) {
                    inputStreamA.close();
                }
                if (bool.booleanValue()) {
                    h(file);
                }
                return zA;
            } catch (Throwable th) {
                if (inputStreamA != null) {
                    try {
                        inputStreamA.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                this.f224c.a("FileManager", th3);
                this.f223b.E().a("FileManager", "loadAndCacheResource", th3);
                return false;
            } finally {
                if (bool.booleanValue()) {
                    h(file);
                }
            }
        }
    }

    private Map a(File file, String str, long j, Map map) {
        HashMap mapHashMap = CollectionUtils.hashMap("path", file.getAbsolutePath());
        CollectionUtils.putStringIfValid("url", str, mapHashMap);
        CollectionUtils.putObjectToStringIfValid("duration_ms", Long.valueOf(j), mapHashMap);
        mapHashMap.putAll(map);
        return mapHashMap;
    }

    private void a(boolean z, String str, int i, long j, Map map) {
        y1 y1Var = z ? y1.z : y1.A;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        HashMap map2 = new HashMap(3);
        map2.put("attempt_number", Integer.toString(i));
        map2.put("url", str);
        map2.put("duration_ms", String.valueOf(jElapsedRealtime));
        map2.putAll(map);
        this.f223b.g().d(y1Var, map2);
    }

    public InputStream a(String str, List list, boolean z, Map map) {
        Throwable th;
        HttpURLConnection httpURLConnection;
        if (z && !a7.a(str, list)) {
            if (o.a()) {
                this.f224c.a("FileManager", "Domain is not whitelisted, skipping precache for url: " + str);
            }
            return null;
        }
        String httpsString = StringUtils.toHttpsString(str);
        if (o.a()) {
            this.f224c.a("FileManager", "Loading " + httpsString + "...");
        }
        HashMap mapHashMap = CollectionUtils.hashMap("url", httpsString);
        mapHashMap.putAll(map);
        this.f223b.g().d(y1.B, mapHashMap);
        try {
            httpURLConnection = (HttpURLConnection) new URL(httpsString).openConnection();
            try {
                httpURLConnection.setConnectTimeout(((Integer) this.f223b.a(l4.L2)).intValue());
                httpURLConnection.setReadTimeout(((Integer) this.f223b.a(l4.M2)).intValue());
                httpURLConnection.setDefaultUseCaches(true);
                httpURLConnection.setUseCaches(true);
                httpURLConnection.setAllowUserInteraction(false);
                httpURLConnection.setInstanceFollowRedirects(true);
                int iHttpUrlConnectionGetResponseCode = AppLovinNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
                this.f223b.E().a("loadResource", httpsString, iHttpUrlConnectionGetResponseCode, httpURLConnection.getResponseMessage());
                if (iHttpUrlConnectionGetResponseCode >= 200 && iHttpUrlConnectionGetResponseCode < 300) {
                    if (o.a()) {
                        this.f224c.a("FileManager", "Opened stream to resource " + httpsString);
                    }
                    InputStream inputStreamUrlConnectionGetInputStream = AppLovinNetworkBridge.urlConnectionGetInputStream(httpURLConnection);
                    if (((Boolean) this.f223b.a(l4.j3)).booleanValue()) {
                        a7.a(httpURLConnection, this.f223b);
                    }
                    return inputStreamUrlConnectionGetInputStream;
                }
                if (((Boolean) this.f223b.a(l4.j3)).booleanValue()) {
                    a7.a(httpURLConnection, this.f223b);
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                try {
                    if (o.a()) {
                        this.f224c.a("FileManager", "Error loading " + httpsString, th);
                    }
                    this.f223b.E().a("FileManager", "loadResource", th, CollectionUtils.hashMap("url", httpsString));
                    return null;
                } finally {
                    if (((Boolean) this.f223b.a(l4.j3)).booleanValue()) {
                        a7.a(httpURLConnection, this.f223b);
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
        }
    }

    public int a(String str, com.applovin.impl.sdk.ad.b bVar) {
        List listD0 = bVar.d0();
        if (bVar.Y0() || listD0.contains(str)) {
            return bVar.K();
        }
        return 1;
    }

    public String a(Context context, String str, String str2, List list, boolean z, int i, String str3, Map map) {
        return a(context, str, str2, list, z, false, i, str3, map);
    }

    public String a(Context context, String str, String str2, List list, boolean z, boolean z2, int i, String str3, Map map) {
        if (!StringUtils.isValidString(str)) {
            if (o.a()) {
                this.f224c.a("FileManager", "Nothing to cache, skipping...");
            }
            this.f223b.E().a(y1.v0, "cacheResource");
            return null;
        }
        String strA = a7.a(Uri.parse(str), str2, this.f223b);
        File fileA = a(strA, context);
        if (!a(fileA, str, list, z, i, str3, map)) {
            return null;
        }
        if (o.a()) {
            this.f224c.a("FileManager", "Caching succeeded for file " + strA);
        }
        return z2 ? Uri.fromFile(fileA).toString() : strA;
    }

    private long a(Context context) {
        boolean zG;
        long jA = a();
        boolean z = jA != -1;
        long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        List listC = this.f223b.c(l4.H0);
        long length = 0;
        for (File file : c(context)) {
            if (!z || listC.contains(file.getName()) || c(file) || seconds - TimeUnit.MILLISECONDS.toSeconds(file.lastModified()) <= jA) {
                zG = false;
            } else {
                if (o.a()) {
                    this.f224c.a("FileManager", "File " + file.getName() + " has expired, removing...");
                }
                zG = g(file);
            }
            if (!zG) {
                length += file.length();
            }
        }
        return length;
    }

    private void a(long j, Context context) {
        long jIntValue = ((Integer) this.f223b.a(l4.D0)).intValue();
        if (jIntValue == -1) {
            if (o.a()) {
                this.f224c.a("FileManager", "Cache has no maximum size set; skipping drop...");
            }
        } else {
            if (a(j) > jIntValue) {
                if (o.a()) {
                    this.f224c.a("FileManager", "Cache has exceeded maximum size; dropping...");
                }
                Iterator it = c(context).iterator();
                while (it.hasNext()) {
                    g((File) it.next());
                }
                return;
            }
            if (o.a()) {
                this.f224c.a("FileManager", "Cache is present but under size limit; not dropping...");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.applovin.impl.sdk.ad.b bVar, Context context) {
        ArrayList arrayList = new ArrayList(bVar.l());
        CollectionUtils.addObjectIfExists(bVar.w0(), arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            g(a(((Uri) it.next()).getLastPathSegment(), context));
        }
    }

    public void a(File file, String str) {
        if (o.a()) {
            this.f224c.a("FileManager", "Removing file " + file.getName() + " for source " + str + ".");
        }
        try {
            if (file.delete()) {
                return;
            }
            HashMap mapHashMap = CollectionUtils.hashMap("path", file.getAbsolutePath());
            mapHashMap.put("details", b(file));
            this.f223b.E().a(y1.v0, str, mapHashMap);
        } catch (Throwable th) {
            if (o.a()) {
                this.f224c.a("FileManager", "Failed to remove file " + file.getName() + " from filesystem after failed operation.", th);
            }
            this.f223b.E().a("FileManager", str, th);
        }
    }

    private long a() {
        long jLongValue = ((Long) this.f223b.a(l4.C0)).longValue();
        if (jLongValue >= 0) {
            return jLongValue;
        }
        return -1L;
    }

    private long a(long j) {
        return j / 1048576;
    }

    public boolean a(File file) {
        return (file == null || !file.exists() || file.isDirectory()) ? false : true;
    }
}
