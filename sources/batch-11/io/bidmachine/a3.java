package io.bidmachine;

import io.bidmachine.protobuf.RequestTokenPayload;
import io.bidmachine.protobuf.sdk.Device;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class a3 implements Executable {
    public final /* synthetic */ RequestTokenPayload.Builder a;

    public /* synthetic */ a3(RequestTokenPayload.Builder builder) {
        this.a = builder;
    }

    public final void execute(Object obj) {
        this.a.setDeviceData((Device.Builder) obj);
    }
}
