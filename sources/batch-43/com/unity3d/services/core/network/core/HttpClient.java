package com.unity3d.services.core.network.core;

import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import mh.c;

/* JADX INFO: compiled from: HttpClient.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface HttpClient {
    Object execute(HttpRequest httpRequest, c<? super HttpResponse> cVar);

    HttpResponse executeBlocking(HttpRequest httpRequest) throws Exception;
}
