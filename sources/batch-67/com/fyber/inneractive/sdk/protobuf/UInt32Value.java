package com.fyber.inneractive.sdk.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class UInt32Value extends a0 implements F0 {
    private static final UInt32Value DEFAULT_INSTANCE;
    private static volatile N0 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private int value_;

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.value_ = 0;
    }

    public static k1 newBuilder() {
        return (k1) DEFAULT_INSTANCE.createBuilder();
    }

    public static UInt32Value parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (UInt32Value) a0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static UInt32Value parseFrom(ByteBuffer byteBuffer) throws o0 {
        return (UInt32Value) a0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    static {
        UInt32Value uInt32Value = new UInt32Value();
        DEFAULT_INSTANCE = uInt32Value;
        a0.registerDefaultInstance(UInt32Value.class, uInt32Value);
    }

    public static UInt32Value getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static k1 newBuilder(UInt32Value uInt32Value) {
        return (k1) DEFAULT_INSTANCE.createBuilder(uInt32Value);
    }

    public static UInt32Value parseDelimitedFrom(InputStream inputStream, H h) throws IOException {
        return (UInt32Value) a0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h);
    }

    public static UInt32Value parseFrom(ByteBuffer byteBuffer, H h) throws o0 {
        return (UInt32Value) a0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h);
    }

    public static N0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(int i) {
        this.value_ = i;
    }

    public final Object dynamicMethod(Z z, Object obj, Object obj2) {
        switch (j1.a[z.ordinal()]) {
            case 1:
                return new UInt32Value();
            case 2:
                return new k1();
            case 3:
                return a0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                N0 v = PARSER;
                if (v == null) {
                    synchronized (UInt32Value.class) {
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

    public int getValue() {
        return this.value_;
    }

    private UInt32Value() {
    }

    public static UInt32Value of(int i) {
        k1 k1VarNewBuilder = newBuilder();
        k1VarNewBuilder.c();
        ((UInt32Value) ((U) k1VarNewBuilder).b).setValue(i);
        return (UInt32Value) k1VarNewBuilder.a();
    }

    public static UInt32Value parseFrom(s sVar) throws o0 {
        return (UInt32Value) a0.parseFrom(DEFAULT_INSTANCE, sVar);
    }

    public static UInt32Value parseFrom(s sVar, H h) throws o0 {
        return (UInt32Value) a0.parseFrom(DEFAULT_INSTANCE, sVar, h);
    }

    public static UInt32Value parseFrom(byte[] bArr) throws o0 {
        return (UInt32Value) a0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static UInt32Value parseFrom(byte[] bArr, H h) throws o0 {
        return (UInt32Value) a0.parseFrom(DEFAULT_INSTANCE, bArr, h);
    }

    public static UInt32Value parseFrom(InputStream inputStream) throws IOException {
        return (UInt32Value) a0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static UInt32Value parseFrom(InputStream inputStream, H h) throws IOException {
        return (UInt32Value) a0.parseFrom(DEFAULT_INSTANCE, inputStream, h);
    }

    public static UInt32Value parseFrom(w wVar) throws IOException {
        return (UInt32Value) a0.parseFrom(DEFAULT_INSTANCE, wVar);
    }

    public static UInt32Value parseFrom(w wVar, H h) throws IOException {
        return (UInt32Value) a0.parseFrom(DEFAULT_INSTANCE, wVar, h);
    }
}
