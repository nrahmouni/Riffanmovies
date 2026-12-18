package n9;

import androidx.annotation.NonNull;
import com.mgs.carparking.netbean.BlockListEntry;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.homecontent.HomeContentMultipleListViewModel;
import java.util.List;
import me.goldze.mvvmhabit.base.bus.event.SingleLiveEvent;

/* JADX INFO: compiled from: ItemHomeContentMultipleSlideViewModel.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class c1 extends mj.e<HomeContentMultipleListViewModel> {
    public List<BlockListEntry> c;
    public SingleLiveEvent<RecommandVideosEntity> d;
    public int e;
    public boolean f;
    public oj.b g;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        ((HomeContentMultipleListViewModel) ((mj.c) this).a).l.setValue((RecommandVideosEntity) this.d.getValue());
    }

    public c1(@NonNull HomeContentMultipleListViewModel homeContentMultipleListViewModel, List<BlockListEntry> list, int i, boolean z, String str) {
        super(homeContentMultipleListViewModel);
        this.d = new SingleLiveEvent<>();
        this.g = new oj.b(new oj.a() { // from class: n9.b1
            public final void call() {
                this.a.c();
            }
        });
        this.c = list;
        this.e = i;
        ((mj.e) this).b = str;
        this.f = z;
    }
}
