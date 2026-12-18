package okio.internal;

/* JADX INFO: compiled from: zip.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class EocdRecord {
    private final long centralDirectoryOffset;
    private final int commentByteCount;
    private final long entryCount;

    public final long getCentralDirectoryOffset() {
        return this.centralDirectoryOffset;
    }

    public final int getCommentByteCount() {
        return this.commentByteCount;
    }

    public final long getEntryCount() {
        return this.entryCount;
    }

    public EocdRecord(long j4, long j5, int i) {
        this.entryCount = j4;
        this.centralDirectoryOffset = j5;
        this.commentByteCount = i;
    }
}
