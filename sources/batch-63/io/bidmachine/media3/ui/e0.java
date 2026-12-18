package io.bidmachine.media3.ui;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class e0 implements InvocationHandler {
    public final /* synthetic */ PlayerView a;

    public /* synthetic */ e0(PlayerView playerView) {
        this.a = playerView;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        return PlayerView.b(this.a, obj, method, objArr);
    }
}
