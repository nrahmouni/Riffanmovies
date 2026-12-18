package wf;

import io.bidmachine.rendering.model.Error;
import io.bidmachine.util.Executable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class l implements Executable {
    public final /* synthetic */ io.bidmachine.rendering.internal.controller.b a;
    public final /* synthetic */ io.bidmachine.rendering.internal.controller.e b;

    public /* synthetic */ l(io.bidmachine.rendering.internal.controller.b bVar, io.bidmachine.rendering.internal.controller.e eVar) {
        this.a = bVar;
        this.b = eVar;
    }

    public final void execute(Object obj) {
        io.bidmachine.rendering.internal.controller.b.m(this.a, this.b, (Error) obj);
    }
}
