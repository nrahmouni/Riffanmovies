package com.google.protobuf;

import com.google.android.material.transition.platform.MaterialSharedAxis;
import java.io.IOException;

/* JADX INFO: compiled from: ArrayDecoders.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class c {
    public static final int DEFAULT_RECURSION_LIMIT = 100;
    private static volatile int recursionLimit = 100;

    private c() {
    }

    public static int decodeVarint32(byte[] bArr, int i, b bVar) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 < 0) {
            return decodeVarint32(b2, bArr, i2, bVar);
        }
        bVar.int1 = b2;
        return i2;
    }

    public static int decodeVarint64(byte[] bArr, int i, b bVar) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j < 0) {
            return decodeVarint64(j, bArr, i2, bVar);
        }
        bVar.long1 = j;
        return i2;
    }

    public static int mergeGroupField(Object obj, l0 l0Var, byte[] bArr, int i, int i2, int i3, b bVar) throws IOException {
        a0 a0Var = (a0) l0Var;
        int i4 = bVar.recursionDepth + 1;
        bVar.recursionDepth = i4;
        checkRecursionLimit(i4);
        int message = a0Var.parseMessage(obj, bArr, i, i2, i3, bVar);
        bVar.recursionDepth--;
        bVar.object1 = obj;
        return message;
    }

    /* JADX INFO: compiled from: ArrayDecoders.java */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BOOL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    /* JADX INFO: compiled from: ArrayDecoders.java */
    public static final class b {
        public final ExtensionRegistryLite extensionRegistry;
        public int int1;
        public long long1;
        public Object object1;
        public int recursionDepth;

        public b() {
            this.extensionRegistry = ExtensionRegistryLite.getEmptyRegistry();
        }

        public b(ExtensionRegistryLite extensionRegistryLite) {
            extensionRegistryLite.getClass();
            this.extensionRegistry = extensionRegistryLite;
        }
    }

    private static void checkRecursionLimit(int i) throws InvalidProtocolBufferException {
        if (i >= recursionLimit) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
    }

    public static int decodeBoolList(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, b bVar) {
        d dVar = (d) protobufList;
        int iDecodeVarint64 = decodeVarint64(bArr, i2, bVar);
        dVar.addBoolean(bVar.long1 != 0);
        while (iDecodeVarint64 < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint64, bVar);
            if (i != bVar.int1) {
                break;
            }
            iDecodeVarint64 = decodeVarint64(bArr, iDecodeVarint32, bVar);
            dVar.addBoolean(bVar.long1 != 0);
        }
        return iDecodeVarint64;
    }

    public static int decodeDoubleList(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, b bVar) {
        h hVar = (h) protobufList;
        hVar.addDouble(decodeDouble(bArr, i2));
        int i4 = i2 + 8;
        while (i4 < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, i4, bVar);
            if (i != bVar.int1) {
                break;
            }
            hVar.addDouble(decodeDouble(bArr, iDecodeVarint32));
            i4 = iDecodeVarint32 + 8;
        }
        return i4;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int decodeExtension(int i, byte[] bArr, int i2, int i3, GeneratedMessageLite.ExtendableMessage<?, ?> extendableMessage, GeneratedMessageLite.GeneratedExtension<?, ?> generatedExtension, q0<UnknownFieldSetLite, UnknownFieldSetLite> q0Var, b bVar) throws IOException {
        FieldSet fieldSet = extendableMessage.extensions;
        int i4 = i >>> 3;
        if (generatedExtension.descriptor.isRepeated() && generatedExtension.descriptor.isPacked()) {
            switch (a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[generatedExtension.getLiteType().ordinal()]) {
                case 1:
                    h hVar = new h();
                    int iDecodePackedDoubleList = decodePackedDoubleList(bArr, i2, hVar, bVar);
                    fieldSet.setField(generatedExtension.descriptor, hVar);
                    return iDecodePackedDoubleList;
                case MaterialSharedAxis.Z /* 2 */:
                    m mVar = new m();
                    int iDecodePackedFloatList = decodePackedFloatList(bArr, i2, mVar, bVar);
                    fieldSet.setField(generatedExtension.descriptor, mVar);
                    return iDecodePackedFloatList;
                case 3:
                case 4:
                    s sVar = new s();
                    int iDecodePackedVarint64List = decodePackedVarint64List(bArr, i2, sVar, bVar);
                    fieldSet.setField(generatedExtension.descriptor, sVar);
                    return iDecodePackedVarint64List;
                case 5:
                case 6:
                    o oVar = new o();
                    int iDecodePackedVarint32List = decodePackedVarint32List(bArr, i2, oVar, bVar);
                    fieldSet.setField(generatedExtension.descriptor, oVar);
                    return iDecodePackedVarint32List;
                case 7:
                case 8:
                    s sVar2 = new s();
                    int iDecodePackedFixed64List = decodePackedFixed64List(bArr, i2, sVar2, bVar);
                    fieldSet.setField(generatedExtension.descriptor, sVar2);
                    return iDecodePackedFixed64List;
                case 9:
                case com.google.protobuf.a.DEFAULT_CAPACITY /* 10 */:
                    o oVar2 = new o();
                    int iDecodePackedFixed32List = decodePackedFixed32List(bArr, i2, oVar2, bVar);
                    fieldSet.setField(generatedExtension.descriptor, oVar2);
                    return iDecodePackedFixed32List;
                case 11:
                    d dVar = new d();
                    int iDecodePackedBoolList = decodePackedBoolList(bArr, i2, dVar, bVar);
                    fieldSet.setField(generatedExtension.descriptor, dVar);
                    return iDecodePackedBoolList;
                case 12:
                    o oVar3 = new o();
                    int iDecodePackedSInt32List = decodePackedSInt32List(bArr, i2, oVar3, bVar);
                    fieldSet.setField(generatedExtension.descriptor, oVar3);
                    return iDecodePackedSInt32List;
                case 13:
                    s sVar3 = new s();
                    int iDecodePackedSInt64List = decodePackedSInt64List(bArr, i2, sVar3, bVar);
                    fieldSet.setField(generatedExtension.descriptor, sVar3);
                    return iDecodePackedSInt64List;
                case 14:
                    o oVar4 = new o();
                    int iDecodePackedVarint32List2 = decodePackedVarint32List(bArr, i2, oVar4, bVar);
                    n0.filterUnknownEnumList(extendableMessage, i4, oVar4, generatedExtension.descriptor.getEnumType(), null, q0Var);
                    fieldSet.setField(generatedExtension.descriptor, oVar4);
                    return iDecodePackedVarint32List2;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + generatedExtension.descriptor.getLiteType());
            }
        }
        Object objValueOf = null;
        if (generatedExtension.getLiteType() == WireFormat.FieldType.ENUM) {
            i2 = decodeVarint32(bArr, i2, bVar);
            if (generatedExtension.descriptor.getEnumType().findValueByNumber(bVar.int1) == null) {
                n0.storeUnknownEnum(extendableMessage, i4, bVar.int1, null, q0Var);
                return i2;
            }
            objValueOf = Integer.valueOf(bVar.int1);
        } else {
            switch (a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[generatedExtension.getLiteType().ordinal()]) {
                case 1:
                    objValueOf = Double.valueOf(decodeDouble(bArr, i2));
                    i2 += 8;
                    break;
                case MaterialSharedAxis.Z /* 2 */:
                    objValueOf = Float.valueOf(decodeFloat(bArr, i2));
                    i2 += 4;
                    break;
                case 3:
                case 4:
                    i2 = decodeVarint64(bArr, i2, bVar);
                    objValueOf = Long.valueOf(bVar.long1);
                    break;
                case 5:
                case 6:
                    i2 = decodeVarint32(bArr, i2, bVar);
                    objValueOf = Integer.valueOf(bVar.int1);
                    break;
                case 7:
                case 8:
                    objValueOf = Long.valueOf(decodeFixed64(bArr, i2));
                    i2 += 8;
                    break;
                case 9:
                case com.google.protobuf.a.DEFAULT_CAPACITY /* 10 */:
                    objValueOf = Integer.valueOf(decodeFixed32(bArr, i2));
                    i2 += 4;
                    break;
                case 11:
                    i2 = decodeVarint64(bArr, i2, bVar);
                    objValueOf = Boolean.valueOf(bVar.long1 != 0);
                    break;
                case 12:
                    i2 = decodeVarint32(bArr, i2, bVar);
                    objValueOf = Integer.valueOf(CodedInputStream.decodeZigZag32(bVar.int1));
                    break;
                case 13:
                    i2 = decodeVarint64(bArr, i2, bVar);
                    objValueOf = Long.valueOf(CodedInputStream.decodeZigZag64(bVar.long1));
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    i2 = decodeBytes(bArr, i2, bVar);
                    objValueOf = bVar.object1;
                    break;
                case 16:
                    i2 = decodeString(bArr, i2, bVar);
                    objValueOf = bVar.object1;
                    break;
                case 17:
                    int i5 = (i4 << 3) | 4;
                    l0 l0VarSchemaFor = h0.getInstance().schemaFor((Class) generatedExtension.getMessageDefaultInstance().getClass());
                    if (generatedExtension.isRepeated()) {
                        int iDecodeGroupField = decodeGroupField(l0VarSchemaFor, bArr, i2, i3, i5, bVar);
                        fieldSet.addRepeatedField(generatedExtension.descriptor, bVar.object1);
                        return iDecodeGroupField;
                    }
                    Object field = fieldSet.getField(generatedExtension.descriptor);
                    if (field == null) {
                        field = l0VarSchemaFor.newInstance();
                        fieldSet.setField(generatedExtension.descriptor, field);
                    }
                    return mergeGroupField(field, l0VarSchemaFor, bArr, i2, i3, i5, bVar);
                case 18:
                    l0 l0VarSchemaFor2 = h0.getInstance().schemaFor((Class) generatedExtension.getMessageDefaultInstance().getClass());
                    if (generatedExtension.isRepeated()) {
                        int iDecodeMessageField = decodeMessageField(l0VarSchemaFor2, bArr, i2, i3, bVar);
                        fieldSet.addRepeatedField(generatedExtension.descriptor, bVar.object1);
                        return iDecodeMessageField;
                    }
                    Object field2 = fieldSet.getField(generatedExtension.descriptor);
                    if (field2 == null) {
                        field2 = l0VarSchemaFor2.newInstance();
                        fieldSet.setField(generatedExtension.descriptor, field2);
                    }
                    return mergeMessageField(field2, l0VarSchemaFor2, bArr, i2, i3, bVar);
            }
        }
        if (generatedExtension.isRepeated()) {
            fieldSet.addRepeatedField(generatedExtension.descriptor, objValueOf);
        } else {
            fieldSet.setField(generatedExtension.descriptor, objValueOf);
        }
        return i2;
    }

    public static int decodeExtensionOrUnknownField(int i, byte[] bArr, int i2, int i3, Object obj, MessageLite messageLite, q0<UnknownFieldSetLite, UnknownFieldSetLite> q0Var, b bVar) throws IOException {
        GeneratedMessageLite.GeneratedExtension generatedExtensionFindLiteExtensionByNumber = bVar.extensionRegistry.findLiteExtensionByNumber(messageLite, i >>> 3);
        if (generatedExtensionFindLiteExtensionByNumber == null) {
            return decodeUnknownField(i, bArr, i2, i3, a0.getMutableUnknownFields(obj), bVar);
        }
        GeneratedMessageLite.ExtendableMessage extendableMessage = (GeneratedMessageLite.ExtendableMessage) obj;
        extendableMessage.ensureExtensionsAreMutable();
        return decodeExtension(i, bArr, i2, i3, extendableMessage, generatedExtensionFindLiteExtensionByNumber, q0Var, bVar);
    }

    public static int decodeFixed32(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public static int decodeFixed32List(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, b bVar) {
        o oVar = (o) protobufList;
        oVar.addInt(decodeFixed32(bArr, i2));
        int i4 = i2 + 4;
        while (i4 < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, i4, bVar);
            if (i != bVar.int1) {
                break;
            }
            oVar.addInt(decodeFixed32(bArr, iDecodeVarint32));
            i4 = iDecodeVarint32 + 4;
        }
        return i4;
    }

    public static long decodeFixed64(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    public static int decodeFixed64List(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, b bVar) {
        s sVar = (s) protobufList;
        sVar.addLong(decodeFixed64(bArr, i2));
        int i4 = i2 + 8;
        while (i4 < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, i4, bVar);
            if (i != bVar.int1) {
                break;
            }
            sVar.addLong(decodeFixed64(bArr, iDecodeVarint32));
            i4 = iDecodeVarint32 + 8;
        }
        return i4;
    }

    public static int decodeFloatList(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, b bVar) {
        m mVar = (m) protobufList;
        mVar.addFloat(decodeFloat(bArr, i2));
        int i4 = i2 + 4;
        while (i4 < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, i4, bVar);
            if (i != bVar.int1) {
                break;
            }
            mVar.addFloat(decodeFloat(bArr, iDecodeVarint32));
            i4 = iDecodeVarint32 + 4;
        }
        return i4;
    }

    public static int decodeGroupList(l0 l0Var, int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, b bVar) throws IOException {
        int i4 = (i & (-8)) | 4;
        int iDecodeGroupField = decodeGroupField(l0Var, bArr, i2, i3, i4, bVar);
        protobufList.add(bVar.object1);
        while (iDecodeGroupField < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, iDecodeGroupField, bVar);
            if (i != bVar.int1) {
                break;
            }
            iDecodeGroupField = decodeGroupField(l0Var, bArr, iDecodeVarint32, i3, i4, bVar);
            protobufList.add(bVar.object1);
        }
        return iDecodeGroupField;
    }

    public static int decodePackedBoolList(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, b bVar) throws IOException {
        d dVar = (d) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i, bVar);
        int i2 = bVar.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            iDecodeVarint32 = decodeVarint64(bArr, iDecodeVarint32, bVar);
            dVar.addBoolean(bVar.long1 != 0);
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedDoubleList(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, b bVar) throws IOException {
        h hVar = (h) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i, bVar);
        int i2 = bVar.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            hVar.addDouble(decodeDouble(bArr, iDecodeVarint32));
            iDecodeVarint32 += 8;
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedFixed32List(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, b bVar) throws IOException {
        o oVar = (o) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i, bVar);
        int i2 = bVar.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            oVar.addInt(decodeFixed32(bArr, iDecodeVarint32));
            iDecodeVarint32 += 4;
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedFixed64List(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, b bVar) throws IOException {
        s sVar = (s) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i, bVar);
        int i2 = bVar.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            sVar.addLong(decodeFixed64(bArr, iDecodeVarint32));
            iDecodeVarint32 += 8;
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedFloatList(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, b bVar) throws IOException {
        m mVar = (m) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i, bVar);
        int i2 = bVar.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            mVar.addFloat(decodeFloat(bArr, iDecodeVarint32));
            iDecodeVarint32 += 4;
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedSInt32List(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, b bVar) throws IOException {
        o oVar = (o) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i, bVar);
        int i2 = bVar.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint32, bVar);
            oVar.addInt(CodedInputStream.decodeZigZag32(bVar.int1));
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedSInt64List(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, b bVar) throws IOException {
        s sVar = (s) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i, bVar);
        int i2 = bVar.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            iDecodeVarint32 = decodeVarint64(bArr, iDecodeVarint32, bVar);
            sVar.addLong(CodedInputStream.decodeZigZag64(bVar.long1));
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedVarint32List(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, b bVar) throws IOException {
        o oVar = (o) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i, bVar);
        int i2 = bVar.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint32, bVar);
            oVar.addInt(bVar.int1);
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedVarint64List(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, b bVar) throws IOException {
        s sVar = (s) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i, bVar);
        int i2 = bVar.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            iDecodeVarint32 = decodeVarint64(bArr, iDecodeVarint32, bVar);
            sVar.addLong(bVar.long1);
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodeSInt32List(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, b bVar) {
        o oVar = (o) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i2, bVar);
        oVar.addInt(CodedInputStream.decodeZigZag32(bVar.int1));
        while (iDecodeVarint32 < i3) {
            int iDecodeVarint33 = decodeVarint32(bArr, iDecodeVarint32, bVar);
            if (i != bVar.int1) {
                break;
            }
            iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint33, bVar);
            oVar.addInt(CodedInputStream.decodeZigZag32(bVar.int1));
        }
        return iDecodeVarint32;
    }

    public static int decodeSInt64List(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, b bVar) {
        s sVar = (s) protobufList;
        int iDecodeVarint64 = decodeVarint64(bArr, i2, bVar);
        sVar.addLong(CodedInputStream.decodeZigZag64(bVar.long1));
        while (iDecodeVarint64 < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint64, bVar);
            if (i != bVar.int1) {
                break;
            }
            iDecodeVarint64 = decodeVarint64(bArr, iDecodeVarint32, bVar);
            sVar.addLong(CodedInputStream.decodeZigZag64(bVar.long1));
        }
        return iDecodeVarint64;
    }

    public static int decodeVarint32List(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, b bVar) {
        o oVar = (o) protobufList;
        int iDecodeVarint32 = decodeVarint32(bArr, i2, bVar);
        oVar.addInt(bVar.int1);
        while (iDecodeVarint32 < i3) {
            int iDecodeVarint33 = decodeVarint32(bArr, iDecodeVarint32, bVar);
            if (i != bVar.int1) {
                break;
            }
            iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint33, bVar);
            oVar.addInt(bVar.int1);
        }
        return iDecodeVarint32;
    }

    public static int decodeVarint64List(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, b bVar) {
        s sVar = (s) protobufList;
        int iDecodeVarint64 = decodeVarint64(bArr, i2, bVar);
        sVar.addLong(bVar.long1);
        while (iDecodeVarint64 < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint64, bVar);
            if (i != bVar.int1) {
                break;
            }
            iDecodeVarint64 = decodeVarint64(bArr, iDecodeVarint32, bVar);
            sVar.addLong(bVar.long1);
        }
        return iDecodeVarint64;
    }

    public static int mergeMessageField(Object obj, l0 l0Var, byte[] bArr, int i, int i2, b bVar) throws IOException {
        int iDecodeVarint32 = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iDecodeVarint32 = decodeVarint32(i3, bArr, iDecodeVarint32, bVar);
            i3 = bVar.int1;
        }
        int i4 = iDecodeVarint32;
        if (i3 < 0 || i3 > i2 - i4) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i5 = bVar.recursionDepth + 1;
        bVar.recursionDepth = i5;
        checkRecursionLimit(i5);
        int i6 = i3 + i4;
        l0Var.mergeFrom(obj, bArr, i4, i6, bVar);
        bVar.recursionDepth--;
        bVar.object1 = obj;
        return i6;
    }

    public static void setRecursionLimit(int i) {
        recursionLimit = i;
    }

    public static int decodeBytes(byte[] bArr, int i, b bVar) throws InvalidProtocolBufferException {
        int iDecodeVarint32 = decodeVarint32(bArr, i, bVar);
        int i2 = bVar.int1;
        if (i2 >= 0) {
            if (i2 <= bArr.length - iDecodeVarint32) {
                if (i2 == 0) {
                    bVar.object1 = ByteString.EMPTY;
                    return iDecodeVarint32;
                }
                bVar.object1 = ByteString.copyFrom(bArr, iDecodeVarint32, i2);
                return iDecodeVarint32 + i2;
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    public static int decodeBytesList(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, b bVar) throws InvalidProtocolBufferException {
        int iDecodeVarint32 = decodeVarint32(bArr, i2, bVar);
        int i4 = bVar.int1;
        if (i4 >= 0) {
            if (i4 <= bArr.length - iDecodeVarint32) {
                if (i4 == 0) {
                    protobufList.add(ByteString.EMPTY);
                } else {
                    protobufList.add(ByteString.copyFrom(bArr, iDecodeVarint32, i4));
                    iDecodeVarint32 += i4;
                }
                while (iDecodeVarint32 < i3) {
                    int iDecodeVarint33 = decodeVarint32(bArr, iDecodeVarint32, bVar);
                    if (i != bVar.int1) {
                        break;
                    }
                    iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint33, bVar);
                    int i5 = bVar.int1;
                    if (i5 >= 0) {
                        if (i5 <= bArr.length - iDecodeVarint32) {
                            if (i5 == 0) {
                                protobufList.add(ByteString.EMPTY);
                            } else {
                                protobufList.add(ByteString.copyFrom(bArr, iDecodeVarint32, i5));
                                iDecodeVarint32 += i5;
                            }
                        } else {
                            throw InvalidProtocolBufferException.truncatedMessage();
                        }
                    } else {
                        throw InvalidProtocolBufferException.negativeSize();
                    }
                }
                return iDecodeVarint32;
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    public static double decodeDouble(byte[] bArr, int i) {
        return Double.longBitsToDouble(decodeFixed64(bArr, i));
    }

    public static float decodeFloat(byte[] bArr, int i) {
        return Float.intBitsToFloat(decodeFixed32(bArr, i));
    }

    public static int decodeGroupField(l0 l0Var, byte[] bArr, int i, int i2, int i3, b bVar) throws IOException {
        Object objNewInstance = l0Var.newInstance();
        int iMergeGroupField = mergeGroupField(objNewInstance, l0Var, bArr, i, i2, i3, bVar);
        l0Var.makeImmutable(objNewInstance);
        bVar.object1 = objNewInstance;
        return iMergeGroupField;
    }

    public static int decodeMessageField(l0 l0Var, byte[] bArr, int i, int i2, b bVar) throws IOException {
        Object objNewInstance = l0Var.newInstance();
        int iMergeMessageField = mergeMessageField(objNewInstance, l0Var, bArr, i, i2, bVar);
        l0Var.makeImmutable(objNewInstance);
        bVar.object1 = objNewInstance;
        return iMergeMessageField;
    }

    public static int decodeMessageList(l0<?> l0Var, int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, b bVar) throws IOException {
        int iDecodeMessageField = decodeMessageField(l0Var, bArr, i2, i3, bVar);
        protobufList.add(bVar.object1);
        while (iDecodeMessageField < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, iDecodeMessageField, bVar);
            if (i != bVar.int1) {
                break;
            }
            iDecodeMessageField = decodeMessageField(l0Var, bArr, iDecodeVarint32, i3, bVar);
            protobufList.add(bVar.object1);
        }
        return iDecodeMessageField;
    }

    public static int decodeString(byte[] bArr, int i, b bVar) throws InvalidProtocolBufferException {
        int iDecodeVarint32 = decodeVarint32(bArr, i, bVar);
        int i2 = bVar.int1;
        if (i2 >= 0) {
            if (i2 == 0) {
                bVar.object1 = "";
                return iDecodeVarint32;
            }
            bVar.object1 = new String(bArr, iDecodeVarint32, i2, Internal.UTF_8);
            return iDecodeVarint32 + i2;
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    public static int decodeStringList(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, b bVar) throws InvalidProtocolBufferException {
        int iDecodeVarint32 = decodeVarint32(bArr, i2, bVar);
        int i4 = bVar.int1;
        if (i4 >= 0) {
            if (i4 == 0) {
                protobufList.add("");
            } else {
                protobufList.add(new String(bArr, iDecodeVarint32, i4, Internal.UTF_8));
                iDecodeVarint32 += i4;
            }
            while (iDecodeVarint32 < i3) {
                int iDecodeVarint33 = decodeVarint32(bArr, iDecodeVarint32, bVar);
                if (i != bVar.int1) {
                    break;
                }
                iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint33, bVar);
                int i5 = bVar.int1;
                if (i5 >= 0) {
                    if (i5 == 0) {
                        protobufList.add("");
                    } else {
                        protobufList.add(new String(bArr, iDecodeVarint32, i5, Internal.UTF_8));
                        iDecodeVarint32 += i5;
                    }
                } else {
                    throw InvalidProtocolBufferException.negativeSize();
                }
            }
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    public static int decodeStringListRequireUtf8(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, b bVar) throws InvalidProtocolBufferException {
        int iDecodeVarint32 = decodeVarint32(bArr, i2, bVar);
        int i4 = bVar.int1;
        if (i4 >= 0) {
            if (i4 == 0) {
                protobufList.add("");
            } else {
                int i5 = iDecodeVarint32 + i4;
                if (Utf8.isValidUtf8(bArr, iDecodeVarint32, i5)) {
                    protobufList.add(new String(bArr, iDecodeVarint32, i4, Internal.UTF_8));
                    iDecodeVarint32 = i5;
                } else {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
            }
            while (iDecodeVarint32 < i3) {
                int iDecodeVarint33 = decodeVarint32(bArr, iDecodeVarint32, bVar);
                if (i != bVar.int1) {
                    break;
                }
                iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint33, bVar);
                int i6 = bVar.int1;
                if (i6 >= 0) {
                    if (i6 == 0) {
                        protobufList.add("");
                    } else {
                        int i7 = iDecodeVarint32 + i6;
                        if (Utf8.isValidUtf8(bArr, iDecodeVarint32, i7)) {
                            protobufList.add(new String(bArr, iDecodeVarint32, i6, Internal.UTF_8));
                            iDecodeVarint32 = i7;
                        } else {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                    }
                } else {
                    throw InvalidProtocolBufferException.negativeSize();
                }
            }
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    public static int decodeStringRequireUtf8(byte[] bArr, int i, b bVar) throws InvalidProtocolBufferException {
        int iDecodeVarint32 = decodeVarint32(bArr, i, bVar);
        int i2 = bVar.int1;
        if (i2 >= 0) {
            if (i2 == 0) {
                bVar.object1 = "";
                return iDecodeVarint32;
            }
            bVar.object1 = Utf8.decodeUtf8(bArr, iDecodeVarint32, i2);
            return iDecodeVarint32 + i2;
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    public static int decodeUnknownField(int i, byte[] bArr, int i2, int i3, UnknownFieldSetLite unknownFieldSetLite, b bVar) throws InvalidProtocolBufferException {
        if (WireFormat.getTagFieldNumber(i) != 0) {
            int tagWireType = WireFormat.getTagWireType(i);
            if (tagWireType != 0) {
                if (tagWireType != 1) {
                    if (tagWireType != 2) {
                        if (tagWireType != 3) {
                            if (tagWireType == 5) {
                                unknownFieldSetLite.storeField(i, Integer.valueOf(decodeFixed32(bArr, i2)));
                                return i2 + 4;
                            }
                            throw InvalidProtocolBufferException.invalidTag();
                        }
                        UnknownFieldSetLite unknownFieldSetLiteNewInstance = UnknownFieldSetLite.newInstance();
                        int i4 = (i & (-8)) | 4;
                        int i5 = 0;
                        int i6 = bVar.recursionDepth + 1;
                        bVar.recursionDepth = i6;
                        checkRecursionLimit(i6);
                        while (i2 < i3) {
                            int iDecodeVarint32 = decodeVarint32(bArr, i2, bVar);
                            int i7 = bVar.int1;
                            if (i7 == i4) {
                                i5 = i7;
                                i2 = iDecodeVarint32;
                                break;
                            }
                            i5 = i7;
                            i2 = decodeUnknownField(i7, bArr, iDecodeVarint32, i3, unknownFieldSetLiteNewInstance, bVar);
                        }
                        bVar.recursionDepth--;
                        if (i2 <= i3 && i5 == i4) {
                            unknownFieldSetLite.storeField(i, unknownFieldSetLiteNewInstance);
                            return i2;
                        }
                        throw InvalidProtocolBufferException.parseFailure();
                    }
                    int iDecodeVarint33 = decodeVarint32(bArr, i2, bVar);
                    int i8 = bVar.int1;
                    if (i8 >= 0) {
                        if (i8 <= bArr.length - iDecodeVarint33) {
                            if (i8 == 0) {
                                unknownFieldSetLite.storeField(i, ByteString.EMPTY);
                            } else {
                                unknownFieldSetLite.storeField(i, ByteString.copyFrom(bArr, iDecodeVarint33, i8));
                            }
                            return iDecodeVarint33 + i8;
                        }
                        throw InvalidProtocolBufferException.truncatedMessage();
                    }
                    throw InvalidProtocolBufferException.negativeSize();
                }
                unknownFieldSetLite.storeField(i, Long.valueOf(decodeFixed64(bArr, i2)));
                return i2 + 8;
            }
            int iDecodeVarint64 = decodeVarint64(bArr, i2, bVar);
            unknownFieldSetLite.storeField(i, Long.valueOf(bVar.long1));
            return iDecodeVarint64;
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    public static int skipField(int i, byte[] bArr, int i2, int i3, b bVar) throws InvalidProtocolBufferException {
        if (WireFormat.getTagFieldNumber(i) != 0) {
            int tagWireType = WireFormat.getTagWireType(i);
            if (tagWireType != 0) {
                if (tagWireType != 1) {
                    if (tagWireType != 2) {
                        if (tagWireType != 3) {
                            if (tagWireType == 5) {
                                return i2 + 4;
                            }
                            throw InvalidProtocolBufferException.invalidTag();
                        }
                        int i4 = (i & (-8)) | 4;
                        int i5 = 0;
                        while (i2 < i3) {
                            i2 = decodeVarint32(bArr, i2, bVar);
                            i5 = bVar.int1;
                            if (i5 == i4) {
                                break;
                            }
                            i2 = skipField(i5, bArr, i2, i3, bVar);
                        }
                        if (i2 <= i3 && i5 == i4) {
                            return i2;
                        }
                        throw InvalidProtocolBufferException.parseFailure();
                    }
                    return decodeVarint32(bArr, i2, bVar) + bVar.int1;
                }
                return i2 + 8;
            }
            return decodeVarint64(bArr, i2, bVar);
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    public static int decodeVarint32(int i, byte[] bArr, int i2, b bVar) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 >= 0) {
            bVar.int1 = i3 | (b2 << 7);
            return i4;
        }
        int i5 = i3 | ((b2 & 127) << 7);
        int i6 = i4 + 1;
        byte b3 = bArr[i4];
        if (b3 >= 0) {
            bVar.int1 = i5 | (b3 << 14);
            return i6;
        }
        int i7 = i5 | ((b3 & 127) << 14);
        int i8 = i6 + 1;
        byte b4 = bArr[i6];
        if (b4 >= 0) {
            bVar.int1 = i7 | (b4 << 21);
            return i8;
        }
        int i9 = i7 | ((b4 & 127) << 21);
        int i10 = i8 + 1;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            bVar.int1 = i9 | (b5 << 28);
            return i10;
        }
        int i11 = i9 | ((b5 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                bVar.int1 = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int decodeVarint64(long j, byte[] bArr, int i, b bVar) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        long j2 = (j & 127) | (((long) (b2 & 127)) << 7);
        int i3 = 7;
        while (b2 < 0) {
            int i4 = i2 + 1;
            byte b3 = bArr[i2];
            i3 += 7;
            j2 |= ((long) (b3 & 127)) << i3;
            i2 = i4;
            b2 = b3;
        }
        bVar.long1 = j2;
        return i2;
    }
}
