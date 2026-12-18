package com.unity3d.ads.datastore;

import com.google.protobuf.GeneratedMessageLite;
import ih.s;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: UniversalRequestStoreKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class UniversalRequestStoreKtKt {
    /* JADX INFO: renamed from: -initializeuniversalRequestStore, reason: not valid java name */
    public static final UniversalRequestStoreOuterClass.UniversalRequestStore m9initializeuniversalRequestStore(l<? super UniversalRequestStoreKt.Dsl, s> lVar) {
        p.g(lVar, "block");
        UniversalRequestStoreKt.Dsl.Companion companion = UniversalRequestStoreKt.Dsl.Companion;
        UniversalRequestStoreOuterClass.UniversalRequestStore.Builder builderNewBuilder = UniversalRequestStoreOuterClass.UniversalRequestStore.newBuilder();
        p.f(builderNewBuilder, "newBuilder()");
        UniversalRequestStoreKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final UniversalRequestStoreOuterClass.UniversalRequestStore copy(UniversalRequestStoreOuterClass.UniversalRequestStore universalRequestStore, l<? super UniversalRequestStoreKt.Dsl, s> lVar) {
        p.g(universalRequestStore, "<this>");
        p.g(lVar, "block");
        UniversalRequestStoreKt.Dsl.Companion companion = UniversalRequestStoreKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = universalRequestStore.toBuilder();
        p.f(builder, "this.toBuilder()");
        UniversalRequestStoreKt.Dsl dsl_create = companion._create((UniversalRequestStoreOuterClass.UniversalRequestStore.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
