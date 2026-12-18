package p9;

import android.text.SpannableString;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.netbean.BlockListEntry;
import com.mgs.carparking.netbean.HomeMultipleEntry;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.homecontent.recommend.HomeRecommendMultipleListViewModel;

/* JADX INFO: compiled from: ItemHomeRecommendMultipleMultipleViewModel.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class g0 extends mj.e<HomeRecommendMultipleListViewModel> {
    public HomeMultipleEntry c;
    public ObservableField<String> d;
    public ObservableField<SpannableString> e;
    public ObservableField<String> f;
    public ObservableField<String> g;
    public ObservableField<Boolean> h;
    public ObservableList<a0> i;
    public bk.c<a0> j;
    public oj.b k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public oj.b f5l;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        if (((BlockListEntry) this.c.getBlock_list().get(0)).getVod_info() != null) {
            ((BlockListEntry) this.c.getBlock_list().get(0)).getVod_info().setModule_id(this.c.getModule_id());
            ((HomeRecommendMultipleListViewModel) ((mj.c) this).a).o.setValue(((BlockListEntry) this.c.getBlock_list().get(0)).getVod_info());
        }
    }

    public g0(@NonNull HomeRecommendMultipleListViewModel homeRecommendMultipleListViewModel, HomeMultipleEntry homeMultipleEntry, String str) {
        super(homeRecommendMultipleListViewModel);
        this.d = new ObservableField<>();
        this.e = new ObservableField<>();
        this.f = new ObservableField<>();
        this.g = new ObservableField<>();
        Boolean bool = Boolean.FALSE;
        this.h = new ObservableField<>(bool);
        this.i = new ObservableArrayList();
        this.j = bk.c.d(new bk.d() { // from class: p9.d0
            public final void a(bk.c cVar, int i, Object obj) {
                cVar.f(7, R.layout.item_home_recommend_multiple_list_item_multiple);
            }
        });
        this.k = new oj.b(new oj.a() { // from class: p9.e0
            public final void call() {
                this.a.f();
            }
        });
        this.f5l = new oj.b(new oj.a() { // from class: p9.f0
            public final void call() {
                this.a.g();
            }
        });
        this.c = homeMultipleEntry;
        ((mj.e) this).b = str;
        if (homeMultipleEntry.getBlock_list() != null && homeMultipleEntry.getBlock_list().size() > 0) {
            this.i.clear();
            this.d.set(((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getBanner_pic());
            this.g.set(((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getContent());
            if (((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_info() != null) {
                if (((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_info().getType_pid() == 1) {
                    this.h.set(Boolean.TRUE);
                    if (!ak.o.b(((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_info().getVod_douban_score())) {
                        this.e.set(da.e.m(((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_info().getVod_douban_score()));
                    }
                } else if (((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_info().getType_pid() != 2 && ((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_info().getType_pid() != 4) {
                    if (((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_info().getType_pid() == 3) {
                        this.f.set(((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_info().getCollection_new_title() + "");
                    }
                } else {
                    this.h.set(bool);
                    if (((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_info().getVod_isend() == 1) {
                        this.f.set(((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_info().getVod_total() + ak.r.a().getResources().getString(R.string.text_colections));
                    } else {
                        this.f.set(ak.r.a().getResources().getString(R.string.text_up_colections, ((BlockListEntry) homeMultipleEntry.getBlock_list().get(0)).getVod_info().getVod_serial()));
                    }
                }
            }
            if (homeMultipleEntry.getBlock_list().size() > 1 && ((BlockListEntry) homeMultipleEntry.getBlock_list().get(1)).getVod_list() != null && ((BlockListEntry) homeMultipleEntry.getBlock_list().get(1)).getVod_list().size() > 0) {
                for (int i = 0; i < ((BlockListEntry) homeMultipleEntry.getBlock_list().get(1)).getVod_list().size(); i++) {
                    this.i.add(new a0(homeRecommendMultipleListViewModel, (RecommandVideosEntity) ((BlockListEntry) homeMultipleEntry.getBlock_list().get(1)).getVod_list().get(i), homeMultipleEntry.getModule_id()));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g() {
        nj.a.a().b(new j9.r(this.c.getJump_channel_id()));
    }
}
