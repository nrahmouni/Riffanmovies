package n3;

import e5.h0;
import java.util.UUID;

/* JADX INFO: compiled from: FrameworkMediaCrypto.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class j implements i {
    public static final boolean d;
    public final UUID a;
    public final byte[] b;
    public final boolean c;

    /* JADX WARN: Code duplicated, block: B:9:0x001e */
    static {
        boolean z;
        if ("Amazon".equals(h0.c)) {
            String str = h0.d;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        d = z;
    }
}
