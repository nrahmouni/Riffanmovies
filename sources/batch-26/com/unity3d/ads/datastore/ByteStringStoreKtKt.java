package com.unity3d.ads.datastore;

import com.google.protobuf.GeneratedMessageLite;
import ih.s;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: ByteStringStoreKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ByteStringStoreKtKt {
    /* JADX INFO: renamed from: -initializebyteStringStore, reason: not valid java name */
    public static final ByteStringStoreOuterClass.ByteStringStore m16initializebyteStringStore(l<? super ByteStringStoreKt.Dsl, s> lVar) {
        p.g(lVar, "block");
        ByteStringStoreKt.Dsl.Companion companion = ByteStringStoreKt.Dsl.Companion;
        ByteStringStoreOuterClass.ByteStringStore.Builder builderNewBuilder = ByteStringStoreOuterClass.ByteStringStore.newBuilder();
        p.f(builderNewBuilder, "newBuilder()");
        ByteStringStoreKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final ByteStringStoreOuterClass.ByteStringStore copy(ByteStringStoreOuterClass.ByteStringStore byteStringStore, l<? super ByteStringStoreKt.Dsl, s> lVar) {
        p.g(byteStringStore, "<this>");
        p.g(lVar, "block");
        ByteStringStoreKt.Dsl.Companion companion = ByteStringStoreKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = byteStringStore.toBuilder();
        p.f(builder, "this.toBuilder()");
        ByteStringStoreKt.Dsl dsl_create = companion._create((ByteStringStoreOuterClass.ByteStringStore.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
