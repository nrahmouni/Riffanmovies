package com.google.protobuf;

/* JADX INFO: compiled from: TypeKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class TypeKtKt {
    /* JADX INFO: renamed from: -initializetype, reason: not valid java name */
    public static final Type m45initializetype(vh.l<? super TypeKt.Dsl, ih.s> lVar) {
        wh.p.g(lVar, "block");
        TypeKt.Dsl.Companion companion = TypeKt.Dsl.Companion;
        Type.Builder builderNewBuilder = Type.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder()");
        TypeKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final Type copy(Type type, vh.l<? super TypeKt.Dsl, ih.s> lVar) {
        wh.p.g(type, "<this>");
        wh.p.g(lVar, "block");
        TypeKt.Dsl.Companion companion = TypeKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = type.toBuilder();
        wh.p.f(builder, "this.toBuilder()");
        TypeKt.Dsl dsl_create = companion._create((Type.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final SourceContext getSourceContextOrNull(TypeOrBuilder typeOrBuilder) {
        wh.p.g(typeOrBuilder, "<this>");
        if (typeOrBuilder.hasSourceContext()) {
            return typeOrBuilder.getSourceContext();
        }
        return null;
    }
}
