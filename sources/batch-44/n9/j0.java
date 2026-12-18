package n9;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableList;
import com.mgs.carparking.netbean.BlockListEntry;
import com.mgs.carparking.netbean.HomeMultipleEntry;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.channelcontent.SpecialDetailNewActivity;
import com.mgs.carparking.ui.homecontent.HomeContentMultipleListViewModel;

/* JADX INFO: compiled from: ItemHomeContentMultipleCategoryViewModel.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class j0 extends mj.e<HomeContentMultipleListViewModel> {
    public HomeMultipleEntry c;
    public ObservableList<o0> d;
    public bk.c<o0> e;
    public oj.b f;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        Bundle bundle = new Bundle();
        bundle.putInt("id", ((BlockListEntry) this.c.getBlock_list().get(0)).getTopic_id());
        ((HomeContentMultipleListViewModel) ((mj.c) this).a).startActivity(SpecialDetailNewActivity.class, bundle);
    }

    public j0(@NonNull HomeContentMultipleListViewModel homeContentMultipleListViewModel, HomeMultipleEntry homeMultipleEntry, String str) {
        super(homeContentMultipleListViewModel);
        this.d = new ObservableArrayList();
        this.e = bk.c.d(new h0());
        this.f = new oj.b(new oj.a() { // from class: n9.i0
            public final void call() {
                this.a.e();
            }
        });
        this.c = homeMultipleEntry;
        ((mj.e) this).b = str;
        if (((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_list() != null && ((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_list().size() > 0) {
            this.d.clear();
            for (int i = 0; i < ((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_list().size(); i++) {
                this.d.add(new o0(homeContentMultipleListViewModel, (RecommandVideosEntity) ((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_list().get(i), homeMultipleEntry.getModule_id()));
            }
        }
    }
}
