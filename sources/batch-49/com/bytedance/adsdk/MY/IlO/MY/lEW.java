package com.bytedance.adsdk.MY.IlO.MY;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class lEW {
    private final List<com.bytedance.adsdk.MY.EO.MY.lEW> EO;
    private final List<IlO<com.bytedance.adsdk.MY.EO.MY.bWL, Path>> IlO;
    private final List<IlO<Integer, Integer>> MY;

    public List<IlO<Integer, Integer>> EO() {
        return this.MY;
    }

    public List<com.bytedance.adsdk.MY.EO.MY.lEW> IlO() {
        return this.EO;
    }

    public List<IlO<com.bytedance.adsdk.MY.EO.MY.bWL, Path>> MY() {
        return this.IlO;
    }

    public lEW(List<com.bytedance.adsdk.MY.EO.MY.lEW> list) {
        this.EO = list;
        this.IlO = new ArrayList(list.size());
        this.MY = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            this.IlO.add(list.get(i).MY().tV());
            this.MY.add(list.get(i).EO().IlO());
        }
    }
}
