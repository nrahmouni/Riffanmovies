package ad;

import io.bidmachine.ads.networks.gam.GAMLoader;
import io.bidmachine.ads.networks.gam.InternalGAMAd;
import java.util.Comparator;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class h implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return GAMLoader.b((InternalGAMAd) obj, (InternalGAMAd) obj2);
    }
}
