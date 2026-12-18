package com.bytedance.sdk.component.Cc.EO.IlO.MY;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.Cc.cl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class tV implements cl {
    private final cl IlO;
    private final com.bytedance.sdk.component.Cc.EO.IlO.MY MY;

    public tV(cl clVar) {
        this(clVar, null);
    }

    public tV(cl clVar, com.bytedance.sdk.component.Cc.EO.IlO.MY my) {
        this.IlO = clVar;
        this.MY = my;
    }

    public boolean MY(String str) {
        return this.IlO.MY(str);
    }

    public boolean IlO(String str, Bitmap bitmap) {
        return this.IlO.IlO(str, bitmap);
    }

    public Bitmap IlO(String str) {
        return (Bitmap) this.IlO.IlO(str);
    }
}
