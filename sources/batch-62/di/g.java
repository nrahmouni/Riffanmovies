package di;

/* JADX INFO: compiled from: KFunction.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface g<R> extends b<R>, ih.e<R> {
    @Override // di.b
    /* synthetic */ R call(Object... objArr);

    boolean isExternal();

    boolean isInfix();

    boolean isInline();

    boolean isOperator();

    @Override // di.b
    boolean isSuspend();
}
