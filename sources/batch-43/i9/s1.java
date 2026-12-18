package i9;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.databinding.ObservableField;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.model.VIDEOPLAYDETAILVIEWMODEL;
import com.mgs.carparking.netbean.RecommandVideosEntity;

/* JADX INFO: compiled from: ITEMGUSSVIDEOVIEWMODEL.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class s1 extends mj.c<VIDEOPLAYDETAILVIEWMODEL> {
    public RecommandVideosEntity b;
    public Drawable c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableField<SpannableString> f170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField<String> f171e;
    public oj.b f;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        ((VIDEOPLAYDETAILVIEWMODEL) ((mj.c) this).a).Z0(this.b.getId());
    }

    public s1(@NonNull VIDEOPLAYDETAILVIEWMODEL videoplaydetailviewmodel, RecommandVideosEntity recommandVideosEntity) {
        super(videoplaydetailviewmodel);
        this.f170d = new ObservableField<>();
        this.f171e = new ObservableField<>();
        this.f = new oj.b(new oj.a() { // from class: i9.r1
            public final void call() {
                this.a.b();
            }
        });
        this.b = recommandVideosEntity;
        if (recommandVideosEntity.getType_pid() == 1) {
            if (!ak.o.b(recommandVideosEntity.getVod_douban_score())) {
                this.f170d.set(da.e.m(recommandVideosEntity.getVod_douban_score()));
            }
        } else if (recommandVideosEntity.getType_pid() != 2 && recommandVideosEntity.getType_pid() != 4) {
            this.f171e.set(recommandVideosEntity.getCollection_new_title() + "");
        } else if (recommandVideosEntity.getVod_isend() == 1) {
            this.f171e.set(recommandVideosEntity.getVod_total() + ak.r.a().getResources().getString(R.string.text_colections));
        } else {
            this.f171e.set(ak.r.a().getResources().getString(R.string.text_up_colections, recommandVideosEntity.getVod_serial()));
        }
        if (recommandVideosEntity.getIcon_type() == 1) {
            this.c = ContextCompat.getDrawable(videoplaydetailviewmodel.getApplication(), R.drawable.ic_video_hot_play);
        } else if (recommandVideosEntity.getIcon_type() == 2) {
            this.c = ContextCompat.getDrawable(videoplaydetailviewmodel.getApplication(), R.drawable.ic_video_high_score);
        }
    }
}
