package gatewayprotocol.v1;

import com.google.protobuf.GeneratedMessageLite;
import ih.s;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: SessionCountersKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class SessionCountersKtKt {
    /* JADX INFO: renamed from: -initializesessionCounters, reason: not valid java name */
    public static final SessionCountersOuterClass.SessionCounters m21initializesessionCounters(l<? super SessionCountersKt.Dsl, s> lVar) {
        p.g(lVar, "block");
        SessionCountersKt.Dsl.Companion companion = SessionCountersKt.Dsl.Companion;
        SessionCountersOuterClass.SessionCounters.Builder builderNewBuilder = SessionCountersOuterClass.SessionCounters.newBuilder();
        p.f(builderNewBuilder, "newBuilder()");
        SessionCountersKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final SessionCountersOuterClass.SessionCounters copy(SessionCountersOuterClass.SessionCounters sessionCounters, l<? super SessionCountersKt.Dsl, s> lVar) {
        p.g(sessionCounters, "<this>");
        p.g(lVar, "block");
        SessionCountersKt.Dsl.Companion companion = SessionCountersKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = sessionCounters.toBuilder();
        p.f(builder, "this.toBuilder()");
        SessionCountersKt.Dsl dsl_create = companion._create((SessionCountersOuterClass.SessionCounters.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
