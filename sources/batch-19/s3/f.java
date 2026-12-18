package s3;

import e5.r;
import java.io.IOException;
import o3.h;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: compiled from: Sniffer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class f {
    public final r a = new r(8);
    public int b;

    public final long a(h hVar) throws InterruptedException, IOException {
        int i = 0;
        hVar.peekFully(this.a.a, 0, 1);
        int i2 = this.a.a[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        hVar.peekFully(this.a.a, 1, i4);
        while (i < i4) {
            i++;
            i5 = (this.a.a[i] & 255) + (i5 << 8);
        }
        this.b += i4 + 1;
        return i5;
    }

    public boolean b(h hVar) throws InterruptedException, IOException {
        long length = hVar.getLength();
        long j2 = RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
        if (length != -1 && length <= RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) {
            j2 = length;
        }
        int i = (int) j2;
        hVar.peekFully(this.a.a, 0, 4);
        long jA = this.a.A();
        this.b = 4;
        while (jA != 440786851) {
            int i2 = this.b + 1;
            this.b = i2;
            if (i2 == i) {
                return false;
            }
            hVar.peekFully(this.a.a, 0, 1);
            jA = ((jA << 8) & (-256)) | ((long) (this.a.a[0] & 255));
        }
        long jA2 = a(hVar);
        long j4 = this.b;
        if (jA2 == Long.MIN_VALUE) {
            return false;
        }
        if (length != -1 && j4 + jA2 >= length) {
            return false;
        }
        while (true) {
            int i3 = this.b;
            long j5 = j4 + jA2;
            if (i3 < j5) {
                if (a(hVar) == Long.MIN_VALUE) {
                    return false;
                }
                long jA3 = a(hVar);
                if (jA3 < 0 || jA3 > 2147483647L) {
                    return false;
                }
                if (jA3 != 0) {
                    int i4 = (int) jA3;
                    hVar.advancePeekPosition(i4);
                    this.b += i4;
                }
            } else {
                if (i3 != j5) {
                    return false;
                }
                return true;
            }
        }
    }
}
