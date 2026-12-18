package q9;

import androidx.lifecycle.Observer;
import com.mgs.carparking.netbean.VideoShareDataEntry;
import com.mgs.carparking.ui.homecontent.videodetail.VideoPlayDetailActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class i0 implements Observer {
    public final /* synthetic */ VideoPlayDetailActivity a;

    public /* synthetic */ i0(VideoPlayDetailActivity videoPlayDetailActivity) {
        this.a = videoPlayDetailActivity;
    }

    public final void onChanged(Object obj) {
        VideoPlayDetailActivity.V(this.a, (VideoShareDataEntry) obj);
    }
}
