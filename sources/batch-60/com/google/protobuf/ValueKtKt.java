package com.google.protobuf;

/* JADX INFO: compiled from: ValueKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class ValueKtKt {
    /* JADX INFO: renamed from: -initializevalue, reason: not valid java name */
    public static final Value m47initializevalue(vh.l<? super ValueKt.Dsl, ih.s> lVar) {
        wh.p.g(lVar, "block");
        ValueKt.Dsl.Companion companion = ValueKt.Dsl.Companion;
        Value.Builder builderNewBuilder = Value.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder()");
        ValueKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final Value copy(Value value, vh.l<? super ValueKt.Dsl, ih.s> lVar) {
        wh.p.g(value, "<this>");
        wh.p.g(lVar, "block");
        ValueKt.Dsl.Companion companion = ValueKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = value.toBuilder();
        wh.p.f(builder, "this.toBuilder()");
        ValueKt.Dsl dsl_create = companion._create((Value.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final ListValue getListValueOrNull(ValueOrBuilder valueOrBuilder) {
        wh.p.g(valueOrBuilder, "<this>");
        if (valueOrBuilder.hasListValue()) {
            return valueOrBuilder.getListValue();
        }
        return null;
    }

    public static final Struct getStructValueOrNull(ValueOrBuilder valueOrBuilder) {
        wh.p.g(valueOrBuilder, "<this>");
        if (valueOrBuilder.hasStructValue()) {
            return valueOrBuilder.getStructValue();
        }
        return null;
    }
}
