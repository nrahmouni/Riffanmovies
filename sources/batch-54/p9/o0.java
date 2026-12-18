package p9;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.mgs.carparking.netbean.BlockListEntry;
import com.mgs.carparking.ui.channelcontent.SpecialDetailNewActivity;
import com.mgs.carparking.ui.homecontent.recommend.HomeRecommendMultipleListViewModel;

/* JADX INFO: compiled from: ItemHomeRecommendMultipleSpecialListItemViewModel.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class o0 extends mj.c<HomeRecommendMultipleListViewModel> {
    public BlockListEntry b;
    public int c;
    public oj.b d;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        Bundle bundle = new Bundle();
        bundle.putInt("id", this.b.getTopic_id());
        ((HomeRecommendMultipleListViewModel) ((mj.c) this).a).startActivity(SpecialDetailNewActivity.class, bundle);
    }

    public o0(@NonNull HomeRecommendMultipleListViewModel homeRecommendMultipleListViewModel, BlockListEntry blockListEntry, int i) {
        super(homeRecommendMultipleListViewModel);
        this.d = new oj.b(new oj.a() { // from class: p9.n0
            public final void call() {
                this.a.b();
            }
        });
        this.b = blockListEntry;
        this.c = i;
    }
}
