package com.unity3d.services.core.domain;

import hi.u0;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: SDKDispatchers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class SDKDispatchers implements ISDKDispatchers {

    /* JADX INFO: renamed from: io, reason: collision with root package name */
    private final CoroutineDispatcher f17io = u0.b();

    /* JADX INFO: renamed from: default, reason: not valid java name */
    private final CoroutineDispatcher f0default = u0.a();
    private final CoroutineDispatcher main = u0.c();

    public CoroutineDispatcher getDefault() {
        return this.f0default;
    }

    public CoroutineDispatcher getIo() {
        return this.f17io;
    }

    public CoroutineDispatcher getMain() {
        return this.main;
    }
}
