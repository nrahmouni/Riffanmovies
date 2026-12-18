package com.bytedance.adsdk.MY.EO.MY;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class DmF implements EO {
    private final boolean EO;
    private final String IlO;
    private final IlO MY;

    public enum IlO {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static IlO IlO(int i) {
            if (i == 1) {
                return MERGE;
            }
            if (i == 2) {
                return ADD;
            }
            if (i == 3) {
                return SUBTRACT;
            }
            if (i != 4) {
                return i != 5 ? MERGE : EXCLUDE_INTERSECTIONS;
            }
            return INTERSECT;
        }
    }

    public String IlO() {
        return this.IlO;
    }

    public boolean EO() {
        return this.EO;
    }

    public com.bytedance.adsdk.MY.IlO.IlO.EO IlO(com.bytedance.adsdk.MY.DmF dmF, com.bytedance.adsdk.MY.Bc bc, com.bytedance.adsdk.MY.EO.EO.IlO ilO) {
        return new com.bytedance.adsdk.MY.IlO.IlO.rp(this);
    }

    public IlO MY() {
        return this.MY;
    }

    public String toString() {
        return "MergePaths{mode=" + this.MY + '}';
    }

    public DmF(String str, IlO ilO, boolean z) {
        this.IlO = str;
        this.MY = ilO;
        this.EO = z;
    }
}
