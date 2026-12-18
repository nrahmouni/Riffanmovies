package com.bytedance.sdk.component.Bc;

import com.bytedance.sdk.component.MY.IlO.NV;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class MY {
    public NV Bc;
    public final long Cc;
    private final boolean DmF;
    public final Map<String, String> EO;
    public final int IlO;
    public final String MY;
    public final String tV;
    public final long vCE;
    private File lEW = null;
    private byte[] NV = null;

    public int IlO() {
        return this.IlO;
    }

    public NV Bc() {
        return this.Bc;
    }

    public File Cc() {
        return this.lEW;
    }

    public Map<String, String> EO() {
        return this.EO;
    }

    public void IlO(File file) {
        this.lEW = file;
    }

    public String MY() {
        return this.MY;
    }

    public String tV() {
        return this.tV;
    }

    public boolean vCE() {
        return this.DmF;
    }

    public MY(boolean z, int i, String str, Map<String, String> map, String str2, long j, long j2) {
        this.DmF = z;
        this.IlO = i;
        this.MY = str;
        this.EO = map;
        this.tV = str2;
        this.Cc = j;
        this.vCE = j2;
    }

    public void IlO(byte[] bArr) {
        this.NV = bArr;
    }

    public void IlO(NV nv) {
        this.Bc = nv;
    }
}
