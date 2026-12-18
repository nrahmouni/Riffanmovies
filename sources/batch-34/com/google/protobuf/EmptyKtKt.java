package com.google.protobuf;

/* JADX INFO: compiled from: EmptyKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class EmptyKtKt {
    /* JADX INFO: renamed from: -initializeempty, reason: not valid java name */
    public static final Empty m9initializeempty(vh.l<? super EmptyKt.Dsl, ih.s> lVar) {
        wh.p.g(lVar, "block");
        EmptyKt.Dsl.Companion companion = EmptyKt.Dsl.Companion;
        Empty.Builder builderNewBuilder = Empty.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder()");
        EmptyKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final Empty copy(Empty empty, vh.l<? super EmptyKt.Dsl, ih.s> lVar) {
        wh.p.g(empty, "<this>");
        wh.p.g(lVar, "block");
        EmptyKt.Dsl.Companion companion = EmptyKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = empty.toBuilder();
        wh.p.f(builder, "this.toBuilder()");
        EmptyKt.Dsl dsl_create = companion._create((Empty.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
