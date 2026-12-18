package com.google.protobuf;

/* JADX INFO: compiled from: OptionKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class OptionKtKt {
    /* JADX INFO: renamed from: -initializeoption, reason: not valid java name */
    public static final Option m11initializeoption(vh.l<? super OptionKt.Dsl, ih.s> lVar) {
        wh.p.g(lVar, "block");
        OptionKt.Dsl.Companion companion = OptionKt.Dsl.Companion;
        Option.Builder builderNewBuilder = Option.newBuilder();
        wh.p.f(builderNewBuilder, "newBuilder()");
        OptionKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final Option copy(Option option, vh.l<? super OptionKt.Dsl, ih.s> lVar) {
        wh.p.g(option, "<this>");
        wh.p.g(lVar, "block");
        OptionKt.Dsl.Companion companion = OptionKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = option.toBuilder();
        wh.p.f(builder, "this.toBuilder()");
        OptionKt.Dsl dsl_create = companion._create((Option.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final Any getValueOrNull(OptionOrBuilder optionOrBuilder) {
        wh.p.g(optionOrBuilder, "<this>");
        if (optionOrBuilder.hasValue()) {
            return optionOrBuilder.getValue();
        }
        return null;
    }
}
