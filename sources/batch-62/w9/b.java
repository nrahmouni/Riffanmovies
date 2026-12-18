package w9;

import androidx.annotation.DrawableRes;
import com.mgs.carparking.netbean.VideoCollectionBeanEntry;
import java.util.List;

/* JADX INFO: compiled from: CollectionContract.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface b {
    void delete();

    void refresh(int i2);

    void setEdits(@DrawableRes int i2);

    void showData(List<VideoCollectionBeanEntry> list);

    void video(String str);

    void whole(String str);
}
