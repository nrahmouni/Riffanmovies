package nd;

import io.bidmachine.CustomParams;
import io.bidmachine.Executable;
import io.bidmachine.displays.PlacementBuilder;
import io.bidmachine.protobuf.sdk.Placement;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class l implements Executable {
    public final /* synthetic */ Placement.Builder a;

    public /* synthetic */ l(Placement.Builder builder) {
        this.a = builder;
    }

    public final void execute(Object obj) {
        PlacementBuilder.a(this.a, (CustomParams) obj);
    }
}
