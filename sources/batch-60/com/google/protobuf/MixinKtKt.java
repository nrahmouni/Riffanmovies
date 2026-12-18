package com.google.protobuf;

/* JADX INFO: compiled from: MixinKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class MixinKtKt {
    /* JADX INFO: renamed from: -initializemixin, reason: not valid java name */
    public static final Mixin m43initializemixin(vh.l<? super MixinKt.Dsl, ih.s> lVar) {
        wh.p.g(lVar, "block");
        MixinKt.Dsl.Companion companion = MixinKt.Dsl.Companion;
        Mixin.Builder builderNewBuilder = Mixin.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder()");
        MixinKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final Mixin copy(Mixin mixin, vh.l<? super MixinKt.Dsl, ih.s> lVar) {
        wh.p.g(mixin, "<this>");
        wh.p.g(lVar, "block");
        MixinKt.Dsl.Companion companion = MixinKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = mixin.toBuilder();
        wh.p.f(builder, "this.toBuilder()");
        MixinKt.Dsl dsl_create = companion._create((Mixin.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
