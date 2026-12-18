package com.google.protobuf;

/* JADX INFO: compiled from: FloatValueKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class FloatValueKtKt {
    /* JADX INFO: renamed from: -initializefloatValue, reason: not valid java name */
    public static final FloatValue m39initializefloatValue(vh.l<? super FloatValueKt.Dsl, ih.s> lVar) {
        wh.p.g(lVar, "block");
        FloatValueKt.Dsl.Companion companion = FloatValueKt.Dsl.Companion;
        FloatValue.Builder builderNewBuilder = FloatValue.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder()");
        FloatValueKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final FloatValue copy(FloatValue floatValue, vh.l<? super FloatValueKt.Dsl, ih.s> lVar) {
        wh.p.g(floatValue, "<this>");
        wh.p.g(lVar, "block");
        FloatValueKt.Dsl.Companion companion = FloatValueKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = floatValue.toBuilder();
        wh.p.f(builder, "this.toBuilder()");
        FloatValueKt.Dsl dsl_create = companion._create((FloatValue.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
