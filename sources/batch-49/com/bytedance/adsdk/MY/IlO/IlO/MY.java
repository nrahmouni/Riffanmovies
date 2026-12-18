package com.bytedance.adsdk.MY.IlO.IlO;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class MY {
    private final List<oeT> IlO = new ArrayList();

    public void IlO(oeT oet) {
        this.IlO.add(oet);
    }

    public void IlO(Path path) {
        for (int size = this.IlO.size() - 1; size >= 0; size--) {
            com.bytedance.adsdk.MY.vCE.vCE.IlO(path, this.IlO.get(size));
        }
    }
}
