package com.google.protobuf;

/* JADX INFO: compiled from: StructKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class StructKtKt {
    /* JADX INFO: renamed from: -initializestruct, reason: not valid java name */
    public static final Struct m8initializestruct(vh.l<? super StructKt.Dsl, ih.s> lVar) {
        wh.p.g(lVar, "block");
        StructKt.Dsl.Companion companion = StructKt.Dsl.Companion;
        Struct.Builder builderNewBuilder = Struct.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder()");
        StructKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final Struct copy(Struct struct, vh.l<? super StructKt.Dsl, ih.s> lVar) {
        wh.p.g(struct, "<this>");
        wh.p.g(lVar, "block");
        StructKt.Dsl.Companion companion = StructKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = struct.toBuilder();
        wh.p.f(builder, "this.toBuilder()");
        StructKt.Dsl dsl_create = companion._create((Struct.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
