package com.unity3d.ads.core.domain;

import com.unity3d.services.core.network.core.HttpClient;
import mh.c;

/* JADX INFO: compiled from: HttpClientProvider.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public interface HttpClientProvider {

    /* JADX INFO: compiled from: HttpClientProvider.kt */
    public static final class DefaultImpls {
        public static /* synthetic */ Object invoke$default(HttpClientProvider httpClientProvider, Boolean bool, c cVar, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
            }
            if ((i & 1) != 0) {
                bool = Boolean.FALSE;
            }
            return httpClientProvider.invoke(bool, cVar);
        }
    }

    Object invoke(Boolean bool, c<? super HttpClient> cVar);
}
