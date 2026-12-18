package com.unity3d.services.ads.offerwall;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class a implements InvocationHandler {
    public final /* synthetic */ OfferwallAdapterBridge a;

    public /* synthetic */ a(OfferwallAdapterBridge offerwallAdapterBridge) {
        this.a = offerwallAdapterBridge;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        return OfferwallAdapterBridge.a(this.a, obj, method, objArr);
    }
}
