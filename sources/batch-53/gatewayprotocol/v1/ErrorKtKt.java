package gatewayprotocol.v1;

import com.google.protobuf.GeneratedMessageLite;
import ih.s;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: ErrorKt.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ErrorKtKt {
    /* JADX INFO: renamed from: -initializeerror, reason: not valid java name */
    public static final ErrorOuterClass.Error m17initializeerror(l<? super ErrorKt.Dsl, s> lVar) {
        p.g(lVar, "block");
        ErrorKt.Dsl.Companion companion = ErrorKt.Dsl.Companion;
        ErrorOuterClass.Error.Builder builderNewBuilder = ErrorOuterClass.Error.newBuilder();
        p.f(builderNewBuilder, "newBuilder()");
        ErrorKt.Dsl dsl_create = companion._create(builderNewBuilder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final ErrorOuterClass.Error copy(ErrorOuterClass.Error error, l<? super ErrorKt.Dsl, s> lVar) {
        p.g(error, "<this>");
        p.g(lVar, "block");
        ErrorKt.Dsl.Companion companion = ErrorKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = error.toBuilder();
        p.f(builder, "this.toBuilder()");
        ErrorKt.Dsl dsl_create = companion._create((ErrorOuterClass.Error.Builder) builder);
        lVar.invoke(dsl_create);
        return dsl_create._build();
    }
}
