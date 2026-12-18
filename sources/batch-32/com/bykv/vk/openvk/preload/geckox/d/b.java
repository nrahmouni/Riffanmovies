package com.bykv.vk.openvk.preload.geckox.d;

import com.bykv.vk.openvk.preload.b.j;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import java.util.List;

/* JADX INFO: compiled from: FullPatchRetryInterceptor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class b extends j<UpdatePackage, UpdatePackage> {
    public final /* synthetic */ String a(Object obj) {
        UpdatePackage updatePackage = (UpdatePackage) obj;
        UpdatePackage.Package patch = updatePackage.getPatch();
        if (patch == null) {
            GeckoLogger.d("gecko-debug-tag", new Object[]{"start full update, channel:", updatePackage.getChannel()});
            return "full";
        }
        List urlList = patch.getUrlList();
        if (urlList == null || urlList.isEmpty()) {
            GeckoLogger.d("gecko-debug-tag", new Object[]{"start full update, channel:", updatePackage.getChannel()});
            return "full";
        }
        GeckoLogger.d("gecko-debug-tag", new Object[]{"start full update, channel:", updatePackage.getChannel()});
        return "patch";
    }

    public final /* synthetic */ String a(Object obj, Throwable th, String str) {
        UpdatePackage updatePackage = (UpdatePackage) obj;
        if ("patch".equals(str)) {
            GeckoLogger.d("gecko-debug-tag", new Object[]{"start full update, channel:", updatePackage.getChannel()});
            return "full";
        }
        throw new RuntimeException("full update failed, caused by:" + th.getMessage(), th);
    }
}
