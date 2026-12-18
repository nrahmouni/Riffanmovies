package com.google.protobuf;

/* JADX INFO: compiled from: BytesValueKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class BytesValueKtKt {
    /* JADX INFO: renamed from: -initializebytesValue, reason: not valid java name */
    public static final BytesValue m39initializebytesValue(vh.l<? super BytesValueKt.Dsl, ih.s> lVar) {
        wh.p.g(lVar, "block");
        BytesValueKt.Dsl.Companion companion = BytesValueKt.Dsl.Companion;
        BytesValue.Builder builderNewBuilder = BytesValue.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder()");
        BytesValueKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final BytesValue copy(BytesValue bytesValue, vh.l<? super BytesValueKt.Dsl, ih.s> lVar) {
        wh.p.g(bytesValue, "<this>");
        wh.p.g(lVar, "block");
        BytesValueKt.Dsl.Companion companion = BytesValueKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = bytesValue.toBuilder();
        wh.p.f(builder, "this.toBuilder()");
        BytesValueKt.Dsl dsl_create = companion._create((BytesValue.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
