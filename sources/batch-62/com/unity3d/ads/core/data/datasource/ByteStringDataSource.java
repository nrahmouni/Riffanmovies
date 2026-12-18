package com.unity3d.ads.core.data.datasource;

import com.google.protobuf.ByteString;
import com.unity3d.ads.datastore.ByteStringStoreOuterClass;
import ih.s;
import mh.c;

/* JADX INFO: compiled from: ByteStringDataSource.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface ByteStringDataSource {
    Object get(c<? super ByteStringStoreOuterClass.ByteStringStore> cVar);

    Object set(ByteString byteString, c<? super s> cVar);
}
