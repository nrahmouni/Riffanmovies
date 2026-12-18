package q9;

import androidx.lifecycle.Observer;
import com.mgs.carparking.ui.homecontent.videodetail.VideoPlayDetailActivity;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class t implements Observer {
    public final /* synthetic */ VideoPlayDetailActivity a;

    public /* synthetic */ t(VideoPlayDetailActivity videoPlayDetailActivity) {
        this.a = videoPlayDetailActivity;
    }

    public final void onChanged(Object obj) {
        VideoPlayDetailActivity.l(this.a, (List) obj);
    }
}
