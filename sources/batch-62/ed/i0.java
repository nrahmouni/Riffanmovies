package ed;

import io.bidmachine.ads.networks.gam_dynamic.VersionManager;
import io.bidmachine.ads.networks.gam_dynamic.versions.VersionWrapper;
import java.util.Comparator;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class i0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return VersionManager.a((VersionWrapper) obj, (VersionWrapper) obj2);
    }
}
