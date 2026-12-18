package com.unity3d.ads.core.data.model;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.Serializer;
import com.google.protobuf.InvalidProtocolBufferException;
import com.unity3d.ads.datastore.UniversalRequestStoreOuterClass;
import ih.s;
import java.io.InputStream;
import java.io.OutputStream;
import mh.c;
import wh.p;

/* JADX INFO: compiled from: UniversalRequestStoreSerializer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class UniversalRequestStoreSerializer implements Serializer<UniversalRequestStoreOuterClass.UniversalRequestStore> {
    private final UniversalRequestStoreOuterClass.UniversalRequestStore defaultValue;

    public /* bridge */ /* synthetic */ Object writeTo(Object obj, OutputStream outputStream, c cVar) {
        return writeTo((UniversalRequestStoreOuterClass.UniversalRequestStore) obj, outputStream, (c<? super s>) cVar);
    }

    /* JADX INFO: renamed from: getDefaultValue, reason: from bridge method before code generation */
    public UniversalRequestStoreOuterClass.UniversalRequestStore m2getDefaultValue() {
        return this.defaultValue;
    }

    public Object writeTo(UniversalRequestStoreOuterClass.UniversalRequestStore universalRequestStore, OutputStream outputStream, c<? super s> cVar) {
        universalRequestStore.writeTo(outputStream);
        return s.a;
    }

    public UniversalRequestStoreSerializer() {
        UniversalRequestStoreOuterClass.UniversalRequestStore defaultInstance = UniversalRequestStoreOuterClass.UniversalRequestStore.getDefaultInstance();
        p.f(defaultInstance, "getDefaultInstance()");
        this.defaultValue = defaultInstance;
    }

    public Object readFrom(InputStream inputStream, c<? super UniversalRequestStoreOuterClass.UniversalRequestStore> cVar) throws CorruptionException {
        try {
            UniversalRequestStoreOuterClass.UniversalRequestStore from = UniversalRequestStoreOuterClass.UniversalRequestStore.parseFrom(inputStream);
            p.f(from, "parseFrom(input)");
            return from;
        } catch (InvalidProtocolBufferException e2) {
            throw new CorruptionException("Cannot read proto.", e2);
        }
    }
}
