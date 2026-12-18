package p9;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.databinding.ObservableField;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.homecontent.recommend.HomeRecommendMultipleListViewModel;
import io.bidmachine.util.R;

/* JADX INFO: compiled from: ItemHomeRecommendMultipleListItemGusslikeHorizationViewModel.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class y extends mj.c<HomeRecommendMultipleListViewModel> {
    public RecommandVideosEntity b;
    public int c;
    public Drawable d;
    public ObservableField<SpannableString> e;
    public ObservableField<String> f;
    public ObservableField<Boolean> g;
    public oj.b h;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        if (ak.o.b(this.b.getVod_name())) {
            ((HomeRecommendMultipleListViewModel) this.a).s();
        } else {
            this.b.setModule_id(this.c);
            ((HomeRecommendMultipleListViewModel) this.a).o.setValue(this.b);
        }
    }

    public y(@NonNull HomeRecommendMultipleListViewModel homeRecommendMultipleListViewModel, RecommandVideosEntity recommandVideosEntity, int i) {
        super(homeRecommendMultipleListViewModel);
        this.e = new ObservableField<>();
        this.f = new ObservableField<>();
        Boolean bool = Boolean.FALSE;
        this.g = new ObservableField<>(bool);
        this.h = new oj.b(new oj.a() { // from class: p9.x
            public final void call() {
                this.a.b();
            }
        });
        this.b = recommandVideosEntity;
        this.c = i;
        if (ak.o.b(recommandVideosEntity.getVod_name())) {
            this.g.set(Boolean.TRUE);
            return;
        }
        this.g.set(bool);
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
        if (recommandVideosEntity.getIcon_type() == 1) {
            this.d = ContextCompat.getDrawable(homeRecommendMultipleListViewModel.getApplication(), R.drawable.ic_video_hot_play);
        } else if (recommandVideosEntity.getIcon_type() == 2) {
            this.d = ContextCompat.getDrawable(homeRecommendMultipleListViewModel.getApplication(), R.drawable.ic_video_high_score);
        }
    }
}
