package com.bumptech.glide.load.engine.bitmap_recycle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ByteArrayAdapter implements ArrayAdapterInterface<byte[]> {
    private static final String TAG = "ByteArrayPool";

    public int getElementSizeInBytes() {
        return 1;
    }

    public String getTag() {
        return TAG;
    }

    public int getArrayLength(byte[] bArr) {
        return bArr.length;
    }

    public byte[] newArray(int i) {
        return new byte[i];
    }
}
