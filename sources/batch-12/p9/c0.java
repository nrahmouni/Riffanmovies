package p9;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.databinding.ObservableField;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.homecontent.recommend.HomeRecommendMultipleListViewModel;
import io.bidmachine.rendering.R;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: ItemHomeRecommendMultipleListItemNewViewModel.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class c0 extends mj.c<HomeRecommendMultipleListViewModel> {
    public RecommandVideosEntity b;
    public int c;
    public Drawable d;
    public ObservableField<SpannableString> e;
    public ObservableField<String> f;
    public ObservableField<Boolean> g;
    public ObservableField<String> h;
    public oj.b i;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        this.b.setModule_id(this.c);
        ((HomeRecommendMultipleListViewModel) ((mj.c) this).a).o.setValue(this.b);
    }

    public c0(@NonNull HomeRecommendMultipleListViewModel homeRecommendMultipleListViewModel, RecommandVideosEntity recommandVideosEntity, int i) {
        super(homeRecommendMultipleListViewModel);
        this.e = new ObservableField<>();
        this.f = new ObservableField<>();
        Boolean bool = Boolean.FALSE;
        this.g = new ObservableField<>(bool);
        this.h = new ObservableField<>();
        this.i = new oj.b(new oj.a() { // from class: p9.b0
            public final void call() {
                this.a.b();
            }
        });
        this.b = recommandVideosEntity;
        this.c = i;
        if (recommandVideosEntity.getType_pid() == 1) {
            if (!ak.o.b(recommandVideosEntity.getVod_douban_score())) {
                this.e.set(da.e.m(recommandVideosEntity.getVod_douban_score()));
            }
        } else if (recommandVideosEntity.getType_pid() != 2 && recommandVideosEntity.getType_pid() != 4) {
            this.h.set(recommandVideosEntity.getCollection_new_title() + HttpUrl.FRAGMENT_ENCODE_SET);
        } else if (recommandVideosEntity.getVod_isend() == 1) {
            this.h.set(recommandVideosEntity.getVod_total() + ak.r.a().getResources().getString(R.string.text_colections));
        } else {
            this.h.set(ak.r.a().getResources().getString(R.string.text_up_colections, recommandVideosEntity.getVod_serial()));
        }
        if (!TextUtils.isEmpty(recommandVideosEntity.getAudio_language_tag())) {
            this.g.set(Boolean.TRUE);
            this.f.set(recommandVideosEntity.getAudio_language_tag());
        } else {
            this.g.set(bool);
        }
        if (recommandVideosEntity.getIcon_type() == 1) {
            this.d = ContextCompat.getDrawable(homeRecommendMultipleListViewModel.getApplication(), R.drawable.ic_video_hot_play);
        } else if (recommandVideosEntity.getIcon_type() == 2) {
            this.d = ContextCompat.getDrawable(homeRecommendMultipleListViewModel.getApplication(), R.drawable.ic_video_high_score);
        }
    }
}
