package com.bytedance.adsdk.MY.IlO.MY;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class rp extends Bc<com.bytedance.adsdk.MY.Bc.EO> {
    private final com.bytedance.adsdk.MY.Bc.EO tV;

    /* JADX INFO: renamed from: MY, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.MY.Bc.EO IlO(com.bytedance.adsdk.MY.Bc.IlO<com.bytedance.adsdk.MY.Bc.EO> ilO, float f) {
        Object obj;
        Object obj2 = ilO.IlO;
        if (obj2 == null || (obj = ilO.MY) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        com.bytedance.adsdk.MY.Bc.EO eo = (com.bytedance.adsdk.MY.Bc.EO) obj2;
        com.bytedance.adsdk.MY.Bc.EO eo2 = (com.bytedance.adsdk.MY.Bc.EO) obj;
        if (((IlO) this).EO == null) {
            this.tV.IlO(com.bytedance.adsdk.MY.vCE.Cc.IlO(eo.IlO(), eo2.IlO(), f), com.bytedance.adsdk.MY.vCE.Cc.IlO(eo.MY(), eo2.MY(), f));
            return this.tV;
        }
        ilO.Bc.floatValue();
        tV();
        lEW();
        throw null;
    }

    public rp(List<com.bytedance.adsdk.MY.Bc.IlO<com.bytedance.adsdk.MY.Bc.EO>> list) {
        super(list);
        this.tV = new com.bytedance.adsdk.MY.Bc.EO();
    }
}
