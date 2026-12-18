package i9;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.mgs.carparking.model.VIDEOPLAYDETAILVIEWMODEL;
import com.mgs.carparking.netbean.VideoBean;

/* JADX INFO: compiled from: ITEMVIDEOVARIETYSETNUMVIEWMODEL.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class e3 extends mj.c<VIDEOPLAYDETAILVIEWMODEL> {
    public VideoBean b;
    public ObservableField<Boolean> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public oj.b f149d;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        ((VIDEOPLAYDETAILVIEWMODEL) ((mj.c) this).a).W0(this.b.position);
    }

    public e3(@NonNull VIDEOPLAYDETAILVIEWMODEL videoplaydetailviewmodel, VideoBean videoBean, int i, String str) {
        super(videoplaydetailviewmodel);
        this.c = new ObservableField<>(Boolean.FALSE);
        this.f149d = new oj.b(new d3(this));
        this.b = videoBean;
    }
}
