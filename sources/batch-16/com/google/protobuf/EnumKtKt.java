package com.google.protobuf;

/* JADX INFO: compiled from: EnumKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class EnumKtKt {
    /* JADX INFO: renamed from: -initializeenum, reason: not valid java name */
    public static final Enum m22initializeenum(vh.l<? super EnumKt.Dsl, ih.s> lVar) {
        wh.p.g(lVar, "block");
        EnumKt.Dsl.Companion companion = EnumKt.Dsl.Companion;
        Enum.Builder builderNewBuilder = Enum.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder()");
        EnumKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final Enum copy(Enum r2, vh.l<? super EnumKt.Dsl, ih.s> lVar) {
        wh.p.g(r2, "<this>");
        wh.p.g(lVar, "block");
        EnumKt.Dsl.Companion companion = EnumKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = r2.toBuilder();
        wh.p.f(builder, "this.toBuilder()");
        EnumKt.Dsl dsl_create = companion._create((Enum.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final SourceContext getSourceContextOrNull(EnumOrBuilder enumOrBuilder) {
        wh.p.g(enumOrBuilder, "<this>");
        if (enumOrBuilder.hasSourceContext()) {
            return enumOrBuilder.getSourceContext();
        }
        return null;
    }
}
