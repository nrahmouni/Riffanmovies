package com.google.protobuf;

/* JADX INFO: compiled from: DoubleValueKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class DoubleValueKtKt {
    /* JADX INFO: renamed from: -initializedoubleValue, reason: not valid java name */
    public static final DoubleValue m8initializedoubleValue(vh.l<? super DoubleValueKt.Dsl, ih.s> lVar) {
        wh.p.g(lVar, "block");
        DoubleValueKt.Dsl.Companion companion = DoubleValueKt.Dsl.Companion;
        DoubleValue.Builder builderNewBuilder = DoubleValue.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder()");
        DoubleValueKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final DoubleValue copy(DoubleValue doubleValue, vh.l<? super DoubleValueKt.Dsl, ih.s> lVar) {
        wh.p.g(doubleValue, "<this>");
        wh.p.g(lVar, "block");
        DoubleValueKt.Dsl.Companion companion = DoubleValueKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = doubleValue.toBuilder();
        wh.p.f(builder, "this.toBuilder()");
        DoubleValueKt.Dsl dsl_create = companion._create((DoubleValue.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
