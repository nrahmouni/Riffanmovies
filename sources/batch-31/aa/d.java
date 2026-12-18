package aa;

import androidx.annotation.NonNull;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.ranklist.RankContentListViewModel;
import java.util.List;

/* JADX INFO: compiled from: ItemRankAdsMutipleFirstViewModel.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class d extends mj.e<RankContentListViewModel> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<RecommandVideosEntity> f16c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public oj.b f17d;
    public oj.b e;
    public oj.b f;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        ((RankContentListViewModel) ((mj.c) this).a).q.setValue(this.f16c.get(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        ((RankContentListViewModel) ((mj.c) this).a).q.setValue(this.f16c.get(1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g() {
        ((RankContentListViewModel) ((mj.c) this).a).q.setValue(this.f16c.get(2));
    }

    public d(@NonNull RankContentListViewModel rankContentListViewModel, List<RecommandVideosEntity> list, String str) {
        super(rankContentListViewModel);
        this.f17d = new oj.b(new oj.a() { // from class: aa.a
            public final void call() {
                this.a.e();
            }
        });
        this.e = new oj.b(new oj.a() { // from class: aa.b
            public final void call() {
                this.a.f();
            }
        });
        this.f = new oj.b(new oj.a() { // from class: aa.c
            public final void call() {
                this.a.g();
            }
        });
        this.f16c = list;
        ((mj.e) this).b = str;
    }
}
