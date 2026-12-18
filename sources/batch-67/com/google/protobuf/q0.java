package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: UnknownFieldSchema.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class q0<T, B> {
    public static final int DEFAULT_RECURSION_LIMIT = 100;
    private static volatile int recursionLimit = 100;

    public abstract void addFixed32(B b, int i, int i2);

    public abstract void addFixed64(B b, int i, long j);

    public abstract void addGroup(B b, int i, T t);

    public abstract void addLengthDelimited(B b, int i, ByteString byteString);

    public abstract void addVarint(B b, int i, long j);

    public abstract B getBuilderFromMessage(Object obj);

    public abstract T getFromMessage(Object obj);

    public abstract int getSerializedSize(T t);

    public abstract int getSerializedSizeAsMessageSet(T t);

    public abstract void makeImmutable(Object obj);

    public abstract T merge(T t, T t2);

    public abstract B newBuilder();

    public abstract void setBuilderToMessage(Object obj, B b);

    public abstract void setToMessage(Object obj, T t);

    public abstract boolean shouldDiscardUnknownFields(k0 k0Var);

    public abstract T toImmutable(B b);

    public abstract void writeAsMessageSetTo(T t, Writer writer) throws IOException;

    public abstract void writeTo(T t, Writer writer) throws IOException;

    public void setRecursionLimit(int i) {
        recursionLimit = i;
    }

    private final void mergeFrom(B b, k0 k0Var, int i) throws IOException {
        while (k0Var.getFieldNumber() != Integer.MAX_VALUE && mergeOneFieldFrom(b, k0Var, i)) {
        }
    }

    public final boolean mergeOneFieldFrom(B b, k0 k0Var, int i) throws IOException {
        int tag = k0Var.getTag();
        int tagFieldNumber = WireFormat.getTagFieldNumber(tag);
        int tagWireType = WireFormat.getTagWireType(tag);
        if (tagWireType != 0) {
            if (tagWireType != 1) {
                if (tagWireType != 2) {
                    if (tagWireType != 3) {
                        if (tagWireType != 4) {
                            if (tagWireType == 5) {
                                addFixed32(b, tagFieldNumber, k0Var.readFixed32());
                                return true;
                            }
                            throw InvalidProtocolBufferException.invalidWireType();
                        }
                        return false;
                    }
                    B bNewBuilder = newBuilder();
                    int iMakeTag = WireFormat.makeTag(tagFieldNumber, 4);
                    int i2 = i + 1;
                    if (i2 < recursionLimit) {
                        mergeFrom(bNewBuilder, k0Var, i2);
                        if (iMakeTag == k0Var.getTag()) {
                            addGroup(b, tagFieldNumber, toImmutable(bNewBuilder));
                            return true;
                        }
                        throw InvalidProtocolBufferException.invalidEndTag();
                    }
                    throw InvalidProtocolBufferException.recursionLimitExceeded();
                }
                addLengthDelimited(b, tagFieldNumber, k0Var.readBytes());
                return true;
            }
            addFixed64(b, tagFieldNumber, k0Var.readFixed64());
            return true;
        }
        addVarint(b, tagFieldNumber, k0Var.readInt64());
        return true;
    }
}
