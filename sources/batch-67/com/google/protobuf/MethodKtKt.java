package com.google.protobuf;

/* JADX INFO: compiled from: MethodKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class MethodKtKt {
    /* JADX INFO: renamed from: -initializemethod, reason: not valid java name */
    public static final Method m11initializemethod(vh.l<? super MethodKt.Dsl, ih.s> lVar) {
        wh.p.g(lVar, "block");
        MethodKt.Dsl.Companion companion = MethodKt.Dsl.Companion;
        Method.Builder builderNewBuilder = Method.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder()");
        MethodKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final Method copy(Method method, vh.l<? super MethodKt.Dsl, ih.s> lVar) {
        wh.p.g(method, "<this>");
        wh.p.g(lVar, "block");
        MethodKt.Dsl.Companion companion = MethodKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = method.toBuilder();
        wh.p.f(builder, "this.toBuilder()");
        MethodKt.Dsl dsl_create = companion._create((Method.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
