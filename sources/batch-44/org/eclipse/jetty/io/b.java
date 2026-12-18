package org.eclipse.jetty.io;

/* JADX INFO: compiled from: BuffersFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class b {
    public static Buffers a(Buffers.Type type, int i, Buffers.Type type2, int i2, Buffers.Type type3, int i3) {
        return i3 >= 0 ? new c(type, i, type2, i2, type3, i3) : new d(type, i, type2, i2, type3);
    }
}
