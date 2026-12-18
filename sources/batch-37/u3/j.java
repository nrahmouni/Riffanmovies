package u3;

import androidx.annotation.Nullable;
import e5.r;
import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: compiled from: PsshAtomUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class j {

    /* JADX INFO: compiled from: PsshAtomUtil.java */
    public static class a {
        public final UUID a;
        public final int b;
        public final byte[] c;

        public a(UUID uuid, int i, byte[] bArr) {
            this.a = uuid;
            this.b = i;
            this.c = bArr;
        }
    }

    public static byte[] a(UUID uuid, @Nullable byte[] bArr) {
        return b(uuid, null, bArr);
    }

    public static byte[] b(UUID uuid, @Nullable UUID[] uuidArr, @Nullable byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(uuidArr != null ? 16777216 : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr != null && bArr.length != 0) {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    @Nullable
    public static a c(byte[] bArr) {
        r rVar = new r(bArr);
        if (rVar.d() < 32) {
            return null;
        }
        rVar.L(0);
        if (rVar.j() != rVar.a() + 4 || rVar.j() != 1886614376) {
            return null;
        }
        int iC = u3.a.c(rVar.j());
        if (iC > 1) {
            e5.k.h("PsshAtomUtil", "Unsupported pssh version: " + iC);
            return null;
        }
        UUID uuid = new UUID(rVar.r(), rVar.r());
        if (iC == 1) {
            rVar.M(rVar.C() * 16);
        }
        int iC2 = rVar.C();
        if (iC2 != rVar.a()) {
            return null;
        }
        byte[] bArr2 = new byte[iC2];
        rVar.h(bArr2, 0, iC2);
        return new a(uuid, iC, bArr2);
    }

    @Nullable
    public static UUID d(byte[] bArr) {
        a aVarC = c(bArr);
        if (aVarC != null) {
            return aVarC.a;
        }
        return null;
    }
}
