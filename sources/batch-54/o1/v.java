package o1;

import com.facebook.GraphRequest;
import java.util.ArrayList;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class v implements Runnable {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ y b;

    public /* synthetic */ v(ArrayList arrayList, y yVar) {
        this.a = arrayList;
        this.b = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GraphRequest.c.a(this.a, this.b);
    }
}
