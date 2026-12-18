package com.bytedance.sdk.component.Cc.tV.EO.IlO;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class MY implements com.bytedance.sdk.component.Cc.MY, Cloneable {
    private static volatile com.bytedance.sdk.component.Cc.MY DmF;
    private boolean Bc;
    private boolean Cc;
    private int EO;
    private long IlO;
    private int MY;
    private File lEW;
    private int tV;
    private boolean vCE;

    public MY(int i, int i2, int i3, long j, File file) {
        this(i, i2, i3, j, i2 != 0, j != 0, file);
    }

    public boolean DmF() {
        return true;
    }

    public long IlO() {
        return this.IlO;
    }

    public MY(int i, int i2, int i3, long j, boolean z, boolean z2, File file) {
        this.IlO = j;
        this.MY = i;
        this.EO = i2;
        this.tV = i3;
        this.Cc = z;
        this.vCE = z2;
        this.lEW = file;
        this.Bc = i3 != 0;
    }

    public static void IlO(Context context, com.bytedance.sdk.component.Cc.MY my) {
        if (my != null) {
            DmF = my;
        } else {
            DmF = IlO(new File(context.getCacheDir(), "image"));
        }
    }

    public static com.bytedance.sdk.component.Cc.MY NV() {
        return DmF;
    }

    public boolean Bc() {
        return this.vCE;
    }

    public boolean Cc() {
        return this.Cc;
    }

    public int EO() {
        return this.EO;
    }

    public int MY() {
        return this.MY;
    }

    public File lEW() {
        return this.lEW;
    }

    public int tV() {
        return this.tV;
    }

    public boolean vCE() {
        return this.Bc;
    }

    public static com.bytedance.sdk.component.Cc.MY IlO(File file) {
        long jIlO;
        int iEO;
        int iTV;
        file.mkdirs();
        if (DmF == null) {
            iEO = 10;
            iTV = 14;
            jIlO = 20;
        } else {
            jIlO = DmF.IlO();
            iEO = DmF.EO();
            iTV = DmF.tV();
        }
        return new MY(0, iEO, iTV, jIlO, file);
    }
}
