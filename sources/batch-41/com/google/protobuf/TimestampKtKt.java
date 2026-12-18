package com.google.protobuf;

/* JADX INFO: compiled from: TimestampKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class TimestampKtKt {
    /* JADX INFO: renamed from: -initializetimestamp, reason: not valid java name */
    public static final Timestamp m23initializetimestamp(vh.l<? super TimestampKt.Dsl, ih.s> lVar) {
        wh.p.g(lVar, "block");
        TimestampKt.Dsl.Companion companion = TimestampKt.Dsl.Companion;
        Timestamp.Builder builderNewBuilder = Timestamp.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder()");
        TimestampKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final Timestamp copy(Timestamp timestamp, vh.l<? super TimestampKt.Dsl, ih.s> lVar) {
        wh.p.g(timestamp, "<this>");
        wh.p.g(lVar, "block");
        TimestampKt.Dsl.Companion companion = TimestampKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = timestamp.toBuilder();
        wh.p.f(builder, "this.toBuilder()");
        TimestampKt.Dsl dsl_create = companion._create((Timestamp.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
