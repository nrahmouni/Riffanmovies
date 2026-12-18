package io.bidmachine;

import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class o0 implements LazyValue {
    public final /* synthetic */ u.d a;
    public final /* synthetic */ u b;

    public /* synthetic */ o0(u.d dVar, u uVar) {
        this.a = dVar;
        this.b = uVar;
    }

    public final Object get() {
        return u.d.l(this.a, this.b);
    }
}
