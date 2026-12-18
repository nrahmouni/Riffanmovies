package ck;

import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.internal.Util;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class b implements EventListener.Factory {
    public final /* synthetic */ EventListener a;

    public /* synthetic */ b(EventListener eventListener) {
        this.a = eventListener;
    }

    public final EventListener create(Call call) {
        return Util.b(this.a, call);
    }
}
