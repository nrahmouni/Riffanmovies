package com.unity3d.ads.core.data.model;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.Serializer;
import com.google.protobuf.InvalidProtocolBufferException;
import com.unity3d.ads.datastore.ByteStringStoreOuterClass;
import ih.s;
import java.io.InputStream;
import java.io.OutputStream;
import mh.c;
import wh.p;

/* JADX INFO: compiled from: ByteStringSerializer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ByteStringSerializer implements Serializer<ByteStringStoreOuterClass.ByteStringStore> {
    private final ByteStringStoreOuterClass.ByteStringStore defaultValue;

    public /* bridge */ /* synthetic */ Object writeTo(Object obj, OutputStream outputStream, c cVar) {
        return writeTo((ByteStringStoreOuterClass.ByteStringStore) obj, outputStream, (c<? super s>) cVar);
    }

    /* JADX INFO: renamed from: getDefaultValue, reason: from bridge method before code generation */
    public ByteStringStoreOuterClass.ByteStringStore m1getDefaultValue() {
        return this.defaultValue;
    }

    public Object writeTo(ByteStringStoreOuterClass.ByteStringStore byteStringStore, OutputStream outputStream, c<? super s> cVar) {
        byteStringStore.writeTo(outputStream);
        return s.a;
    }

    public ByteStringSerializer() {
        ByteStringStoreOuterClass.ByteStringStore defaultInstance = ByteStringStoreOuterClass.ByteStringStore.getDefaultInstance();
        p.f(defaultInstance, "getDefaultInstance()");
        this.defaultValue = defaultInstance;
    }

    public Object readFrom(InputStream inputStream, c<? super ByteStringStoreOuterClass.ByteStringStore> cVar) throws CorruptionException {
        try {
            ByteStringStoreOuterClass.ByteStringStore from = ByteStringStoreOuterClass.ByteStringStore.parseFrom(inputStream);
            p.f(from, "parseFrom(input)");
            return from;
        } catch (InvalidProtocolBufferException e2) {
            throw new CorruptionException("Cannot read proto.", e2);
        }
    }
}
