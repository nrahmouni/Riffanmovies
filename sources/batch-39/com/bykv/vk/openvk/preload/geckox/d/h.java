package com.bykv.vk.openvk.preload.geckox.d;

import android.net.Uri;
import android.util.Pair;
import com.bykv.vk.openvk.preload.b.k;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import java.util.List;

/* JADX INFO: compiled from: RetryPatchDownloadInterceptor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class h extends k<UpdatePackage, Pair<Uri, UpdatePackage>> {
    private int d = 0;

    public final boolean a(Throwable th) {
        GeckoLogger.w("gecko-debug-tag", "patch update failed", th);
        if (this.d >= ((UpdatePackage) g()).getPatch().getUrlList().size()) {
            return false;
        }
        return (th instanceof com.bykv.vk.openvk.preload.geckox.b.a) || (th instanceof com.bykv.vk.openvk.preload.geckox.b.b);
    }

    public final /* synthetic */ Object a() {
        UpdatePackage updatePackage = (UpdatePackage) g();
        List urlList = updatePackage.getPatch().getUrlList();
        int i = this.d;
        this.d = i + 1;
        return new Pair(Uri.parse((String) urlList.get(i)), updatePackage);
    }
}
