package com.bytedance.sdk.component;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.RequiresApi;
import com.safedk.android.internal.partials.PangleFilesBridge;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class IlO {
    public static InterfaceC0002IlO IlO;
    private static boolean MY;
    private static ArrayMap<File, IlO> hp;

    @GuardedBy("TTPropHelper.class")
    private static ArrayMap<String, File> rp;

    @GuardedBy("mLoadLock")
    private int Bc;

    @GuardedBy("mLoadLock")
    private Properties Cc;

    @GuardedBy("mWriteLock")
    private long DmF;
    private final Object EO;
    private final File EV;
    private final File NV;

    @GuardedBy("this")
    private long lEW;
    private final Object tV;
    private volatile boolean vCE;

    public class EO implements SharedPreferences.Editor {
        private final Object MY = new Object();

        @GuardedBy("mEditorLock")
        private final Map<String, Object> EO = new HashMap();

        @GuardedBy("mEditorLock")
        private boolean tV = false;

        public EO IlO(String str, Set<String> set) {
            synchronized (this.MY) {
                this.EO.put(str, set == null ? null : new HashSet(set));
            }
            return this;
        }

        public EO() {
        }

        private MY MY() {
            Properties properties;
            long j;
            Object obj;
            boolean z;
            synchronized (IlO.this.EO) {
                if (IlO.this.Bc > 0) {
                    Properties properties2 = new Properties();
                    properties2.putAll(IlO.this.Cc);
                    IlO.this.Cc = properties2;
                }
                properties = IlO.this.Cc;
                IlO.Cc(IlO.this);
                synchronized (this.MY) {
                    boolean z2 = false;
                    if (this.tV) {
                        if (properties.isEmpty()) {
                            z = false;
                        } else {
                            properties.clear();
                            z = true;
                        }
                        this.tV = false;
                        z2 = z;
                    }
                    for (Map.Entry<String, Object> entry : this.EO.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value == this || value == null) {
                            if (properties.containsKey(key)) {
                                properties.remove(key);
                                z2 = true;
                            }
                        } else if (!properties.containsKey(key) || (obj = properties.get(key)) == null || !obj.equals(String.valueOf(value))) {
                            properties.put(key, String.valueOf(value));
                            z2 = true;
                        }
                    }
                    this.EO.clear();
                    if (z2) {
                        IlO.vCE(IlO.this);
                    }
                    j = IlO.this.lEW;
                }
            }
            return new MY(j, properties);
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            long jCurrentTimeMillis = IlO.MY ? System.currentTimeMillis() : 0L;
            MY MY = MY();
            IlO.this.IlO(MY, true);
            try {
                MY.EO.await();
                return MY.tV;
            } catch (InterruptedException unused) {
            } finally {
                if (IlO.MY) {
                    Log.d("TTPropHelper", IlO.this.NV.getName() + ":" + MY.IlO + " committed after " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                }
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            IlO.this.IlO(MY(), false);
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor putStringSet(String str, Set set) {
            return IlO(str, (Set<String>) set);
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public EO putInt(String str, int i) {
            synchronized (this.MY) {
                this.EO.put(str, Integer.valueOf(i));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public EO putLong(String str, long j) {
            synchronized (this.MY) {
                this.EO.put(str, Long.valueOf(j));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public EO putFloat(String str, float f) {
            synchronized (this.MY) {
                this.EO.put(str, Float.valueOf(f));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public EO putString(String str, String str2) {
            synchronized (this.MY) {
                this.EO.put(str, str2);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public EO putBoolean(String str, boolean z) {
            synchronized (this.MY) {
                this.EO.put(str, Boolean.valueOf(z));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public EO remove(String str) {
            synchronized (this.MY) {
                this.EO.put(str, this);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public EO clear() {
            synchronized (this.MY) {
                this.tV = true;
            }
            return this;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.IlO$IlO, reason: collision with other inner class name */
    public interface InterfaceC0002IlO {
        ExecutorService getExecutorService();

        HandlerThread getSafeHandlerThread(String str, int i);
    }

    public static class MY {
        public boolean Cc;
        public final CountDownLatch EO;
        public final long IlO;
        public final Properties MY;

        @GuardedBy("mWritingToDiskLock")
        public volatile boolean tV;

        private MY(long j, Properties properties) {
            this.EO = new CountDownLatch(1);
            this.tV = false;
            this.Cc = false;
            this.IlO = j;
            this.MY = properties;
        }

        public void IlO(boolean z, boolean z2) {
            this.Cc = z;
            this.tV = z2;
            this.EO.countDown();
        }
    }

    public static /* synthetic */ int Cc(IlO ilO) {
        int i = ilO.Bc;
        ilO.Bc = i + 1;
        return i;
    }

    public static /* synthetic */ int DmF(IlO ilO) {
        int i = ilO.Bc;
        ilO.Bc = i - 1;
        return i;
    }

    private void tV() {
        while (!this.vCE) {
            try {
                this.EO.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public static /* synthetic */ long vCE(IlO ilO) {
        long j = ilO.lEW;
        ilO.lEW = 1 + j;
        return j;
    }

    private IlO(File file) {
        Object obj = new Object();
        this.EO = obj;
        this.tV = new Object();
        this.Cc = new Properties();
        this.vCE = false;
        this.Bc = 0;
        this.NV = file;
        this.EV = IlO(file);
        synchronized (obj) {
            this.vCE = false;
        }
        InterfaceC0002IlO interfaceC0002IlO = IlO;
        if (interfaceC0002IlO != null && interfaceC0002IlO.getExecutorService() != null) {
            IlO.getExecutorService().execute(new Runnable() { // from class: com.bytedance.sdk.component.IlO.2
                @Override // java.lang.Runnable
                public void run() {
                    IlO.this.IlO();
                }
            });
        } else {
            new Thread("TTPropHelper") { // from class: com.bytedance.sdk.component.IlO.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    IlO.this.IlO();
                }
            }.start();
        }
    }

    public EO MY() {
        return new EO();
    }

    public static void IlO(InterfaceC0002IlO interfaceC0002IlO) {
        IlO = interfaceC0002IlO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:111:0x0110 */
    /* JADX WARN: Code duplicated, block: B:123:? */
    /* JADX WARN: Code duplicated, block: B:78:0x0122 */
    /* JADX WARN: Code duplicated, block: B:79:0x0127 */
    /* JADX WARN: Code duplicated, block: B:82:0x0132 */
    /* JADX WARN: Code duplicated, block: B:83:0x0138 */
    /* JADX WARN: Code duplicated, block: B:86:0x0146 */
    /* JADX WARN: Instruction removed from duplicated block: B:86:0x0146, please report this as an issue */
    @GuardedBy("mWriteLock")
    public void MY(MY my, boolean z) {
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2;
        Throwable th;
        Exception e;
        long jCurrentTimeMillis3;
        String str;
        String message;
        long jCurrentTimeMillis4;
        long jCurrentTimeMillis5;
        boolean z2;
        long jCurrentTimeMillis6 = MY ? System.currentTimeMillis() : 0L;
        boolean zExists = this.NV.exists();
        if (MY) {
            jCurrentTimeMillis = System.currentTimeMillis();
            jCurrentTimeMillis2 = jCurrentTimeMillis;
        } else {
            jCurrentTimeMillis = 0;
            jCurrentTimeMillis2 = 0;
        }
        if (zExists) {
            if (this.DmF >= my.IlO) {
                z2 = false;
            } else if (z) {
                z2 = true;
            } else {
                synchronized (this.EO) {
                    z2 = this.lEW == my.IlO;
                }
            }
            if (!z2) {
                my.IlO(false, true);
                return;
            }
            boolean zExists2 = this.EV.exists();
            if (MY) {
                jCurrentTimeMillis2 = System.currentTimeMillis();
            }
            if (!zExists2) {
                if (!this.NV.renameTo(this.EV)) {
                    Log.e("TTPropHelper", "Couldn't rename file " + this.NV + " to backup file " + this.EV);
                    my.IlO(false, false);
                    return;
                }
            } else {
                this.NV.delete();
            }
        }
        try {
            synchronized (this.tV) {
                FileOutputStream fileOutputStream = null;
                try {
                    try {
                        FileOutputStream fileOutputStreamFileOutputStreamCtor = PangleFilesBridge.fileOutputStreamCtor(this.NV);
                        try {
                            try {
                                jCurrentTimeMillis3 = MY ? System.currentTimeMillis() : 0L;
                                try {
                                    my.MY.store(fileOutputStreamFileOutputStreamCtor, (String) null);
                                    if (MY) {
                                        Log.d("TTPropHelper", "save: " + my.MY);
                                        Log.d("TTPropHelper", "saveToLocal: save to" + this.NV.getAbsolutePath() + "success");
                                    }
                                    try {
                                        fileOutputStreamFileOutputStreamCtor.close();
                                    } catch (Throwable th2) {
                                        str = "TTPropHelper";
                                        message = th2.getMessage();
                                        Log.w(str, message);
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                                    Log.e("TTPropHelper", "saveToLocal: ", e);
                                    my.IlO(false, false);
                                    if (fileOutputStream != null) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (Throwable th3) {
                                            str = "TTPropHelper";
                                            message = th3.getMessage();
                                            Log.w(str, message);
                                        }
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                        throw th;
                                    } catch (Throwable th5) {
                                        Log.w("TTPropHelper", th5.getMessage());
                                        throw th;
                                    }
                                }
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                            jCurrentTimeMillis3 = 0;
                            Log.e("TTPropHelper", "saveToLocal: ", e);
                            my.IlO(false, false);
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (Throwable th6) {
                                    str = "TTPropHelper";
                                    message = th6.getMessage();
                                    Log.w(str, message);
                                }
                            }
                            if (MY) {
                                jCurrentTimeMillis4 = System.currentTimeMillis();
                            } else {
                                jCurrentTimeMillis4 = 0;
                            }
                            this.EV.delete();
                            if (MY) {
                                jCurrentTimeMillis5 = System.currentTimeMillis();
                            } else {
                                jCurrentTimeMillis5 = 0;
                            }
                            this.DmF = my.IlO;
                            my.IlO(true, true);
                            if (MY) {
                                Log.d("TTPropHelper", "write: " + (jCurrentTimeMillis - jCurrentTimeMillis6) + "/" + (jCurrentTimeMillis2 - jCurrentTimeMillis6) + "/" + (jCurrentTimeMillis3 - jCurrentTimeMillis6) + "/" + (jCurrentTimeMillis4 - jCurrentTimeMillis6) + "/" + (jCurrentTimeMillis5 - jCurrentTimeMillis6));
                            }
                        }
                    } catch (Exception e4) {
                        e = e4;
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            }
            if (MY) {
                jCurrentTimeMillis4 = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis4 = 0;
            }
            this.EV.delete();
            if (MY) {
                jCurrentTimeMillis5 = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis5 = 0;
            }
            this.DmF = my.IlO;
            my.IlO(true, true);
            if (MY) {
                Log.d("TTPropHelper", "write: " + (jCurrentTimeMillis - jCurrentTimeMillis6) + "/" + (jCurrentTimeMillis2 - jCurrentTimeMillis6) + "/" + (jCurrentTimeMillis3 - jCurrentTimeMillis6) + "/" + (jCurrentTimeMillis4 - jCurrentTimeMillis6) + "/" + (jCurrentTimeMillis5 - jCurrentTimeMillis6));
            }
        } catch (Throwable th8) {
            Log.w("TTPropHelper", "writeToFile: Got exception:", th8);
            if (this.NV.exists() && !this.NV.delete()) {
                Log.e("TTPropHelper", "Couldn't clean up partially-written file " + this.NV);
            }
            my.IlO(false, false);
        }
    }

    @RequiresApi(api = 19)
    public static IlO IlO(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_prop";
        }
        synchronized (IlO.class) {
            if (rp == null) {
                rp = new ArrayMap<>();
            }
            File file = rp.get(str);
            if (file == null) {
                file = new File(context.getFilesDir(), str);
                rp.put(str, file);
            }
            if (hp == null) {
                hp = new ArrayMap<>();
            }
            IlO ilO = hp.get(file);
            if (ilO != null) {
                return ilO;
            }
            IlO ilO2 = new IlO(file);
            hp.put(file, ilO2);
            return ilO2;
        }
    }

    public static File IlO(File file) {
        return new File(file.getPath() + ".bak");
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00cd */
    public void IlO() {
        FileInputStream fileInputStream;
        Throwable th;
        synchronized (this.EO) {
            if (this.vCE) {
                if (MY) {
                    Log.d("TTPropHelper", "reload: already loaded, ignore");
                }
                return;
            }
            if (this.EV.exists()) {
                this.NV.delete();
                this.EV.renameTo(this.NV);
            }
            if (MY) {
                Log.d("TTPropHelper", "reload: " + this.NV.getAbsolutePath() + ", exist? " + this.NV.exists());
            }
            Properties properties = null;
            if (this.NV.exists()) {
                Properties properties2 = new Properties();
                try {
                    try {
                        fileInputStream = new FileInputStream(this.NV);
                        try {
                            properties2.load(fileInputStream);
                            if (MY) {
                                Log.d("TTPropHelper", "reload: find " + properties2.size() + " ,items from " + this.NV.getAbsolutePath());
                            }
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                Log.e("TTPropHelper", "reload: ", th);
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
                                properties = properties2;
                                synchronized (this.EO) {
                                    if (properties != null) {
                                        this.Cc = properties;
                                    }
                                    this.vCE = true;
                                    this.EO.notifyAll();
                                }
                            } catch (Throwable th3) {
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (Throwable th4) {
                                        Log.w("TTPropHelper", th4.getMessage());
                                    }
                                }
                                throw th3;
                            }
                        }
                    } catch (Throwable th5) {
                        fileInputStream = null;
                        th = th5;
                    }
                } catch (Throwable th6) {
                    Log.w("TTPropHelper", th6.getMessage());
                }
                properties = properties2;
            }
            synchronized (this.EO) {
                if (properties != null && !properties.isEmpty()) {
                    this.Cc = properties;
                }
                this.vCE = true;
                this.EO.notifyAll();
            }
        }
    }

    public String IlO(String str, String str2) {
        String property;
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        synchronized (this.EO) {
            tV();
            property = this.Cc.getProperty(str, str2);
        }
        return property;
    }

    public int IlO(String str, int i) {
        int i2;
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        synchronized (this.EO) {
            try {
                try {
                    tV();
                    i2 = Integer.parseInt(this.Cc.getProperty(str, String.valueOf(i)));
                } catch (NumberFormatException e) {
                    Log.e("TTPropHelper", e.getMessage());
                    return i;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i2;
    }

    public long IlO(String str, long j) {
        long j2;
        if (TextUtils.isEmpty(str)) {
            return j;
        }
        synchronized (this.EO) {
            try {
                try {
                    tV();
                    j2 = Long.parseLong(this.Cc.getProperty(str, String.valueOf(j)));
                } catch (NumberFormatException e) {
                    Log.e("TTPropHelper", e.getMessage());
                    return j;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return j2;
    }

    public float IlO(String str, float f) {
        float f2;
        if (TextUtils.isEmpty(str)) {
            return f;
        }
        synchronized (this.EO) {
            try {
                try {
                    tV();
                    f2 = Float.parseFloat(this.Cc.getProperty(str, String.valueOf(f)));
                } catch (NumberFormatException e) {
                    Log.e("TTPropHelper", e.getMessage());
                    return f;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f2;
    }

    public boolean IlO(String str, boolean z) {
        boolean z2;
        if (TextUtils.isEmpty(str)) {
            return z;
        }
        synchronized (this.EO) {
            try {
                try {
                    tV();
                    z2 = Boolean.parseBoolean(this.Cc.getProperty(str, String.valueOf(z)));
                } catch (NumberFormatException e) {
                    Log.e("TTPropHelper", e.getMessage());
                    return z;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    public boolean IlO(String str) {
        boolean zContainsKey;
        synchronized (this.EO) {
            try {
                try {
                    tV();
                    zContainsKey = this.Cc.containsKey(str);
                } catch (NumberFormatException e) {
                    Log.e("TTPropHelper", e.getMessage());
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zContainsKey;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(final MY my, final boolean z) {
        boolean z2;
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.IlO.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (IlO.this.tV) {
                    try {
                        IlO.this.MY(my, z);
                    } catch (OutOfMemoryError unused) {
                    }
                }
                synchronized (IlO.this.EO) {
                    IlO.DmF(IlO.this);
                }
            }
        };
        if (z) {
            synchronized (this.EO) {
                z2 = this.Bc == 1;
            }
            if (z2) {
                runnable.run();
                return;
            }
        }
        com.bytedance.sdk.component.MY.IlO(runnable, true ^ z);
    }
}
