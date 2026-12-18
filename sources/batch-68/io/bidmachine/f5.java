package io.bidmachine;

import io.bidmachine.protobuf.sdk.Session;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class f5 implements Executable {
    public final /* synthetic */ Session.Builder a;

    public /* synthetic */ f5(Session.Builder builder) {
        this.a = builder;
    }

    public final void execute(Object obj) {
        this.a.setContext((Session.Context.Builder) obj);
    }
}
