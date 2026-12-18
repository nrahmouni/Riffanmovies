package com.bytedance.sdk.component.adexpress.dynamic.tV;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class DmF {
    public float IlO;
    public float MY;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            DmF dmF = (DmF) obj;
            if (Float.compare(dmF.IlO, this.IlO) == 0 && Float.compare(dmF.MY, this.MY) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.IlO), Float.valueOf(this.MY)});
    }

    public DmF(float f, float f2) {
        this.IlO = f;
        this.MY = f2;
    }
}
