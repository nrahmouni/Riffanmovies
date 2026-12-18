package p9;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableList;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.BlockListEntry;
import com.mgs.carparking.netbean.HomeMultipleEntry;
import com.mgs.carparking.ui.homecontent.recommend.HomeRecommendMultipleListViewModel;
import java.util.List;

/* JADX INFO: compiled from: ItemHomeRecommendMultipleSpecialListViewModel.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class q0 extends mj.e<HomeRecommendMultipleListViewModel> {
    public List<BlockListEntry> c;
    public HomeMultipleEntry d;
    public ObservableList<o0> e;
    public bk.c<o0> f;

    public q0(@NonNull HomeRecommendMultipleListViewModel homeRecommendMultipleListViewModel, HomeMultipleEntry homeMultipleEntry, String str) {
        super(homeRecommendMultipleListViewModel);
        this.e = new ObservableArrayList();
        this.f = bk.c.d(new bk.d() { // from class: p9.p0
            public final void a(bk.c cVar, int i, Object obj) {
                cVar.f(7, R.layout.item_home_recommend_multiple_list_item_special_list);
            }
        });
        this.d = homeMultipleEntry;
        ((mj.e) this).b = str;
        this.c = homeMultipleEntry.getBlock_list();
        for (int i = 0; i < this.c.size(); i++) {
            this.e.add(new o0(homeRecommendMultipleListViewModel, this.c.get(i), i));
        }
    }
}
