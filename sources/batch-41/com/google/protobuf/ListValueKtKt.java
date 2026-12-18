package com.google.protobuf;

/* JADX INFO: compiled from: ListValueKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ListValueKtKt {
    /* JADX INFO: renamed from: -initializelistValue, reason: not valid java name */
    public static final ListValue m22initializelistValue(vh.l<? super ListValueKt.Dsl, ih.s> lVar) {
        wh.p.g(lVar, "block");
        ListValueKt.Dsl.Companion companion = ListValueKt.Dsl.Companion;
        ListValue.Builder builderNewBuilder = ListValue.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder()");
        ListValueKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final ListValue copy(ListValue listValue, vh.l<? super ListValueKt.Dsl, ih.s> lVar) {
        wh.p.g(listValue, "<this>");
        wh.p.g(lVar, "block");
        ListValueKt.Dsl.Companion companion = ListValueKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = listValue.toBuilder();
        wh.p.f(builder, "this.toBuilder()");
        ListValueKt.Dsl dsl_create = companion._create((ListValue.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
