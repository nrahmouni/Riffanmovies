package com.google.protobuf;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: MessageSchema.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class a0<T> implements l0<T> {
    private static final int CHECK_INITIALIZED_BIT = 1024;
    private static final int ENFORCE_UTF8_MASK = 536870912;
    private static final int FIELD_TYPE_MASK = 267386880;
    private static final int HAS_HAS_BIT = 4096;
    private static final int INTS_PER_FIELD = 3;
    private static final int LEGACY_ENUM_IS_CLOSED_BIT = 2048;
    private static final int LEGACY_ENUM_IS_CLOSED_MASK = Integer.MIN_VALUE;
    private static final int NO_PRESENCE_SENTINEL = 1048575;
    private static final int OFFSET_BITS = 20;
    private static final int OFFSET_MASK = 1048575;
    public static final int ONEOF_TYPE_OFFSET = 51;
    private static final int REQUIRED_BIT = 256;
    private static final int REQUIRED_MASK = 268435456;
    private static final int UTF8_CHECK_BIT = 512;
    private final int[] buffer;
    private final int checkInitializedCount;
    private final MessageLite defaultInstance;
    private final j<?> extensionSchema;
    private final boolean hasExtensions;
    private final int[] intArray;
    private final r listFieldSchema;
    private final boolean lite;
    private final u mapFieldSchema;
    private final int maxFieldNumber;
    private final int minFieldNumber;
    private final c0 newInstanceSchema;
    private final Object[] objects;
    private final int repeatedFieldOffsetStart;
    private final ProtoSyntax syntax;
    private final q0<?, ?> unknownFieldSchema;
    private final boolean useCachedSizeField;
    private static final int[] EMPTY_INT_ARRAY = new int[0];
    private static final Unsafe UNSAFE = s0.getUnsafe();

    private a0(int[] iArr, Object[] objArr, int i, int i2, MessageLite messageLite, ProtoSyntax protoSyntax, boolean z, int[] iArr2, int i3, int i4, c0 c0Var, r rVar, q0<?, ?> q0Var, j<?> jVar, u uVar) {
        this.buffer = iArr;
        this.objects = objArr;
        this.minFieldNumber = i;
        this.maxFieldNumber = i2;
        this.lite = messageLite instanceof GeneratedMessageLite;
        this.syntax = protoSyntax;
        this.hasExtensions = jVar != null && jVar.hasExtensions(messageLite);
        this.useCachedSizeField = z;
        this.intArray = iArr2;
        this.checkInitializedCount = i3;
        this.repeatedFieldOffsetStart = i4;
        this.newInstanceSchema = c0Var;
        this.listFieldSchema = rVar;
        this.unknownFieldSchema = q0Var;
        this.extensionSchema = jVar;
        this.defaultInstance = messageLite;
        this.mapFieldSchema = uVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K, V> int decodeMapEntry(byte[] bArr, int i, int i2, MapEntryLite.b<K, V> bVar, Map<K, V> map, c.b bVar2) throws IOException {
        int iDecodeVarint32;
        int iDecodeVarint33 = c.decodeVarint32(bArr, i, bVar2);
        int i3 = bVar2.int1;
        if (i3 < 0 || i3 > i2 - iDecodeVarint33) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i4 = iDecodeVarint33 + i3;
        Object obj = bVar.defaultKey;
        Object obj2 = bVar.defaultValue;
        while (iDecodeVarint33 < i4) {
            int i5 = iDecodeVarint33 + 1;
            int i6 = bArr[iDecodeVarint33];
            if (i6 < 0) {
                iDecodeVarint32 = c.decodeVarint32(i6, bArr, i5, bVar2);
                i6 = bVar2.int1;
            } else {
                iDecodeVarint32 = i5;
            }
            int i7 = i6 >>> 3;
            int i8 = i6 & 7;
            if (i7 != 1) {
                if (i7 == 2 && i8 == bVar.valueType.getWireType()) {
                    iDecodeVarint33 = decodeMapEntryValue(bArr, iDecodeVarint32, i2, bVar.valueType, bVar.defaultValue.getClass(), bVar2);
                    obj2 = bVar2.object1;
                } else {
                    iDecodeVarint33 = c.skipField(i6, bArr, iDecodeVarint32, i2, bVar2);
                }
            } else if (i8 == bVar.keyType.getWireType()) {
                iDecodeVarint33 = decodeMapEntryValue(bArr, iDecodeVarint32, i2, bVar.keyType, null, bVar2);
                obj = bVar2.object1;
            } else {
                iDecodeVarint33 = c.skipField(i6, bArr, iDecodeVarint32, i2, bVar2);
            }
        }
        if (iDecodeVarint33 != i4) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        map.put(obj, obj2);
        return i4;
    }

    private static boolean isEnforceUtf8(int i) {
        return (i & ENFORCE_UTF8_MASK) != 0;
    }

    private boolean isFieldPresent(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return isFieldPresent(t, i);
        }
        return (i3 & i4) != 0;
    }

    private static boolean isLegacyEnumIsClosed(int i) {
        return (i & LEGACY_ENUM_IS_CLOSED_MASK) != 0;
    }

    private static boolean isRequired(int i) {
        return (i & REQUIRED_MASK) != 0;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class c5g5rj.w888ba$agw53h
    	at c5g5rj.w888ba.v3uzmn(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:17)
    	at usa6cy.vk34n7.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:3)
    	at rk6g8a.aq9rv5.ur5k65(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.xp45qt(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.k9tktj(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.sy8xg2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.agw53h(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
    	at hxx7mf.aq9rv5.apply(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:32)
     */
    /*  JADX ERROR: Types fix failed
        ny4cht.kjvsq2: Type inference error: updates count limit reached with updateSeq = 18781. Try increasing type updates limit count.
        	at eate3n.ngr4dr.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
        	at eate3n.ngr4dr.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:54)
        */
    private <UT, UB, ET extends com.google.protobuf.FieldSet.FieldDescriptorLite<ET>> void mergeFromHelper(com.google.protobuf.q0<UT, UB> r19, com.google.protobuf.j<ET> r20, T r21, com.google.protobuf.k0 r22, com.google.protobuf.ExtensionRegistryLite r23) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1878
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.a0.mergeFromHelper(com.google.protobuf.q0, com.google.protobuf.j, java.lang.Object, com.google.protobuf.k0, com.google.protobuf.ExtensionRegistryLite):void");
    }

    private static long offset(int i) {
        return i & 1048575;
    }

    private <K, V> int parseMapField(T t, byte[] bArr, int i, int i2, int i3, long j, c.b bVar) throws IOException {
        Unsafe unsafe = UNSAFE;
        Object mapFieldDefaultEntry = getMapFieldDefaultEntry(i3);
        Object object = unsafe.getObject(t, j);
        if (this.mapFieldSchema.isImmutable(object)) {
            Object objNewMapField = this.mapFieldSchema.newMapField(mapFieldDefaultEntry);
            this.mapFieldSchema.mergeFrom(objNewMapField, object);
            unsafe.putObject(t, j, objNewMapField);
            object = objNewMapField;
        }
        return decodeMapEntry(bArr, i, i2, this.mapFieldSchema.forMapMetadata(mapFieldDefaultEntry), this.mapFieldSchema.forMutableMapData(object), bVar);
    }

    private int parseOneofField(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, c.b bVar) throws IOException {
        Unsafe unsafe = UNSAFE;
        long j2 = this.buffer[i8 + 2] & 1048575;
        switch (i7) {
            case ONEOF_TYPE_OFFSET /* 51 */:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Double.valueOf(c.decodeDouble(bArr, i)));
                int i9 = i + 8;
                unsafe.putInt(t, j2, i4);
                return i9;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Float.valueOf(c.decodeFloat(bArr, i)));
                int i10 = i + 4;
                unsafe.putInt(t, j2, i4);
                return i10;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iDecodeVarint64 = c.decodeVarint64(bArr, i, bVar);
                unsafe.putObject(t, j, Long.valueOf(bVar.long1));
                unsafe.putInt(t, j2, i4);
                return iDecodeVarint64;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iDecodeVarint32 = c.decodeVarint32(bArr, i, bVar);
                unsafe.putObject(t, j, Integer.valueOf(bVar.int1));
                unsafe.putInt(t, j2, i4);
                return iDecodeVarint32;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Long.valueOf(c.decodeFixed64(bArr, i)));
                int i11 = i + 8;
                unsafe.putInt(t, j2, i4);
                return i11;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Integer.valueOf(c.decodeFixed32(bArr, i)));
                int i12 = i + 4;
                unsafe.putInt(t, j2, i4);
                return i12;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iDecodeVarint65 = c.decodeVarint64(bArr, i, bVar);
                unsafe.putObject(t, j, Boolean.valueOf(bVar.long1 != 0));
                unsafe.putInt(t, j2, i4);
                return iDecodeVarint65;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iDecodeVarint33 = c.decodeVarint32(bArr, i, bVar);
                int i13 = bVar.int1;
                if (i13 == 0) {
                    unsafe.putObject(t, j, "");
                } else {
                    if ((i6 & ENFORCE_UTF8_MASK) != 0 && !Utf8.isValidUtf8(bArr, iDecodeVarint33, iDecodeVarint33 + i13)) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    unsafe.putObject(t, j, new String(bArr, iDecodeVarint33, i13, Internal.UTF_8));
                    iDecodeVarint33 += i13;
                }
                unsafe.putInt(t, j2, i4);
                return iDecodeVarint33;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                Object objMutableOneofMessageFieldForMerge = mutableOneofMessageFieldForMerge(t, i4, i8);
                int iMergeMessageField = c.mergeMessageField(objMutableOneofMessageFieldForMerge, getMessageFieldSchema(i8), bArr, i, i2, bVar);
                storeOneofMessageField(t, i4, i8, objMutableOneofMessageFieldForMerge);
                return iMergeMessageField;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int iDecodeBytes = c.decodeBytes(bArr, i, bVar);
                unsafe.putObject(t, j, bVar.object1);
                unsafe.putInt(t, j2, i4);
                return iDecodeBytes;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iDecodeVarint34 = c.decodeVarint32(bArr, i, bVar);
                int i14 = bVar.int1;
                Internal.EnumVerifier enumFieldVerifier = getEnumFieldVerifier(i8);
                if (enumFieldVerifier == null || enumFieldVerifier.isInRange(i14)) {
                    unsafe.putObject(t, j, Integer.valueOf(i14));
                    unsafe.putInt(t, j2, i4);
                } else {
                    getMutableUnknownFields(t).storeField(i3, Long.valueOf(i14));
                }
                return iDecodeVarint34;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                int iDecodeVarint35 = c.decodeVarint32(bArr, i, bVar);
                unsafe.putObject(t, j, Integer.valueOf(CodedInputStream.decodeZigZag32(bVar.int1)));
                unsafe.putInt(t, j2, i4);
                return iDecodeVarint35;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int iDecodeVarint66 = c.decodeVarint64(bArr, i, bVar);
                unsafe.putObject(t, j, Long.valueOf(CodedInputStream.decodeZigZag64(bVar.long1)));
                unsafe.putInt(t, j2, i4);
                return iDecodeVarint66;
            case 68:
                if (i5 != 3) {
                    return i;
                }
                Object objMutableOneofMessageFieldForMerge2 = mutableOneofMessageFieldForMerge(t, i4, i8);
                int iMergeGroupField = c.mergeGroupField(objMutableOneofMessageFieldForMerge2, getMessageFieldSchema(i8), bArr, i, i2, (i3 & (-8)) | 4, bVar);
                storeOneofMessageField(t, i4, i8, objMutableOneofMessageFieldForMerge2);
                return iMergeGroupField;
            default:
                return i;
        }
    }

    private int parseRepeatedField(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, c.b bVar) throws IOException {
        int iDecodeVarint32List;
        Unsafe unsafe = UNSAFE;
        Internal.ProtobufList protobufListMutableCopyWithCapacity = (Internal.ProtobufList) unsafe.getObject(t, j2);
        if (!protobufListMutableCopyWithCapacity.isModifiable()) {
            int size = protobufListMutableCopyWithCapacity.size();
            protobufListMutableCopyWithCapacity = protobufListMutableCopyWithCapacity.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
            unsafe.putObject(t, j2, protobufListMutableCopyWithCapacity);
        }
        switch (i7) {
            case TYPE_SINT64_VALUE:
            case 35:
                if (i5 == 2) {
                    return c.decodePackedDoubleList(bArr, i, protobufListMutableCopyWithCapacity, bVar);
                }
                return i5 == 1 ? c.decodeDoubleList(i3, bArr, i, i2, protobufListMutableCopyWithCapacity, bVar) : i;
            case 19:
            case 36:
                if (i5 == 2) {
                    return c.decodePackedFloatList(bArr, i, protobufListMutableCopyWithCapacity, bVar);
                }
                return i5 == 5 ? c.decodeFloatList(i3, bArr, i, i2, protobufListMutableCopyWithCapacity, bVar) : i;
            case OFFSET_BITS /* 20 */:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    return c.decodePackedVarint64List(bArr, i, protobufListMutableCopyWithCapacity, bVar);
                }
                return i5 == 0 ? c.decodeVarint64List(i3, bArr, i, i2, protobufListMutableCopyWithCapacity, bVar) : i;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return c.decodePackedVarint32List(bArr, i, protobufListMutableCopyWithCapacity, bVar);
                }
                return i5 == 0 ? c.decodeVarint32List(i3, bArr, i, i2, protobufListMutableCopyWithCapacity, bVar) : i;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    return c.decodePackedFixed64List(bArr, i, protobufListMutableCopyWithCapacity, bVar);
                }
                return i5 == 1 ? c.decodeFixed64List(i3, bArr, i, i2, protobufListMutableCopyWithCapacity, bVar) : i;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    return c.decodePackedFixed32List(bArr, i, protobufListMutableCopyWithCapacity, bVar);
                }
                return i5 == 5 ? c.decodeFixed32List(i3, bArr, i, i2, protobufListMutableCopyWithCapacity, bVar) : i;
            case 25:
            case 42:
                if (i5 == 2) {
                    return c.decodePackedBoolList(bArr, i, protobufListMutableCopyWithCapacity, bVar);
                }
                return i5 == 0 ? c.decodeBoolList(i3, bArr, i, i2, protobufListMutableCopyWithCapacity, bVar) : i;
            case 26:
                if (i5 == 2) {
                    return (j & 536870912) == 0 ? c.decodeStringList(i3, bArr, i, i2, protobufListMutableCopyWithCapacity, bVar) : c.decodeStringListRequireUtf8(i3, bArr, i, i2, protobufListMutableCopyWithCapacity, bVar);
                }
                return i;
            case 27:
                return i5 == 2 ? c.decodeMessageList(getMessageFieldSchema(i6), i3, bArr, i, i2, protobufListMutableCopyWithCapacity, bVar) : i;
            case 28:
                return i5 == 2 ? c.decodeBytesList(i3, bArr, i, i2, protobufListMutableCopyWithCapacity, bVar) : i;
            case 30:
            case 44:
                if (i5 == 2) {
                    iDecodeVarint32List = c.decodePackedVarint32List(bArr, i, protobufListMutableCopyWithCapacity, bVar);
                } else {
                    if (i5 != 0) {
                        return i;
                    }
                    iDecodeVarint32List = c.decodeVarint32List(i3, bArr, i, i2, protobufListMutableCopyWithCapacity, bVar);
                }
                n0.filterUnknownEnumList(t, i4, protobufListMutableCopyWithCapacity, getEnumFieldVerifier(i6), null, this.unknownFieldSchema);
                return iDecodeVarint32List;
            case 33:
            case 47:
                if (i5 == 2) {
                    return c.decodePackedSInt32List(bArr, i, protobufListMutableCopyWithCapacity, bVar);
                }
                return i5 == 0 ? c.decodeSInt32List(i3, bArr, i, i2, protobufListMutableCopyWithCapacity, bVar) : i;
            case 34:
            case 48:
                if (i5 == 2) {
                    return c.decodePackedSInt64List(bArr, i, protobufListMutableCopyWithCapacity, bVar);
                }
                return i5 == 0 ? c.decodeSInt64List(i3, bArr, i, i2, protobufListMutableCopyWithCapacity, bVar) : i;
            case 49:
                return i5 == 3 ? c.decodeGroupList(getMessageFieldSchema(i6), i3, bArr, i, i2, protobufListMutableCopyWithCapacity, bVar) : i;
            default:
                return i;
        }
    }

    private int positionForFieldNumber(int i) {
        if (i < this.minFieldNumber || i > this.maxFieldNumber) {
            return -1;
        }
        return slowPositionForFieldNumber(i, 0);
    }

    private static int type(int i) {
        return (i & FIELD_TYPE_MASK) >>> OFFSET_BITS;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0022 */
    private void writeFieldsInAscendingOrder(T t, Writer writer) throws IOException {
        Map.Entry entry;
        Iterator it;
        int i;
        Map.Entry entry2;
        int i2;
        int i3;
        Map.Entry entry3;
        boolean z;
        if (this.hasExtensions) {
            FieldSet extensions = this.extensionSchema.getExtensions(t);
            if (extensions.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator it2 = extensions.iterator();
                entry = (Map.Entry) it2.next();
                it = it2;
            }
        } else {
            entry = null;
            it = null;
        }
        int length = this.buffer.length;
        Unsafe unsafe = UNSAFE;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i7 < length) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i7);
            int iNumberAt = numberAt(i7);
            int iType = type(iTypeAndOffsetAt);
            if (iType <= 17) {
                int i8 = this.buffer[i7 + 2];
                int i9 = i8 & i4;
                if (i9 != i5) {
                    i6 = i9 == i4 ? 0 : unsafe.getInt(t, i9);
                    i5 = i9;
                } else {
                    entry = entry;
                }
                int i10 = 1 << (i8 >>> OFFSET_BITS);
                i = i5;
                i2 = i10;
                entry2 = entry;
            } else {
                i = i5;
                entry2 = entry;
                i2 = 0;
            }
            int i11 = i6;
            while (entry2 != null && this.extensionSchema.extensionNumber(entry2) <= iNumberAt) {
                this.extensionSchema.serializeExtension(writer, entry2);
                entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long jOffset = offset(iTypeAndOffsetAt);
            switch (iType) {
                case 0:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(t, i7, i, i11, i2)) {
                        writer.writeDouble(iNumberAt, doubleAt(t, jOffset));
                    }
                    break;
                case 1:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(t, i7, i, i11, i2)) {
                        writer.writeFloat(iNumberAt, floatAt(t, jOffset));
                    }
                    break;
                case 2:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(t, i7, i, i11, i2)) {
                        writer.writeInt64(iNumberAt, unsafe.getLong(t, jOffset));
                    }
                    break;
                case 3:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(t, i7, i, i11, i2)) {
                        writer.writeUInt64(iNumberAt, unsafe.getLong(t, jOffset));
                    }
                    break;
                case 4:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(t, i7, i, i11, i2)) {
                        writer.writeInt32(iNumberAt, unsafe.getInt(t, jOffset));
                    }
                    break;
                case 5:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(t, i7, i, i11, i2)) {
                        writer.writeFixed64(iNumberAt, unsafe.getLong(t, jOffset));
                    }
                    break;
                case 6:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(t, i7, i, i11, i2)) {
                        writer.writeFixed32(iNumberAt, unsafe.getInt(t, jOffset));
                    }
                    break;
                case 7:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(t, i7, i, i11, i2)) {
                        writer.writeBool(iNumberAt, booleanAt(t, jOffset));
                    }
                    break;
                case 8:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(t, i7, i, i11, i2)) {
                        writeString(iNumberAt, unsafe.getObject(t, jOffset), writer);
                    }
                    break;
                case 9:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(t, i7, i, i11, i2)) {
                        writer.writeMessage(iNumberAt, unsafe.getObject(t, jOffset), getMessageFieldSchema(i7));
                    }
                    break;
                case 10:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(t, i7, i, i11, i2)) {
                        writer.writeBytes(iNumberAt, (ByteString) unsafe.getObject(t, jOffset));
                    }
                    break;
                case 11:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(t, i7, i, i11, i2)) {
                        writer.writeUInt32(iNumberAt, unsafe.getInt(t, jOffset));
                    }
                    break;
                case TYPE_BYTES_VALUE:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(t, i7, i, i11, i2)) {
                        writer.writeEnum(iNumberAt, unsafe.getInt(t, jOffset));
                    }
                    break;
                case TYPE_UINT32_VALUE:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(t, i7, i, i11, i2)) {
                        writer.writeSFixed32(iNumberAt, unsafe.getInt(t, jOffset));
                    }
                    break;
                case TYPE_ENUM_VALUE:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(t, i7, i, i11, i2)) {
                        writer.writeSFixed64(iNumberAt, unsafe.getLong(t, jOffset));
                    }
                    break;
                case TYPE_SFIXED32_VALUE:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(t, i7, i, i11, i2)) {
                        writer.writeSInt32(iNumberAt, unsafe.getInt(t, jOffset));
                    }
                    break;
                case TYPE_SFIXED64_VALUE:
                    i3 = length;
                    entry3 = entry2;
                    if (isFieldPresent(t, i7, i, i11, i2)) {
                        writer.writeSInt64(iNumberAt, unsafe.getLong(t, jOffset));
                    }
                    break;
                case TYPE_SINT32_VALUE:
                    entry3 = entry2;
                    i3 = length;
                    if (isFieldPresent(t, i7, i, i11, i2)) {
                        writer.writeGroup(iNumberAt, unsafe.getObject(t, jOffset), getMessageFieldSchema(i7));
                    }
                    break;
                case TYPE_SINT64_VALUE:
                    z = false;
                    n0.writeDoubleList(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 19:
                    z = false;
                    n0.writeFloatList(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case OFFSET_BITS /* 20 */:
                    z = false;
                    n0.writeInt64List(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 21:
                    z = false;
                    n0.writeUInt64List(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 22:
                    z = false;
                    n0.writeInt32List(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 23:
                    z = false;
                    n0.writeFixed64List(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 24:
                    z = false;
                    n0.writeFixed32List(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 25:
                    z = false;
                    n0.writeBoolList(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 26:
                    n0.writeStringList(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 27:
                    n0.writeMessageList(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, getMessageFieldSchema(i7));
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 28:
                    n0.writeBytesList(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 29:
                    z = false;
                    n0.writeUInt32List(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 30:
                    z = false;
                    n0.writeEnumList(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 31:
                    z = false;
                    n0.writeSFixed32List(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 32:
                    z = false;
                    n0.writeSFixed64List(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 33:
                    z = false;
                    n0.writeSInt32List(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 34:
                    z = false;
                    n0.writeSInt64List(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, false);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 35:
                    n0.writeDoubleList(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 36:
                    n0.writeFloatList(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 37:
                    n0.writeInt64List(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 38:
                    n0.writeUInt64List(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 39:
                    n0.writeInt32List(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 40:
                    n0.writeFixed64List(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 41:
                    n0.writeFixed32List(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 42:
                    n0.writeBoolList(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 43:
                    n0.writeUInt32List(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 44:
                    n0.writeEnumList(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 45:
                    n0.writeSFixed32List(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 46:
                    n0.writeSFixed64List(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 47:
                    n0.writeSInt32List(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 48:
                    n0.writeSInt64List(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, true);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 49:
                    n0.writeGroupList(numberAt(i7), (List) unsafe.getObject(t, jOffset), writer, getMessageFieldSchema(i7));
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 50:
                    writeMapHelper(writer, iNumberAt, unsafe.getObject(t, jOffset), i7);
                    i3 = length;
                    entry3 = entry2;
                    break;
                case ONEOF_TYPE_OFFSET /* 51 */:
                    if (isOneofPresent(t, iNumberAt, i7)) {
                        writer.writeDouble(iNumberAt, oneofDoubleAt(t, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 52:
                    if (isOneofPresent(t, iNumberAt, i7)) {
                        writer.writeFloat(iNumberAt, oneofFloatAt(t, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 53:
                    if (isOneofPresent(t, iNumberAt, i7)) {
                        writer.writeInt64(iNumberAt, oneofLongAt(t, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 54:
                    if (isOneofPresent(t, iNumberAt, i7)) {
                        writer.writeUInt64(iNumberAt, oneofLongAt(t, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 55:
                    if (isOneofPresent(t, iNumberAt, i7)) {
                        writer.writeInt32(iNumberAt, oneofIntAt(t, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 56:
                    if (isOneofPresent(t, iNumberAt, i7)) {
                        writer.writeFixed64(iNumberAt, oneofLongAt(t, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 57:
                    if (isOneofPresent(t, iNumberAt, i7)) {
                        writer.writeFixed32(iNumberAt, oneofIntAt(t, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 58:
                    if (isOneofPresent(t, iNumberAt, i7)) {
                        writer.writeBool(iNumberAt, oneofBooleanAt(t, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 59:
                    if (isOneofPresent(t, iNumberAt, i7)) {
                        writeString(iNumberAt, unsafe.getObject(t, jOffset), writer);
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 60:
                    if (isOneofPresent(t, iNumberAt, i7)) {
                        writer.writeMessage(iNumberAt, unsafe.getObject(t, jOffset), getMessageFieldSchema(i7));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 61:
                    if (isOneofPresent(t, iNumberAt, i7)) {
                        writer.writeBytes(iNumberAt, (ByteString) unsafe.getObject(t, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 62:
                    if (isOneofPresent(t, iNumberAt, i7)) {
                        writer.writeUInt32(iNumberAt, oneofIntAt(t, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 63:
                    if (isOneofPresent(t, iNumberAt, i7)) {
                        writer.writeEnum(iNumberAt, oneofIntAt(t, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 64:
                    if (isOneofPresent(t, iNumberAt, i7)) {
                        writer.writeSFixed32(iNumberAt, oneofIntAt(t, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 65:
                    if (isOneofPresent(t, iNumberAt, i7)) {
                        writer.writeSFixed64(iNumberAt, oneofLongAt(t, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 66:
                    if (isOneofPresent(t, iNumberAt, i7)) {
                        writer.writeSInt32(iNumberAt, oneofIntAt(t, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 67:
                    if (isOneofPresent(t, iNumberAt, i7)) {
                        writer.writeSInt64(iNumberAt, oneofLongAt(t, jOffset));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                case 68:
                    if (isOneofPresent(t, iNumberAt, i7)) {
                        writer.writeGroup(iNumberAt, unsafe.getObject(t, jOffset), getMessageFieldSchema(i7));
                    }
                    i3 = length;
                    entry3 = entry2;
                    break;
                default:
                    i3 = length;
                    entry3 = entry2;
                    break;
            }
            i7 += 3;
            i5 = i;
            entry = entry3;
            i6 = i11;
            length = i3;
            i4 = 1048575;
        }
        while (entry != null) {
            this.extensionSchema.serializeExtension(writer, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        writeUnknownInMessageTo(this.unknownFieldSchema, t, writer);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021 */
    private void writeFieldsInDescendingOrder(T t, Writer writer) throws IOException {
        Iterator itDescendingIterator;
        Map.Entry entry;
        writeUnknownInMessageTo(this.unknownFieldSchema, t, writer);
        if (this.hasExtensions) {
            FieldSet extensions = this.extensionSchema.getExtensions(t);
            if (extensions.isEmpty()) {
                itDescendingIterator = null;
                entry = null;
            } else {
                itDescendingIterator = extensions.descendingIterator();
                entry = (Map.Entry) itDescendingIterator.next();
            }
        } else {
            itDescendingIterator = null;
            entry = null;
        }
        for (int length = this.buffer.length - 3; length >= 0; length -= 3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(length);
            int iNumberAt = numberAt(length);
            while (entry != null && this.extensionSchema.extensionNumber(entry) > iNumberAt) {
                this.extensionSchema.serializeExtension(writer, entry);
                entry = itDescendingIterator.hasNext() ? (Map.Entry) itDescendingIterator.next() : null;
            }
            switch (type(iTypeAndOffsetAt)) {
                case 0:
                    if (isFieldPresent(t, length)) {
                        writer.writeDouble(iNumberAt, doubleAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 1:
                    if (isFieldPresent(t, length)) {
                        writer.writeFloat(iNumberAt, floatAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 2:
                    if (isFieldPresent(t, length)) {
                        writer.writeInt64(iNumberAt, longAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 3:
                    if (isFieldPresent(t, length)) {
                        writer.writeUInt64(iNumberAt, longAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 4:
                    if (isFieldPresent(t, length)) {
                        writer.writeInt32(iNumberAt, intAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 5:
                    if (isFieldPresent(t, length)) {
                        writer.writeFixed64(iNumberAt, longAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 6:
                    if (isFieldPresent(t, length)) {
                        writer.writeFixed32(iNumberAt, intAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 7:
                    if (isFieldPresent(t, length)) {
                        writer.writeBool(iNumberAt, booleanAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 8:
                    if (isFieldPresent(t, length)) {
                        writeString(iNumberAt, s0.getObject(t, offset(iTypeAndOffsetAt)), writer);
                    }
                    break;
                case 9:
                    if (isFieldPresent(t, length)) {
                        writer.writeMessage(iNumberAt, s0.getObject(t, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
                case 10:
                    if (isFieldPresent(t, length)) {
                        writer.writeBytes(iNumberAt, (ByteString) s0.getObject(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 11:
                    if (isFieldPresent(t, length)) {
                        writer.writeUInt32(iNumberAt, intAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case TYPE_BYTES_VALUE:
                    if (isFieldPresent(t, length)) {
                        writer.writeEnum(iNumberAt, intAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case TYPE_UINT32_VALUE:
                    if (isFieldPresent(t, length)) {
                        writer.writeSFixed32(iNumberAt, intAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case TYPE_ENUM_VALUE:
                    if (isFieldPresent(t, length)) {
                        writer.writeSFixed64(iNumberAt, longAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case TYPE_SFIXED32_VALUE:
                    if (isFieldPresent(t, length)) {
                        writer.writeSInt32(iNumberAt, intAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case TYPE_SFIXED64_VALUE:
                    if (isFieldPresent(t, length)) {
                        writer.writeSInt64(iNumberAt, longAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case TYPE_SINT32_VALUE:
                    if (isFieldPresent(t, length)) {
                        writer.writeGroup(iNumberAt, s0.getObject(t, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
                case TYPE_SINT64_VALUE:
                    n0.writeDoubleList(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 19:
                    n0.writeFloatList(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case OFFSET_BITS /* 20 */:
                    n0.writeInt64List(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 21:
                    n0.writeUInt64List(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 22:
                    n0.writeInt32List(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 23:
                    n0.writeFixed64List(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 24:
                    n0.writeFixed32List(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 25:
                    n0.writeBoolList(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 26:
                    n0.writeStringList(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer);
                    break;
                case 27:
                    n0.writeMessageList(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, getMessageFieldSchema(length));
                    break;
                case 28:
                    n0.writeBytesList(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer);
                    break;
                case 29:
                    n0.writeUInt32List(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 30:
                    n0.writeEnumList(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 31:
                    n0.writeSFixed32List(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 32:
                    n0.writeSFixed64List(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 33:
                    n0.writeSInt32List(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 34:
                    n0.writeSInt64List(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 35:
                    n0.writeDoubleList(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 36:
                    n0.writeFloatList(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 37:
                    n0.writeInt64List(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 38:
                    n0.writeUInt64List(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 39:
                    n0.writeInt32List(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 40:
                    n0.writeFixed64List(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 41:
                    n0.writeFixed32List(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 42:
                    n0.writeBoolList(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 43:
                    n0.writeUInt32List(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 44:
                    n0.writeEnumList(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 45:
                    n0.writeSFixed32List(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 46:
                    n0.writeSFixed64List(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 47:
                    n0.writeSInt32List(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 48:
                    n0.writeSInt64List(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 49:
                    n0.writeGroupList(numberAt(length), (List) s0.getObject(t, offset(iTypeAndOffsetAt)), writer, getMessageFieldSchema(length));
                    break;
                case 50:
                    writeMapHelper(writer, iNumberAt, s0.getObject(t, offset(iTypeAndOffsetAt)), length);
                    break;
                case ONEOF_TYPE_OFFSET /* 51 */:
                    if (isOneofPresent(t, iNumberAt, length)) {
                        writer.writeDouble(iNumberAt, oneofDoubleAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 52:
                    if (isOneofPresent(t, iNumberAt, length)) {
                        writer.writeFloat(iNumberAt, oneofFloatAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 53:
                    if (isOneofPresent(t, iNumberAt, length)) {
                        writer.writeInt64(iNumberAt, oneofLongAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 54:
                    if (isOneofPresent(t, iNumberAt, length)) {
                        writer.writeUInt64(iNumberAt, oneofLongAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 55:
                    if (isOneofPresent(t, iNumberAt, length)) {
                        writer.writeInt32(iNumberAt, oneofIntAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 56:
                    if (isOneofPresent(t, iNumberAt, length)) {
                        writer.writeFixed64(iNumberAt, oneofLongAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 57:
                    if (isOneofPresent(t, iNumberAt, length)) {
                        writer.writeFixed32(iNumberAt, oneofIntAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 58:
                    if (isOneofPresent(t, iNumberAt, length)) {
                        writer.writeBool(iNumberAt, oneofBooleanAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 59:
                    if (isOneofPresent(t, iNumberAt, length)) {
                        writeString(iNumberAt, s0.getObject(t, offset(iTypeAndOffsetAt)), writer);
                    }
                    break;
                case 60:
                    if (isOneofPresent(t, iNumberAt, length)) {
                        writer.writeMessage(iNumberAt, s0.getObject(t, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
                case 61:
                    if (isOneofPresent(t, iNumberAt, length)) {
                        writer.writeBytes(iNumberAt, (ByteString) s0.getObject(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 62:
                    if (isOneofPresent(t, iNumberAt, length)) {
                        writer.writeUInt32(iNumberAt, oneofIntAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 63:
                    if (isOneofPresent(t, iNumberAt, length)) {
                        writer.writeEnum(iNumberAt, oneofIntAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 64:
                    if (isOneofPresent(t, iNumberAt, length)) {
                        writer.writeSFixed32(iNumberAt, oneofIntAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 65:
                    if (isOneofPresent(t, iNumberAt, length)) {
                        writer.writeSFixed64(iNumberAt, oneofLongAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 66:
                    if (isOneofPresent(t, iNumberAt, length)) {
                        writer.writeSInt32(iNumberAt, oneofIntAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 67:
                    if (isOneofPresent(t, iNumberAt, length)) {
                        writer.writeSInt64(iNumberAt, oneofLongAt(t, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 68:
                    if (isOneofPresent(t, iNumberAt, length)) {
                        writer.writeGroup(iNumberAt, s0.getObject(t, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.extensionSchema.serializeExtension(writer, entry);
            entry = itDescendingIterator.hasNext() ? (Map.Entry) itDescendingIterator.next() : null;
        }
    }

    public boolean equals(T t, T t2) {
        int length = this.buffer.length;
        for (int i = 0; i < length; i += 3) {
            if (!equals(t, t2, i)) {
                return false;
            }
        }
        if (!this.unknownFieldSchema.getFromMessage(t).equals(this.unknownFieldSchema.getFromMessage(t2))) {
            return false;
        }
        if (this.hasExtensions) {
            return this.extensionSchema.getExtensions(t).equals(this.extensionSchema.getExtensions(t2));
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x005d */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v215 */
    /* JADX WARN: Type inference failed for: r0v217 */
    /* JADX WARN: Type inference failed for: r0v219 */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v75 */
    /* JADX WARN: Type inference failed for: r1v76 */
    /* JADX WARN: Type inference failed for: r1v78 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public int getSerializedSize(T t) {
        int i;
        ?? r16;
        ?? r17;
        ?? r5;
        ?? r15;
        int iComputeDoubleSize;
        int iComputeBoolSize;
        int iComputeSizeFixed64List;
        int iComputeSizeFixed64ListNoTag;
        int iComputeTagSize;
        int iComputeUInt32SizeNoTag;
        ?? r1;
        int i2;
        Unsafe unsafe = UNSAFE;
        int i3 = 1048575;
        ?? r10 = 0;
        int i4 = 1048575;
        ?? r2 = 0;
        int i5 = 0;
        int iComputeSFixed32Size = 0;
        while (i5 < this.buffer.length) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i5);
            int iType = type(iTypeAndOffsetAt);
            int iNumberAt = numberAt(i5);
            int i6 = this.buffer[i5 + 2];
            int i7 = i6 & i3;
            if (iType <= 17) {
                if (i7 != i4) {
                    r1 = i7 == i3 ? r10 : unsafe.getInt(t, i7 == (true ? 1 : 0) ? 1L : 0L);
                    i2 = i7 == (true ? 1 : 0) ? 1 : 0;
                }
                i = i2;
                r16 = r1;
                r17 = 1 << (i6 >>> OFFSET_BITS);
            } else {
                i = i4 == (true ? 1 : 0) ? 1 : 0;
                r16 = r2 == true ? 1 : 0;
                r17 = r10;
            }
            long jOffset = offset(iTypeAndOffsetAt);
            if (iType >= FieldType.DOUBLE_LIST_PACKED.id()) {
                r5 = i7;
                if (iType > FieldType.SINT64_LIST_PACKED.id()) {
                    r5 = r10;
                }
            } else {
                r5 = r10;
            }
            ?? r0 = r5;
            switch (iType) {
                case 0:
                    r15 = r10;
                    if (isFieldPresent(t, i5, i == (true ? 1 : 0) ? 1 : 0, r16 == true ? 1 : 0, r17 == true ? 1 : 0)) {
                        iComputeDoubleSize = CodedOutputStream.computeDoubleSize(iNumberAt, 0.0d);
                        r15 = r15;
                        iComputeSFixed32Size += iComputeDoubleSize;
                    }
                    break;
                case 1:
                    r15 = r10;
                    if (isFieldPresent(t, i5, i == (true ? 1 : 0) ? 1 : 0, r16 == true ? 1 : 0, r17 == true ? 1 : 0)) {
                        iComputeDoubleSize = CodedOutputStream.computeFloatSize(iNumberAt, 0.0f);
                        r15 = r15;
                        iComputeSFixed32Size += iComputeDoubleSize;
                    }
                    break;
                case 2:
                    r15 = r10;
                    if (isFieldPresent(t, i5, i == (true ? 1 : 0) ? 1 : 0, r16 == true ? 1 : 0, r17 == true ? 1 : 0)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt64Size(iNumberAt, unsafe.getLong(t, jOffset));
                        r15 = r15;
                        iComputeSFixed32Size += iComputeDoubleSize;
                    }
                    break;
                case 3:
                    r15 = r10;
                    if (isFieldPresent(t, i5, i == (true ? 1 : 0) ? 1 : 0, r16 == true ? 1 : 0, r17 == true ? 1 : 0)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt64Size(iNumberAt, unsafe.getLong(t, jOffset));
                        r15 = r15;
                        iComputeSFixed32Size += iComputeDoubleSize;
                    }
                    break;
                case 4:
                    r15 = r10;
                    if (isFieldPresent(t, i5, i == (true ? 1 : 0) ? 1 : 0, r16 == true ? 1 : 0, r17 == true ? 1 : 0)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt32Size(iNumberAt, unsafe.getInt(t, jOffset));
                        r15 = r15;
                        iComputeSFixed32Size += iComputeDoubleSize;
                    }
                    break;
                case 5:
                    r15 = r10;
                    if (isFieldPresent(t, i5, i == (true ? 1 : 0) ? 1 : 0, r16 == true ? 1 : 0, r17 == true ? 1 : 0)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed64Size(iNumberAt, 0L);
                        r15 = r15;
                        iComputeSFixed32Size += iComputeDoubleSize;
                    }
                    break;
                case 6:
                    if (!isFieldPresent(t, i5, i == (true ? 1 : 0) ? 1 : 0, r16 == true ? 1 : 0, r17 == true ? 1 : 0)) {
                        r15 = 0;
                    } else {
                        r15 = 0;
                        iComputeDoubleSize = CodedOutputStream.computeFixed32Size(iNumberAt, 0);
                        iComputeSFixed32Size += iComputeDoubleSize;
                    }
                    break;
                case 7:
                    if (isFieldPresent(t, i5, i == (true ? 1 : 0) ? 1 : 0, r16 == true ? 1 : 0, r17 == true ? 1 : 0)) {
                        iComputeBoolSize = CodedOutputStream.computeBoolSize(iNumberAt, true);
                        iComputeSFixed32Size += iComputeBoolSize;
                    }
                    r15 = 0;
                    break;
                case 8:
                    if (isFieldPresent(t, i5, i == (true ? 1 : 0) ? 1 : 0, r16 == true ? 1 : 0, r17 == true ? 1 : 0)) {
                        Object object = unsafe.getObject(t, jOffset);
                        iComputeBoolSize = object instanceof ByteString ? CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) object) : CodedOutputStream.computeStringSize(iNumberAt, (String) object);
                        iComputeSFixed32Size += iComputeBoolSize;
                    }
                    r15 = 0;
                    break;
                case 9:
                    if (isFieldPresent(t, i5, i == (true ? 1 : 0) ? 1 : 0, r16 == true ? 1 : 0, r17 == true ? 1 : 0)) {
                        iComputeBoolSize = n0.computeSizeMessage(iNumberAt, unsafe.getObject(t, jOffset), getMessageFieldSchema(i5));
                        iComputeSFixed32Size += iComputeBoolSize;
                    }
                    r15 = 0;
                    break;
                case 10:
                    if (isFieldPresent(t, i5, i == (true ? 1 : 0) ? 1 : 0, r16 == true ? 1 : 0, r17 == true ? 1 : 0)) {
                        iComputeBoolSize = CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) unsafe.getObject(t, jOffset));
                        iComputeSFixed32Size += iComputeBoolSize;
                    }
                    r15 = 0;
                    break;
                case 11:
                    if (isFieldPresent(t, i5, i == (true ? 1 : 0) ? 1 : 0, r16 == true ? 1 : 0, r17 == true ? 1 : 0)) {
                        iComputeBoolSize = CodedOutputStream.computeUInt32Size(iNumberAt, unsafe.getInt(t, jOffset));
                        iComputeSFixed32Size += iComputeBoolSize;
                    }
                    r15 = 0;
                    break;
                case TYPE_BYTES_VALUE:
                    if (isFieldPresent(t, i5, i == (true ? 1 : 0) ? 1 : 0, r16 == true ? 1 : 0, r17 == true ? 1 : 0)) {
                        iComputeBoolSize = CodedOutputStream.computeEnumSize(iNumberAt, unsafe.getInt(t, jOffset));
                        iComputeSFixed32Size += iComputeBoolSize;
                    }
                    r15 = 0;
                    break;
                case TYPE_UINT32_VALUE:
                    if (isFieldPresent(t, i5, i == (true ? 1 : 0) ? 1 : 0, r16 == true ? 1 : 0, r17 == true ? 1 : 0)) {
                        iComputeSFixed32Size += CodedOutputStream.computeSFixed32Size(iNumberAt, 0);
                    }
                    r15 = 0;
                    break;
                case TYPE_ENUM_VALUE:
                    if (isFieldPresent(t, i5, i == (true ? 1 : 0) ? 1 : 0, r16 == true ? 1 : 0, r17 == true ? 1 : 0)) {
                        iComputeBoolSize = CodedOutputStream.computeSFixed64Size(iNumberAt, 0L);
                        iComputeSFixed32Size += iComputeBoolSize;
                    }
                    r15 = 0;
                    break;
                case TYPE_SFIXED32_VALUE:
                    if (isFieldPresent(t, i5, i == (true ? 1 : 0) ? 1 : 0, r16 == true ? 1 : 0, r17 == true ? 1 : 0)) {
                        iComputeBoolSize = CodedOutputStream.computeSInt32Size(iNumberAt, unsafe.getInt(t, jOffset));
                        iComputeSFixed32Size += iComputeBoolSize;
                    }
                    r15 = 0;
                    break;
                case TYPE_SFIXED64_VALUE:
                    if (isFieldPresent(t, i5, i == (true ? 1 : 0) ? 1 : 0, r16 == true ? 1 : 0, r17 == true ? 1 : 0)) {
                        iComputeBoolSize = CodedOutputStream.computeSInt64Size(iNumberAt, unsafe.getLong(t, jOffset));
                        iComputeSFixed32Size += iComputeBoolSize;
                    }
                    r15 = 0;
                    break;
                case TYPE_SINT32_VALUE:
                    if (isFieldPresent(t, i5, i == (true ? 1 : 0) ? 1 : 0, r16 == true ? 1 : 0, r17 == true ? 1 : 0)) {
                        iComputeBoolSize = CodedOutputStream.computeGroupSize(iNumberAt, (MessageLite) unsafe.getObject(t, jOffset), getMessageFieldSchema(i5));
                        iComputeSFixed32Size += iComputeBoolSize;
                    }
                    r15 = 0;
                    break;
                case TYPE_SINT64_VALUE:
                    iComputeSizeFixed64List = n0.computeSizeFixed64List(iNumberAt, (List) unsafe.getObject(t, jOffset), r10);
                    iComputeSFixed32Size += iComputeSizeFixed64List;
                    r15 = r10;
                    break;
                case 19:
                    iComputeSizeFixed64List = n0.computeSizeFixed32List(iNumberAt, (List) unsafe.getObject(t, jOffset), r10);
                    iComputeSFixed32Size += iComputeSizeFixed64List;
                    r15 = r10;
                    break;
                case OFFSET_BITS /* 20 */:
                    iComputeSizeFixed64List = n0.computeSizeInt64List(iNumberAt, (List) unsafe.getObject(t, jOffset), r10);
                    iComputeSFixed32Size += iComputeSizeFixed64List;
                    r15 = r10;
                    break;
                case 21:
                    iComputeSizeFixed64List = n0.computeSizeUInt64List(iNumberAt, (List) unsafe.getObject(t, jOffset), r10);
                    iComputeSFixed32Size += iComputeSizeFixed64List;
                    r15 = r10;
                    break;
                case 22:
                    iComputeSizeFixed64List = n0.computeSizeInt32List(iNumberAt, (List) unsafe.getObject(t, jOffset), r10);
                    iComputeSFixed32Size += iComputeSizeFixed64List;
                    r15 = r10;
                    break;
                case 23:
                    iComputeSizeFixed64List = n0.computeSizeFixed64List(iNumberAt, (List) unsafe.getObject(t, jOffset), r10);
                    iComputeSFixed32Size += iComputeSizeFixed64List;
                    r15 = r10;
                    break;
                case 24:
                    iComputeSizeFixed64List = n0.computeSizeFixed32List(iNumberAt, (List) unsafe.getObject(t, jOffset), r10);
                    iComputeSFixed32Size += iComputeSizeFixed64List;
                    r15 = r10;
                    break;
                case 25:
                    iComputeSizeFixed64List = n0.computeSizeBoolList(iNumberAt, (List) unsafe.getObject(t, jOffset), r10);
                    iComputeSFixed32Size += iComputeSizeFixed64List;
                    r15 = r10;
                    break;
                case 26:
                    iComputeSizeFixed64List = n0.computeSizeStringList(iNumberAt, (List) unsafe.getObject(t, jOffset));
                    iComputeSFixed32Size += iComputeSizeFixed64List;
                    r15 = r10;
                    break;
                case 27:
                    iComputeSizeFixed64List = n0.computeSizeMessageList(iNumberAt, (List) unsafe.getObject(t, jOffset), getMessageFieldSchema(i5));
                    iComputeSFixed32Size += iComputeSizeFixed64List;
                    r15 = r10;
                    break;
                case 28:
                    iComputeSizeFixed64List = n0.computeSizeByteStringList(iNumberAt, (List) unsafe.getObject(t, jOffset));
                    iComputeSFixed32Size += iComputeSizeFixed64List;
                    r15 = r10;
                    break;
                case 29:
                    iComputeSizeFixed64List = n0.computeSizeUInt32List(iNumberAt, (List) unsafe.getObject(t, jOffset), r10);
                    iComputeSFixed32Size += iComputeSizeFixed64List;
                    r15 = r10;
                    break;
                case 30:
                    iComputeSizeFixed64List = n0.computeSizeEnumList(iNumberAt, (List) unsafe.getObject(t, jOffset), r10);
                    iComputeSFixed32Size += iComputeSizeFixed64List;
                    r15 = r10;
                    break;
                case 31:
                    iComputeSizeFixed64List = n0.computeSizeFixed32List(iNumberAt, (List) unsafe.getObject(t, jOffset), r10);
                    iComputeSFixed32Size += iComputeSizeFixed64List;
                    r15 = r10;
                    break;
                case 32:
                    iComputeSizeFixed64List = n0.computeSizeFixed64List(iNumberAt, (List) unsafe.getObject(t, jOffset), r10);
                    iComputeSFixed32Size += iComputeSizeFixed64List;
                    r15 = r10;
                    break;
                case 33:
                    iComputeSizeFixed64List = n0.computeSizeSInt32List(iNumberAt, (List) unsafe.getObject(t, jOffset), r10);
                    iComputeSFixed32Size += iComputeSizeFixed64List;
                    r15 = r10;
                    break;
                case 34:
                    iComputeSizeFixed64List = n0.computeSizeSInt64List(iNumberAt, (List) unsafe.getObject(t, jOffset), r10);
                    iComputeSFixed32Size += iComputeSizeFixed64List;
                    r15 = r10;
                    break;
                case 35:
                    iComputeSizeFixed64ListNoTag = n0.computeSizeFixed64ListNoTag((List) unsafe.getObject(t, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t, r0 == true ? 1L : 0L, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSizeFixed64List = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 36:
                    iComputeSizeFixed64ListNoTag = n0.computeSizeFixed32ListNoTag((List) unsafe.getObject(t, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t, r0 == true ? 1L : 0L, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSizeFixed64List = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 37:
                    iComputeSizeFixed64ListNoTag = n0.computeSizeInt64ListNoTag((List) unsafe.getObject(t, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t, r0 == true ? 1L : 0L, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSizeFixed64List = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 38:
                    iComputeSizeFixed64ListNoTag = n0.computeSizeUInt64ListNoTag((List) unsafe.getObject(t, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t, r0 == true ? 1L : 0L, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSizeFixed64List = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 39:
                    iComputeSizeFixed64ListNoTag = n0.computeSizeInt32ListNoTag((List) unsafe.getObject(t, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t, r0 == true ? 1L : 0L, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSizeFixed64List = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 40:
                    iComputeSizeFixed64ListNoTag = n0.computeSizeFixed64ListNoTag((List) unsafe.getObject(t, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t, r0 == true ? 1L : 0L, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSizeFixed64List = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 41:
                    iComputeSizeFixed64ListNoTag = n0.computeSizeFixed32ListNoTag((List) unsafe.getObject(t, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t, r0 == true ? 1L : 0L, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSizeFixed64List = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 42:
                    iComputeSizeFixed64ListNoTag = n0.computeSizeBoolListNoTag((List) unsafe.getObject(t, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t, r0 == true ? 1L : 0L, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSizeFixed64List = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 43:
                    iComputeSizeFixed64ListNoTag = n0.computeSizeUInt32ListNoTag((List) unsafe.getObject(t, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t, r0 == true ? 1L : 0L, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSizeFixed64List = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 44:
                    iComputeSizeFixed64ListNoTag = n0.computeSizeEnumListNoTag((List) unsafe.getObject(t, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t, r0 == true ? 1L : 0L, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSizeFixed64List = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 45:
                    iComputeSizeFixed64ListNoTag = n0.computeSizeFixed32ListNoTag((List) unsafe.getObject(t, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t, r0 == true ? 1L : 0L, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSizeFixed64List = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 46:
                    iComputeSizeFixed64ListNoTag = n0.computeSizeFixed64ListNoTag((List) unsafe.getObject(t, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t, r0 == true ? 1L : 0L, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSizeFixed64List = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 47:
                    iComputeSizeFixed64ListNoTag = n0.computeSizeSInt32ListNoTag((List) unsafe.getObject(t, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t, r0 == true ? 1L : 0L, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSizeFixed64List = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 48:
                    iComputeSizeFixed64ListNoTag = n0.computeSizeSInt64ListNoTag((List) unsafe.getObject(t, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t, r0 == true ? 1L : 0L, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSizeFixed64List = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 49:
                    iComputeSizeFixed64List = n0.computeSizeGroupList(iNumberAt, (List) unsafe.getObject(t, jOffset), getMessageFieldSchema(i5));
                    iComputeSFixed32Size += iComputeSizeFixed64List;
                    r15 = r10;
                    break;
                case 50:
                    iComputeSizeFixed64List = this.mapFieldSchema.getSerializedSize(iNumberAt, unsafe.getObject(t, jOffset), getMapFieldDefaultEntry(i5));
                    iComputeSFixed32Size += iComputeSizeFixed64List;
                    r15 = r10;
                    break;
                case ONEOF_TYPE_OFFSET /* 51 */:
                    if (isOneofPresent(t, iNumberAt, i5)) {
                        iComputeSizeFixed64List = CodedOutputStream.computeDoubleSize(iNumberAt, 0.0d);
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 52:
                    if (isOneofPresent(t, iNumberAt, i5)) {
                        iComputeSizeFixed64List = CodedOutputStream.computeFloatSize(iNumberAt, 0.0f);
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 53:
                    if (isOneofPresent(t, iNumberAt, i5)) {
                        iComputeSizeFixed64List = CodedOutputStream.computeInt64Size(iNumberAt, oneofLongAt(t, jOffset));
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 54:
                    if (isOneofPresent(t, iNumberAt, i5)) {
                        iComputeSizeFixed64List = CodedOutputStream.computeUInt64Size(iNumberAt, oneofLongAt(t, jOffset));
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 55:
                    if (isOneofPresent(t, iNumberAt, i5)) {
                        iComputeSizeFixed64List = CodedOutputStream.computeInt32Size(iNumberAt, oneofIntAt(t, jOffset));
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 56:
                    if (isOneofPresent(t, iNumberAt, i5)) {
                        iComputeSizeFixed64List = CodedOutputStream.computeFixed64Size(iNumberAt, 0L);
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 57:
                    if (isOneofPresent(t, iNumberAt, i5)) {
                        iComputeSizeFixed64List = CodedOutputStream.computeFixed32Size(iNumberAt, r10);
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 58:
                    if (isOneofPresent(t, iNumberAt, i5)) {
                        iComputeSizeFixed64List = CodedOutputStream.computeBoolSize(iNumberAt, true);
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 59:
                    if (isOneofPresent(t, iNumberAt, i5)) {
                        Object object2 = unsafe.getObject(t, jOffset);
                        iComputeSizeFixed64List = object2 instanceof ByteString ? CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) object2) : CodedOutputStream.computeStringSize(iNumberAt, (String) object2);
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 60:
                    if (isOneofPresent(t, iNumberAt, i5)) {
                        iComputeSizeFixed64List = n0.computeSizeMessage(iNumberAt, unsafe.getObject(t, jOffset), getMessageFieldSchema(i5));
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 61:
                    if (isOneofPresent(t, iNumberAt, i5)) {
                        iComputeSizeFixed64List = CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) unsafe.getObject(t, jOffset));
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 62:
                    if (isOneofPresent(t, iNumberAt, i5)) {
                        iComputeSizeFixed64List = CodedOutputStream.computeUInt32Size(iNumberAt, oneofIntAt(t, jOffset));
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 63:
                    if (isOneofPresent(t, iNumberAt, i5)) {
                        iComputeSizeFixed64List = CodedOutputStream.computeEnumSize(iNumberAt, oneofIntAt(t, jOffset));
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 64:
                    if (isOneofPresent(t, iNumberAt, i5)) {
                        iComputeSizeFixed64List = CodedOutputStream.computeSFixed32Size(iNumberAt, r10);
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 65:
                    if (isOneofPresent(t, iNumberAt, i5)) {
                        iComputeSizeFixed64List = CodedOutputStream.computeSFixed64Size(iNumberAt, 0L);
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 66:
                    if (isOneofPresent(t, iNumberAt, i5)) {
                        iComputeSizeFixed64List = CodedOutputStream.computeSInt32Size(iNumberAt, oneofIntAt(t, jOffset));
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 67:
                    if (isOneofPresent(t, iNumberAt, i5)) {
                        iComputeSizeFixed64List = CodedOutputStream.computeSInt64Size(iNumberAt, oneofLongAt(t, jOffset));
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                case 68:
                    if (isOneofPresent(t, iNumberAt, i5)) {
                        iComputeSizeFixed64List = CodedOutputStream.computeGroupSize(iNumberAt, (MessageLite) unsafe.getObject(t, jOffset), getMessageFieldSchema(i5));
                        iComputeSFixed32Size += iComputeSizeFixed64List;
                    }
                    r15 = r10;
                    break;
                default:
                    r15 = r10;
                    break;
            }
            i5 += 3;
            i4 = i;
            r10 = r15;
            r2 = r16;
            i3 = 1048575;
        }
        int unknownFieldsSerializedSize = iComputeSFixed32Size + getUnknownFieldsSerializedSize(this.unknownFieldSchema, t);
        return this.hasExtensions ? unknownFieldsSerializedSize + this.extensionSchema.getExtensions(t).getSerializedSize() : unknownFieldsSerializedSize;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0089 */
    /* JADX WARN: Code duplicated, block: B:58:0x008f */
    /* JADX WARN: Code duplicated, block: B:63:0x00aa */
    public final boolean isInitialized(T t) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.checkInitializedCount) {
            int i6 = this.intArray[i5];
            int iNumberAt = numberAt(i6);
            int iTypeAndOffsetAt = typeAndOffsetAt(i6);
            int i7 = this.buffer[i6 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> OFFSET_BITS);
            if (i8 != i3) {
                if (i8 != 1048575) {
                    i4 = UNSAFE.getInt(t, i8);
                }
                i2 = i4;
                i = i8;
            } else {
                i = i3;
                i2 = i4;
            }
            if (isRequired(iTypeAndOffsetAt) && !isFieldPresent(t, i6, i, i2, i9)) {
                return false;
            }
            int iType = type(iTypeAndOffsetAt);
            if (iType == 9 || iType == 17) {
                if (isFieldPresent(t, i6, i, i2, i9) && !isInitialized(t, iTypeAndOffsetAt, getMessageFieldSchema(i6))) {
                    return false;
                }
            } else if (iType == 27) {
                if (!isListInitialized(t, iTypeAndOffsetAt, i6)) {
                    return false;
                }
            } else if (iType == 60 || iType == 68) {
                if (isOneofPresent(t, iNumberAt, i6) && !isInitialized(t, iTypeAndOffsetAt, getMessageFieldSchema(i6))) {
                    return false;
                }
            } else if (iType != 49) {
                if (iType == 50 && !isMapInitialized(t, iTypeAndOffsetAt, i6)) {
                    return false;
                }
            } else if (!isListInitialized(t, iTypeAndOffsetAt, i6)) {
                return false;
            }
            i5++;
            i3 = i;
            i4 = i2;
        }
        return !this.hasExtensions || this.extensionSchema.getExtensions(t).isInitialized();
    }

    public void mergeFrom(T t, T t2) {
        checkMutable(t);
        t2.getClass();
        for (int i = 0; i < this.buffer.length; i += 3) {
            mergeSingleField(t, t2, i);
        }
        n0.mergeUnknownFields(this.unknownFieldSchema, t, t2);
        if (this.hasExtensions) {
            n0.mergeExtensions(this.extensionSchema, t, t2);
        }
    }

    /* JADX INFO: compiled from: MessageSchema.java */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private int decodeMapEntryValue(byte[] bArr, int i, int i2, WireFormat.FieldType fieldType, Class<?> cls, c.b bVar) throws IOException {
        switch (a.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
            case 1:
                int iDecodeVarint64 = c.decodeVarint64(bArr, i, bVar);
                bVar.object1 = Boolean.valueOf(bVar.long1 != 0);
                return iDecodeVarint64;
            case 2:
                return c.decodeBytes(bArr, i, bVar);
            case 3:
                bVar.object1 = Double.valueOf(c.decodeDouble(bArr, i));
                return i + 8;
            case 4:
            case 5:
                bVar.object1 = Integer.valueOf(c.decodeFixed32(bArr, i));
                return i + 4;
            case 6:
            case 7:
                bVar.object1 = Long.valueOf(c.decodeFixed64(bArr, i));
                return i + 8;
            case 8:
                bVar.object1 = Float.valueOf(c.decodeFloat(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int iDecodeVarint32 = c.decodeVarint32(bArr, i, bVar);
                bVar.object1 = Integer.valueOf(bVar.int1);
                return iDecodeVarint32;
            case TYPE_BYTES_VALUE:
            case TYPE_UINT32_VALUE:
                int iDecodeVarint65 = c.decodeVarint64(bArr, i, bVar);
                bVar.object1 = Long.valueOf(bVar.long1);
                return iDecodeVarint65;
            case TYPE_ENUM_VALUE:
                return c.decodeMessageField(h0.getInstance().schemaFor(cls), bArr, i, i2, bVar);
            case TYPE_SFIXED32_VALUE:
                int iDecodeVarint33 = c.decodeVarint32(bArr, i, bVar);
                bVar.object1 = Integer.valueOf(CodedInputStream.decodeZigZag32(bVar.int1));
                return iDecodeVarint33;
            case TYPE_SFIXED64_VALUE:
                int iDecodeVarint66 = c.decodeVarint64(bArr, i, bVar);
                bVar.object1 = Long.valueOf(CodedInputStream.decodeZigZag64(bVar.long1));
                return iDecodeVarint66;
            case TYPE_SINT32_VALUE:
                return c.decodeStringRequireUtf8(bArr, i, bVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private <K, V, UT, UB> UB filterUnknownEnumMap(int i, int i2, Map<K, V> map, Internal.EnumVerifier enumVerifier, UB ub, q0<UT, UB> q0Var, Object obj) {
        MapEntryLite.b bVarForMapMetadata = this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!enumVerifier.isInRange(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = (UB) q0Var.getBuilderFromMessage(obj);
                }
                ByteString.f fVarNewCodedBuilder = ByteString.newCodedBuilder(MapEntryLite.computeSerializedSize(bVarForMapMetadata, next.getKey(), next.getValue()));
                try {
                    MapEntryLite.writeTo(fVarNewCodedBuilder.getCodedOutput(), bVarForMapMetadata, next.getKey(), next.getValue());
                    q0Var.addLengthDelimited(ub, i2, fVarNewCodedBuilder.build());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    private Internal.EnumVerifier getEnumFieldVerifier(int i) {
        return (Internal.EnumVerifier) this.objects[((i / 3) * 2) + 1];
    }

    private Object getMapFieldDefaultEntry(int i) {
        return this.objects[(i / 3) * 2];
    }

    private l0 getMessageFieldSchema(int i) {
        int i2 = (i / 3) * 2;
        l0 l0Var = (l0) this.objects[i2];
        if (l0Var != null) {
            return l0Var;
        }
        l0 l0VarSchemaFor = h0.getInstance().schemaFor((Class) this.objects[i2 + 1]);
        this.objects[i2] = l0VarSchemaFor;
        return l0VarSchemaFor;
    }

    public static UnknownFieldSetLite getMutableUnknownFields(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
        if (unknownFieldSetLite != UnknownFieldSetLite.getDefaultInstance()) {
            return unknownFieldSetLite;
        }
        UnknownFieldSetLite unknownFieldSetLiteNewInstance = UnknownFieldSetLite.newInstance();
        generatedMessageLite.unknownFields = unknownFieldSetLiteNewInstance;
        return unknownFieldSetLiteNewInstance;
    }

    private boolean isFieldPresent(T t, int i) {
        int iPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i);
        long j = 1048575 & iPresenceMaskAndOffsetAt;
        if (j != 1048575) {
            return (s0.getInt(t, j) & (1 << (iPresenceMaskAndOffsetAt >>> OFFSET_BITS))) != 0;
        }
        int iTypeAndOffsetAt = typeAndOffsetAt(i);
        long jOffset = offset(iTypeAndOffsetAt);
        switch (type(iTypeAndOffsetAt)) {
            case 0:
                return Double.doubleToRawLongBits(s0.getDouble(t, jOffset)) != 0;
            case 1:
                return Float.floatToRawIntBits(s0.getFloat(t, jOffset)) != 0;
            case 2:
                return s0.getLong(t, jOffset) != 0;
            case 3:
                return s0.getLong(t, jOffset) != 0;
            case 4:
                return s0.getInt(t, jOffset) != 0;
            case 5:
                return s0.getLong(t, jOffset) != 0;
            case 6:
                return s0.getInt(t, jOffset) != 0;
            case 7:
                return s0.getBoolean(t, jOffset);
            case 8:
                Object object = s0.getObject(t, jOffset);
                if (object instanceof String) {
                    return !((String) object).isEmpty();
                }
                if (object instanceof ByteString) {
                    return !ByteString.EMPTY.equals(object);
                }
                throw new IllegalArgumentException();
            case 9:
                return s0.getObject(t, jOffset) != null;
            case 10:
                return !ByteString.EMPTY.equals(s0.getObject(t, jOffset));
            case 11:
                return s0.getInt(t, jOffset) != 0;
            case TYPE_BYTES_VALUE:
                return s0.getInt(t, jOffset) != 0;
            case TYPE_UINT32_VALUE:
                return s0.getInt(t, jOffset) != 0;
            case TYPE_ENUM_VALUE:
                return s0.getLong(t, jOffset) != 0;
            case TYPE_SFIXED32_VALUE:
                return s0.getInt(t, jOffset) != 0;
            case TYPE_SFIXED64_VALUE:
                return s0.getLong(t, jOffset) != 0;
            case TYPE_SINT32_VALUE:
                return s0.getObject(t, jOffset) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private boolean isMapInitialized(T t, int i, int i2) {
        Map mapForMapData = this.mapFieldSchema.forMapData(s0.getObject(t, offset(i)));
        if (mapForMapData.isEmpty()) {
            return true;
        }
        if (this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i2)).valueType.getJavaType() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        l0 l0VarSchemaFor = null;
        for (Object obj : mapForMapData.values()) {
            if (l0VarSchemaFor == null) {
                l0VarSchemaFor = h0.getInstance().schemaFor(obj.getClass());
            }
            if (!l0VarSchemaFor.isInitialized(obj)) {
                return false;
            }
        }
        return true;
    }

    private static boolean isMutable(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) obj).isMutable();
        }
        return true;
    }

    public static <T> a0<T> newSchema(Class<T> cls, x xVar, c0 c0Var, r rVar, q0<?, ?> q0Var, j<?> jVar, u uVar) {
        return xVar instanceof j0 ? newSchemaForRawMessageInfo((j0) xVar, c0Var, rVar, q0Var, jVar, uVar) : newSchemaForMessageInfo((StructuralMessageInfo) xVar, c0Var, rVar, q0Var, jVar, uVar);
    }

    private int numberAt(int i) {
        return this.buffer[i];
    }

    private int presenceMaskAndOffsetAt(int i) {
        return this.buffer[i + 2];
    }

    private <E> void readGroupList(Object obj, long j, k0 k0Var, l0<E> l0Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        k0Var.readGroupList(this.listFieldSchema.mutableListAt(obj, j), l0Var, extensionRegistryLite);
    }

    private int slowPositionForFieldNumber(int i, int i2) {
        int length = (this.buffer.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int iNumberAt = numberAt(i4);
            if (i == iNumberAt) {
                return i4;
            }
            if (i < iNumberAt) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private void storeMessageField(T t, int i, Object obj) {
        UNSAFE.putObject(t, offset(typeAndOffsetAt(i)), obj);
        setFieldPresent(t, i);
    }

    private void storeOneofMessageField(T t, int i, int i2, Object obj) {
        UNSAFE.putObject(t, offset(typeAndOffsetAt(i2)), obj);
        setOneofPresent(t, i, i2);
    }

    private int typeAndOffsetAt(int i) {
        return this.buffer[i + 1];
    }

    private <K, V> void writeMapHelper(Writer writer, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            writer.writeMap(i, this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i2)), this.mapFieldSchema.forMapData(obj));
        }
    }

    private void writeString(int i, Object obj, Writer writer) throws IOException {
        if (obj instanceof String) {
            writer.writeString(i, (String) obj);
        } else {
            writer.writeBytes(i, (ByteString) obj);
        }
    }

    public int getSchemaSize() {
        return this.buffer.length * 3;
    }

    public int hashCode(T t) {
        int i;
        int iHashLong;
        int length = this.buffer.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i3);
            int iNumberAt = numberAt(i3);
            long jOffset = offset(iTypeAndOffsetAt);
            int iHashCode = 37;
            switch (type(iTypeAndOffsetAt)) {
                case 0:
                    i = i2 * 53;
                    iHashLong = Internal.hashLong(Double.doubleToLongBits(s0.getDouble(t, jOffset)));
                    i2 = i + iHashLong;
                    break;
                case 1:
                    i = i2 * 53;
                    iHashLong = Float.floatToIntBits(s0.getFloat(t, jOffset));
                    i2 = i + iHashLong;
                    break;
                case 2:
                    i = i2 * 53;
                    iHashLong = Internal.hashLong(s0.getLong(t, jOffset));
                    i2 = i + iHashLong;
                    break;
                case 3:
                    i = i2 * 53;
                    iHashLong = Internal.hashLong(s0.getLong(t, jOffset));
                    i2 = i + iHashLong;
                    break;
                case 4:
                    i = i2 * 53;
                    iHashLong = s0.getInt(t, jOffset);
                    i2 = i + iHashLong;
                    break;
                case 5:
                    i = i2 * 53;
                    iHashLong = Internal.hashLong(s0.getLong(t, jOffset));
                    i2 = i + iHashLong;
                    break;
                case 6:
                    i = i2 * 53;
                    iHashLong = s0.getInt(t, jOffset);
                    i2 = i + iHashLong;
                    break;
                case 7:
                    i = i2 * 53;
                    iHashLong = Internal.hashBoolean(s0.getBoolean(t, jOffset));
                    i2 = i + iHashLong;
                    break;
                case 8:
                    i = i2 * 53;
                    iHashLong = ((String) s0.getObject(t, jOffset)).hashCode();
                    i2 = i + iHashLong;
                    break;
                case 9:
                    Object object = s0.getObject(t, jOffset);
                    if (object != null) {
                        iHashCode = object.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iHashLong = s0.getObject(t, jOffset).hashCode();
                    i2 = i + iHashLong;
                    break;
                case 11:
                    i = i2 * 53;
                    iHashLong = s0.getInt(t, jOffset);
                    i2 = i + iHashLong;
                    break;
                case TYPE_BYTES_VALUE:
                    i = i2 * 53;
                    iHashLong = s0.getInt(t, jOffset);
                    i2 = i + iHashLong;
                    break;
                case TYPE_UINT32_VALUE:
                    i = i2 * 53;
                    iHashLong = s0.getInt(t, jOffset);
                    i2 = i + iHashLong;
                    break;
                case TYPE_ENUM_VALUE:
                    i = i2 * 53;
                    iHashLong = Internal.hashLong(s0.getLong(t, jOffset));
                    i2 = i + iHashLong;
                    break;
                case TYPE_SFIXED32_VALUE:
                    i = i2 * 53;
                    iHashLong = s0.getInt(t, jOffset);
                    i2 = i + iHashLong;
                    break;
                case TYPE_SFIXED64_VALUE:
                    i = i2 * 53;
                    iHashLong = Internal.hashLong(s0.getLong(t, jOffset));
                    i2 = i + iHashLong;
                    break;
                case TYPE_SINT32_VALUE:
                    Object object2 = s0.getObject(t, jOffset);
                    if (object2 != null) {
                        iHashCode = object2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case TYPE_SINT64_VALUE:
                case 19:
                case OFFSET_BITS /* 20 */:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    iHashLong = s0.getObject(t, jOffset).hashCode();
                    i2 = i + iHashLong;
                    break;
                case 50:
                    i = i2 * 53;
                    iHashLong = s0.getObject(t, jOffset).hashCode();
                    i2 = i + iHashLong;
                    break;
                case ONEOF_TYPE_OFFSET /* 51 */:
                    if (isOneofPresent(t, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = Internal.hashLong(Double.doubleToLongBits(oneofDoubleAt(t, jOffset)));
                        i2 = i + iHashLong;
                    }
                    break;
                case 52:
                    if (isOneofPresent(t, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = Float.floatToIntBits(oneofFloatAt(t, jOffset));
                        i2 = i + iHashLong;
                    }
                    break;
                case 53:
                    if (isOneofPresent(t, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t, jOffset));
                        i2 = i + iHashLong;
                    }
                    break;
                case 54:
                    if (isOneofPresent(t, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t, jOffset));
                        i2 = i + iHashLong;
                    }
                    break;
                case 55:
                    if (isOneofPresent(t, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = oneofIntAt(t, jOffset);
                        i2 = i + iHashLong;
                    }
                    break;
                case 56:
                    if (isOneofPresent(t, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t, jOffset));
                        i2 = i + iHashLong;
                    }
                    break;
                case 57:
                    if (isOneofPresent(t, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = oneofIntAt(t, jOffset);
                        i2 = i + iHashLong;
                    }
                    break;
                case 58:
                    if (isOneofPresent(t, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = Internal.hashBoolean(oneofBooleanAt(t, jOffset));
                        i2 = i + iHashLong;
                    }
                    break;
                case 59:
                    if (isOneofPresent(t, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = ((String) s0.getObject(t, jOffset)).hashCode();
                        i2 = i + iHashLong;
                    }
                    break;
                case 60:
                    if (isOneofPresent(t, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = s0.getObject(t, jOffset).hashCode();
                        i2 = i + iHashLong;
                    }
                    break;
                case 61:
                    if (isOneofPresent(t, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = s0.getObject(t, jOffset).hashCode();
                        i2 = i + iHashLong;
                    }
                    break;
                case 62:
                    if (isOneofPresent(t, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = oneofIntAt(t, jOffset);
                        i2 = i + iHashLong;
                    }
                    break;
                case 63:
                    if (isOneofPresent(t, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = oneofIntAt(t, jOffset);
                        i2 = i + iHashLong;
                    }
                    break;
                case 64:
                    if (isOneofPresent(t, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = oneofIntAt(t, jOffset);
                        i2 = i + iHashLong;
                    }
                    break;
                case 65:
                    if (isOneofPresent(t, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t, jOffset));
                        i2 = i + iHashLong;
                    }
                    break;
                case 66:
                    if (isOneofPresent(t, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = oneofIntAt(t, jOffset);
                        i2 = i + iHashLong;
                    }
                    break;
                case 67:
                    if (isOneofPresent(t, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t, jOffset));
                        i2 = i + iHashLong;
                    }
                    break;
                case 68:
                    if (isOneofPresent(t, iNumberAt, i3)) {
                        i = i2 * 53;
                        iHashLong = s0.getObject(t, jOffset).hashCode();
                        i2 = i + iHashLong;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.unknownFieldSchema.getFromMessage(t).hashCode();
        return this.hasExtensions ? (iHashCode2 * 53) + this.extensionSchema.getExtensions(t).hashCode() : iHashCode2;
    }

    public T newInstance() {
        return (T) this.newInstanceSchema.newInstance(this.defaultInstance);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x0099. Please report as an issue. */
    public int parseMessage(T t, byte[] bArr, int i, int i2, int i3, c.b bVar) throws IOException {
        Unsafe unsafe;
        a0<T> a0Var;
        int i4;
        int i5;
        int i6;
        int i7;
        T t2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        byte[] bArr2;
        int i15;
        int i16;
        byte b;
        byte[] bArr3;
        int iDecodeVarint64;
        int i17;
        int i18;
        a0<T> a0Var2 = this;
        T t3 = t;
        byte[] bArr4 = bArr;
        i2 = i2;
        i3 = i3;
        c.b bVar2 = bVar;
        checkMutable(t);
        Unsafe unsafe2 = UNSAFE;
        int iDecodeUnknownField = i;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = -1;
        int i23 = 1048575;
        while (true) {
            if (iDecodeUnknownField < i2) {
                int i24 = iDecodeUnknownField + 1;
                byte b2 = bArr4[iDecodeUnknownField];
                if (b2 < 0) {
                    int iDecodeVarint32 = c.decodeVarint32(b2, bArr4, i24, bVar2);
                    i8 = bVar2.int1;
                    i24 = iDecodeVarint32;
                } else {
                    i8 = b2;
                }
                int i25 = i8 >>> 3;
                int i26 = i8 & 7;
                int iPositionForFieldNumber = i25 > i22 ? a0Var2.positionForFieldNumber(i25, i19 / 3) : a0Var2.positionForFieldNumber(i25);
                if (iPositionForFieldNumber == -1) {
                    i9 = i25;
                    i10 = i24;
                    i5 = i8;
                    i11 = i21;
                    i12 = i23;
                    unsafe = unsafe2;
                    i3 = i3;
                    i13 = 0;
                } else {
                    int i27 = a0Var2.buffer[iPositionForFieldNumber + 1];
                    int iType = type(i27);
                    long jOffset = offset(i27);
                    int i28 = i8;
                    if (iType <= 17) {
                        int i29 = a0Var2.buffer[iPositionForFieldNumber + 2];
                        int i30 = 1 << (i29 >>> OFFSET_BITS);
                        int i31 = 1048575;
                        int i32 = i29 & 1048575;
                        if (i32 != i23) {
                            if (i23 != 1048575) {
                                unsafe2.putInt(t3, i23, i21);
                                i31 = 1048575;
                            }
                            i12 = i32;
                            i14 = i32 == i31 ? 0 : unsafe2.getInt(t3, i32);
                        } else {
                            i14 = i21;
                            i12 = i23;
                        }
                        switch (iType) {
                            case 0:
                                bArr2 = bArr;
                                i9 = i25;
                                i15 = iPositionForFieldNumber;
                                i16 = i28;
                                b = -1;
                                if (i26 == 1) {
                                    s0.putDouble(t3, jOffset, c.decodeDouble(bArr2, i24));
                                    iDecodeUnknownField = i24 + 8;
                                    i21 = i14 | i30;
                                    bArr4 = bArr2;
                                    i19 = i15;
                                    i20 = i16;
                                    i23 = i12;
                                    i22 = i9;
                                } else {
                                    i10 = i24;
                                    i13 = i15;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i5 = i16;
                                    i3 = i3;
                                }
                                break;
                            case 1:
                                bArr2 = bArr;
                                i9 = i25;
                                i15 = iPositionForFieldNumber;
                                i16 = i28;
                                b = -1;
                                if (i26 == 5) {
                                    s0.putFloat(t3, jOffset, c.decodeFloat(bArr2, i24));
                                    iDecodeUnknownField = i24 + 4;
                                    i21 = i14 | i30;
                                    bArr4 = bArr2;
                                    i19 = i15;
                                    i20 = i16;
                                    i23 = i12;
                                    i22 = i9;
                                } else {
                                    i10 = i24;
                                    i13 = i15;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i5 = i16;
                                    i3 = i3;
                                }
                                break;
                            case 2:
                            case 3:
                                bArr3 = bArr;
                                i9 = i25;
                                i15 = iPositionForFieldNumber;
                                i16 = i28;
                                b = -1;
                                if (i26 == 0) {
                                    iDecodeVarint64 = c.decodeVarint64(bArr3, i24, bVar2);
                                    unsafe2.putLong(t, jOffset, bVar2.long1);
                                    i21 = i14 | i30;
                                    bArr4 = bArr3;
                                    iDecodeUnknownField = iDecodeVarint64;
                                    i19 = i15;
                                    i20 = i16;
                                    i23 = i12;
                                    i22 = i9;
                                } else {
                                    i10 = i24;
                                    i13 = i15;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i5 = i16;
                                    i3 = i3;
                                }
                                break;
                            case 4:
                            case 11:
                                bArr2 = bArr;
                                i9 = i25;
                                i15 = iPositionForFieldNumber;
                                i16 = i28;
                                b = -1;
                                if (i26 == 0) {
                                    iDecodeUnknownField = c.decodeVarint32(bArr2, i24, bVar2);
                                    unsafe2.putInt(t3, jOffset, bVar2.int1);
                                    i21 = i14 | i30;
                                    bArr4 = bArr2;
                                    i19 = i15;
                                    i20 = i16;
                                    i23 = i12;
                                    i22 = i9;
                                } else {
                                    i10 = i24;
                                    i13 = i15;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i5 = i16;
                                    i3 = i3;
                                }
                                break;
                            case 5:
                            case TYPE_ENUM_VALUE:
                                bArr2 = bArr;
                                i9 = i25;
                                i15 = iPositionForFieldNumber;
                                i16 = i28;
                                b = -1;
                                if (i26 == 1) {
                                    unsafe2.putLong(t, jOffset, c.decodeFixed64(bArr2, i24));
                                    iDecodeUnknownField = i24 + 8;
                                    i21 = i14 | i30;
                                    bArr4 = bArr2;
                                    i19 = i15;
                                    i20 = i16;
                                    i23 = i12;
                                    i22 = i9;
                                } else {
                                    i10 = i24;
                                    i13 = i15;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i5 = i16;
                                    i3 = i3;
                                }
                                break;
                            case 6:
                            case TYPE_UINT32_VALUE:
                                bArr2 = bArr;
                                i9 = i25;
                                i15 = iPositionForFieldNumber;
                                i16 = i28;
                                b = -1;
                                if (i26 == 5) {
                                    unsafe2.putInt(t3, jOffset, c.decodeFixed32(bArr2, i24));
                                    iDecodeUnknownField = i24 + 4;
                                    i21 = i14 | i30;
                                    bArr4 = bArr2;
                                    i19 = i15;
                                    i20 = i16;
                                    i23 = i12;
                                    i22 = i9;
                                } else {
                                    i10 = i24;
                                    i13 = i15;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i5 = i16;
                                    i3 = i3;
                                }
                                break;
                            case 7:
                                bArr2 = bArr;
                                i9 = i25;
                                i15 = iPositionForFieldNumber;
                                i16 = i28;
                                b = -1;
                                if (i26 == 0) {
                                    iDecodeUnknownField = c.decodeVarint64(bArr2, i24, bVar2);
                                    s0.putBoolean(t3, jOffset, bVar2.long1 != 0);
                                    i21 = i14 | i30;
                                    bArr4 = bArr2;
                                    i19 = i15;
                                    i20 = i16;
                                    i23 = i12;
                                    i22 = i9;
                                } else {
                                    i10 = i24;
                                    i13 = i15;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i5 = i16;
                                    i3 = i3;
                                }
                                break;
                            case 8:
                                bArr2 = bArr;
                                i9 = i25;
                                i15 = iPositionForFieldNumber;
                                i16 = i28;
                                b = -1;
                                if (i26 == 2) {
                                    iDecodeUnknownField = isEnforceUtf8(i27) ? c.decodeStringRequireUtf8(bArr2, i24, bVar2) : c.decodeString(bArr2, i24, bVar2);
                                    unsafe2.putObject(t3, jOffset, bVar2.object1);
                                    i21 = i14 | i30;
                                    bArr4 = bArr2;
                                    i19 = i15;
                                    i20 = i16;
                                    i23 = i12;
                                    i22 = i9;
                                } else {
                                    i10 = i24;
                                    i13 = i15;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i5 = i16;
                                    i3 = i3;
                                }
                                break;
                            case 9:
                                bArr2 = bArr;
                                i9 = i25;
                                i15 = iPositionForFieldNumber;
                                i16 = i28;
                                b = -1;
                                if (i26 == 2) {
                                    Object objMutableMessageFieldForMerge = a0Var2.mutableMessageFieldForMerge(t3, i15);
                                    iDecodeUnknownField = c.mergeMessageField(objMutableMessageFieldForMerge, a0Var2.getMessageFieldSchema(i15), bArr, i24, i2, bVar);
                                    a0Var2.storeMessageField(t3, i15, objMutableMessageFieldForMerge);
                                    i21 = i14 | i30;
                                    bArr4 = bArr2;
                                    i19 = i15;
                                    i20 = i16;
                                    i23 = i12;
                                    i22 = i9;
                                } else {
                                    i10 = i24;
                                    i13 = i15;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i5 = i16;
                                    i3 = i3;
                                }
                                break;
                            case 10:
                                bArr2 = bArr;
                                i9 = i25;
                                i15 = iPositionForFieldNumber;
                                i16 = i28;
                                b = -1;
                                if (i26 == 2) {
                                    iDecodeUnknownField = c.decodeBytes(bArr2, i24, bVar2);
                                    unsafe2.putObject(t3, jOffset, bVar2.object1);
                                    i21 = i14 | i30;
                                    bArr4 = bArr2;
                                    i19 = i15;
                                    i20 = i16;
                                    i23 = i12;
                                    i22 = i9;
                                } else {
                                    i10 = i24;
                                    i13 = i15;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i5 = i16;
                                    i3 = i3;
                                }
                                break;
                            case TYPE_BYTES_VALUE:
                                bArr2 = bArr;
                                i9 = i25;
                                i15 = iPositionForFieldNumber;
                                i16 = i28;
                                b = -1;
                                if (i26 == 0) {
                                    iDecodeUnknownField = c.decodeVarint32(bArr2, i24, bVar2);
                                    int i33 = bVar2.int1;
                                    Internal.EnumVerifier enumFieldVerifier = a0Var2.getEnumFieldVerifier(i15);
                                    if (!isLegacyEnumIsClosed(i27) || enumFieldVerifier == null || enumFieldVerifier.isInRange(i33)) {
                                        unsafe2.putInt(t3, jOffset, i33);
                                        i21 = i14 | i30;
                                        bArr4 = bArr2;
                                        i19 = i15;
                                        i20 = i16;
                                        i23 = i12;
                                        i22 = i9;
                                    } else {
                                        getMutableUnknownFields(t).storeField(i16, Long.valueOf(i33));
                                        i3 = i3;
                                        i19 = i15;
                                        i21 = i14;
                                        i20 = i16;
                                        i22 = i9;
                                        bArr4 = bArr2;
                                        i23 = i12;
                                    }
                                } else {
                                    i10 = i24;
                                    i13 = i15;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i5 = i16;
                                    i3 = i3;
                                }
                                break;
                            case TYPE_SFIXED32_VALUE:
                                bArr2 = bArr;
                                i9 = i25;
                                i15 = iPositionForFieldNumber;
                                i16 = i28;
                                b = -1;
                                if (i26 == 0) {
                                    iDecodeUnknownField = c.decodeVarint32(bArr2, i24, bVar2);
                                    unsafe2.putInt(t3, jOffset, CodedInputStream.decodeZigZag32(bVar2.int1));
                                    i21 = i14 | i30;
                                    bArr4 = bArr2;
                                    i19 = i15;
                                    i20 = i16;
                                    i23 = i12;
                                    i22 = i9;
                                } else {
                                    i10 = i24;
                                    i13 = i15;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i5 = i16;
                                    i3 = i3;
                                }
                                break;
                            case TYPE_SFIXED64_VALUE:
                                i9 = i25;
                                i15 = iPositionForFieldNumber;
                                i16 = i28;
                                b = -1;
                                bArr3 = bArr;
                                if (i26 == 0) {
                                    iDecodeVarint64 = c.decodeVarint64(bArr3, i24, bVar2);
                                    unsafe2.putLong(t, jOffset, CodedInputStream.decodeZigZag64(bVar2.long1));
                                    i21 = i14 | i30;
                                    bArr4 = bArr3;
                                    iDecodeUnknownField = iDecodeVarint64;
                                    i19 = i15;
                                    i20 = i16;
                                    i23 = i12;
                                    i22 = i9;
                                } else {
                                    i10 = i24;
                                    i13 = i15;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i5 = i16;
                                    i3 = i3;
                                }
                                break;
                            case TYPE_SINT32_VALUE:
                                if (i26 == 3) {
                                    Object objMutableMessageFieldForMerge2 = a0Var2.mutableMessageFieldForMerge(t3, iPositionForFieldNumber);
                                    i9 = i25;
                                    i15 = iPositionForFieldNumber;
                                    i16 = i28;
                                    iDecodeUnknownField = c.mergeGroupField(objMutableMessageFieldForMerge2, a0Var2.getMessageFieldSchema(iPositionForFieldNumber), bArr, i24, i2, (i25 << 3) | 4, bVar);
                                    a0Var2.storeMessageField(t3, i15, objMutableMessageFieldForMerge2);
                                    i21 = i14 | i30;
                                    bArr4 = bArr;
                                    i19 = i15;
                                    i20 = i16;
                                    i23 = i12;
                                    i22 = i9;
                                } else {
                                    i9 = i25;
                                    i15 = iPositionForFieldNumber;
                                    i16 = i28;
                                    b = -1;
                                    i10 = i24;
                                    i13 = i15;
                                    unsafe = unsafe2;
                                    i11 = i14;
                                    i5 = i16;
                                    i3 = i3;
                                }
                                break;
                            default:
                                i9 = i25;
                                i15 = iPositionForFieldNumber;
                                i16 = i28;
                                b = -1;
                                i10 = i24;
                                i13 = i15;
                                unsafe = unsafe2;
                                i11 = i14;
                                i5 = i16;
                                i3 = i3;
                                break;
                        }
                    } else {
                        i9 = i25;
                        int i34 = i23;
                        i11 = i21;
                        if (iType != 27) {
                            i12 = i34;
                            if (iType <= 49) {
                                int i35 = i24;
                                unsafe = unsafe2;
                                i13 = iPositionForFieldNumber;
                                i18 = i28;
                                iDecodeUnknownField = parseRepeatedField(t, bArr, i24, i2, i28, i9, i26, iPositionForFieldNumber, i27, iType, jOffset, bVar);
                                if (iDecodeUnknownField != i35) {
                                    a0Var2 = this;
                                    t3 = t;
                                    bArr4 = bArr;
                                    i3 = i3;
                                    bVar2 = bVar;
                                    i20 = i18;
                                    i21 = i11;
                                    i19 = i13;
                                    i23 = i12;
                                    i22 = i9;
                                    unsafe2 = unsafe;
                                } else {
                                    i10 = iDecodeUnknownField;
                                    i5 = i18;
                                }
                            } else {
                                i17 = i24;
                                unsafe = unsafe2;
                                i13 = iPositionForFieldNumber;
                                i18 = i28;
                                if (iType != 50) {
                                    iDecodeUnknownField = parseOneofField(t, bArr, i17, i2, i18, i9, i26, i27, iType, jOffset, i13, bVar);
                                    if (iDecodeUnknownField != i17) {
                                        a0Var2 = this;
                                        t3 = t;
                                        bArr4 = bArr;
                                        i3 = i3;
                                        bVar2 = bVar;
                                        i20 = i18;
                                        i21 = i11;
                                        i19 = i13;
                                        i23 = i12;
                                        i22 = i9;
                                        unsafe2 = unsafe;
                                    } else {
                                        i10 = iDecodeUnknownField;
                                        i5 = i18;
                                    }
                                } else if (i26 == 2) {
                                    iDecodeUnknownField = parseMapField(t, bArr, i17, i2, i13, jOffset, bVar);
                                    if (iDecodeUnknownField != i17) {
                                        a0Var2 = this;
                                        t3 = t;
                                        bArr4 = bArr;
                                        i3 = i3;
                                        bVar2 = bVar;
                                        i20 = i18;
                                        i21 = i11;
                                        i19 = i13;
                                        i23 = i12;
                                        i22 = i9;
                                        unsafe2 = unsafe;
                                    } else {
                                        i10 = iDecodeUnknownField;
                                        i5 = i18;
                                    }
                                }
                            }
                        } else if (i26 == 2) {
                            Internal.ProtobufList protobufListMutableCopyWithCapacity = (Internal.ProtobufList) unsafe2.getObject(t3, jOffset);
                            if (!protobufListMutableCopyWithCapacity.isModifiable()) {
                                int size = protobufListMutableCopyWithCapacity.size();
                                protobufListMutableCopyWithCapacity = protobufListMutableCopyWithCapacity.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
                                unsafe2.putObject(t3, jOffset, protobufListMutableCopyWithCapacity);
                            }
                            iDecodeUnknownField = c.decodeMessageList(a0Var2.getMessageFieldSchema(iPositionForFieldNumber), i28, bArr, i24, i2, protobufListMutableCopyWithCapacity, bVar);
                            i3 = i3;
                            i19 = iPositionForFieldNumber;
                            i20 = i28;
                            i21 = i11;
                            i23 = i34;
                            i22 = i9;
                            bArr4 = bArr;
                        } else {
                            i12 = i34;
                            i17 = i24;
                            unsafe = unsafe2;
                            i13 = iPositionForFieldNumber;
                            i18 = i28;
                        }
                        i10 = i17;
                        i5 = i18;
                    }
                }
                if (i5 != i3 || i3 == 0) {
                    iDecodeUnknownField = (!this.hasExtensions || bVar.extensionRegistry == ExtensionRegistryLite.getEmptyRegistry()) ? c.decodeUnknownField(i5, bArr, i10, i2, getMutableUnknownFields(t), bVar) : c.decodeExtensionOrUnknownField(i5, bArr, i10, i2, t, this.defaultInstance, this.unknownFieldSchema, bVar);
                    t3 = t;
                    bArr4 = bArr;
                    i20 = i5;
                    a0Var2 = this;
                    bVar2 = bVar;
                    i21 = i11;
                    i19 = i13;
                    i23 = i12;
                    i22 = i9;
                    unsafe2 = unsafe;
                    i3 = i3;
                } else {
                    i7 = 1048575;
                    a0Var = this;
                    i4 = i10;
                    i21 = i11;
                    i6 = i12;
                }
            } else {
                int i36 = i23;
                unsafe = unsafe2;
                i3 = i3;
                a0Var = a0Var2;
                i4 = iDecodeUnknownField;
                i5 = i20;
                i6 = i36;
                i7 = 1048575;
            }
        }
        if (i6 != i7) {
            t2 = t;
            unsafe.putInt(t2, i6, i21);
        } else {
            t2 = t;
        }
        UnknownFieldSetLite unknownFieldSetLite = null;
        for (int i37 = a0Var.checkInitializedCount; i37 < a0Var.repeatedFieldOffsetStart; i37++) {
            unknownFieldSetLite = (UnknownFieldSetLite) filterMapUnknownEnumValues(t, a0Var.intArray[i37], unknownFieldSetLite, a0Var.unknownFieldSchema, t);
        }
        if (unknownFieldSetLite != null) {
            a0Var.unknownFieldSchema.setBuilderToMessage(t2, unknownFieldSetLite);
        }
        if (i3 == 0) {
            if (i4 != i2) {
                throw InvalidProtocolBufferException.parseFailure();
            }
        } else if (i4 > i2 || i5 != i3) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        return i4;
    }

    private boolean arePresentForEquals(T t, T t2, int i) {
        if (isFieldPresent(t, i) == isFieldPresent(t2, i)) {
            return true;
        }
        return false;
    }

    private static <T> boolean booleanAt(T t, long j) {
        return s0.getBoolean(t, j);
    }

    private static void checkMutable(Object obj) {
        if (isMutable(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    private static <T> double doubleAt(T t, long j) {
        return s0.getDouble(t, j);
    }

    private <UT, UB> UB filterMapUnknownEnumValues(Object obj, int i, UB ub, q0<UT, UB> q0Var, Object obj2) {
        Internal.EnumVerifier enumFieldVerifier;
        int iNumberAt = numberAt(i);
        Object object = s0.getObject(obj, offset(typeAndOffsetAt(i)));
        if (object == null || (enumFieldVerifier = getEnumFieldVerifier(i)) == null) {
            return ub;
        }
        return (UB) filterUnknownEnumMap(i, iNumberAt, this.mapFieldSchema.forMutableMapData(object), enumFieldVerifier, ub, q0Var, obj2);
    }

    private static <T> float floatAt(T t, long j) {
        return s0.getFloat(t, j);
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(q0<UT, UB> q0Var, T t) {
        return q0Var.getSerializedSize(q0Var.getFromMessage(t));
    }

    private static <T> int intAt(T t, long j) {
        return s0.getInt(t, j);
    }

    private <N> boolean isListInitialized(Object obj, int i, int i2) {
        List list = (List) s0.getObject(obj, offset(i));
        if (list.isEmpty()) {
            return true;
        }
        l0 messageFieldSchema = getMessageFieldSchema(i2);
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (!messageFieldSchema.isInitialized(list.get(i3))) {
                return false;
            }
        }
        return true;
    }

    private boolean isOneofCaseEqual(T t, T t2, int i) {
        long jPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i) & 1048575;
        if (s0.getInt(t, jPresenceMaskAndOffsetAt) == s0.getInt(t2, jPresenceMaskAndOffsetAt)) {
            return true;
        }
        return false;
    }

    private boolean isOneofPresent(T t, int i, int i2) {
        if (s0.getInt(t, presenceMaskAndOffsetAt(i2) & 1048575) == i) {
            return true;
        }
        return false;
    }

    private static <T> long longAt(T t, long j) {
        return s0.getLong(t, j);
    }

    private final <K, V> void mergeMap(Object obj, int i, Object obj2, ExtensionRegistryLite extensionRegistryLite, k0 k0Var) throws IOException {
        long jOffset = offset(typeAndOffsetAt(i));
        Object object = s0.getObject(obj, jOffset);
        if (object == null) {
            object = this.mapFieldSchema.newMapField(obj2);
            s0.putObject(obj, jOffset, object);
        } else if (this.mapFieldSchema.isImmutable(object)) {
            Object objNewMapField = this.mapFieldSchema.newMapField(obj2);
            this.mapFieldSchema.mergeFrom(objNewMapField, object);
            s0.putObject(obj, jOffset, objNewMapField);
            object = objNewMapField;
        }
        k0Var.readMap(this.mapFieldSchema.forMutableMapData(object), this.mapFieldSchema.forMapMetadata(obj2), extensionRegistryLite);
    }

    private void mergeMessage(T t, T t2, int i) {
        if (!isFieldPresent(t2, i)) {
            return;
        }
        long jOffset = offset(typeAndOffsetAt(i));
        Unsafe unsafe = UNSAFE;
        Object object = unsafe.getObject(t2, jOffset);
        if (object != null) {
            l0 messageFieldSchema = getMessageFieldSchema(i);
            if (!isFieldPresent(t, i)) {
                if (!isMutable(object)) {
                    unsafe.putObject(t, jOffset, object);
                } else {
                    Object objNewInstance = messageFieldSchema.newInstance();
                    messageFieldSchema.mergeFrom(objNewInstance, object);
                    unsafe.putObject(t, jOffset, objNewInstance);
                }
                setFieldPresent(t, i);
                return;
            }
            Object object2 = unsafe.getObject(t, jOffset);
            if (!isMutable(object2)) {
                Object objNewInstance2 = messageFieldSchema.newInstance();
                messageFieldSchema.mergeFrom(objNewInstance2, object2);
                unsafe.putObject(t, jOffset, objNewInstance2);
                object2 = objNewInstance2;
            }
            messageFieldSchema.mergeFrom(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + numberAt(i) + " is present but null: " + t2);
    }

    private void mergeOneofMessage(T t, T t2, int i) {
        int iNumberAt = numberAt(i);
        if (!isOneofPresent(t2, iNumberAt, i)) {
            return;
        }
        long jOffset = offset(typeAndOffsetAt(i));
        Unsafe unsafe = UNSAFE;
        Object object = unsafe.getObject(t2, jOffset);
        if (object != null) {
            l0 messageFieldSchema = getMessageFieldSchema(i);
            if (!isOneofPresent(t, iNumberAt, i)) {
                if (!isMutable(object)) {
                    unsafe.putObject(t, jOffset, object);
                } else {
                    Object objNewInstance = messageFieldSchema.newInstance();
                    messageFieldSchema.mergeFrom(objNewInstance, object);
                    unsafe.putObject(t, jOffset, objNewInstance);
                }
                setOneofPresent(t, iNumberAt, i);
                return;
            }
            Object object2 = unsafe.getObject(t, jOffset);
            if (!isMutable(object2)) {
                Object objNewInstance2 = messageFieldSchema.newInstance();
                messageFieldSchema.mergeFrom(objNewInstance2, object2);
                unsafe.putObject(t, jOffset, objNewInstance2);
                object2 = objNewInstance2;
            }
            messageFieldSchema.mergeFrom(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + numberAt(i) + " is present but null: " + t2);
    }

    private void mergeSingleField(T t, T t2, int i) {
        int iTypeAndOffsetAt = typeAndOffsetAt(i);
        long jOffset = offset(iTypeAndOffsetAt);
        int iNumberAt = numberAt(i);
        switch (type(iTypeAndOffsetAt)) {
            case 0:
                if (isFieldPresent(t2, i)) {
                    s0.putDouble(t, jOffset, s0.getDouble(t2, jOffset));
                    setFieldPresent(t, i);
                }
                break;
            case 1:
                if (isFieldPresent(t2, i)) {
                    s0.putFloat(t, jOffset, s0.getFloat(t2, jOffset));
                    setFieldPresent(t, i);
                }
                break;
            case 2:
                if (isFieldPresent(t2, i)) {
                    s0.putLong(t, jOffset, s0.getLong(t2, jOffset));
                    setFieldPresent(t, i);
                }
                break;
            case 3:
                if (isFieldPresent(t2, i)) {
                    s0.putLong(t, jOffset, s0.getLong(t2, jOffset));
                    setFieldPresent(t, i);
                }
                break;
            case 4:
                if (isFieldPresent(t2, i)) {
                    s0.putInt(t, jOffset, s0.getInt(t2, jOffset));
                    setFieldPresent(t, i);
                }
                break;
            case 5:
                if (isFieldPresent(t2, i)) {
                    s0.putLong(t, jOffset, s0.getLong(t2, jOffset));
                    setFieldPresent(t, i);
                }
                break;
            case 6:
                if (isFieldPresent(t2, i)) {
                    s0.putInt(t, jOffset, s0.getInt(t2, jOffset));
                    setFieldPresent(t, i);
                }
                break;
            case 7:
                if (isFieldPresent(t2, i)) {
                    s0.putBoolean(t, jOffset, s0.getBoolean(t2, jOffset));
                    setFieldPresent(t, i);
                }
                break;
            case 8:
                if (isFieldPresent(t2, i)) {
                    s0.putObject(t, jOffset, s0.getObject(t2, jOffset));
                    setFieldPresent(t, i);
                }
                break;
            case 9:
                mergeMessage(t, t2, i);
                break;
            case 10:
                if (isFieldPresent(t2, i)) {
                    s0.putObject(t, jOffset, s0.getObject(t2, jOffset));
                    setFieldPresent(t, i);
                }
                break;
            case 11:
                if (isFieldPresent(t2, i)) {
                    s0.putInt(t, jOffset, s0.getInt(t2, jOffset));
                    setFieldPresent(t, i);
                }
                break;
            case TYPE_BYTES_VALUE:
                if (isFieldPresent(t2, i)) {
                    s0.putInt(t, jOffset, s0.getInt(t2, jOffset));
                    setFieldPresent(t, i);
                }
                break;
            case TYPE_UINT32_VALUE:
                if (isFieldPresent(t2, i)) {
                    s0.putInt(t, jOffset, s0.getInt(t2, jOffset));
                    setFieldPresent(t, i);
                }
                break;
            case TYPE_ENUM_VALUE:
                if (isFieldPresent(t2, i)) {
                    s0.putLong(t, jOffset, s0.getLong(t2, jOffset));
                    setFieldPresent(t, i);
                }
                break;
            case TYPE_SFIXED32_VALUE:
                if (isFieldPresent(t2, i)) {
                    s0.putInt(t, jOffset, s0.getInt(t2, jOffset));
                    setFieldPresent(t, i);
                }
                break;
            case TYPE_SFIXED64_VALUE:
                if (isFieldPresent(t2, i)) {
                    s0.putLong(t, jOffset, s0.getLong(t2, jOffset));
                    setFieldPresent(t, i);
                }
                break;
            case TYPE_SINT32_VALUE:
                mergeMessage(t, t2, i);
                break;
            case TYPE_SINT64_VALUE:
            case 19:
            case OFFSET_BITS /* 20 */:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.listFieldSchema.mergeListsAt(t, t2, jOffset);
                break;
            case 50:
                n0.mergeMap(this.mapFieldSchema, t, t2, jOffset);
                break;
            case ONEOF_TYPE_OFFSET /* 51 */:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (isOneofPresent(t2, iNumberAt, i)) {
                    s0.putObject(t, jOffset, s0.getObject(t2, jOffset));
                    setOneofPresent(t, iNumberAt, i);
                }
                break;
            case 60:
                mergeOneofMessage(t, t2, i);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (isOneofPresent(t2, iNumberAt, i)) {
                    s0.putObject(t, jOffset, s0.getObject(t2, jOffset));
                    setOneofPresent(t, iNumberAt, i);
                }
                break;
            case 68:
                mergeOneofMessage(t, t2, i);
                break;
        }
    }

    private Object mutableMessageFieldForMerge(T t, int i) {
        l0 messageFieldSchema = getMessageFieldSchema(i);
        long jOffset = offset(typeAndOffsetAt(i));
        if (!isFieldPresent(t, i)) {
            return messageFieldSchema.newInstance();
        }
        Object object = UNSAFE.getObject(t, jOffset);
        if (isMutable(object)) {
            return object;
        }
        Object objNewInstance = messageFieldSchema.newInstance();
        if (object != null) {
            messageFieldSchema.mergeFrom(objNewInstance, object);
        }
        return objNewInstance;
    }

    private Object mutableOneofMessageFieldForMerge(T t, int i, int i2) {
        l0 messageFieldSchema = getMessageFieldSchema(i2);
        if (!isOneofPresent(t, i, i2)) {
            return messageFieldSchema.newInstance();
        }
        Object object = UNSAFE.getObject(t, offset(typeAndOffsetAt(i2)));
        if (isMutable(object)) {
            return object;
        }
        Object objNewInstance = messageFieldSchema.newInstance();
        if (object != null) {
            messageFieldSchema.mergeFrom(objNewInstance, object);
        }
        return objNewInstance;
    }

    public static <T> a0<T> newSchemaForMessageInfo(StructuralMessageInfo structuralMessageInfo, c0 c0Var, r rVar, q0<?, ?> q0Var, j<?> jVar, u uVar) {
        int fieldNumber;
        int fieldNumber2;
        int[] iArr;
        FieldInfo[] fields = structuralMessageInfo.getFields();
        if (fields.length == 0) {
            fieldNumber = 0;
            fieldNumber2 = 0;
        } else {
            fieldNumber = fields[0].getFieldNumber();
            fieldNumber2 = fields[fields.length - 1].getFieldNumber();
        }
        int length = fields.length;
        int[] iArr2 = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        int i = 0;
        int i2 = 0;
        for (FieldInfo fieldInfo : fields) {
            if (fieldInfo.getType() == FieldType.MAP) {
                i++;
            } else if (fieldInfo.getType().id() >= 18 && fieldInfo.getType().id() <= 49) {
                i2++;
            }
        }
        int[] iArr3 = null;
        if (i > 0) {
            iArr = new int[i];
        } else {
            iArr = null;
        }
        if (i2 > 0) {
            iArr3 = new int[i2];
        }
        int[] checkInitialized = structuralMessageInfo.getCheckInitialized();
        if (checkInitialized == null) {
            checkInitialized = EMPTY_INT_ARRAY;
        }
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i3 < fields.length) {
            FieldInfo fieldInfo2 = fields[i3];
            int fieldNumber3 = fieldInfo2.getFieldNumber();
            storeFieldData(fieldInfo2, iArr2, i4, objArr);
            if (i5 < checkInitialized.length && checkInitialized[i5] == fieldNumber3) {
                checkInitialized[i5] = i4;
                i5++;
            }
            if (fieldInfo2.getType() == FieldType.MAP) {
                iArr[i6] = i4;
                i6++;
            } else {
                if (fieldInfo2.getType().id() >= 18 && fieldInfo2.getType().id() <= 49) {
                    iArr3[i7] = (int) s0.objectFieldOffset(fieldInfo2.getField());
                    i7++;
                }
                i3++;
                i4 += 3;
            }
            i3++;
            i4 += 3;
        }
        if (iArr == null) {
            iArr = EMPTY_INT_ARRAY;
        }
        if (iArr3 == null) {
            iArr3 = EMPTY_INT_ARRAY;
        }
        int[] iArr4 = new int[checkInitialized.length + iArr.length + iArr3.length];
        System.arraycopy(checkInitialized, 0, iArr4, 0, checkInitialized.length);
        System.arraycopy(iArr, 0, iArr4, checkInitialized.length, iArr.length);
        System.arraycopy(iArr3, 0, iArr4, checkInitialized.length + iArr.length, iArr3.length);
        return new a0<>(iArr2, objArr, fieldNumber, fieldNumber2, structuralMessageInfo.getDefaultInstance(), structuralMessageInfo.getSyntax(), true, iArr4, checkInitialized.length, checkInitialized.length + iArr.length, c0Var, rVar, q0Var, jVar, uVar);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0248 */
    /* JADX WARN: Code duplicated, block: B:122:0x024b */
    /* JADX WARN: Code duplicated, block: B:125:0x0262 */
    /* JADX WARN: Code duplicated, block: B:126:0x0265 */
    public static <T> a0<T> newSchemaForRawMessageInfo(j0 j0Var, c0 c0Var, r rVar, q0<?, ?> q0Var, j<?> jVar, u uVar) {
        int i;
        int iCharAt;
        int iCharAt2;
        int i2;
        int i3;
        int[] iArr;
        int i4;
        int i5;
        int i6;
        int i7;
        char cCharAt;
        int i8;
        char cCharAt2;
        int i9;
        char cCharAt3;
        int i10;
        char cCharAt4;
        int i11;
        char cCharAt5;
        int i12;
        char cCharAt6;
        int i13;
        char cCharAt7;
        int i14;
        char cCharAt8;
        int i15;
        int i16;
        boolean z;
        boolean z2;
        int iObjectFieldOffset;
        int i17;
        int i18;
        int iObjectFieldOffset2;
        java.lang.reflect.Field fieldReflectField;
        int i19;
        char cCharAt9;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        Object obj;
        java.lang.reflect.Field fieldReflectField2;
        int i26;
        Object obj2;
        java.lang.reflect.Field fieldReflectField3;
        int i27;
        char cCharAt10;
        int i28;
        char cCharAt11;
        int i29;
        char cCharAt12;
        int i30;
        char cCharAt13;
        String stringInfo = j0Var.getStringInfo();
        int length = stringInfo.length();
        char c = 55296;
        if (stringInfo.charAt(0) >= 55296) {
            int i31 = 1;
            while (true) {
                i = i31 + 1;
                if (stringInfo.charAt(i31) < 55296) {
                    break;
                }
                i31 = i;
            }
        } else {
            i = 1;
        }
        int i32 = i + 1;
        int iCharAt3 = stringInfo.charAt(i);
        if (iCharAt3 >= 55296) {
            int i33 = iCharAt3 & 8191;
            int i34 = 13;
            while (true) {
                i30 = i32 + 1;
                cCharAt13 = stringInfo.charAt(i32);
                if (cCharAt13 < 55296) {
                    break;
                }
                i33 |= (cCharAt13 & 8191) << i34;
                i34 += 13;
                i32 = i30;
            }
            iCharAt3 = i33 | (cCharAt13 << i34);
            i32 = i30;
        }
        if (iCharAt3 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            i5 = 0;
            i6 = 0;
            i2 = 0;
            i4 = 0;
            iArr = EMPTY_INT_ARRAY;
            i3 = 0;
        } else {
            int i35 = i32 + 1;
            int iCharAt4 = stringInfo.charAt(i32);
            if (iCharAt4 >= 55296) {
                int i36 = iCharAt4 & 8191;
                int i37 = 13;
                while (true) {
                    i14 = i35 + 1;
                    cCharAt8 = stringInfo.charAt(i35);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i36 |= (cCharAt8 & 8191) << i37;
                    i37 += 13;
                    i35 = i14;
                }
                iCharAt4 = i36 | (cCharAt8 << i37);
                i35 = i14;
            }
            int i38 = i35 + 1;
            int iCharAt5 = stringInfo.charAt(i35);
            if (iCharAt5 >= 55296) {
                int i39 = iCharAt5 & 8191;
                int i40 = 13;
                while (true) {
                    i13 = i38 + 1;
                    cCharAt7 = stringInfo.charAt(i38);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt7 & 8191) << i40;
                    i40 += 13;
                    i38 = i13;
                }
                iCharAt5 = i39 | (cCharAt7 << i40);
                i38 = i13;
            }
            int i41 = i38 + 1;
            int iCharAt6 = stringInfo.charAt(i38);
            if (iCharAt6 >= 55296) {
                int i42 = iCharAt6 & 8191;
                int i43 = 13;
                while (true) {
                    i12 = i41 + 1;
                    cCharAt6 = stringInfo.charAt(i41);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt6 & 8191) << i43;
                    i43 += 13;
                    i41 = i12;
                }
                iCharAt6 = i42 | (cCharAt6 << i43);
                i41 = i12;
            }
            int i44 = i41 + 1;
            int iCharAt7 = stringInfo.charAt(i41);
            if (iCharAt7 >= 55296) {
                int i45 = iCharAt7 & 8191;
                int i46 = 13;
                while (true) {
                    i11 = i44 + 1;
                    cCharAt5 = stringInfo.charAt(i44);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt5 & 8191) << i46;
                    i46 += 13;
                    i44 = i11;
                }
                iCharAt7 = i45 | (cCharAt5 << i46);
                i44 = i11;
            }
            int i47 = i44 + 1;
            iCharAt = stringInfo.charAt(i44);
            if (iCharAt >= 55296) {
                int i48 = iCharAt & 8191;
                int i49 = 13;
                while (true) {
                    i10 = i47 + 1;
                    cCharAt4 = stringInfo.charAt(i47);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt4 & 8191) << i49;
                    i49 += 13;
                    i47 = i10;
                }
                iCharAt = i48 | (cCharAt4 << i49);
                i47 = i10;
            }
            int i50 = i47 + 1;
            iCharAt2 = stringInfo.charAt(i47);
            if (iCharAt2 >= 55296) {
                int i51 = iCharAt2 & 8191;
                int i52 = 13;
                while (true) {
                    i9 = i50 + 1;
                    cCharAt3 = stringInfo.charAt(i50);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt3 & 8191) << i52;
                    i52 += 13;
                    i50 = i9;
                }
                iCharAt2 = i51 | (cCharAt3 << i52);
                i50 = i9;
            }
            int i53 = i50 + 1;
            int iCharAt8 = stringInfo.charAt(i50);
            if (iCharAt8 >= 55296) {
                int i54 = iCharAt8 & 8191;
                int i55 = 13;
                while (true) {
                    i8 = i53 + 1;
                    cCharAt2 = stringInfo.charAt(i53);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt2 & 8191) << i55;
                    i55 += 13;
                    i53 = i8;
                }
                iCharAt8 = i54 | (cCharAt2 << i55);
                i53 = i8;
            }
            int i56 = i53 + 1;
            int iCharAt9 = stringInfo.charAt(i53);
            if (iCharAt9 >= 55296) {
                int i57 = iCharAt9 & 8191;
                int i58 = 13;
                while (true) {
                    i7 = i56 + 1;
                    cCharAt = stringInfo.charAt(i56);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i57 |= (cCharAt & 8191) << i58;
                    i58 += 13;
                    i56 = i7;
                }
                iCharAt9 = i57 | (cCharAt << i58);
                i56 = i7;
            }
            i2 = (iCharAt4 * 2) + iCharAt5;
            i3 = iCharAt4;
            iArr = new int[iCharAt9 + iCharAt2 + iCharAt8];
            i4 = iCharAt9;
            i32 = i56;
            i5 = iCharAt6;
            i6 = iCharAt7;
        }
        Unsafe unsafe = UNSAFE;
        Object[] objects = j0Var.getObjects();
        Class<?> cls = j0Var.getDefaultInstance().getClass();
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt * 2];
        int i59 = i4 + iCharAt2;
        int i60 = i4;
        int i61 = i59;
        int i62 = 0;
        int i63 = 0;
        while (i32 < length) {
            int i64 = i32 + 1;
            int iCharAt10 = stringInfo.charAt(i32);
            if (iCharAt10 >= c) {
                int i65 = iCharAt10 & 8191;
                int i66 = i64;
                int i67 = 13;
                while (true) {
                    i29 = i66 + 1;
                    cCharAt12 = stringInfo.charAt(i66);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i65 |= (cCharAt12 & 8191) << i67;
                    i67 += 13;
                    i66 = i29;
                }
                iCharAt10 = i65 | (cCharAt12 << i67);
                i15 = i29;
            } else {
                i15 = i64;
            }
            int i68 = i15 + 1;
            int iCharAt11 = stringInfo.charAt(i15);
            if (iCharAt11 >= c) {
                int i69 = iCharAt11 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i28 = i70 + 1;
                    cCharAt11 = stringInfo.charAt(i70);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i69 |= (cCharAt11 & 8191) << i71;
                    i71 += 13;
                    i70 = i28;
                }
                iCharAt11 = i69 | (cCharAt11 << i71);
                i16 = i28;
            } else {
                i16 = i68;
            }
            int i72 = iCharAt11 & 255;
            int i73 = length;
            if ((iCharAt11 & CHECK_INITIALIZED_BIT) != 0) {
                iArr[i62] = i63;
                i62++;
            }
            int i74 = i62;
            if (i72 >= 51) {
                int i75 = i16 + 1;
                int iCharAt12 = stringInfo.charAt(i16);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i76 = iCharAt12 & 8191;
                    int i77 = 13;
                    while (true) {
                        i27 = i75 + 1;
                        cCharAt10 = stringInfo.charAt(i75);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i76 |= (cCharAt10 & 8191) << i77;
                        i77 += 13;
                        i75 = i27;
                        c2 = 55296;
                    }
                    iCharAt12 = i76 | (cCharAt10 << i77);
                    i75 = i27;
                }
                int i78 = i72 - 51;
                int i79 = i75;
                if (i78 != 9 && i78 != 17) {
                    if (i78 == 12 && (j0Var.getSyntax().equals(ProtoSyntax.PROTO2) || (iCharAt11 & LEGACY_ENUM_IS_CLOSED_BIT) != 0)) {
                        i24 = i2 + 1;
                        objArr[((i63 / 3) * 2) + 1] = objects[i2];
                    }
                    i25 = iCharAt12 * 2;
                    obj = objects[i25];
                    if (obj instanceof java.lang.reflect.Field) {
                        fieldReflectField2 = (java.lang.reflect.Field) obj;
                    } else {
                        fieldReflectField2 = reflectField(cls, (String) obj);
                        objects[i25] = fieldReflectField2;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldReflectField2);
                    i26 = i25 + 1;
                    obj2 = objects[i26];
                    if (obj2 instanceof java.lang.reflect.Field) {
                        fieldReflectField3 = (java.lang.reflect.Field) obj2;
                    } else {
                        fieldReflectField3 = reflectField(cls, (String) obj2);
                        objects[i26] = fieldReflectField3;
                    }
                    stringInfo = stringInfo;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldReflectField3);
                    i17 = i79;
                    i18 = 0;
                } else {
                    i24 = i2 + 1;
                    objArr[((i63 / 3) * 2) + 1] = objects[i2];
                }
                i2 = i24;
                i25 = iCharAt12 * 2;
                obj = objects[i25];
                if (obj instanceof java.lang.reflect.Field) {
                    fieldReflectField2 = (java.lang.reflect.Field) obj;
                } else {
                    fieldReflectField2 = reflectField(cls, (String) obj);
                    objects[i25] = fieldReflectField2;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldReflectField2);
                i26 = i25 + 1;
                obj2 = objects[i26];
                if (obj2 instanceof java.lang.reflect.Field) {
                    fieldReflectField3 = (java.lang.reflect.Field) obj2;
                } else {
                    fieldReflectField3 = reflectField(cls, (String) obj2);
                    objects[i26] = fieldReflectField3;
                }
                stringInfo = stringInfo;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldReflectField3);
                i17 = i79;
                i18 = 0;
            } else {
                int i80 = i2 + 1;
                java.lang.reflect.Field fieldReflectField4 = reflectField(cls, (String) objects[i2]);
                if (i72 != 9 && i72 != 17) {
                    if (i72 != 27 && i72 != 49) {
                        if (i72 != 12 && i72 != 30 && i72 != 44) {
                            if (i72 == 50) {
                                int i81 = i60 + 1;
                                iArr[i60] = i63;
                                int i82 = (i63 / 3) * 2;
                                int i83 = i80 + 1;
                                objArr[i82] = objects[i80];
                                if ((iCharAt11 & LEGACY_ENUM_IS_CLOSED_BIT) != 0) {
                                    i80 = i83 + 1;
                                    objArr[i82 + 1] = objects[i83];
                                    i60 = i81;
                                } else {
                                    i60 = i81;
                                    i80 = i83;
                                }
                            }
                        } else if (j0Var.getSyntax() == ProtoSyntax.PROTO2 || (iCharAt11 & LEGACY_ENUM_IS_CLOSED_BIT) != 0) {
                            z = true;
                            i20 = i80 + 1;
                            objArr[((i63 / 3) * 2) + 1] = objects[i80];
                        }
                        z = true;
                    } else {
                        z = true;
                        i20 = i80 + 1;
                        objArr[((i63 / 3) * 2) + 1] = objects[i80];
                    }
                    i80 = i20;
                } else {
                    z = true;
                    objArr[((i63 / 3) * 2) + 1] = fieldReflectField4.getType();
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldReflectField4);
                if ((iCharAt11 & HAS_HAS_BIT) != 0) {
                    z2 = z;
                } else {
                    z2 = false;
                }
                if (z2 && i72 <= 17) {
                    i17 = i16 + 1;
                    int iCharAt13 = stringInfo.charAt(i16);
                    if (iCharAt13 >= 55296) {
                        int i84 = iCharAt13 & 8191;
                        int i85 = 13;
                        while (true) {
                            i19 = i17 + 1;
                            cCharAt9 = stringInfo.charAt(i17);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i84 |= (cCharAt9 & 8191) << i85;
                            i85 += 13;
                            i17 = i19;
                        }
                        iCharAt13 = i84 | (cCharAt9 << i85);
                        i17 = i19;
                    }
                    int i86 = (i3 * 2) + (iCharAt13 / 32);
                    Object obj3 = objects[i86];
                    if (obj3 instanceof java.lang.reflect.Field) {
                        fieldReflectField = (java.lang.reflect.Field) obj3;
                    } else {
                        fieldReflectField = reflectField(cls, (String) obj3);
                        objects[i86] = fieldReflectField;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldReflectField);
                    i18 = iCharAt13 % 32;
                } else {
                    iObjectFieldOffset = 1048575;
                    i17 = i16;
                    i18 = 0;
                }
                if (i72 >= 18 && i72 <= 49) {
                    iArr[i61] = iObjectFieldOffset3;
                    i61++;
                }
                iObjectFieldOffset2 = iObjectFieldOffset3;
                i2 = i80;
            }
            int i87 = i63 + 1;
            iArr2[i63] = iCharAt10;
            int i88 = i87 + 1;
            int i89 = i3;
            if ((iCharAt11 & UTF8_CHECK_BIT) != 0) {
                i21 = ENFORCE_UTF8_MASK;
            } else {
                i21 = 0;
            }
            Unsafe unsafe2 = unsafe;
            if ((iCharAt11 & 256) != 0) {
                i22 = REQUIRED_MASK;
            } else {
                i22 = 0;
            }
            int i90 = i21 | i22;
            if ((iCharAt11 & LEGACY_ENUM_IS_CLOSED_BIT) != 0) {
                i23 = LEGACY_ENUM_IS_CLOSED_MASK;
            } else {
                i23 = 0;
            }
            iArr2[i87] = iObjectFieldOffset2 | (i72 << OFFSET_BITS) | i90 | i23;
            int i91 = i88 + 1;
            iArr2[i88] = iObjectFieldOffset | (i18 << OFFSET_BITS);
            i32 = i17;
            i3 = i89;
            unsafe = unsafe2;
            i62 = i74;
            stringInfo = stringInfo;
            i5 = i5;
            c = 55296;
            i63 = i91;
            length = i73;
        }
        return new a0<>(iArr2, objArr, i5, i6, j0Var.getDefaultInstance(), j0Var.getSyntax(), false, iArr, i4, i59, c0Var, rVar, q0Var, jVar, uVar);
    }

    private static <T> boolean oneofBooleanAt(T t, long j) {
        return ((Boolean) s0.getObject(t, j)).booleanValue();
    }

    private static <T> double oneofDoubleAt(T t, long j) {
        return ((Double) s0.getObject(t, j)).doubleValue();
    }

    private static <T> float oneofFloatAt(T t, long j) {
        return ((Float) s0.getObject(t, j)).floatValue();
    }

    private static <T> int oneofIntAt(T t, long j) {
        return ((Integer) s0.getObject(t, j)).intValue();
    }

    private static <T> long oneofLongAt(T t, long j) {
        return ((Long) s0.getObject(t, j)).longValue();
    }

    private int positionForFieldNumber(int i, int i2) {
        if (i < this.minFieldNumber || i > this.maxFieldNumber) {
            return -1;
        }
        return slowPositionForFieldNumber(i, i2);
    }

    private <E> void readMessageList(Object obj, int i, k0 k0Var, l0<E> l0Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        k0Var.readMessageList(this.listFieldSchema.mutableListAt(obj, offset(i)), l0Var, extensionRegistryLite);
    }

    private void readString(Object obj, int i, k0 k0Var) throws IOException {
        if (isEnforceUtf8(i)) {
            s0.putObject(obj, offset(i), k0Var.readStringRequireUtf8());
        } else if (this.lite) {
            s0.putObject(obj, offset(i), k0Var.readString());
        } else {
            s0.putObject(obj, offset(i), k0Var.readBytes());
        }
    }

    private void readStringList(Object obj, int i, k0 k0Var) throws IOException {
        if (isEnforceUtf8(i)) {
            k0Var.readStringListRequireUtf8(this.listFieldSchema.mutableListAt(obj, offset(i)));
        } else {
            k0Var.readStringList(this.listFieldSchema.mutableListAt(obj, offset(i)));
        }
    }

    private static java.lang.reflect.Field reflectField(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            java.lang.reflect.Field[] declaredFields = cls.getDeclaredFields();
            for (java.lang.reflect.Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private void setFieldPresent(T t, int i) {
        int iPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i);
        long j = 1048575 & iPresenceMaskAndOffsetAt;
        if (j == 1048575) {
            return;
        }
        s0.putInt(t, j, (1 << (iPresenceMaskAndOffsetAt >>> OFFSET_BITS)) | s0.getInt(t, j));
    }

    private void setOneofPresent(T t, int i, int i2) {
        s0.putInt(t, presenceMaskAndOffsetAt(i2) & 1048575, i);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007a */
    /* JADX WARN: Code duplicated, block: B:22:0x007d */
    /* JADX WARN: Code duplicated, block: B:25:0x0084 */
    /* JADX WARN: Code duplicated, block: B:28:0x009e */
    /* JADX WARN: Code duplicated, block: B:30:0x00aa */
    /* JADX WARN: Code duplicated, block: B:31:0x00af */
    /* JADX WARN: Code duplicated, block: B:33:0x00b5 */
    /* JADX WARN: Code duplicated, block: B:34:0x00be */
    /* JADX WARN: Code duplicated, block: B:35:0x00c0 */
    /* JADX WARN: Code duplicated, block: B:36:0x00c9 */
    /* JADX WARN: Code duplicated, block: B:38:0x00cf */
    /* JADX WARN: Code duplicated, block: B:41:? */
    /* JADX WARN: Code duplicated, block: B:44:? */
    private static void storeFieldData(FieldInfo fieldInfo, int[] iArr, int i, Object[] objArr) {
        int iObjectFieldOffset;
        int iId;
        long jObjectFieldOffset;
        int iObjectFieldOffset2;
        int iNumberOfTrailingZeros;
        int i2;
        Class messageFieldClass;
        int i3;
        f0 oneof = fieldInfo.getOneof();
        int i4 = 0;
        if (oneof != null) {
            iId = fieldInfo.getType().id() + 51;
            iObjectFieldOffset = (int) s0.objectFieldOffset(oneof.getValueField());
            jObjectFieldOffset = s0.objectFieldOffset(oneof.getCaseField());
        } else {
            FieldType type = fieldInfo.getType();
            iObjectFieldOffset = (int) s0.objectFieldOffset(fieldInfo.getField());
            iId = type.id();
            if (!type.isList() && !type.isMap()) {
                java.lang.reflect.Field presenceField = fieldInfo.getPresenceField();
                if (presenceField == null) {
                    iObjectFieldOffset2 = 1048575;
                } else {
                    iObjectFieldOffset2 = (int) s0.objectFieldOffset(presenceField);
                }
                iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(fieldInfo.getPresenceMask());
            } else if (fieldInfo.getCachedSizeField() == null) {
                iObjectFieldOffset2 = 0;
                iNumberOfTrailingZeros = 0;
            } else {
                jObjectFieldOffset = s0.objectFieldOffset(fieldInfo.getCachedSizeField());
            }
            iArr[i] = fieldInfo.getFieldNumber();
            int i5 = i + 1;
            if (fieldInfo.isEnforceUtf8()) {
                i2 = ENFORCE_UTF8_MASK;
            } else {
                i2 = 0;
            }
            if (fieldInfo.isRequired()) {
                i4 = REQUIRED_MASK;
            }
            iArr[i5] = i4 | i2 | (iId << OFFSET_BITS) | iObjectFieldOffset;
            iArr[i + 2] = iObjectFieldOffset2 | (iNumberOfTrailingZeros << OFFSET_BITS);
            messageFieldClass = fieldInfo.getMessageFieldClass();
            if (fieldInfo.getMapDefaultEntry() != null) {
                i3 = (i / 3) * 2;
                objArr[i3] = fieldInfo.getMapDefaultEntry();
                if (messageFieldClass != null) {
                    objArr[i3 + 1] = messageFieldClass;
                    return;
                } else {
                    if (fieldInfo.getEnumVerifier() != null) {
                        objArr[i3 + 1] = fieldInfo.getEnumVerifier();
                        return;
                    }
                    return;
                }
            }
            if (messageFieldClass != null) {
                objArr[((i / 3) * 2) + 1] = messageFieldClass;
            } else if (fieldInfo.getEnumVerifier() != null) {
                objArr[((i / 3) * 2) + 1] = fieldInfo.getEnumVerifier();
            }
        }
        iObjectFieldOffset2 = (int) jObjectFieldOffset;
        iNumberOfTrailingZeros = 0;
        iArr[i] = fieldInfo.getFieldNumber();
        int i6 = i + 1;
        if (fieldInfo.isEnforceUtf8()) {
            i2 = ENFORCE_UTF8_MASK;
        } else {
            i2 = 0;
        }
        if (fieldInfo.isRequired()) {
            i4 = REQUIRED_MASK;
        }
        iArr[i6] = i4 | i2 | (iId << OFFSET_BITS) | iObjectFieldOffset;
        iArr[i + 2] = iObjectFieldOffset2 | (iNumberOfTrailingZeros << OFFSET_BITS);
        messageFieldClass = fieldInfo.getMessageFieldClass();
        if (fieldInfo.getMapDefaultEntry() != null) {
            i3 = (i / 3) * 2;
            objArr[i3] = fieldInfo.getMapDefaultEntry();
            if (messageFieldClass != null) {
                objArr[i3 + 1] = messageFieldClass;
                return;
            } else {
                if (fieldInfo.getEnumVerifier() != null) {
                    objArr[i3 + 1] = fieldInfo.getEnumVerifier();
                    return;
                }
                return;
            }
        }
        if (messageFieldClass != null) {
            objArr[((i / 3) * 2) + 1] = messageFieldClass;
        } else if (fieldInfo.getEnumVerifier() != null) {
            objArr[((i / 3) * 2) + 1] = fieldInfo.getEnumVerifier();
        }
    }

    private <UT, UB> void writeUnknownInMessageTo(q0<UT, UB> q0Var, T t, Writer writer) throws IOException {
        q0Var.writeTo(q0Var.getFromMessage(t), writer);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0069 */
    /* JADX WARN: Code duplicated, block: B:27:0x006f */
    /* JADX WARN: Code duplicated, block: B:40:0x007c */
    /* JADX WARN: Multi-variable type inference failed */
    public void makeImmutable(T t) {
        if (!isMutable(t)) {
            return;
        }
        if (t instanceof GeneratedMessageLite) {
            GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) t;
            generatedMessageLite.clearMemoizedSerializedSize();
            generatedMessageLite.clearMemoizedHashCode();
            generatedMessageLite.markImmutable();
        }
        int length = this.buffer.length;
        for (int i = 0; i < length; i += 3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i);
            long jOffset = offset(iTypeAndOffsetAt);
            int iType = type(iTypeAndOffsetAt);
            if (iType != 9) {
                if (iType == 60 || iType == 68) {
                    if (isOneofPresent(t, numberAt(i), i)) {
                        getMessageFieldSchema(i).makeImmutable(UNSAFE.getObject(t, jOffset));
                    }
                } else {
                    switch (iType) {
                        case TYPE_SINT32_VALUE:
                            if (isFieldPresent(t, i)) {
                                getMessageFieldSchema(i).makeImmutable(UNSAFE.getObject(t, jOffset));
                            }
                            break;
                        case TYPE_SINT64_VALUE:
                        case 19:
                        case OFFSET_BITS /* 20 */:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                            this.listFieldSchema.makeImmutableListAt(t, jOffset);
                            break;
                        case 50:
                            Unsafe unsafe = UNSAFE;
                            Object object = unsafe.getObject(t, jOffset);
                            if (object != null) {
                                unsafe.putObject(t, jOffset, this.mapFieldSchema.toImmutable(object));
                            }
                            break;
                    }
                }
            } else if (isFieldPresent(t, i)) {
                getMessageFieldSchema(i).makeImmutable(UNSAFE.getObject(t, jOffset));
            }
        }
        this.unknownFieldSchema.makeImmutable(t);
        if (this.hasExtensions) {
            this.extensionSchema.makeImmutable(t);
        }
    }

    public void writeTo(T t, Writer writer) throws IOException {
        if (writer.fieldOrder() == Writer.FieldOrder.DESCENDING) {
            writeFieldsInDescendingOrder(t, writer);
        } else {
            writeFieldsInAscendingOrder(t, writer);
        }
    }

    public void mergeFrom(T t, k0 k0Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        extensionRegistryLite.getClass();
        checkMutable(t);
        mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, t, k0Var, extensionRegistryLite);
    }

    private boolean equals(T t, T t2, int i) {
        int iTypeAndOffsetAt = typeAndOffsetAt(i);
        long jOffset = offset(iTypeAndOffsetAt);
        switch (type(iTypeAndOffsetAt)) {
            case 0:
                return arePresentForEquals(t, t2, i) && Double.doubleToLongBits(s0.getDouble(t, jOffset)) == Double.doubleToLongBits(s0.getDouble(t2, jOffset));
            case 1:
                return arePresentForEquals(t, t2, i) && Float.floatToIntBits(s0.getFloat(t, jOffset)) == Float.floatToIntBits(s0.getFloat(t2, jOffset));
            case 2:
                return arePresentForEquals(t, t2, i) && s0.getLong(t, jOffset) == s0.getLong(t2, jOffset);
            case 3:
                return arePresentForEquals(t, t2, i) && s0.getLong(t, jOffset) == s0.getLong(t2, jOffset);
            case 4:
                return arePresentForEquals(t, t2, i) && s0.getInt(t, jOffset) == s0.getInt(t2, jOffset);
            case 5:
                return arePresentForEquals(t, t2, i) && s0.getLong(t, jOffset) == s0.getLong(t2, jOffset);
            case 6:
                return arePresentForEquals(t, t2, i) && s0.getInt(t, jOffset) == s0.getInt(t2, jOffset);
            case 7:
                return arePresentForEquals(t, t2, i) && s0.getBoolean(t, jOffset) == s0.getBoolean(t2, jOffset);
            case 8:
                return arePresentForEquals(t, t2, i) && n0.safeEquals(s0.getObject(t, jOffset), s0.getObject(t2, jOffset));
            case 9:
                return arePresentForEquals(t, t2, i) && n0.safeEquals(s0.getObject(t, jOffset), s0.getObject(t2, jOffset));
            case 10:
                return arePresentForEquals(t, t2, i) && n0.safeEquals(s0.getObject(t, jOffset), s0.getObject(t2, jOffset));
            case 11:
                return arePresentForEquals(t, t2, i) && s0.getInt(t, jOffset) == s0.getInt(t2, jOffset);
            case TYPE_BYTES_VALUE:
                return arePresentForEquals(t, t2, i) && s0.getInt(t, jOffset) == s0.getInt(t2, jOffset);
            case TYPE_UINT32_VALUE:
                return arePresentForEquals(t, t2, i) && s0.getInt(t, jOffset) == s0.getInt(t2, jOffset);
            case TYPE_ENUM_VALUE:
                return arePresentForEquals(t, t2, i) && s0.getLong(t, jOffset) == s0.getLong(t2, jOffset);
            case TYPE_SFIXED32_VALUE:
                return arePresentForEquals(t, t2, i) && s0.getInt(t, jOffset) == s0.getInt(t2, jOffset);
            case TYPE_SFIXED64_VALUE:
                return arePresentForEquals(t, t2, i) && s0.getLong(t, jOffset) == s0.getLong(t2, jOffset);
            case TYPE_SINT32_VALUE:
                return arePresentForEquals(t, t2, i) && n0.safeEquals(s0.getObject(t, jOffset), s0.getObject(t2, jOffset));
            case TYPE_SINT64_VALUE:
            case 19:
            case OFFSET_BITS /* 20 */:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                return n0.safeEquals(s0.getObject(t, jOffset), s0.getObject(t2, jOffset));
            case 50:
                return n0.safeEquals(s0.getObject(t, jOffset), s0.getObject(t2, jOffset));
            case ONEOF_TYPE_OFFSET /* 51 */:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                return isOneofCaseEqual(t, t2, i) && n0.safeEquals(s0.getObject(t, jOffset), s0.getObject(t2, jOffset));
            default:
                return true;
        }
    }

    public void mergeFrom(T t, byte[] bArr, int i, int i2, c.b bVar) throws IOException {
        parseMessage(t, bArr, i, i2, 0, bVar);
    }

    private static boolean isInitialized(Object obj, int i, l0 l0Var) {
        return l0Var.isInitialized(s0.getObject(obj, offset(i)));
    }
}
