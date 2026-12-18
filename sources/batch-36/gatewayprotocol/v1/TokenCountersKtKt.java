package gatewayprotocol.v1;

import com.google.protobuf.GeneratedMessageLite;
import ih.s;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: TokenCountersKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class TokenCountersKtKt {
    /* JADX INFO: renamed from: -initializetokenCounters, reason: not valid java name */
    public static final HeaderBiddingTokenOuterClass.TokenCounters m5initializetokenCounters(l<? super TokenCountersKt.Dsl, s> lVar) {
        p.g(lVar, "block");
        TokenCountersKt.Dsl.Companion companion = TokenCountersKt.Dsl.Companion;
        HeaderBiddingTokenOuterClass.TokenCounters.Builder builderNewBuilder = HeaderBiddingTokenOuterClass.TokenCounters.newBuilder();
        p.f(builderNewBuilder, "newBuilder()");
        TokenCountersKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final HeaderBiddingTokenOuterClass.TokenCounters copy(HeaderBiddingTokenOuterClass.TokenCounters tokenCounters, l<? super TokenCountersKt.Dsl, s> lVar) {
        p.g(tokenCounters, "<this>");
        p.g(lVar, "block");
        TokenCountersKt.Dsl.Companion companion = TokenCountersKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = tokenCounters.toBuilder();
        p.f(builder, "this.toBuilder()");
        TokenCountersKt.Dsl dsl_create = companion._create((HeaderBiddingTokenOuterClass.TokenCounters.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
