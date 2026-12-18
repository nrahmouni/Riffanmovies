package aa;

import ak.r;
import android.text.SpannableString;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.dbtable.VideoLookHistoryEntry;
import com.mgs.carparking.netbean.RecommandVideosEntity;
import com.mgs.carparking.ui.ranklist.RankContentListViewModel;
import da.i0;

/* JADX INFO: compiled from: ItemRankContentMutipleNextViewModel.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class f extends mj.e<RankContentListViewModel> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RecommandVideosEntity f18c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19d;
    public int e;
    public ObservableField<String> f;
    public ObservableField<String> g;
    public ObservableField<String> h;
    public ObservableField<String> i;
    public ObservableField<String> j;
    public ObservableField<String> k;
    public ObservableField<String> l;
    public ObservableField<SpannableString> m;
    public ObservableField<String> n;
    public ObservableBoolean o;
    public ObservableField<String> p;
    public ObservableField<Boolean> q;
    public oj.b r;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        ((RankContentListViewModel) ((mj.c) this).a).q.setValue(this.f18c);
    }

    public f(@NonNull RankContentListViewModel rankContentListViewModel, RecommandVideosEntity recommandVideosEntity, String str, int i, int i2, int i3, VideoLookHistoryEntry videoLookHistoryEntry) {
        super(rankContentListViewModel);
        this.f = new ObservableField<>("");
        this.g = new ObservableField<>("");
        this.h = new ObservableField<>("");
        this.i = new ObservableField<>("");
        this.j = new ObservableField<>("");
        this.k = new ObservableField<>("");
        this.l = new ObservableField<>();
        this.m = new ObservableField<>();
        this.n = new ObservableField<>();
        this.o = new ObservableBoolean(false);
        this.p = new ObservableField<>();
        Boolean bool = Boolean.FALSE;
        this.q = new ObservableField<>(bool);
        this.r = new oj.b(new oj.a() { // from class: aa.e
            public final void call() {
                this.a.c();
            }
        });
        ((mj.e) this).b = str;
        this.f18c = recommandVideosEntity;
        this.f19d = i;
        this.e = i2;
        if (videoLookHistoryEntry != null) {
            this.o.set(true);
            this.n.set(i0.d(videoLookHistoryEntry.getContentPosition(), videoLookHistoryEntry.getDuration()));
        } else {
            this.o.set(false);
        }
        this.k.set((i2 + 1 + ((i - 1) * 20)) + "");
        if (ak.o.b(recommandVideosEntity.getVod_director())) {
            this.f.set(r.a().getResources().getString(R.string.text_director) + "：" + r.a().getResources().getString(R.string.text_unknow));
        } else {
            this.f.set(r.a().getResources().getString(R.string.text_director) + "：" + recommandVideosEntity.getVod_director());
        }
        if (ak.o.b(recommandVideosEntity.getVod_actor())) {
            this.g.set(r.a().getResources().getString(R.string.text_actor) + "：" + r.a().getResources().getString(R.string.text_unknow));
        } else {
            this.g.set(r.a().getResources().getString(R.string.text_actor) + "：" + recommandVideosEntity.getVod_actor());
        }
        if (ak.o.b(recommandVideosEntity.getVod_tag())) {
            this.j.set(r.a().getResources().getString(R.string.text_unknow));
        } else {
            this.j.set(recommandVideosEntity.getVod_tag());
        }
        if (ak.o.b(recommandVideosEntity.getVod_year())) {
            this.i.set(r.a().getResources().getString(R.string.text_unknow));
        } else {
            this.i.set(recommandVideosEntity.getVod_year());
        }
        if (recommandVideosEntity.getType_pid() == 1) {
            if (!ak.o.b(recommandVideosEntity.getVod_douban_score())) {
                this.m.set(da.e.m(recommandVideosEntity.getVod_douban_score()));
            }
        } else if (recommandVideosEntity.getType_pid() != 2 && recommandVideosEntity.getType_pid() != 4) {
            this.l.set(recommandVideosEntity.getCollection_new_title() + "");
        } else if (recommandVideosEntity.getVod_isend() == 1) {
            this.l.set(recommandVideosEntity.getVod_total() + r.a().getResources().getString(R.string.text_colections));
        } else {
            this.l.set(r.a().getResources().getString(R.string.text_up_colections, recommandVideosEntity.getVod_serial()));
        }
        if (!TextUtils.isEmpty(recommandVideosEntity.getAudio_language_tag())) {
            this.q.set(Boolean.TRUE);
            this.p.set(recommandVideosEntity.getAudio_language_tag());
        } else {
            this.q.set(bool);
        }
    }
}
