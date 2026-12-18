package n9;

import androidx.annotation.NonNull;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.homecontent.HomeContentListViewModel;

/* JADX INFO: compiled from: ItemHomeContentListViewModel.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class e0 extends mj.c<HomeContentListViewModel> {
    public RecommandVideosEntity b;
    public oj.b c;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        ((HomeContentListViewModel) ((mj.c) this).a).q.c(this);
    }

    public e0(@NonNull HomeContentListViewModel homeContentListViewModel, RecommandVideosEntity recommandVideosEntity) {
        super(homeContentListViewModel);
        this.c = new oj.b(new oj.a() { // from class: n9.d0
            public final void call() {
                this.a.b();
            }
        });
        this.b = recommandVideosEntity;
    }
}
