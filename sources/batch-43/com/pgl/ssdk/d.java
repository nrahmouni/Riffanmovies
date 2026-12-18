package com.pgl.ssdk;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class d {

    public static class a {
        private final long a;
        private final q b;

        public q a() {
            return this.b;
        }

        public long b() {
            return this.a;
        }

        public a(long j, q qVar) {
            this.a = j;
            this.b = qVar;
        }
    }

    public static t a(q qVar) throws s, IOException {
        o oVarA = p.a(qVar);
        if (oVarA == null) {
            throw new s("ZIP End of Central Directory record not found");
        }
        ByteBuffer byteBuffer = (ByteBuffer) oVarA.a();
        long jLongValue = ((Long) oVarA.b()).longValue();
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        long jC = p.c(byteBuffer);
        if (jC > jLongValue) {
            throw new s("ZIP Central Directory start offset out of range: " + jC + ". ZIP End of Central Directory offset: " + jLongValue);
        }
        long jD = p.d(byteBuffer);
        long j = jC + jD;
        if (j <= jLongValue) {
            return new t(jC, jD, p.e(byteBuffer), jLongValue, byteBuffer);
        }
        throw new s("ZIP Central Directory overlaps with End of Central Directory. CD end: " + j + ", EoCD start: " + jLongValue);
    }

    public static a a(q qVar, t tVar) throws b, IOException {
        long jA = tVar.a();
        long jC = tVar.c() + jA;
        long jE = tVar.e();
        if (jC != jE) {
            throw new b("ZIP Central Directory is not immediately followed by End of Central Directory. CD end: " + jC + ", EoCD start: " + jE);
        }
        if (jA >= 32) {
            ByteBuffer byteBufferA = qVar.a(jA - 24, 24);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            byteBufferA.order(byteOrder);
            if (byteBufferA.getLong(8) == 2334950737559900225L && byteBufferA.getLong(16) == 3617552046287187010L) {
                long j = byteBufferA.getLong(0);
                if (j < byteBufferA.capacity() || j > 2147483639) {
                    throw new b("APK Signing Block size out of range: ".concat(String.valueOf(j)));
                }
                long j2 = (int) (8 + j);
                long j4 = jA - j2;
                if (j4 >= 0) {
                    ByteBuffer byteBufferA2 = qVar.a(j4, 8);
                    byteBufferA2.order(byteOrder);
                    long j5 = byteBufferA2.getLong(0);
                    if (j5 == j) {
                        return new a(j4, qVar.a(j4, j2));
                    }
                    throw new b("APK Signing Block sizes in header and footer do not match: " + j5 + " vs " + j);
                }
                throw new b("APK Signing Block offset out of range: ".concat(String.valueOf(j4)));
            }
            throw new b("No APK Signing Block before ZIP Central Directory");
        }
        throw new b("APK too small for APK Signing Block. ZIP Central Directory offset: ".concat(String.valueOf(jA)));
    }
}
