package com.google.protobuf;

/* JADX INFO: compiled from: StringValueKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class StringValueKtKt {
    /* JADX INFO: renamed from: -initializestringValue, reason: not valid java name */
    public static final StringValue m44initializestringValue(vh.l<? super StringValueKt.Dsl, ih.s> lVar) {
        wh.p.g(lVar, "block");
        StringValueKt.Dsl.Companion companion = StringValueKt.Dsl.Companion;
        StringValue.Builder builderNewBuilder = StringValue.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder()");
        StringValueKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final StringValue copy(StringValue stringValue, vh.l<? super StringValueKt.Dsl, ih.s> lVar) {
        wh.p.g(stringValue, "<this>");
        wh.p.g(lVar, "block");
        StringValueKt.Dsl.Companion companion = StringValueKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = stringValue.toBuilder();
        wh.p.f(builder, "this.toBuilder()");
        StringValueKt.Dsl dsl_create = companion._create((StringValue.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
