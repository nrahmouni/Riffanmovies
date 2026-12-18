package p9;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableList;
import com.mgs.carparking.netbean.BlockListEntry;
import com.mgs.carparking.netbean.HomeMultipleEntry;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.channelcontent.SpecialDetailNewActivity;
import com.mgs.carparking.ui.homecontent.recommend.HomeRecommendMultipleListViewModel;
import io.bidmachine.util.R;

/* JADX INFO: compiled from: ItemHomeRecommendMultipleCategoryViewModel.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class p extends mj.e<HomeRecommendMultipleListViewModel> {
    public HomeMultipleEntry c;
    public ObservableList<w> d;
    public bk.c<w> e;
    public oj.b f;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        Bundle bundle = new Bundle();
        bundle.putInt(kf.b.ATTR_ID, ((BlockListEntry) this.c.getBlock_list().get(0)).getTopic_id());
        ((HomeRecommendMultipleListViewModel) this.a).startActivity(SpecialDetailNewActivity.class, bundle);
    }

    public p(@NonNull HomeRecommendMultipleListViewModel homeRecommendMultipleListViewModel, HomeMultipleEntry homeMultipleEntry, String str) {
        super(homeRecommendMultipleListViewModel);
        this.d = new ObservableArrayList();
        this.e = bk.c.d(new bk.d() { // from class: p9.n
            public final void a(bk.c cVar, int i, Object obj) {
                cVar.f(7, R.layout.item_home_recommend_multiple_list_item_category);
            }
        });
        this.f = new oj.b(new oj.a() { // from class: p9.o
            public final void call() {
                this.a.e();
            }
        });
        this.c = homeMultipleEntry;
        this.b = str;
        if (homeMultipleEntry.getBlock_list() != null && homeMultipleEntry.getBlock_list().size() > 0 && ((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_list() != null && ((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_list().size() > 0) {
            this.d.clear();
            for (int i = 0; i < ((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_list().size(); i++) {
                this.d.add(new w(homeRecommendMultipleListViewModel, (RecommandVideosEntity) ((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_list().get(i), homeMultipleEntry.getModule_id()));
            }
        }
    }
}
