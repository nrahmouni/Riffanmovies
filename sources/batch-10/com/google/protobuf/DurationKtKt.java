package com.google.protobuf;

/* JADX INFO: compiled from: DurationKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class DurationKtKt {
    /* JADX INFO: renamed from: -initializeduration, reason: not valid java name */
    public static final Duration m11initializeduration(vh.l<? super DurationKt.Dsl, ih.s> lVar) {
        wh.p.g(lVar, "block");
        DurationKt.Dsl.Companion companion = DurationKt.Dsl.Companion;
        Duration.Builder builderNewBuilder = Duration.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder()");
        DurationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final Duration copy(Duration duration, vh.l<? super DurationKt.Dsl, ih.s> lVar) {
        wh.p.g(duration, "<this>");
        wh.p.g(lVar, "block");
        DurationKt.Dsl.Companion companion = DurationKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = duration.toBuilder();
        wh.p.f(builder, "this.toBuilder()");
        DurationKt.Dsl dsl_create = companion._create((Duration.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
