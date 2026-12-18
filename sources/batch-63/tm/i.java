package tm;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: ElfParser.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class i implements Closeable {
    public final int a = 1179403647;
    public final FileChannel b;

    public void i(ByteBuffer byteBuffer, long j2, int i) throws IOException {
        byteBuffer.position(0);
        byteBuffer.limit(i);
        long j4 = 0;
        while (j4 < i) {
            int i2 = this.b.read(byteBuffer, j2 + j4);
            if (i2 == -1) {
                throw new EOFException();
            }
            j4 += (long) i2;
        }
        byteBuffer.position(0);
    }

    public short j(ByteBuffer byteBuffer, long j2) throws IOException {
        i(byteBuffer, j2, 1);
        return (short) (byteBuffer.get() & 255);
    }

    public int k(ByteBuffer byteBuffer, long j2) throws IOException {
        i(byteBuffer, j2, 2);
        return byteBuffer.getShort() & 65535;
    }

    public long n(ByteBuffer byteBuffer, long j2) throws IOException {
        i(byteBuffer, j2, 4);
        return ((long) byteBuffer.getInt()) & 4294967295L;
    }

    public final long a(d dVar, long j2, long j4) throws IOException {
        for (long j5 = 0; j5 < j2; j5++) {
            e eVarB = dVar.b(j5);
            if (eVarB.a == 1) {
                long j8 = eVarB.c;
                if (j8 <= j4 && j4 <= eVarB.d + j8) {
                    return (j4 - j8) + eVarB.b;
                }
            }
        }
        throw new IllegalStateException("Could not map vma to file offset!");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.b.close();
    }

    public d d() throws IOException {
        this.b.position(0L);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        if (n(byteBufferAllocate, 0L) != 1179403647) {
            throw new IllegalArgumentException("Invalid ELF Magic!");
        }
        short sJ = j(byteBufferAllocate, 4L);
        boolean z = j(byteBufferAllocate, 5L) == 2;
        if (sJ == 1) {
            return new g(z, this);
        }
        if (sJ == 2) {
            return new h(z, this);
        }
        throw new IllegalStateException("Invalid class type!");
    }

    public List<String> h() throws IOException {
        long j2;
        c cVarA;
        this.b.position(0L);
        ArrayList arrayList = new ArrayList();
        d dVarD = d();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(dVarD.a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j4 = dVarD.f;
        int i = 0;
        if (j4 == WebSocketProtocol.PAYLOAD_SHORT_MAX) {
            j4 = dVarD.c(0).a;
        }
        long j5 = 0;
        while (true) {
            if (j5 >= j4) {
                j2 = 0;
                break;
            }
            e eVarB = dVarD.b(j5);
            if (eVarB.a == 2) {
                j2 = eVarB.b;
                break;
            }
            j5++;
        }
        if (j2 == 0) {
            return Collections.unmodifiableList(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        long j8 = 0;
        do {
            cVarA = dVarD.a(j2, i);
            long j9 = cVarA.a;
            if (j9 == 1) {
                arrayList2.add(Long.valueOf(cVarA.b));
            } else if (j9 == 5) {
                j8 = cVarA.b;
            }
            i++;
        } while (cVarA.a != 0);
        if (j8 == 0) {
            throw new IllegalStateException("String table offset not found!");
        }
        long jA = a(dVarD, j4, j8);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(m(byteBufferAllocate, ((Long) it.next()).longValue() + jA));
        }
        return arrayList;
    }

    public long l(ByteBuffer byteBuffer, long j2) throws IOException {
        i(byteBuffer, j2, 8);
        return byteBuffer.getLong();
    }

    public String m(ByteBuffer byteBuffer, long j2) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            long j4 = 1 + j2;
            short sJ = j(byteBuffer, j2);
            if (sJ == 0) {
                return sb.toString();
            }
            sb.append((char) sJ);
            j2 = j4;
        }
    }

    public i(File file) throws FileNotFoundException {
        if (file != null && file.exists()) {
            this.b = new FileInputStream(file).getChannel();
            return;
        }
        throw new IllegalArgumentException("File is null or does not exist");
    }
}
