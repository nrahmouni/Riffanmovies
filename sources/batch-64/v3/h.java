package v3;

import com.google.android.exoplayer2.Format;
import e5.r;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: OpusReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class h extends i {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public boolean n;

    public final long l(byte[] bArr) {
        int i;
        int i2 = bArr[0] & 255;
        int i3 = i2 & 3;
        int i4 = 2;
        if (i3 == 0) {
            i4 = 1;
        } else if (i3 != 1 && i3 != 2) {
            i4 = bArr[1] & 63;
        }
        int i5 = i2 >> 3;
        int i6 = i5 & 3;
        if (i5 >= 16) {
            i = 2500 << i6;
        } else if (i5 >= 12) {
            i = 10000 << (i6 & 1);
        } else {
            i = i6 == 3 ? 60000 : 10000 << i6;
        }
        return ((long) i4) * ((long) i);
    }

    public final void m(List<byte[]> list, int i) {
        list.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong((((long) i) * 1000000000) / 48000).array());
    }

    public long e(r rVar) {
        return b(l(rVar.a));
    }

    public boolean h(r rVar, long j, i.b bVar) {
        if (this.n) {
            boolean z = rVar.j() == 1332770163;
            rVar.L(0);
            return z;
        }
        byte[] bArrCopyOf = Arrays.copyOf(rVar.a, rVar.d());
        int i = bArrCopyOf[9] & 255;
        int i2 = ((bArrCopyOf[11] & 255) << 8) | (bArrCopyOf[10] & 255);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArrCopyOf);
        m(arrayList, i2);
        m(arrayList, 3840);
        bVar.a = Format.p(null, "audio/opus", null, -1, -1, i, 48000, arrayList, null, 0, null);
        this.n = true;
        return true;
    }

    public static boolean n(r rVar) {
        int iA = rVar.a();
        byte[] bArr = o;
        if (iA < bArr.length) {
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        rVar.h(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    public void j(boolean z) {
        super.j(z);
        if (z) {
            this.n = false;
        }
    }
}
