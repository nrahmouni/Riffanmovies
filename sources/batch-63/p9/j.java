package p9;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.databinding.ObservableField;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.homecontent.recommend.HomeRecommendMultipleListViewModel;
import io.bidmachine.util.R;

/* JADX INFO: compiled from: ItemHomeRcommendMultipleListItemHotViewModel.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class j extends mj.c<HomeRecommendMultipleListViewModel> {
    public RecommandVideosEntity b;
    public Drawable c;
    public ObservableField<SpannableString> d;
    public ObservableField<String> e;
    public int f;
    public oj.b g;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        this.b.setModule_id(this.f);
        ((HomeRecommendMultipleListViewModel) this.a).o.setValue(this.b);
    }

    public j(@NonNull HomeRecommendMultipleListViewModel homeRecommendMultipleListViewModel, RecommandVideosEntity recommandVideosEntity, int i) {
        super(homeRecommendMultipleListViewModel);
        this.d = new ObservableField<>();
        this.e = new ObservableField<>();
        this.g = new oj.b(new oj.a() { // from class: p9.i
            public final void call() {
                this.a.b();
            }
        });
        this.b = recommandVideosEntity;
        this.f = i;
        if (recommandVideosEntity.getType_pid() == 1) {
            if (!ak.o.b(recommandVideosEntity.getVod_douban_score())) {
                this.d.set(da.e.m(recommandVideosEntity.getVod_douban_score()));
            }
        } else if (recommandVideosEntity.getType_pid() != 2 && recommandVideosEntity.getType_pid() != 4) {
            this.e.set(recommandVideosEntity.getCollection_new_title() + kf.b.ANONYMOUS_REGION_ID);
        } else if (recommandVideosEntity.getVod_isend() == 1) {
            this.e.set(recommandVideosEntity.getVod_total() + ak.r.a().getResources().getString(R.string.text_colections));
        } else {
            this.e.set(ak.r.a().getResources().getString(R.string.text_up_colections, recommandVideosEntity.getVod_serial()));
        }
        if (recommandVideosEntity.getIcon_type() == 1) {
            this.c = ContextCompat.getDrawable(homeRecommendMultipleListViewModel.getApplication(), R.drawable.ic_video_hot_play);
        } else if (recommandVideosEntity.getIcon_type() == 2) {
            this.c = ContextCompat.getDrawable(homeRecommendMultipleListViewModel.getApplication(), R.drawable.ic_video_high_score);
        }
    }
}
