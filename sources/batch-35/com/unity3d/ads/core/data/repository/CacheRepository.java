package com.unity3d.ads.core.data.repository;

import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.model.CachedFile;
import ih.s;
import mh.c;
import org.json.JSONArray;

/* JADX INFO: compiled from: CacheRepository.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface CacheRepository {

    /* JADX INFO: compiled from: CacheRepository.kt */
    public static final class DefaultImpls {
        public static /* synthetic */ Object getFile$default(CacheRepository cacheRepository, String str, JSONArray jSONArray, int i, c cVar, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFile");
            }
            if ((i2 & 2) != 0) {
                jSONArray = null;
            }
            if ((i2 & 4) != 0) {
                i = 0;
            }
            return cacheRepository.getFile(str, jSONArray, i, cVar);
        }
    }

    Object clearCache(c<? super s> cVar);

    Object doesFileExist(String str, c<? super Boolean> cVar);

    Object getCacheSize(c<? super Long> cVar);

    Object getFile(String str, JSONArray jSONArray, int i, c<? super CacheResult> cVar);

    Object getWebviewFile(String str, String str2, c<? super CacheResult> cVar);

    boolean removeFile(CachedFile cachedFile);

    Object retrieveFile(String str, c<? super CacheResult> cVar);
}
