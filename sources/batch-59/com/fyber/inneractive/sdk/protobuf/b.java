package com.fyber.inneractive.sdk.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class b implements E0 {
    public int memoizedHashCode = 0;

    @Deprecated
    public static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
        U.a(iterable, (List) collection);
    }

    public abstract int getMemoizedSerializedSize();

    public abstract void setMemoizedSerializedSize(int i);

    public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
        U.a(iterable, list);
    }

    public n1 newUninitializedMessageException() {
        return new n1();
    }

    public static void checkByteStringIsUtf8(AbstractC0001s abstractC0001s) throws IllegalArgumentException {
        if (abstractC0001s.c()) {
        } else {
            throw new IllegalArgumentException("Byte string is not UTF-8.");
        }
    }

    public int getSerializedSize(U0 u0) {
        int memoizedSerializedSize = getMemoizedSerializedSize();
        if (memoizedSerializedSize == -1) {
            int iB = u0.b(this);
            setMemoizedSerializedSize(iB);
            return iB;
        }
        return memoizedSerializedSize;
    }

    public byte[] toByteArray() {
        try {
            int serializedSize = getSerializedSize();
            byte[] bArr = new byte[serializedSize];
            Logger logger = B.b;
            C0006y c0006y = new C0006y(serializedSize, bArr);
            writeTo(c0006y);
            if (c0006y.a() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
        }
    }

    public AbstractC0001s toByteString() {
        try {
            int serializedSize = getSerializedSize();
            q qVar = AbstractC0001s.b;
            byte[] bArr = new byte[serializedSize];
            Logger logger = B.b;
            C0006y c0006y = new C0006y(serializedSize, bArr);
            writeTo(c0006y);
            if (c0006y.a() == 0) {
                return new q(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e);
        }
    }

    public void writeDelimitedTo(OutputStream outputStream) throws IOException {
        int serializedSize = getSerializedSize();
        int iC = B.c(serializedSize) + serializedSize;
        if (iC > 4096) {
            iC = 4096;
        }
        A a = new A(outputStream, iC);
        a.j(5);
        a.i(serializedSize);
        writeTo(a);
        if (a.f > 0) {
            a.a();
        }
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        int serializedSize = getSerializedSize();
        Logger logger = B.b;
        if (serializedSize > 4096) {
            serializedSize = 4096;
        }
        A a = new A(outputStream, serializedSize);
        writeTo(a);
        if (a.f > 0) {
            a.a();
        }
    }
}
