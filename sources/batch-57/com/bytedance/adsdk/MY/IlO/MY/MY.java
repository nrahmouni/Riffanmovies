package com.bytedance.adsdk.MY.IlO.MY;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class MY extends Bc<Integer> {
    public int EO(com.bytedance.adsdk.MY.Bc.IlO<Integer> ilO, float f) {
        if (ilO.IlO == null || ilO.MY == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        if (((IlO) this).EO == null) {
            return com.bytedance.adsdk.MY.vCE.MY.IlO(com.bytedance.adsdk.MY.vCE.Cc.MY(f, 0.0f, 1.0f), ((Integer) ilO.IlO).intValue(), ((Integer) ilO.MY).intValue());
        }
        ilO.Bc.floatValue();
        tV();
        lEW();
        throw null;
    }

    public MY(List<com.bytedance.adsdk.MY.Bc.IlO<Integer>> list) {
        super(list);
    }

    public int DmF() {
        return EO(EO(), Cc());
    }

    /* JADX INFO: renamed from: MY, reason: merged with bridge method [inline-methods] */
    public Integer IlO(com.bytedance.adsdk.MY.Bc.IlO<Integer> ilO, float f) {
        return Integer.valueOf(EO(ilO, f));
    }
}
