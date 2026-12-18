package ag;

import io.bidmachine.rendering.internal.n;
import io.bidmachine.rendering.utils.UiUtils;
import io.bidmachine.util.Executable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class a implements n {
    public final /* synthetic */ Executable a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14b;

    public /* synthetic */ a(Executable executable, Object obj) {
        this.a = executable;
        this.f14b = obj;
    }

    public final void onRun() {
        UiUtils.b(this.a, this.f14b);
    }
}
