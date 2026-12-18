package com.google.protobuf;

/* JADX INFO: compiled from: EnumValueKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class EnumValueKtKt {
    /* JADX INFO: renamed from: -initializeenumValue, reason: not valid java name */
    public static final EnumValue m38initializeenumValue(vh.l<? super EnumValueKt.Dsl, ih.s> lVar) {
        wh.p.g(lVar, "block");
        EnumValueKt.Dsl.Companion companion = EnumValueKt.Dsl.Companion;
        EnumValue.Builder builderNewBuilder = EnumValue.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder()");
        EnumValueKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final EnumValue copy(EnumValue enumValue, vh.l<? super EnumValueKt.Dsl, ih.s> lVar) {
        wh.p.g(enumValue, "<this>");
        wh.p.g(lVar, "block");
        EnumValueKt.Dsl.Companion companion = EnumValueKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = enumValue.toBuilder();
        wh.p.f(builder, "this.toBuilder()");
        EnumValueKt.Dsl dsl_create = companion._create((EnumValue.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
