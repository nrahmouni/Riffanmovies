package p9;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableList;
import com.mgs.carparking.netbean.BlockListEntry;
import com.mgs.carparking.netbean.HomeMultipleEntry;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.homecontent.more.VideoMoreListActivity;
import com.mgs.carparking.ui.homecontent.recommend.HomeRecommendMultipleListViewModel;
import org.chromium.net.R;

/* JADX INFO: compiled from: ItemHomeRecommendMultipleNewViewModel.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class k0 extends mj.e<HomeRecommendMultipleListViewModel> {
    public String c;
    public HomeMultipleEntry d;
    public ObservableList<c0> e;
    public bk.c<c0> f;
    public oj.b g;
    public oj.b h;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        Bundle bundle = new Bundle();
        bundle.putString("videoTitle", this.d.getModule_name());
        bundle.putInt("videoModuleId", ((BlockListEntry) this.d.getBlock_list().get(0)).getTopic_id());
        ((HomeRecommendMultipleListViewModel) ((mj.c) this).a).startActivity(VideoMoreListActivity.class, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g() {
        ((HomeRecommendMultipleListViewModel) ((mj.c) this).a).r(this, ((BlockListEntry) this.d.getBlock_list().get(0)).getTopic_id(), this.e, this.c, this.d.getModule_id());
    }

    public k0(@NonNull HomeRecommendMultipleListViewModel homeRecommendMultipleListViewModel, HomeMultipleEntry homeMultipleEntry, String str) {
        super(homeRecommendMultipleListViewModel);
        this.e = new ObservableArrayList();
        this.f = bk.c.d(new bk.d() { // from class: p9.h0
            public final void a(bk.c cVar, int i, Object obj) {
                cVar.f(7, R.layout.item_home_recommend_multiple_list_item_new);
            }
        });
        this.g = new oj.b(new oj.a() { // from class: p9.i0
            public final void call() {
                this.a.f();
            }
        });
        this.h = new oj.b(new oj.a() { // from class: p9.j0
            public final void call() {
                this.a.g();
            }
        });
        this.d = homeMultipleEntry;
        ((mj.e) this).b = str;
        if (homeMultipleEntry.getBlock_list() != null && homeMultipleEntry.getBlock_list().size() > 0 && ((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_list() != null && ((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_list().size() > 0) {
            this.e.clear();
            this.c = "";
            for (int i = 0; i < ((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_list().size(); i++) {
                if (i == ((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_list().size() - 1) {
                    this.c += ((RecommandVideosEntity) ((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_list().get(i)).getId();
                } else {
                    this.c += ((RecommandVideosEntity) ((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_list().get(i)).getId() + ",";
                }
                this.e.add(new c0(homeRecommendMultipleListViewModel, (RecommandVideosEntity) ((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_list().get(i), homeMultipleEntry.getModule_id()));
            }
        }
    }
}
