package n9;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableList;
import com.mgs.carparking.netbean.BlockListEntry;
import com.mgs.carparking.netbean.HomeMultipleEntry;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.homecontent.HomeContentMultipleListViewModel;

/* JADX INFO: compiled from: ItemHomeContentMultipleNoTitleViewModel.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class a1 extends mj.e<HomeContentMultipleListViewModel> {
    public HomeMultipleEntry c;
    public ObservableList<u0> d;
    public bk.c<u0> e;

    public a1(@NonNull HomeContentMultipleListViewModel homeContentMultipleListViewModel, HomeMultipleEntry homeMultipleEntry, String str) {
        super(homeContentMultipleListViewModel);
        this.d = new ObservableArrayList();
        this.e = bk.c.d(new z0());
        this.c = homeMultipleEntry;
        ((mj.e) this).b = str;
        if (((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_list() != null && ((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_list().size() > 0) {
            this.d.clear();
            for (int i = 0; i < ((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_list().size(); i++) {
                this.d.add(new u0(homeContentMultipleListViewModel, (RecommandVideosEntity) ((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_list().get(i), homeMultipleEntry.getModule_id()));
            }
        }
    }
}
