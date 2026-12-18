package wm;

/* JADX INFO: compiled from: IntegerArrayAdapter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class f implements a<int[]> {
    @Override // wm.a
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public int getArrayLength(int[] iArr) {
        return iArr.length;
    }

    @Override // wm.a
    public int getElementSizeInBytes() {
        return 4;
    }

    @Override // wm.a
    public String getTag() {
        return "IntegerArrayPool";
    }

    @Override // wm.a
    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public int[] newArray(int i) {
        return new int[i];
    }
}
