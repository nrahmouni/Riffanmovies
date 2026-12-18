package jc;

import com.vungle.ads.internal.load.MraidJsLoader;
import com.vungle.ads.internal.model.AdPayload;
import java.io.File;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class h implements Runnable {
    public final /* synthetic */ File a;
    public final /* synthetic */ File b;
    public final /* synthetic */ AdPayload c;
    public final /* synthetic */ File d;

    public /* synthetic */ h(File file, File file2, AdPayload adPayload, File file3) {
        this.a = file;
        this.b = file2;
        this.c = adPayload;
        this.d = file3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MraidJsLoader.downloadJs.1.2.a(this.a, this.b, this.c, this.d);
    }
}
