package com.bytedance.adsdk.MY.EO.IlO;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class EO extends bWL<com.bytedance.adsdk.MY.EO.MY.tV, com.bytedance.adsdk.MY.EO.MY.tV> {
    private static List<com.bytedance.adsdk.MY.Bc.IlO<com.bytedance.adsdk.MY.EO.MY.tV>> IlO(List<com.bytedance.adsdk.MY.Bc.IlO<com.bytedance.adsdk.MY.EO.MY.tV>> list) {
        for (int i = 0; i < list.size(); i++) {
            list.set(i, IlO(list.get(i)));
        }
        return list;
    }

    public EO(List<com.bytedance.adsdk.MY.Bc.IlO<com.bytedance.adsdk.MY.EO.MY.tV>> list) {
        super(IlO(list));
    }

    private static com.bytedance.adsdk.MY.Bc.IlO<com.bytedance.adsdk.MY.EO.MY.tV> IlO(com.bytedance.adsdk.MY.Bc.IlO<com.bytedance.adsdk.MY.EO.MY.tV> ilO) {
        com.bytedance.adsdk.MY.EO.MY.tV tVVar = (com.bytedance.adsdk.MY.EO.MY.tV) ilO.IlO;
        com.bytedance.adsdk.MY.EO.MY.tV tVVar2 = (com.bytedance.adsdk.MY.EO.MY.tV) ilO.MY;
        if (tVVar == null || tVVar2 == null || tVVar.IlO().length == tVVar2.IlO().length) {
            return ilO;
        }
        float[] fArrIlO = IlO(tVVar.IlO(), tVVar2.IlO());
        return ilO.IlO(tVVar.IlO(fArrIlO), tVVar2.IlO(fArrIlO));
    }

    public /* bridge */ /* synthetic */ List EO() {
        return super.EO();
    }

    public /* bridge */ /* synthetic */ boolean MY() {
        return super.MY();
    }

    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public static float[] IlO(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f = Float.NaN;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            float f2 = fArr3[i2];
            if (f2 != f) {
                fArr3[i] = f2;
                i++;
                f = fArr3[i2];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i);
    }

    public com.bytedance.adsdk.MY.IlO.MY.IlO<com.bytedance.adsdk.MY.EO.MY.tV, com.bytedance.adsdk.MY.EO.MY.tV> IlO() {
        return new com.bytedance.adsdk.MY.IlO.MY.Cc(((bWL) this).IlO);
    }
}
