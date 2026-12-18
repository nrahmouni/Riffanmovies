package com.bytedance.sdk.component.Cc.EO.IlO;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class IlO implements com.bytedance.sdk.component.Cc.MY, Cloneable {
    private static volatile com.bytedance.sdk.component.Cc.MY vCE;
    private File Cc;
    private boolean EO;
    private long IlO;
    private int MY;
    private boolean tV;

    public IlO(int i, long j, File file) {
        this(i, j, i != 0, j != 0, file);
    }

    public boolean DmF() {
        return true;
    }

    public int EO() {
        return 0;
    }

    public long IlO() {
        return this.IlO;
    }

    public int tV() {
        return 0;
    }

    public boolean vCE() {
        return false;
    }

    public IlO(int i, long j, boolean z, boolean z2, File file) {
        this.IlO = j;
        this.MY = i;
        this.EO = z;
        this.tV = z2;
        this.Cc = file;
    }

    public static void IlO(Context context, com.bytedance.sdk.component.Cc.MY my) {
        if (my != null) {
            vCE = my;
        } else {
            vCE = IlO(new File(context.getCacheDir(), "image"));
        }
    }

    public static com.bytedance.sdk.component.Cc.MY NV() {
        return vCE;
    }

    public boolean Bc() {
        return this.tV;
    }

    public boolean Cc() {
        return this.EO;
    }

    public int MY() {
        return this.MY;
    }

    public File lEW() {
        return this.Cc;
    }

    private static long EV() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
    }

    public static com.bytedance.sdk.component.Cc.MY IlO(File file) {
        int iMin;
        long jMin;
        file.mkdirs();
        if (vCE == null) {
            iMin = Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, 31457280);
            jMin = Math.min(EV() / 16, 41943040L);
        } else {
            iMin = Math.min(vCE.MY() / 2, 31457280);
            jMin = Math.min(vCE.IlO() / 2, 41943040L);
        }
        return new IlO(Math.max(iMin, 26214400), Math.max(jMin, 20971520L), file);
    }
}
