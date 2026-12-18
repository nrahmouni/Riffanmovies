package io.bidmachine.analytics.internal;

import java.security.SecureRandom;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class f0 {
    public static final f0 a = new f0();
    private static final ThreadLocal<SecureRandom> b = new a();

    public static final class a extends ThreadLocal<SecureRandom> {
        @Override // java.lang.ThreadLocal
        public SecureRandom initialValue() {
            return f0.a.a();
        }
    }

    private f0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SecureRandom a() {
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextLong();
        return secureRandom;
    }

    private final SecureRandom b() {
        SecureRandom secureRandom = b.get();
        return secureRandom == null ? a() : secureRandom;
    }

    public final byte[] a(int i) {
        byte[] bArr = new byte[i];
        a.b().nextBytes(bArr);
        return bArr;
    }
}
