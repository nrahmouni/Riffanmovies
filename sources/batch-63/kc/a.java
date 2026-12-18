package kc;

import com.vungle.ads.internal.persistence.FilePreferences;
import java.io.Serializable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ FilePreferences a;
    public final /* synthetic */ Serializable b;

    public /* synthetic */ a(FilePreferences filePreferences, Serializable serializable) {
        this.a = filePreferences;
        this.b = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FilePreferences.a(this.a, this.b);
    }
}
