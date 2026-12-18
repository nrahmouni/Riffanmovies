package n9;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.mgs.carparking.netbean.BlockListEntry;
import com.mgs.carparking.ui.channelcontent.SpecialDetailNewActivity;
import com.mgs.carparking.ui.homecontent.HomeContentMultipleListViewModel;

/* JADX INFO: compiled from: ItemHomeContentMultipleSpecialListItemViewModel.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class e1 extends mj.c<HomeContentMultipleListViewModel> {
    public BlockListEntry b;
    public int c;
    public int d;
    public oj.b e;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        Bundle bundle = new Bundle();
        bundle.putInt("id", this.b.getTopic_id());
        ((HomeContentMultipleListViewModel) ((mj.c) this).a).startActivity(SpecialDetailNewActivity.class, bundle);
    }

    public e1(@NonNull HomeContentMultipleListViewModel homeContentMultipleListViewModel, BlockListEntry blockListEntry, int i, int i2) {
        super(homeContentMultipleListViewModel);
        this.e = new oj.b(new oj.a() { // from class: n9.d1
            public final void call() {
                this.a.b();
            }
        });
        this.b = blockListEntry;
        this.c = i;
        this.d = i2;
    }
}
