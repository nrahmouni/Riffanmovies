package com.bumptech.glide.load.engine.bitmap_recycle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class IntegerArrayAdapter implements ArrayAdapterInterface<int[]> {
    private static final String TAG = "IntegerArrayPool";

    public int getElementSizeInBytes() {
        return 4;
    }

    public String getTag() {
        return TAG;
    }

    public int getArrayLength(int[] iArr) {
        return iArr.length;
    }

    public int[] newArray(int i) {
        return new int[i];
    }
}
