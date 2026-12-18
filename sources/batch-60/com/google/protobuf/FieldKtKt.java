package com.google.protobuf;

/* JADX INFO: compiled from: FieldKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class FieldKtKt {
    /* JADX INFO: renamed from: -initializefield, reason: not valid java name */
    public static final Field m40initializefield(vh.l<? super FieldKt.Dsl, ih.s> lVar) {
        wh.p.g(lVar, "block");
        FieldKt.Dsl.Companion companion = FieldKt.Dsl.Companion;
        Field.Builder builderNewBuilder = Field.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder()");
        FieldKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final Field copy(Field field, vh.l<? super FieldKt.Dsl, ih.s> lVar) {
        wh.p.g(field, "<this>");
        wh.p.g(lVar, "block");
        FieldKt.Dsl.Companion companion = FieldKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = field.toBuilder();
        wh.p.f(builder, "this.toBuilder()");
        FieldKt.Dsl dsl_create = companion._create((Field.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
