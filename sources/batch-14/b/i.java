package b;

import android.graphics.Bitmap;
import com.yk.e.activity.BaseVideoActivity;
import com.yk.e.activity.RewardVideoActivity;
import com.yk.e.util.ImageLoader;

/* JADX INFO: compiled from: BaseVideoActivity.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class i extends ImageLoader.ImageLoadCallBack {
    public final /* synthetic */ BaseVideoActivity a;

    public i(RewardVideoActivity rewardVideoActivity) {
        this.a = rewardVideoActivity;
    }

    public final void execute(Bitmap bitmap) {
        if (bitmap != null) {
            this.a.iI丨LLL1.setVisibility(0);
            this.a.lIi丨I.setVisibility(0);
        } else {
            this.a.iI丨LLL1.setVisibility(8);
            this.a.lIi丨I.setVisibility(8);
        }
        this.a.iI丨LLL1.setImageBitmap(bitmap);
        this.a.lIi丨I.setImageBitmap(bitmap);
    }
}
