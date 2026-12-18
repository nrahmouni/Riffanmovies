package io.bidmachine.nativead.view;

import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class a implements LazyValue {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ a(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final Object get() {
        return MediaView.a(this.a, this.b);
    }
}
