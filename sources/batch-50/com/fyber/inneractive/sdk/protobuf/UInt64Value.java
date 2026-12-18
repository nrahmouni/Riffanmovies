package com.fyber.inneractive.sdk.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class UInt64Value extends a0 implements F0 {
    private static final UInt64Value DEFAULT_INSTANCE;
    private static volatile N0 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private long value_;

    public static m1 newBuilder() {
        return (m1) DEFAULT_INSTANCE.createBuilder();
    }

    public static UInt64Value parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (UInt64Value) a0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static UInt64Value parseFrom(ByteBuffer byteBuffer) throws o0 {
        return (UInt64Value) a0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    static {
        UInt64Value uInt64Value = new UInt64Value();
        DEFAULT_INSTANCE = uInt64Value;
        a0.registerDefaultInstance(UInt64Value.class, uInt64Value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.value_ = 0L;
    }

    public static UInt64Value getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static m1 newBuilder(UInt64Value uInt64Value) {
        return (m1) DEFAULT_INSTANCE.createBuilder(uInt64Value);
    }

    public static UInt64Value parseDelimitedFrom(InputStream inputStream, H h) throws IOException {
        return (UInt64Value) a0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h);
    }

    public static UInt64Value parseFrom(ByteBuffer byteBuffer, H h) throws o0 {
        return (UInt64Value) a0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h);
    }

    public static N0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(long j) {
        this.value_ = j;
    }

    public final Object dynamicMethod(Z z, Object obj, Object obj2) {
        switch (l1.a[z.ordinal()]) {
            case 1:
                return new UInt64Value();
            case 2:
                return new m1();
            case 3:
                return a0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0003", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                N0 v = PARSER;
                if (v == null) {
                    synchronized (UInt64Value.class) {
                        v = PARSER;
                        if (v == null) {
                            v = new V();
                            PARSER = v;
                        }
                        break;
                    }
                }
                return v;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public long getValue() {
        return this.value_;
    }

    private UInt64Value() {
    }

    public static UInt64Value of(long j) {
        m1 m1VarNewBuilder = newBuilder();
        m1VarNewBuilder.c();
        ((UInt64Value) ((U) m1VarNewBuilder).b).setValue(j);
        return (UInt64Value) m1VarNewBuilder.a();
    }

    public static UInt64Value parseFrom(s sVar) throws o0 {
        return (UInt64Value) a0.parseFrom(DEFAULT_INSTANCE, sVar);
    }

    public static UInt64Value parseFrom(s sVar, H h) throws o0 {
        return (UInt64Value) a0.parseFrom(DEFAULT_INSTANCE, sVar, h);
    }

    public static UInt64Value parseFrom(byte[] bArr) throws o0 {
        return (UInt64Value) a0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static UInt64Value parseFrom(byte[] bArr, H h) throws o0 {
        return (UInt64Value) a0.parseFrom(DEFAULT_INSTANCE, bArr, h);
    }

    public static UInt64Value parseFrom(InputStream inputStream) throws IOException {
        return (UInt64Value) a0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static UInt64Value parseFrom(InputStream inputStream, H h) throws IOException {
        return (UInt64Value) a0.parseFrom(DEFAULT_INSTANCE, inputStream, h);
    }

    public static UInt64Value parseFrom(w wVar) throws IOException {
        return (UInt64Value) a0.parseFrom(DEFAULT_INSTANCE, wVar);
    }

    public static UInt64Value parseFrom(w wVar, H h) throws IOException {
        return (UInt64Value) a0.parseFrom(DEFAULT_INSTANCE, wVar, h);
    }
}
