package com.bytedance.sdk.openadsdk.core.settings;

import android.content.SharedPreferences;
import android.os.SystemClock;
import com.bytedance.sdk.component.utils.oeT;
import com.bytedance.sdk.component.utils.vAh;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.safedk.android.internal.partials.PangleFilesBridge;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class rp implements Cc {
    private final String Bc;
    private IlO NV;
    private final ConcurrentHashMap<String, Object> EO = new ConcurrentHashMap<>();
    private final Object tV = new Object();
    private final Object Cc = new Object();
    private final CountDownLatch vCE = new CountDownLatch(1);
    private Properties lEW = new Properties();
    private volatile boolean DmF = false;

    public interface IlO {
        void IlO();

        void MY();
    }

    public class MY implements Cc.IlO {
        private final Map<String, Object> MY = new HashMap();
        private final Object EO = new Object();

        public void IlO() {
            Object obj;
            Properties properties = new Properties();
            synchronized (this.EO) {
                properties.putAll(rp.this.lEW);
                boolean z = false;
                for (Map.Entry<String, Object> entry : this.MY.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value == this || value == null) {
                        if (properties.containsKey(key)) {
                            properties.remove(key);
                            z = true;
                        }
                    } else if (!properties.containsKey(key) || (obj = properties.get(key)) == null || !obj.equals(value)) {
                        properties.put(key, String.valueOf(value));
                        z = true;
                    }
                }
                this.MY.clear();
                if (z) {
                    rp.this.IlO(properties);
                    rp.this.lEW = properties;
                    rp.this.EO.clear();
                }
            }
        }

        public MY() {
        }

        public Cc.IlO IlO(String str, String str2) {
            synchronized (this.EO) {
                this.MY.put(str, str2);
            }
            return this;
        }

        public Cc.IlO IlO(String str, int i) {
            synchronized (this.EO) {
                this.MY.put(str, Integer.valueOf(i));
            }
            return this;
        }

        public Cc.IlO IlO(String str, long j) {
            synchronized (this.EO) {
                this.MY.put(str, Long.valueOf(j));
            }
            return this;
        }

        public Cc.IlO IlO(String str) {
            synchronized (this.EO) {
                this.MY.put(str, this);
            }
            return this;
        }

        public Cc.IlO IlO(String str, float f) {
            synchronized (this.EO) {
                this.MY.put(str, Float.valueOf(f));
            }
            return this;
        }

        public Cc.IlO IlO(String str, boolean z) {
            synchronized (this.EO) {
                this.MY.put(str, Boolean.valueOf(z));
            }
            return this;
        }
    }

    private void Cc() {
        if (this.DmF) {
            return;
        }
        try {
            SystemClock.elapsedRealtime();
            this.vCE.await(mmj.vCE() ? 4 : 8, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            oeT.IlO("SdkSettings.Prop", "awaitLoadedLocked: ", e);
        }
    }

    private File vCE() {
        return new File(cl.IlO().getFilesDir(), this.Bc);
    }

    public void tV() {
        IlO ilO = this.NV;
        if (ilO != null) {
            ilO.MY();
        }
    }

    public rp(String str, IlO ilO) {
        this.Bc = str;
        this.NV = ilO;
        mmj.IlO(new com.bytedance.sdk.component.lEW.lEW("SetL_".concat(String.valueOf(str))) { // from class: com.bytedance.sdk.openadsdk.core.settings.rp.1
            @Override // java.lang.Runnable
            public void run() {
                rp.this.IlO(false);
            }
        });
    }

    public void EO() {
        File fileVCE = vCE();
        if (fileVCE.exists()) {
            fileVCE.delete();
        }
    }

    public String IlO(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return str2;
        }
        Cc();
        return this.lEW.getProperty(str, str2);
    }

    public boolean MY() {
        return this.DmF;
    }

    public int IlO(String str, int i) {
        if (str != null && !str.isEmpty()) {
            Cc();
            try {
                return Integer.parseInt(this.lEW.getProperty(str, String.valueOf(i)));
            } catch (NumberFormatException e) {
                oeT.IlO("SdkSettings.Prop", "", e);
            }
        }
        return i;
    }

    public long IlO(String str, long j) {
        if (str != null && !str.isEmpty()) {
            Cc();
            try {
                return Long.parseLong(this.lEW.getProperty(str, String.valueOf(j)));
            } catch (NumberFormatException e) {
                oeT.IlO("SdkSettings.Prop", "", e);
            }
        }
        return j;
    }

    public float IlO(String str, float f) {
        if (str != null && !str.isEmpty()) {
            Cc();
            try {
                return Float.parseFloat(this.lEW.getProperty(str, String.valueOf(f)));
            } catch (NumberFormatException e) {
                oeT.IlO("SdkSettings.Prop", "", e);
            }
        }
        return f;
    }

    public boolean IlO(String str, boolean z) {
        if (str != null && !str.isEmpty()) {
            Cc();
            try {
                return Boolean.parseBoolean(this.lEW.getProperty(str, String.valueOf(z)));
            } catch (Exception e) {
                oeT.IlO("SdkSettings.Prop", "", e);
            }
        }
        return z;
    }

    public void IlO(boolean z) {
        IlO ilO;
        Throwable th;
        Object obj;
        synchronized (this.tV) {
            try {
                if (!this.DmF || z) {
                    File fileVCE = vCE();
                    if (fileVCE.exists()) {
                        Properties properties = new Properties();
                        FileInputStream fileInputStream = null;
                        try {
                            try {
                                FileInputStream fileInputStream2 = new FileInputStream(fileVCE);
                                try {
                                    properties.load(fileInputStream2);
                                    properties.size();
                                    new StringBuilder("items from ").append(fileVCE.getAbsolutePath());
                                    if (!properties.isEmpty()) {
                                        this.lEW = properties;
                                        this.EO.clear();
                                    }
                                    com.bytedance.sdk.openadsdk.utils.hp.IlO(fileInputStream2);
                                    obj = this.tV;
                                } catch (OutOfMemoryError unused) {
                                    fileInputStream = fileInputStream2;
                                    try {
                                        com.bytedance.sdk.component.utils.Bc.EO(fileVCE);
                                    } catch (Throwable th2) {
                                        oeT.IlO("SdkSettings.Prop", "delete: ", th2);
                                    }
                                    if (fileInputStream != null) {
                                        com.bytedance.sdk.openadsdk.utils.hp.IlO(fileInputStream);
                                    }
                                    obj = this.tV;
                                } catch (Throwable th3) {
                                    th = th3;
                                    fileInputStream = fileInputStream2;
                                    oeT.IlO("SdkSettings.Prop", "reload: ", th);
                                    if (fileInputStream != null) {
                                        com.bytedance.sdk.openadsdk.utils.hp.IlO(fileInputStream);
                                    }
                                    obj = this.tV;
                                }
                            } catch (Throwable th4) {
                                if (fileInputStream != null) {
                                    com.bytedance.sdk.openadsdk.utils.hp.IlO(fileInputStream);
                                }
                                this.tV.notifyAll();
                                throw th4;
                            }
                        } catch (OutOfMemoryError unused2) {
                        } catch (Throwable th5) {
                            th = th5;
                        }
                        obj.notifyAll();
                    } else if (vAh.IlO(cl.IlO()) && "tt_sdk_settings.prop".equals(this.Bc)) {
                        try {
                            boolean z2 = false;
                            SharedPreferences sharedPreferences = cl.IlO().getSharedPreferences("tt_sdk_settings", 0);
                            if (!sharedPreferences.getAll().isEmpty()) {
                                Cc.IlO IlO2 = IlO();
                                for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                                    String key = entry.getKey();
                                    Object value = entry.getValue();
                                    if (key != null && !key.isEmpty() && value != null) {
                                        IlO2.IlO(key, value.toString());
                                        z2 = true;
                                    }
                                }
                                if (z2) {
                                    IlO2.IlO();
                                }
                                sharedPreferences.edit().clear().commit();
                            }
                        } catch (Exception unused3) {
                        }
                    }
                    if (!this.DmF && (ilO = this.NV) != null) {
                        ilO.IlO();
                    }
                    this.DmF = true;
                    this.vCE.countDown();
                }
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }

    public Cc.IlO IlO() {
        return new MY();
    }

    public <T> T IlO(String str, T t, Cc.MY<T> my) {
        T t2;
        if (str != null && !str.isEmpty()) {
            if (this.EO.containsKey(str)) {
                try {
                    return (T) this.EO.get(str);
                } catch (Exception e) {
                    oeT.IlO("SdkSettings.Prop", "", e);
                    return t;
                }
            }
            Cc();
            String property = this.lEW.getProperty(str, null);
            if (property != null && my != null && (t2 = (T) my.MY(property)) != null) {
                this.EO.put(str, t2);
                return t2;
            }
        }
        return t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(Properties properties) {
        Throwable th;
        Exception e;
        synchronized (this.Cc) {
            File fileVCE = vCE();
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    FileOutputStream fileOutputStreamFileOutputStreamCtor = PangleFilesBridge.fileOutputStreamCtor(fileVCE);
                    try {
                        properties.store(fileOutputStreamFileOutputStreamCtor, (String) null);
                        fileVCE.getAbsolutePath();
                        com.bytedance.sdk.openadsdk.utils.hp.IlO(fileOutputStreamFileOutputStreamCtor);
                    } catch (Exception e2) {
                        e = e2;
                        fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                        oeT.IlO("SdkSettings.Prop", "saveToLocal: ", e);
                        if (fileOutputStream != null) {
                            com.bytedance.sdk.openadsdk.utils.hp.IlO(fileOutputStream);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                        if (fileOutputStream != null) {
                            com.bytedance.sdk.openadsdk.utils.hp.IlO(fileOutputStream);
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        hp.NST();
    }
}
