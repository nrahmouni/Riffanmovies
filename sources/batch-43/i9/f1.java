package i9;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.mgs.carparking.dbtable.VideoDownloadEntity;
import com.mgs.carparking.model.DOWNLOADCOMPLETESECONDVIEWMODEL;
import com.mgs.carparking.ui.mine.DownloadVideoPlayActivity;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: ITEMDOWNLOADCONPLETESECONDVIEWMODEL.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class f1 extends mj.c<DOWNLOADCOMPLETESECONDVIEWMODEL> {
    public DOWNLOADCOMPLETESECONDVIEWMODEL b;
    public List<VideoDownloadEntity> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public VideoDownloadEntity f150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField<String> f151e;
    public ObservableField<Boolean> f;
    public oj.b g;
    public oj.b h;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        if (this.b.n.get()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("videoDownloadEntry", this.f150d);
        bundle.putSerializable("videoDownloadList", (Serializable) this.c);
        bundle.putSerializable("flag", Boolean.TRUE);
        this.b.startActivity(DownloadVideoPlayActivity.class, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        if (this.b.n.get()) {
            ObservableField<Boolean> observableField = this.f;
            observableField.set(Boolean.valueOf(!((Boolean) observableField.get()).booleanValue()));
            if (((Boolean) this.f.get()).booleanValue()) {
                this.b.o.add(this);
            } else {
                this.b.o.remove(this);
            }
        }
    }

    public f1(@NonNull DOWNLOADCOMPLETESECONDVIEWMODEL downloadcompletesecondviewmodel, VideoDownloadEntity videoDownloadEntity, List<VideoDownloadEntity> list) {
        super(downloadcompletesecondviewmodel);
        this.f151e = new ObservableField<>("");
        this.f = new ObservableField<>(Boolean.FALSE);
        this.g = new oj.b(new d1(this));
        this.h = new oj.b(new oj.a() { // from class: i9.e1
            public final void call() {
                this.a.d();
            }
        });
        this.b = downloadcompletesecondviewmodel;
        this.c = list;
        this.f150d = videoDownloadEntity;
        this.f151e.set(da.g0.a(videoDownloadEntity.getSize()));
    }
}
