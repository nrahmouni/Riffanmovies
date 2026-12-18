package com.fyber.inneractive.sdk.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class StringValue extends a0 implements F0 {
    private static final StringValue DEFAULT_INSTANCE;
    private static volatile N0 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private String value_ = "";

    public static h1 newBuilder() {
        return (h1) DEFAULT_INSTANCE.createBuilder();
    }

    public static StringValue parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (StringValue) a0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static StringValue parseFrom(ByteBuffer byteBuffer) throws o0 {
        return (StringValue) a0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    static {
        StringValue stringValue = new StringValue();
        DEFAULT_INSTANCE = stringValue;
        a0.registerDefaultInstance(StringValue.class, stringValue);
    }

    public static StringValue getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static h1 newBuilder(StringValue stringValue) {
        return (h1) DEFAULT_INSTANCE.createBuilder(stringValue);
    }

    public static StringValue parseDelimitedFrom(InputStream inputStream, H h) throws IOException {
        return (StringValue) a0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, h);
    }

    public static StringValue parseFrom(ByteBuffer byteBuffer, H h) throws o0 {
        return (StringValue) a0.parseFrom(DEFAULT_INSTANCE, byteBuffer, h);
    }

    public static N0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.a0
    public final Object dynamicMethod(Z z, Object obj, Object obj2) {
        switch (g1.a[z.ordinal()]) {
            case 1:
                return new StringValue();
            case 2:
                return new h1();
            case 3:
                return a0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                N0 v = PARSER;
                if (v == null) {
                    synchronized (StringValue.class) {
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

    public String getValue() {
        return this.value_;
    }

    public s getValueBytes() {
        return s.a(this.value_);
    }

    private StringValue() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.value_ = getDefaultInstance().getValue();
    }

    public static StringValue of(String str) {
        h1 h1VarNewBuilder = newBuilder();
        h1VarNewBuilder.c();
        ((StringValue) ((U) h1VarNewBuilder).b).setValue(str);
        return (StringValue) h1VarNewBuilder.a();
    }

    public static StringValue parseFrom(s sVar) throws o0 {
        return (StringValue) a0.parseFrom(DEFAULT_INSTANCE, sVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(String str) {
        str.getClass();
        this.value_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValueBytes(s sVar) {
        sVar.getClass();
        b.checkByteStringIsUtf8(sVar);
        this.value_ = sVar.f();
    }

    public static StringValue parseFrom(s sVar, H h) throws o0 {
        return (StringValue) a0.parseFrom(DEFAULT_INSTANCE, sVar, h);
    }

    public static StringValue parseFrom(byte[] bArr) throws o0 {
        return (StringValue) a0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static StringValue parseFrom(byte[] bArr, H h) throws o0 {
        return (StringValue) a0.parseFrom(DEFAULT_INSTANCE, bArr, h);
    }

    public static StringValue parseFrom(InputStream inputStream) throws IOException {
        return (StringValue) a0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static StringValue parseFrom(InputStream inputStream, H h) throws IOException {
        return (StringValue) a0.parseFrom(DEFAULT_INSTANCE, inputStream, h);
    }

    public static StringValue parseFrom(w wVar) throws IOException {
        return (StringValue) a0.parseFrom(DEFAULT_INSTANCE, wVar);
    }

    public static StringValue parseFrom(w wVar, H h) throws IOException {
        return (StringValue) a0.parseFrom(DEFAULT_INSTANCE, wVar, h);
    }
}
