package io.bidmachine.rendering.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class k {
    public static final boolean a(int i) {
        return ((i >> 24) & 255) == 255;
    }

    public static final int[] a(Object[] objArr, vh.l lVar) {
        wh.p.g(objArr, "<this>");
        wh.p.g(lVar, "transform");
        int[] iArr = new int[objArr.length];
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            Integer num = (Integer) lVar.invoke(objArr[i]);
            if (num != null) {
                iArr[i] = num.intValue();
            }
        }
        return iArr;
    }
}
