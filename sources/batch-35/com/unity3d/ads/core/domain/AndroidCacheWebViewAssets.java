package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.repository.CacheRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import fi.b0;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import mh.c;
import oh.d;
import wh.p;

/* JADX INFO: compiled from: AndroidCacheWebViewAssets.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class AndroidCacheWebViewAssets implements CacheWebViewAssets {
    private final ConcurrentHashMap<String, File> _cached;
    private final CacheRepository cacheRepository;
    private final SessionRepository sessionRepository;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidCacheWebViewAssets$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidCacheWebViewAssets.kt */
    @d(c = "com.unity3d.ads.core.domain.AndroidCacheWebViewAssets", f = "AndroidCacheWebViewAssets.kt", l = {35, 45}, m = "invoke")
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidCacheWebViewAssets.this.invoke(null, this);
        }
    }

    public AndroidCacheWebViewAssets(CacheRepository cacheRepository, SessionRepository sessionRepository) {
        p.g(cacheRepository, "cacheRepository");
        p.g(sessionRepository, "sessionRepository");
        this.cacheRepository = cacheRepository;
        this.sessionRepository = sessionRepository;
        this._cached = new ConcurrentHashMap<>();
    }

    private final String getFilename(String str, String str2) {
        return str2 + '/' + b0.W0(b0.a1(str, '?', null, 2, null), '/', null, 2, null);
    }

    public Map<String, File> getCached() {
        return this._cached;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00cd */
    /* JADX WARN: Code duplicated, block: B:40:0x00d9 */
    /* JADX WARN: Code duplicated, block: B:41:0x00db */
    /* JADX WARN: Code duplicated, block: B:45:0x00f4 */
    /* JADX WARN: Code duplicated, block: B:48:0x00fb */
    /* JADX WARN: Code duplicated, block: B:50:0x0107 */
    /* JADX WARN: Code duplicated, block: B:54:0x00de */
    /* JADX WARN: Code duplicated, block: B:58:? */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00f2 -> B:46:0x00f5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: kjvsq2 in pass: RegionMakerVisitor
        ny4cht.kjvsq2: Regions stack size limit reached
        	at eate3n.ngr4dr.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
        	at eate3n.ngr4dr.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
        */
    public java.lang.Object invoke(com.unity3d.ads.core.data.model.WebViewConfiguration r10, mh.c<? super ih.s> r11) {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidCacheWebViewAssets.invoke(com.unity3d.ads.core.data.model.WebViewConfiguration, mh.c):java.lang.Object");
    }
}
