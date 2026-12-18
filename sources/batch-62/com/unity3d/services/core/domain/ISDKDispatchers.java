package com.unity3d.services.core.domain;

import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: ISDKDispatchers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface ISDKDispatchers {
    CoroutineDispatcher getDefault();

    CoroutineDispatcher getIo();

    CoroutineDispatcher getMain();
}
