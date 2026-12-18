package com.google.protobuf.kotlin;

import com.google.protobuf.ByteString;
import java.nio.ByteBuffer;
import wh.p;

/* JADX INFO: compiled from: ByteStrings.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ByteStringsKt {
    public static final ByteString toByteString(byte[] bArr) {
        p.g(bArr, "<this>");
        ByteString byteStringCopyFrom = ByteString.copyFrom(bArr);
        p.f(byteStringCopyFrom, "copyFrom(this)");
        return byteStringCopyFrom;
    }

    public static final byte get(ByteString byteString, int i) {
        p.g(byteString, "<this>");
        return byteString.byteAt(i);
    }

    public static final boolean isNotEmpty(ByteString byteString) {
        p.g(byteString, "<this>");
        return !byteString.isEmpty();
    }

    public static final ByteString plus(ByteString byteString, ByteString byteString2) {
        p.g(byteString, "<this>");
        p.g(byteString2, "other");
        ByteString byteStringConcat = byteString.concat(byteString2);
        p.f(byteStringConcat, "concat(other)");
        return byteStringConcat;
    }

    public static final ByteString toByteString(ByteBuffer byteBuffer) {
        p.g(byteBuffer, "<this>");
        ByteString byteStringCopyFrom = ByteString.copyFrom(byteBuffer);
        p.f(byteStringCopyFrom, "copyFrom(this)");
        return byteStringCopyFrom;
    }

    public static final ByteString toByteStringUtf8(String str) {
        p.g(str, "<this>");
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8(str);
        p.f(byteStringCopyFromUtf8, "copyFromUtf8(this)");
        return byteStringCopyFromUtf8;
    }
}
