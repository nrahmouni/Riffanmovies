package com.fyber.inneractive.sdk.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.protobuf.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class C0007z extends IOException {
    private static final long serialVersionUID = -6947486886997889499L;

    public C0007z(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
    }

    public C0007z(String str, IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(str), indexOutOfBoundsException);
    }
}
