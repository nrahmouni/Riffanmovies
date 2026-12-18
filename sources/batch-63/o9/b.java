package o9;

import com.mgs.carparking.netbean.RecommandVideosEntity;
import java.util.List;

/* JADX INFO: compiled from: VideoMoreContract.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface b {
    void isLoading(boolean z);

    void loadNoNet(boolean z);

    void onClick(RecommandVideosEntity recommandVideosEntity);

    void resetNoMoreData();

    void showData(List<RecommandVideosEntity> list);
}
