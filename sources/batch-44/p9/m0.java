package p9;

import androidx.annotation.NonNull;
import com.mgs.carparking.netbean.BlockListEntry;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.homecontent.recommend.HomeRecommendMultipleListViewModel;
import java.util.List;
import me.goldze.mvvmhabit.base.bus.event.SingleLiveEvent;

/* JADX INFO: compiled from: ItemHomeRecommendMultipleSlideViewModel.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class m0 extends mj.e<HomeRecommendMultipleListViewModel> {
    public List<BlockListEntry> c;
    public SingleLiveEvent<RecommandVideosEntity> d;
    public int e;
    public boolean f;
    public oj.b g;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        ((HomeRecommendMultipleListViewModel) ((mj.c) this).a).o.setValue((RecommandVideosEntity) this.d.getValue());
    }

    public m0(@NonNull HomeRecommendMultipleListViewModel homeRecommendMultipleListViewModel, List<BlockListEntry> list, int i, boolean z, String str) {
        super(homeRecommendMultipleListViewModel);
        this.d = new SingleLiveEvent<>();
        this.g = new oj.b(new oj.a() { // from class: p9.l0
            public final void call() {
                this.a.c();
            }
        });
        this.c = list;
        ((mj.e) this).b = str;
        this.e = i;
        this.f = z;
    }
}
