package n9;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableList;
import com.mgs.carparking.netbean.BlockListEntry;
import com.mgs.carparking.netbean.HomeMultipleEntry;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.homecontent.HomeContentMultipleListViewModel;
import me.jessyan.retrofiturlmanager.R;

/* JADX INFO: compiled from: ItemHomeContentMultipleHotViewModel.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class m0 extends mj.e<HomeContentMultipleListViewModel> {
    public HomeMultipleEntry c;
    public ObservableList<q0> d;
    public bk.c<q0> e;

    public m0(@NonNull HomeContentMultipleListViewModel homeContentMultipleListViewModel, HomeMultipleEntry homeMultipleEntry, String str) {
        super(homeContentMultipleListViewModel);
        this.d = new ObservableArrayList();
        this.e = bk.c.d(new bk.d() { // from class: n9.l0
            public final void a(bk.c cVar, int i, Object obj) {
                cVar.f(7, R.layout.item_home_content_multiple_list_item_hot);
            }
        });
        this.c = homeMultipleEntry;
        ((mj.e) this).b = str;
        if (((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_list() != null && ((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_list().size() > 0) {
            this.d.clear();
            for (int i = 0; i < ((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_list().size(); i++) {
                this.d.add(new q0(homeContentMultipleListViewModel, (RecommandVideosEntity) ((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_list().get(i), homeMultipleEntry.getModule_id()));
            }
        }
    }
}
