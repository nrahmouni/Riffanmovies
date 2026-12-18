package io.bidmachine;

import io.bidmachine.protobuf.sdk.Device;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class d3 implements Executable {
    public final /* synthetic */ Device.Builder a;

    public /* synthetic */ d3(Device.Builder builder) {
        this.a = builder;
    }

    public final void execute(Object obj) {
        this.a.setDnd(((Boolean) obj).booleanValue());
    }
}
