package n9;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.databinding.ObservableField;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.homecontent.HomeContentMultipleListViewModel;
import me.jessyan.retrofiturlmanager.R;

/* JADX INFO: compiled from: ItemHomeContentMultipleListItemCategoryViewModel.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class o0 extends mj.c<HomeContentMultipleListViewModel> {
    public RecommandVideosEntity b;
    public int c;
    public Drawable d;
    public ObservableField<SpannableString> e;
    public ObservableField<String> f;
    public oj.b g;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        this.b.setModule_id(this.c);
        ((HomeContentMultipleListViewModel) ((mj.c) this).a).l.setValue(this.b);
    }

    public o0(@NonNull HomeContentMultipleListViewModel homeContentMultipleListViewModel, RecommandVideosEntity recommandVideosEntity, int i) {
        super(homeContentMultipleListViewModel);
        this.e = new ObservableField<>();
        this.f = new ObservableField<>();
        this.g = new oj.b(new oj.a() { // from class: n9.n0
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
            this.f.set(recommandVideosEntity.getCollection_new_title() + "");
        } else if (recommandVideosEntity.getVod_isend() == 1) {
            this.f.set(recommandVideosEntity.getVod_total() + ak.r.a().getResources().getString(R.string.text_colections));
        } else {
            this.f.set(ak.r.a().getResources().getString(R.string.text_up_colections, recommandVideosEntity.getVod_serial()));
        }
        if (recommandVideosEntity.getIcon_type() == 1) {
            this.d = ContextCompat.getDrawable(homeContentMultipleListViewModel.getApplication(), R.drawable.ic_video_hot_play);
        } else if (recommandVideosEntity.getIcon_type() == 2) {
            this.d = ContextCompat.getDrawable(homeContentMultipleListViewModel.getApplication(), R.drawable.ic_video_high_score);
        }
    }
}
