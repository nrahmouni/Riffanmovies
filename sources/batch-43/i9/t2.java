package i9;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.databinding.ObservableField;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.model.HOMECONTENTSEARCHLISTVIEWMODEL;
import com.mgs.carparking.netbean.RecommandVideosEntity;

/* JADX INFO: compiled from: ITEMSEARCHLISTVARIETYVIEWMODEL.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class t2 extends mj.e<HOMECONTENTSEARCHLISTVIEWMODEL> {
    public HOMECONTENTSEARCHLISTVIEWMODEL c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RecommandVideosEntity f172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField<SpannableString> f173e;
    public ObservableField<String> f;
    public ObservableField<SpannableString> g;
    public ObservableField<String> h;
    public ObservableField<String> i;
    public ObservableField<SpannableString> j;
    public ObservableField<String> k;
    public ObservableField<String> l;
    public ObservableField<Boolean> m;
    public ObservableField<String> n;
    public Drawable o;
    public ObservableField<SpannableString> p;
    public ObservableField<String> q;
    public ObservableField<Boolean> r;
    public oj.b s;
    public oj.b t;
    public oj.b u;

    public t2(@NonNull HOMECONTENTSEARCHLISTVIEWMODEL homecontentsearchlistviewmodel, RecommandVideosEntity recommandVideosEntity, String str, String str2) {
        super(homecontentsearchlistviewmodel);
        this.f173e = new ObservableField<>();
        this.f = new ObservableField<>(ak.r.a().getResources().getString(R.string.text_zongyi));
        this.g = new ObservableField<>();
        this.h = new ObservableField<>("");
        this.i = new ObservableField<>("");
        this.j = new ObservableField<>();
        this.k = new ObservableField<>("");
        this.l = new ObservableField<>("");
        Boolean bool = Boolean.FALSE;
        this.m = new ObservableField<>(bool);
        this.n = new ObservableField<>();
        this.p = new ObservableField<>();
        this.q = new ObservableField<>();
        this.r = new ObservableField<>(bool);
        this.s = new oj.b(new oj.a() { // from class: i9.q2
            public final void call() {
                this.a.e();
            }
        });
        this.t = new oj.b(new oj.a() { // from class: i9.r2
            public final void call() {
                this.a.f();
            }
        });
        this.u = new oj.b(new oj.a() { // from class: i9.s2
            public final void call() {
                this.a.g();
            }
        });
        this.c = homecontentsearchlistviewmodel;
        ((mj.e) this).b = str;
        this.f172d = recommandVideosEntity;
        this.f173e.set(da.e.w(recommandVideosEntity.getVod_name(), str2));
        if (ak.o.b(recommandVideosEntity.getVod_director())) {
            this.g.set(new SpannableString(ak.r.a().getResources().getString(R.string.text_director) + "：" + ak.r.a().getResources().getString(R.string.text_unknow)));
        } else {
            this.g.set(da.e.w(ak.r.a().getResources().getString(R.string.text_director) + "：" + recommandVideosEntity.getVod_director(), str2));
        }
        this.n.set(recommandVideosEntity.getCollection_new_title());
        this.h.set(recommandVideosEntity.getVod_area() + " · " + recommandVideosEntity.getVod_year());
        if (ak.o.b(recommandVideosEntity.getVod_actor())) {
            this.j.set(new SpannableString(ak.r.a().getResources().getString(R.string.text_actor) + "：" + ak.r.a().getResources().getString(R.string.text_unknow)));
        } else {
            this.j.set(da.e.w(ak.r.a().getResources().getString(R.string.text_actor) + "：" + recommandVideosEntity.getVod_actor(), str2));
        }
        if (recommandVideosEntity.getIcon_type() == 1) {
            this.o = ContextCompat.getDrawable(homecontentsearchlistviewmodel.getApplication(), R.drawable.ic_video_hot_play);
        } else if (recommandVideosEntity.getIcon_type() == 2) {
            this.o = ContextCompat.getDrawable(homecontentsearchlistviewmodel.getApplication(), R.drawable.ic_video_high_score);
        }
        if (!ak.o.b(recommandVideosEntity.getVod_douban_score())) {
            this.p.set(da.e.m(recommandVideosEntity.getVod_douban_score()));
        }
        if (TextUtils.isEmpty(recommandVideosEntity.getAudio_language_tag())) {
            this.r.set(bool);
        } else {
            this.r.set(Boolean.TRUE);
            this.q.set(recommandVideosEntity.getAudio_language_tag());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        ((HOMECONTENTSEARCHLISTVIEWMODEL) ((mj.c) this).a).o.setValue(this.f172d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        ((HOMECONTENTSEARCHLISTVIEWMODEL) ((mj.c) this).a).q.setValue(this.f172d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g() {
        ((HOMECONTENTSEARCHLISTVIEWMODEL) ((mj.c) this).a).r.setValue(this.f172d);
    }
}
