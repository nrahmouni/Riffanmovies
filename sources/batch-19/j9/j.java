package j9;

import com.mgs.carparking.dbtable.VideoDownloadEntity;
import java.util.List;

/* JADX INFO: compiled from: DownloadCompleteListEvent.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class j {
    public List<VideoDownloadEntity> a;

    public j(List<VideoDownloadEntity> list) {
        wh.p.g(list, "downloadEntityList");
        this.a = list;
    }

    public final List<VideoDownloadEntity> a() {
        return this.a;
    }
}
