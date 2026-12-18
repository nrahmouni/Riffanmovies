package n9;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableList;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.BlockListEntry;
import com.mgs.carparking.netbean.HomeMultipleEntry;
import com.mgs.carparking.ui.homecontent.HomeContentMultipleListViewModel;
import java.util.List;

/* JADX INFO: compiled from: ItemHomeContentMultipleSpecialListViewModel.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class g1 extends mj.e<HomeContentMultipleListViewModel> {
    public HomeMultipleEntry c;
    public List<BlockListEntry> d;
    public int e;
    public ObservableList<e1> f;
    public bk.c<e1> g;

    public g1(@NonNull HomeContentMultipleListViewModel homeContentMultipleListViewModel, HomeMultipleEntry homeMultipleEntry, String str, int i) {
        super(homeContentMultipleListViewModel);
        this.f = new ObservableArrayList();
        this.g = bk.c.d(new bk.d() { // from class: n9.f1
            public final void a(bk.c cVar, int i2, Object obj) {
                cVar.f(7, R.layout.item_home_content_multiple_list_item_special_list);
            }
        });
        this.c = homeMultipleEntry;
        ((mj.e) this).b = str;
        this.d = homeMultipleEntry.getBlock_list();
        this.e = i;
        for (int i2 = 0; i2 < this.d.size(); i2++) {
            this.f.add(new e1(homeContentMultipleListViewModel, this.d.get(i2), i, i2));
        }
    }
}
