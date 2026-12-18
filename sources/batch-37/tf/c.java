package tf;

import io.bidmachine.iab.mraid.MraidPlacementType;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ io.bidmachine.rendering.internal.adform.html.a a;
    public final /* synthetic */ MraidPlacementType b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ c(io.bidmachine.rendering.internal.adform.html.a aVar, MraidPlacementType mraidPlacementType, String str, String str2) {
        this.a = aVar;
        this.b = mraidPlacementType;
        this.c = str;
        this.d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        io.bidmachine.rendering.internal.adform.html.a.F(this.a, this.b, this.c, this.d);
    }
}
