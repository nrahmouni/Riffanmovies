package com.google.protobuf;

/* JADX INFO: compiled from: FieldMaskKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class FieldMaskKtKt {
    /* JADX INFO: renamed from: -initializefieldMask, reason: not valid java name */
    public static final FieldMask m23initializefieldMask(vh.l<? super FieldMaskKt.Dsl, ih.s> lVar) {
        wh.p.g(lVar, "block");
        FieldMaskKt.Dsl.Companion companion = FieldMaskKt.Dsl.Companion;
        FieldMask.Builder builderNewBuilder = FieldMask.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder()");
        FieldMaskKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final FieldMask copy(FieldMask fieldMask, vh.l<? super FieldMaskKt.Dsl, ih.s> lVar) {
        wh.p.g(fieldMask, "<this>");
        wh.p.g(lVar, "block");
        FieldMaskKt.Dsl.Companion companion = FieldMaskKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = fieldMask.toBuilder();
        wh.p.f(builder, "this.toBuilder()");
        FieldMaskKt.Dsl dsl_create = companion._create((FieldMask.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
