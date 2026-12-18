package com.fyber.inneractive.sdk.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class a0 extends b {
    private static Map<Object, a0> defaultInstanceMap = new ConcurrentHashMap();
    public o1 unknownFields = o1.f;
    public int memoizedSerializedSize = -1;

    public static a0 a(a0 a0Var) throws o0 {
        if (a0Var == null || a0Var.isInitialized()) {
            return a0Var;
        }
        n1 n1VarNewUninitializedMessageException = a0Var.newUninitializedMessageException();
        n1VarNewUninitializedMessageException.getClass();
        throw new o0(n1VarNewUninitializedMessageException.getMessage());
    }

    public static h0 mutableCopy(h0 h0Var) {
        b0 b0Var = (b0) h0Var;
        int i = b0Var.c;
        return b0Var.b(i == 0 ? 10 : i * 2);
    }

    public static <T extends a0> T parseDelimitedFrom(T t, InputStream inputStream) throws o0 {
        return (T) a(a(t, inputStream, H.a()));
    }

    public static <T extends a0> T parseFrom(T t, InputStream inputStream) throws o0 {
        w uVar;
        if (inputStream == null) {
            byte[] bArr = m0.b;
            int length = bArr.length;
            t tVar = new t(bArr, 0, length, false);
            try {
                tVar.d(length);
                uVar = tVar;
            } catch (o0 e) {
                throw new IllegalArgumentException(e);
            }
        } else {
            uVar = new u(inputStream);
        }
        return (T) a(parsePartialFrom(t, uVar, H.a()));
    }

    public static <T extends a0> T parsePartialFrom(T t, w wVar, H h) throws o0 {
        T t2 = (T) t.dynamicMethod(Z.NEW_MUTABLE_INSTANCE);
        try {
            Q0 q0 = Q0.c;
            q0.getClass();
            U0 u0A = q0.a(t2.getClass());
            x xVar = wVar.d;
            if (xVar == null) {
                xVar = new x(wVar);
            }
            u0A.a(t2, xVar, h);
            u0A.c(t2);
            return t2;
        } catch (IOException e) {
            if (e.getCause() instanceof o0) {
                throw ((o0) e.getCause());
            }
            throw new o0(e.getMessage());
        } catch (RuntimeException e2) {
            if (e2.getCause() instanceof o0) {
                throw ((o0) e2.getCause());
            }
            throw e2;
        }
    }

    public final <MessageType extends a0, BuilderType extends U> BuilderType createBuilder() {
        return (BuilderType) dynamicMethod(Z.NEW_BUILDER);
    }

    public Object dynamicMethod(Z z, Object obj) {
        return dynamicMethod(z, obj, null);
    }

    public abstract Object dynamicMethod(Z z, Object obj, Object obj2);

    public final boolean isInitialized() {
        return isInitialized(this, true);
    }

    public static c0 emptyBooleanList() {
        return j.d;
    }

    public static d0 emptyDoubleList() {
        return D.d;
    }

    public static g0 emptyFloatList() {
        return Q.d;
    }

    public static h0 emptyIntList() {
        return b0.d;
    }

    public static k0 emptyLongList() {
        return v0.d;
    }

    public static <E> l0 emptyProtobufList() {
        return R0.d;
    }

    public static <T extends a0> T getDefaultInstance(Class<T> cls) {
        a0 a0Var = defaultInstanceMap.get(cls);
        if (a0Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                a0Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (a0Var == null) {
            try {
                a0Var = (T) ((a0) y1.a.allocateInstance(cls)).getDefaultInstanceForType();
                if (a0Var == null) {
                    throw new IllegalStateException();
                }
                defaultInstanceMap.put(cls, a0Var);
            } catch (Throwable th) {
                throw new IllegalStateException(th);
            }
        }
        return (T) a0Var;
    }

    public static final <T extends a0> boolean isInitialized(T t, boolean z) {
        byte bByteValue = ((Byte) t.dynamicMethod(Z.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        Q0 q0 = Q0.c;
        q0.getClass();
        boolean zA = q0.a(t.getClass()).a(t);
        if (z) {
            t.dynamicMethod(Z.SET_MEMOIZED_IS_INITIALIZED, zA ? t : null);
        }
        return zA;
    }

    public static Object newMessageInfo(E0 e0, String str, Object[] objArr) {
        return new S0(e0, str, objArr);
    }

    public static <ContainingType extends E0, Type> Y newSingularGeneratedExtension(ContainingType containingtype, Type type, E0 e0, f0 f0Var, int i, K1 k1, Class cls) {
        return new Y(containingtype, type, e0, new X(f0Var, i, k1, false, false));
    }

    public static <T extends a0> void registerDefaultInstance(Class<T> cls, T t) {
        defaultInstanceMap.put(cls, t);
    }

    public Object buildMessageInfo() throws Exception {
        return dynamicMethod(Z.BUILD_MESSAGE_INFO);
    }

    public final <MessageType extends a0, BuilderType extends U> BuilderType createBuilder(MessageType messagetype) {
        BuilderType buildertype = (BuilderType) createBuilder();
        buildertype.c();
        U.a(((U) buildertype).b, messagetype);
        return buildertype;
    }

    public Object dynamicMethod(Z z) {
        return dynamicMethod(z, null, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Q0 q0 = Q0.c;
        q0.getClass();
        return q0.a(getClass()).b(this, (a0) obj);
    }

    public final a0 getDefaultInstanceForType() {
        return (a0) dynamicMethod(Z.GET_DEFAULT_INSTANCE);
    }

    public int getMemoizedSerializedSize() {
        return this.memoizedSerializedSize;
    }

    public final N0 getParserForType() {
        return (N0) dynamicMethod(Z.GET_PARSER);
    }

    public int getSerializedSize() {
        if (this.memoizedSerializedSize == -1) {
            Q0 q0 = Q0.c;
            q0.getClass();
            this.memoizedSerializedSize = q0.a(getClass()).b(this);
        }
        return this.memoizedSerializedSize;
    }

    public int hashCode() {
        int i = ((b) this).memoizedHashCode;
        if (i != 0) {
            return i;
        }
        Q0 q0 = Q0.c;
        q0.getClass();
        int iD = q0.a(getClass()).d(this);
        ((b) this).memoizedHashCode = iD;
        return iD;
    }

    public void makeImmutable() {
        Q0 q0 = Q0.c;
        q0.getClass();
        q0.a(getClass()).c(this);
    }

    public void mergeLengthDelimitedField(int i, s sVar) {
        if (this.unknownFields == o1.f) {
            this.unknownFields = new o1();
        }
        o1 o1Var = this.unknownFields;
        if (!o1Var.e) {
            throw new UnsupportedOperationException();
        }
        if (i == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        o1Var.a((i << 3) | 2, sVar);
    }

    public final void mergeUnknownFields(o1 o1Var) {
        this.unknownFields = o1.a(this.unknownFields, o1Var);
    }

    public void mergeVarintField(int i, int i2) {
        if (this.unknownFields == o1.f) {
            this.unknownFields = new o1();
        }
        o1 o1Var = this.unknownFields;
        if (!o1Var.e) {
            throw new UnsupportedOperationException();
        }
        if (i == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        o1Var.a(i << 3, Long.valueOf(i2));
    }

    public final U newBuilderForType() {
        return (U) dynamicMethod(Z.NEW_BUILDER);
    }

    public boolean parseUnknownField(int i, w wVar) throws IOException {
        if ((i & 7) == 4) {
            return false;
        }
        if (this.unknownFields == o1.f) {
            this.unknownFields = new o1();
        }
        return this.unknownFields.a(i, wVar);
    }

    public void setMemoizedSerializedSize(int i) {
        this.memoizedSerializedSize = i;
    }

    public final U toBuilder() {
        U u = (U) dynamicMethod(Z.NEW_BUILDER);
        u.c();
        U.a(u.b, this);
        return u;
    }

    public void writeTo(B b) throws IOException {
        Q0 q0 = Q0.c;
        q0.getClass();
        U0 u0A = q0.a(getClass());
        C c = b.a;
        if (c == null) {
            c = new C(b);
        }
        u0A.a(this, c);
    }

    public static Y access$000(E e) {
        e.getClass();
        return (Y) e;
    }

    public static Method getMethodOrDie(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException("Generated message class \"" + cls.getName() + "\" missing method \"" + str + "\".", e);
        }
    }

    public static Object invokeOrDie(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static <ContainingType extends E0, Type> Y newRepeatedGeneratedExtension(ContainingType containingtype, E0 e0, f0 f0Var, int i, K1 k1, boolean z, Class cls) {
        return new Y(containingtype, Collections.emptyList(), e0, new X(f0Var, i, k1, true, z));
    }

    public String toString() {
        String string = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        G0.a(this, sb, 0);
        return sb.toString();
    }

    public static k0 mutableCopy(k0 k0Var) {
        v0 v0Var = (v0) k0Var;
        int i = v0Var.c;
        return v0Var.d(i == 0 ? 10 : i * 2);
    }

    public static <T extends a0> T parseDelimitedFrom(T t, InputStream inputStream, H h) throws o0 {
        return (T) a(a(t, inputStream, h));
    }

    public static a0 a(a0 a0Var, InputStream inputStream, H h) throws o0 {
        try {
            int i = inputStream.read();
            if (i == -1) {
                return null;
            }
            if ((i & 128) != 0) {
                i &= 127;
                int i2 = 7;
                while (i2 < 32) {
                    int i3 = inputStream.read();
                    if (i3 == -1) {
                        throw new o0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    }
                    i |= (i3 & 127) << i2;
                    if ((i3 & 128) != 0) {
                        i2 += 7;
                    }
                }
                while (i2 < 64) {
                    int i5 = inputStream.read();
                    if (i5 == -1) {
                        throw new o0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    }
                    if ((i5 & 128) != 0) {
                        i2 += 7;
                    }
                }
                throw new o0("CodedInputStream encountered a malformed varint.");
            }
            u uVar = new u(new a(inputStream, i));
            a0 partialFrom = parsePartialFrom(a0Var, uVar, h);
            uVar.a(0);
            return partialFrom;
        } catch (IOException e) {
            throw new o0(e.getMessage());
        }
    }

    public static g0 mutableCopy(g0 g0Var) {
        Q q = (Q) g0Var;
        int i = q.c;
        return q.c(i == 0 ? 10 : i * 2);
    }

    public static d0 mutableCopy(d0 d0Var) {
        D d = (D) d0Var;
        int i = d.c;
        return d.c(i == 0 ? 10 : i * 2);
    }

    public static <T extends a0> T parseFrom(T t, InputStream inputStream, H h) throws o0 {
        w uVar;
        if (inputStream == null) {
            byte[] bArr = m0.b;
            int length = bArr.length;
            t tVar = new t(bArr, 0, length, false);
            try {
                tVar.d(length);
                uVar = tVar;
            } catch (o0 e) {
                throw new IllegalArgumentException(e);
            }
        } else {
            uVar = new u(inputStream);
        }
        return (T) a(parsePartialFrom(t, uVar, h));
    }

    public static c0 mutableCopy(c0 c0Var) {
        j jVar = (j) c0Var;
        int i = jVar.c;
        return jVar.c(i == 0 ? 10 : i * 2);
    }

    public static <T extends a0> T parsePartialFrom(T t, byte[] bArr, int i, int i2, H h) throws o0 {
        T t2 = (T) t.dynamicMethod(Z.NEW_MUTABLE_INSTANCE);
        try {
            Q0 q0 = Q0.c;
            q0.getClass();
            U0 u0A = q0.a(t2.getClass());
            u0A.a(t2, bArr, i, i + i2, new f(h));
            u0A.c(t2);
            if (((b) t2).memoizedHashCode == 0) {
                return t2;
            }
            throw new RuntimeException();
        } catch (IOException e) {
            if (e.getCause() instanceof o0) {
                throw ((o0) e.getCause());
            }
            throw new o0(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw new o0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public static <E> l0 mutableCopy(l0 l0Var) {
        int size = l0Var.size();
        return l0Var.b(size == 0 ? 10 : size * 2);
    }

    public static <T extends a0> T parseFrom(T t, ByteBuffer byteBuffer, H h) throws o0 {
        t tVar;
        w vVar;
        if (byteBuffer.hasArray()) {
            byte[] bArrArray = byteBuffer.array();
            int iPosition = byteBuffer.position() + byteBuffer.arrayOffset();
            int iRemaining = byteBuffer.remaining();
            tVar = new t(bArrArray, iPosition, iRemaining, false);
            try {
                tVar.d(iRemaining);
                vVar = tVar;
            } catch (o0 e) {
                throw new IllegalArgumentException(e);
            }
        } else if (byteBuffer.isDirect() && y1.d) {
            vVar = new v(byteBuffer, false);
        } else {
            int iRemaining2 = byteBuffer.remaining();
            byte[] bArr = new byte[iRemaining2];
            byteBuffer.duplicate().get(bArr);
            t tVar2 = new t(bArr, 0, iRemaining2, true);
            try {
                tVar2.d(iRemaining2);
                tVar = tVar2;
                vVar = tVar;
            } catch (o0 e2) {
                throw new IllegalArgumentException(e2);
            }
        }
        return (T) a(parseFrom(t, vVar, h));
    }

    public static <T extends a0> T parsePartialFrom(T t, w wVar) throws o0 {
        return (T) parsePartialFrom(t, wVar, H.a());
    }

    public static <T extends a0> T parseFrom(T t, ByteBuffer byteBuffer) throws o0 {
        return (T) parseFrom(t, byteBuffer, H.a());
    }

    public static <T extends a0> T parseFrom(T t, s sVar) throws o0 {
        return (T) a(parseFrom(t, sVar, H.a()));
    }

    public static <T extends a0> T parseFrom(T t, s sVar, H h) throws o0 {
        w wVarD = sVar.d();
        a0 partialFrom = parsePartialFrom(t, wVarD, h);
        wVarD.a(0);
        return (T) a(partialFrom);
    }

    public static <T extends a0> T parseFrom(T t, byte[] bArr) throws o0 {
        return (T) a(parsePartialFrom(t, bArr, 0, bArr.length, H.a()));
    }

    public static <T extends a0> T parseFrom(T t, byte[] bArr, H h) throws o0 {
        return (T) a(parsePartialFrom(t, bArr, 0, bArr.length, h));
    }

    public static <T extends a0> T parseFrom(T t, w wVar) throws o0 {
        return (T) parseFrom(t, wVar, H.a());
    }

    public static <T extends a0> T parseFrom(T t, w wVar, H h) throws o0 {
        return (T) a(parsePartialFrom(t, wVar, h));
    }
}
