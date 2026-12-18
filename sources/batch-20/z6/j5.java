package z6;

import com.inmobi.media.hd;
import com.inmobi.media.id;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class j5 implements Runnable {
    public final /* synthetic */ id a;
    public final /* synthetic */ com.inmobi.media.h b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ short d;

    public /* synthetic */ j5(id idVar, com.inmobi.media.h hVar, boolean z, short s) {
        this.a = idVar;
        this.b = hVar;
        this.c = z;
        this.d = s;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hd.a(this.a, this.b, this.c, this.d);
    }
}
