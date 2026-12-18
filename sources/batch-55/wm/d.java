package wm;

/* JADX INFO: compiled from: ByteArrayAdapter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class d implements a<byte[]> {
    @Override // wm.a
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public int getArrayLength(byte[] bArr) {
        return bArr.length;
    }

    @Override // wm.a
    public int getElementSizeInBytes() {
        return 1;
    }

    @Override // wm.a
    public String getTag() {
        return "ByteArrayPool";
    }

    @Override // wm.a
    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public byte[] newArray(int i) {
        return new byte[i];
    }
}
