package s7;

import java.io.IOException;

/* JADX INFO: compiled from: FileDownloadOutputStream.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface a {
    void close() throws IOException;

    void flushAndSync() throws IOException;

    void seek(long j2) throws IllegalAccessException, IOException;

    void setLength(long j2) throws IllegalAccessException, IOException;

    void write(byte[] bArr, int i, int i2) throws IOException;
}
