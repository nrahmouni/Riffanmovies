package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class rp extends YogaNodeJNIBase {
    public void hp() {
        long j = ((YogaNodeJNIBase) this).IlO;
        if (j != 0) {
            ((YogaNodeJNIBase) this).IlO = 0L;
            YogaNative.jni_YGNodeFinalizeJNI(j);
        }
    }

    public void finalize() throws Throwable {
        try {
            hp();
        } finally {
            super.finalize();
        }
    }
}
