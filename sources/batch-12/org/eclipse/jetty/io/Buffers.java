package org.eclipse.jetty.io;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface Buffers {

    public enum Type {
        BYTE_ARRAY,
        DIRECT,
        INDIRECT
    }

    void a(ik.d dVar);

    ik.d b();

    ik.d c(int i);

    ik.d getBuffer();
}
