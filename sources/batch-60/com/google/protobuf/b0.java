package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: MessageSetSchema.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b0<T> implements l0<T> {
    private final MessageLite defaultInstance;
    private final j<?> extensionSchema;
    private final boolean hasExtensions;
    private final q0<?, ?> unknownFieldSchema;

    @Override // com.google.protobuf.l0
    public void mergeFrom(T t, T t2) {
        n0.mergeUnknownFields(this.unknownFieldSchema, t, t2);
        if (this.hasExtensions) {
            n0.mergeExtensions(this.extensionSchema, t, t2);
        }
    }

    public static <T> b0<T> newSchema(q0<?, ?> q0Var, j<?> jVar, MessageLite messageLite) {
        return new b0<>(q0Var, jVar, messageLite);
    }

    @Override // com.google.protobuf.l0
    public boolean equals(T t, T t2) {
        if (!this.unknownFieldSchema.getFromMessage(t).equals(this.unknownFieldSchema.getFromMessage(t2))) {
            return false;
        }
        if (this.hasExtensions) {
            return this.extensionSchema.getExtensions(t).equals(this.extensionSchema.getExtensions(t2));
        }
        return true;
    }

    @Override // com.google.protobuf.l0
    public int getSerializedSize(T t) {
        int unknownFieldsSerializedSize = getUnknownFieldsSerializedSize(this.unknownFieldSchema, t) + 0;
        return this.hasExtensions ? unknownFieldsSerializedSize + this.extensionSchema.getExtensions(t).getMessageSetSerializedSize() : unknownFieldsSerializedSize;
    }

    @Override // com.google.protobuf.l0
    public int hashCode(T t) {
        int iHashCode = this.unknownFieldSchema.getFromMessage(t).hashCode();
        return this.hasExtensions ? (iHashCode * 53) + this.extensionSchema.getExtensions(t).hashCode() : iHashCode;
    }

    @Override // com.google.protobuf.l0
    public final boolean isInitialized(T t) {
        return this.extensionSchema.getExtensions(t).isInitialized();
    }

    @Override // com.google.protobuf.l0
    public void makeImmutable(T t) {
        this.unknownFieldSchema.makeImmutable(t);
        this.extensionSchema.makeImmutable(t);
    }

    @Override // com.google.protobuf.l0
    public T newInstance() {
        MessageLite messageLite = this.defaultInstance;
        return messageLite instanceof GeneratedMessageLite ? (T) ((GeneratedMessageLite) messageLite).newMutableInstance() : (T) messageLite.newBuilderForType().buildPartial();
    }

    @Override // com.google.protobuf.l0
    public void writeTo(T t, Writer writer) throws IOException {
        for (T t2 : this.extensionSchema.getExtensions(t)) {
            FieldSet.FieldDescriptorLite fieldDescriptorLite = (FieldSet.FieldDescriptorLite) t2.getKey();
            if (fieldDescriptorLite.getLiteJavaType() != WireFormat.JavaType.MESSAGE || fieldDescriptorLite.isRepeated() || fieldDescriptorLite.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (t2 instanceof LazyField.b) {
                writer.writeMessageSetItem(fieldDescriptorLite.getNumber(), ((LazyField.b) t2).getField().toByteString());
            } else {
                writer.writeMessageSetItem(fieldDescriptorLite.getNumber(), t2.getValue());
            }
        }
        writeUnknownFieldsHelper(this.unknownFieldSchema, t, writer);
    }

    private b0(q0<?, ?> q0Var, j<?> jVar, MessageLite messageLite) {
        this.unknownFieldSchema = q0Var;
        this.hasExtensions = jVar.hasExtensions(messageLite);
        this.extensionSchema = jVar;
        this.defaultInstance = messageLite;
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(q0<UT, UB> q0Var, T t) {
        return q0Var.getSerializedSizeAsMessageSet(q0Var.getFromMessage(t));
    }

    private <UT, UB, ET extends FieldSet.FieldDescriptorLite<ET>> void mergeFromHelper(q0<UT, UB> q0Var, j<ET> jVar, T t, k0 k0Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        Object builderFromMessage = q0Var.getBuilderFromMessage(t);
        FieldSet<ET> mutableExtensions = jVar.getMutableExtensions(t);
        while (k0Var.getFieldNumber() != Integer.MAX_VALUE) {
            try {
                if (!parseMessageSetItemOrUnknownField(k0Var, extensionRegistryLite, jVar, mutableExtensions, q0Var, builderFromMessage)) {
                    return;
                }
            } finally {
                q0Var.setBuilderToMessage(t, builderFromMessage);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends FieldSet.FieldDescriptorLite<ET>> boolean parseMessageSetItemOrUnknownField(k0 k0Var, ExtensionRegistryLite extensionRegistryLite, j<ET> jVar, FieldSet<ET> fieldSet, q0<UT, UB> q0Var, UB ub) throws IOException {
        int tag = k0Var.getTag();
        int uInt32 = 0;
        if (tag != WireFormat.MESSAGE_SET_ITEM_TAG) {
            if (WireFormat.getTagWireType(tag) == 2) {
                Object objFindExtensionByNumber = jVar.findExtensionByNumber(extensionRegistryLite, this.defaultInstance, WireFormat.getTagFieldNumber(tag));
                if (objFindExtensionByNumber != null) {
                    jVar.parseLengthPrefixedMessageSetItem(k0Var, objFindExtensionByNumber, extensionRegistryLite, fieldSet);
                    return true;
                }
                return q0Var.mergeOneFieldFrom(ub, k0Var, 0);
            }
            return k0Var.skipField();
        }
        Object objFindExtensionByNumber2 = null;
        ByteString bytes = null;
        while (k0Var.getFieldNumber() != Integer.MAX_VALUE) {
            int tag2 = k0Var.getTag();
            if (tag2 == WireFormat.MESSAGE_SET_TYPE_ID_TAG) {
                uInt32 = k0Var.readUInt32();
                objFindExtensionByNumber2 = jVar.findExtensionByNumber(extensionRegistryLite, this.defaultInstance, uInt32);
            } else if (tag2 == WireFormat.MESSAGE_SET_MESSAGE_TAG) {
                if (objFindExtensionByNumber2 != null) {
                    jVar.parseLengthPrefixedMessageSetItem(k0Var, objFindExtensionByNumber2, extensionRegistryLite, fieldSet);
                } else {
                    bytes = k0Var.readBytes();
                }
            } else if (!k0Var.skipField()) {
                break;
            }
        }
        if (k0Var.getTag() == WireFormat.MESSAGE_SET_ITEM_END_TAG) {
            if (bytes != null) {
                if (objFindExtensionByNumber2 != null) {
                    jVar.parseMessageSetItem(bytes, objFindExtensionByNumber2, extensionRegistryLite, fieldSet);
                } else {
                    q0Var.addLengthDelimited(ub, uInt32, bytes);
                }
            }
            return true;
        }
        throw InvalidProtocolBufferException.invalidEndTag();
    }

    private <UT, UB> void writeUnknownFieldsHelper(q0<UT, UB> q0Var, T t, Writer writer) throws IOException {
        q0Var.writeAsMessageSetTo(q0Var.getFromMessage(t), writer);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c6 */
    /* JADX WARN: Code duplicated, block: B:58:0x00cb */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.l0
    public void mergeFrom(T t, byte[] bArr, int i, int i2, c.b bVar) throws IOException {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) t;
        UnknownFieldSetLite unknownFieldSetLiteNewInstance = generatedMessageLite.unknownFields;
        if (unknownFieldSetLiteNewInstance == UnknownFieldSetLite.getDefaultInstance()) {
            unknownFieldSetLiteNewInstance = UnknownFieldSetLite.newInstance();
            generatedMessageLite.unknownFields = unknownFieldSetLiteNewInstance;
        }
        FieldSet fieldSetEnsureExtensionsAreMutable = ((GeneratedMessageLite.ExtendableMessage) t).ensureExtensionsAreMutable();
        GeneratedMessageLite.GeneratedExtension generatedExtension = null;
        while (i < i2) {
            int iDecodeVarint32 = c.decodeVarint32(bArr, i, bVar);
            int i3 = bVar.int1;
            if (i3 == WireFormat.MESSAGE_SET_ITEM_TAG) {
                int i4 = 0;
                ByteString byteString = null;
                while (iDecodeVarint32 < i2) {
                    iDecodeVarint32 = c.decodeVarint32(bArr, iDecodeVarint32, bVar);
                    int i5 = bVar.int1;
                    int tagFieldNumber = WireFormat.getTagFieldNumber(i5);
                    int tagWireType = WireFormat.getTagWireType(i5);
                    if (tagFieldNumber != 2) {
                        if (tagFieldNumber == 3) {
                            if (generatedExtension != null) {
                                iDecodeVarint32 = c.decodeMessageField(h0.getInstance().schemaFor((Class) generatedExtension.getMessageDefaultInstance().getClass()), bArr, iDecodeVarint32, i2, bVar);
                                fieldSetEnsureExtensionsAreMutable.setField(generatedExtension.descriptor, bVar.object1);
                            } else if (tagWireType == 2) {
                                iDecodeVarint32 = c.decodeBytes(bArr, iDecodeVarint32, bVar);
                                byteString = (ByteString) bVar.object1;
                            }
                        }
                        if (i5 == WireFormat.MESSAGE_SET_ITEM_END_TAG) {
                            break;
                        } else {
                            iDecodeVarint32 = c.skipField(i5, bArr, iDecodeVarint32, i2, bVar);
                        }
                    } else if (tagWireType == 0) {
                        iDecodeVarint32 = c.decodeVarint32(bArr, iDecodeVarint32, bVar);
                        i4 = bVar.int1;
                        generatedExtension = (GeneratedMessageLite.GeneratedExtension) this.extensionSchema.findExtensionByNumber(bVar.extensionRegistry, this.defaultInstance, i4);
                    } else {
                        if (i5 == WireFormat.MESSAGE_SET_ITEM_END_TAG) {
                            break;
                            break;
                        }
                        iDecodeVarint32 = c.skipField(i5, bArr, iDecodeVarint32, i2, bVar);
                    }
                }
                if (byteString != null) {
                    unknownFieldSetLiteNewInstance.storeField(WireFormat.makeTag(i4, 2), byteString);
                }
                i = iDecodeVarint32;
            } else if (WireFormat.getTagWireType(i3) == 2) {
                GeneratedMessageLite.GeneratedExtension generatedExtension2 = (GeneratedMessageLite.GeneratedExtension) this.extensionSchema.findExtensionByNumber(bVar.extensionRegistry, this.defaultInstance, WireFormat.getTagFieldNumber(i3));
                if (generatedExtension2 != null) {
                    i = c.decodeMessageField(h0.getInstance().schemaFor((Class) generatedExtension2.getMessageDefaultInstance().getClass()), bArr, iDecodeVarint32, i2, bVar);
                    fieldSetEnsureExtensionsAreMutable.setField(generatedExtension2.descriptor, bVar.object1);
                } else {
                    i = c.decodeUnknownField(i3, bArr, iDecodeVarint32, i2, unknownFieldSetLiteNewInstance, bVar);
                }
                generatedExtension = generatedExtension2;
            } else {
                i = c.skipField(i3, bArr, iDecodeVarint32, i2, bVar);
            }
        }
        if (i != i2) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    @Override // com.google.protobuf.l0
    public void mergeFrom(T t, k0 k0Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, t, k0Var, extensionRegistryLite);
    }
}
