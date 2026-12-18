package io.bidmachine;

import io.bidmachine.protobuf.sdk.App;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class t5 implements Executable {
    public final /* synthetic */ App.Builder a;

    public /* synthetic */ t5(App.Builder builder) {
        this.a = builder;
    }

    public final void execute(Object obj) {
        TargetingParams.a(this.a, (String[]) obj);
    }
}
