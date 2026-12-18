package com.bytedance.sdk.openadsdk.core.rp.EO;

import com.bytedance.sdk.component.utils.Bc;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class EO extends com.bytedance.sdk.openadsdk.MY.MY {
    public EO(int i, int i2) {
        super(i, i2);
    }

    public EO(int i, int i2, boolean z) {
        super(i, i2);
        ((com.bytedance.sdk.openadsdk.MY.IlO) this).IlO = z;
    }

    public void IlO(List<File> list) {
        int size = list.size();
        if (!IlO(0L, size)) {
            for (File file : list) {
                Bc.EO(file);
                size--;
                if (IlO(file, 0L, size)) {
                    return;
                }
            }
        }
    }
}
