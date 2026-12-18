package com.bytedance.adsdk.MY.IlO.MY;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class tV extends Bc<Float> {
    public float EO(com.bytedance.adsdk.MY.Bc.IlO<Float> ilO, float f) {
        if (ilO.IlO == null || ilO.MY == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        if (((IlO) this).EO == null) {
            return com.bytedance.adsdk.MY.vCE.Cc.IlO(ilO.vCE(), ilO.Bc(), f);
        }
        ilO.Bc.floatValue();
        tV();
        lEW();
        throw null;
    }

    public tV(List<com.bytedance.adsdk.MY.Bc.IlO<Float>> list) {
        super(list);
    }

    public float DmF() {
        return EO(EO(), Cc());
    }

    /* JADX INFO: renamed from: MY, reason: merged with bridge method [inline-methods] */
    public Float IlO(com.bytedance.adsdk.MY.Bc.IlO<Float> ilO, float f) {
        return Float.valueOf(EO(ilO, f));
    }
}
