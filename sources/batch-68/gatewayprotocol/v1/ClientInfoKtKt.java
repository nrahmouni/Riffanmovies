package gatewayprotocol.v1;

import com.google.protobuf.GeneratedMessageLite;
import ih.s;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: ClientInfoKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class ClientInfoKtKt {
    /* JADX INFO: renamed from: -initializeclientInfo, reason: not valid java name */
    public static final ClientInfoOuterClass.ClientInfo m27initializeclientInfo(l<? super ClientInfoKt.Dsl, s> lVar) {
        p.g(lVar, "block");
        ClientInfoKt.Dsl.Companion companion = ClientInfoKt.Dsl.Companion;
        ClientInfoOuterClass.ClientInfo.Builder builderNewBuilder = ClientInfoOuterClass.ClientInfo.newBuilder();
        p.f(builderNewBuilder, "newBuilder()");
        ClientInfoKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final ClientInfoOuterClass.ClientInfo copy(ClientInfoOuterClass.ClientInfo clientInfo, l<? super ClientInfoKt.Dsl, s> lVar) {
        p.g(clientInfo, "<this>");
        p.g(lVar, "block");
        ClientInfoKt.Dsl.Companion companion = ClientInfoKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = clientInfo.toBuilder();
        p.f(builder, "this.toBuilder()");
        ClientInfoKt.Dsl dsl_create = companion._create((ClientInfoOuterClass.ClientInfo.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
