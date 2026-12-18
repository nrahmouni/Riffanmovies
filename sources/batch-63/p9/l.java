package p9;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.databinding.ObservableField;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.homecontent.recommend.HomeRecommendMultipleListViewModel;
import io.bidmachine.util.R;

/* JADX INFO: compiled from: ItemHomeRecommendGussLikeViewModel.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class l extends mj.e<HomeRecommendMultipleListViewModel> {
    public RecommandVideosEntity c;
    public ObservableField<SpannableString> d;
    public ObservableField<SpannableString> e;
    public ObservableField<String> f;
    public ObservableField<Boolean> g;
    public Drawable h;
    public oj.b i;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        ((HomeRecommendMultipleListViewModel) this.a).o.setValue(this.c);
    }

    public l(@NonNull HomeRecommendMultipleListViewModel homeRecommendMultipleListViewModel, RecommandVideosEntity recommandVideosEntity, String str) {
        super(homeRecommendMultipleListViewModel);
        this.d = new ObservableField<>();
        this.e = new ObservableField<>();
        this.f = new ObservableField<>();
        this.g = new ObservableField<>();
        this.i = new oj.b(new oj.a() { // from class: p9.k
            public final void call() {
                this.a.c();
            }
        });
        this.c = recommandVideosEntity;
        this.b = str;
        if (recommandVideosEntity.getIcon_type() == 1) {
            this.h = ContextCompat.getDrawable(homeRecommendMultipleListViewModel.getApplication(), R.drawable.ic_video_hot_play);
        } else if (recommandVideosEntity.getIcon_type() == 2) {
            this.h = ContextCompat.getDrawable(homeRecommendMultipleListViewModel.getApplication(), R.drawable.ic_video_high_score);
        }
        if (recommandVideosEntity.getType_pid() == 1) {
            this.d.set(da.h0.a(homeRecommendMultipleListViewModel.getApplication(), recommandVideosEntity.getVod_actor(), R.drawable.ic_video_movie));
        } else if (recommandVideosEntity.getType_pid() == 2) {
            this.d.set(da.h0.a(homeRecommendMultipleListViewModel.getApplication(), recommandVideosEntity.getVod_actor(), R.drawable.ic_video_tv));
        } else if (recommandVideosEntity.getType_pid() == 4) {
            this.d.set(da.h0.a(homeRecommendMultipleListViewModel.getApplication(), recommandVideosEntity.getVod_actor(), R.drawable.ic_video_comic));
        } else if (recommandVideosEntity.getType_pid() == 3) {
            this.d.set(da.h0.a(homeRecommendMultipleListViewModel.getApplication(), recommandVideosEntity.getVod_actor(), R.drawable.ic_video_variety));
        }
        if (recommandVideosEntity.getType_pid() == 1) {
            if (!ak.o.b(recommandVideosEntity.getVod_douban_score())) {
                this.e.set(da.e.m(recommandVideosEntity.getVod_douban_score()));
            }
        } else if (recommandVideosEntity.getType_pid() != 2 && recommandVideosEntity.getType_pid() != 4) {
            this.f.set(recommandVideosEntity.getCollection_new_title() + kf.b.ANONYMOUS_REGION_ID);
        } else if (recommandVideosEntity.getVod_isend() == 1) {
            this.f.set(recommandVideosEntity.getVod_total() + ak.r.a().getResources().getString(R.string.text_colections));
        } else {
            this.f.set(ak.r.a().getResources().getString(R.string.text_up_colections, recommandVideosEntity.getVod_serial()));
        }
        if (ak.o.b(recommandVideosEntity.getRemarks())) {
            this.g.set(Boolean.FALSE);
        } else {
            this.g.set(Boolean.TRUE);
        }
    }
}
