package com.unity3d.ads.core.domain;

import java.io.File;
import wh.p;

/* JADX INFO: compiled from: CommonGetCacheDirectory.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class CommonGetCacheDirectory implements GetCacheDirectory {
    public File invoke(File file, String str) {
        p.g(file, "cacheDirectoryBase");
        p.g(str, "cacheDirectoryPath");
        return new File(file, str);
    }
}
