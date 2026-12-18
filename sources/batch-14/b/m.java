package b;

import android.graphics.Bitmap;
import com.yk.e.activity.BaseVideoActivity;
import com.yk.e.activity.RewardVideoActivity;
import com.yk.e.util.ImageLoader;

/* JADX INFO: compiled from: BaseVideoActivity.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class m extends ImageLoader.ImageLoadCallBack {
    public final /* synthetic */ BaseVideoActivity a;

    public m(RewardVideoActivity rewardVideoActivity) {
        this.a = rewardVideoActivity;
    }

    public final void execute(Bitmap bitmap) {
        this.a.llliI.setImageBitmap(bitmap);
    }
}
