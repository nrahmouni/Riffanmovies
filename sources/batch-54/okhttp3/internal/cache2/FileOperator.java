package okhttp3.internal.cache2;

import java.io.IOException;
import java.nio.channels.FileChannel;
import okio.Buffer;
import wh.p;

/* JADX INFO: compiled from: FileOperator.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class FileOperator {
    private final FileChannel fileChannel;

    public FileOperator(FileChannel fileChannel) {
        p.g(fileChannel, "fileChannel");
        this.fileChannel = fileChannel;
    }

    public final void read(long j4, Buffer buffer, long j5) throws IOException {
        p.g(buffer, "sink");
        if (j5 < 0) {
            throw new IndexOutOfBoundsException();
        }
        while (j5 > 0) {
            long jTransferTo = this.fileChannel.transferTo(j4, j5, buffer);
            j4 += jTransferTo;
            j5 -= jTransferTo;
        }
    }

    public final void write(long j4, Buffer buffer, long j5) throws IOException {
        p.g(buffer, "source");
        if (j5 < 0 || j5 > buffer.size()) {
            throw new IndexOutOfBoundsException();
        }
        while (j5 > 0) {
            long jTransferFrom = this.fileChannel.transferFrom(buffer, j4, j5);
            j4 += jTransferFrom;
            j5 -= jTransferFrom;
        }
    }
}
