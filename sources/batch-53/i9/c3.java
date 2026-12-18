package i9;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.mgs.carparking.model.VIDEOPLAYDETAILVIEWMODEL;
import com.mgs.carparking.netbean.VideoBean;

/* JADX INFO: compiled from: ITEMVIDEOSETNUMVIEWMODEL.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class c3 extends mj.c<VIDEOPLAYDETAILVIEWMODEL> {
    public VideoBean b;
    public ObservableField<String> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableField<Boolean> f153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField<Boolean> f154e;
    public int f;
    public oj.b g;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        if (ak.o.b(this.b.getVod_url())) {
            return;
        }
        ((VIDEOPLAYDETAILVIEWMODEL) ((mj.c) this).a).X0(this.b.position);
    }

    public c3(@NonNull VIDEOPLAYDETAILVIEWMODEL videoplaydetailviewmodel, VideoBean videoBean, int i) {
        super(videoplaydetailviewmodel);
        this.c = new ObservableField<>();
        this.f153d = new ObservableField<>();
        Boolean bool = Boolean.FALSE;
        this.f154e = new ObservableField<>(bool);
        this.g = new oj.b(new b3(this));
        this.b = videoBean;
        this.f = i;
        if (ak.o.b(videoBean.getVod_url())) {
            this.f153d.set(Boolean.TRUE);
        } else {
            this.f153d.set(bool);
        }
        this.c.set(this.b.getTitle());
    }
}
