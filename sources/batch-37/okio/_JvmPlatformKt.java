package okio;

import fi.c;
import vh.a;
import wh.n;
import wh.p;

/* JADX INFO: compiled from: -JvmPlatform.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class _JvmPlatformKt {
    public static final byte[] asUtf8ToByteArray(String str) {
        p.g(str, "<this>");
        byte[] bytes = str.getBytes(c.b);
        p.f(bytes, "(this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    /* JADX INFO: renamed from: synchronized, reason: not valid java name */
    public static final <R> R m36synchronized(Object obj, a<? extends R> aVar) {
        R r;
        p.g(obj, "lock");
        p.g(aVar, "block");
        synchronized (obj) {
            try {
                r = (R) aVar.invoke();
                n.b(1);
            } finally {
                n.b(1);
                n.a(1);
            }
        }
        return r;
    }

    public static final String toUtf8String(byte[] bArr) {
        p.g(bArr, "<this>");
        return new String(bArr, c.b);
    }
}
