package be;

import io.bidmachine.media3.exoplayer.dash.BaseUrlExclusionList;
import io.bidmachine.media3.exoplayer.dash.manifest.BaseUrl;
import java.util.Comparator;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return BaseUrlExclusionList.a((BaseUrl) obj, (BaseUrl) obj2);
    }
}
