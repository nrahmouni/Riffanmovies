package io.bidmachine.analytics.internal;

import java.security.KeyPair;
import java.security.KeyPairGenerator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public interface D {
    KeyPairGenerator a();

    public static final class a {
        public static KeyPair a(D d) {
            return d.a().generateKeyPair();
        }
    }
}
