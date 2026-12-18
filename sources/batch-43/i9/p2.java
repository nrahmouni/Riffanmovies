package i9;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.model.HOMECONTENTSEARCHLISTVIEWMODEL;
import com.mgs.carparking.netbean.RecommandVideosEntity;

/* JADX INFO: compiled from: ITEMSEARCHLISTTVVIEWMODEL.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class p2 extends mj.e<HOMECONTENTSEARCHLISTVIEWMODEL> {
    public HOMECONTENTSEARCHLISTVIEWMODEL c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RecommandVideosEntity f163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField<SpannableString> f164e;
    public ObservableField<String> f;
    public ObservableField<SpannableString> g;
    public ObservableField<String> h;
    public ObservableField<String> i;
    public ObservableField<SpannableString> j;
    public ObservableField<String> k;
    public ObservableList<u2> l;
    public bk.c<u2> m;
    public Drawable n;
    public ObservableField<SpannableString> o;
    public ObservableField<String> p;
    public ObservableField<Boolean> q;
    public oj.b r;

    public p2(@NonNull HOMECONTENTSEARCHLISTVIEWMODEL homecontentsearchlistviewmodel, RecommandVideosEntity recommandVideosEntity, String str, String str2) {
        super(homecontentsearchlistviewmodel);
        this.f164e = new ObservableField<>();
        this.f = new ObservableField<>(ak.r.a().getResources().getString(R.string.text_tv));
        this.g = new ObservableField<>();
        this.h = new ObservableField<>("");
        this.i = new ObservableField<>("");
        this.j = new ObservableField<>();
        this.k = new ObservableField<>();
        this.l = new ObservableArrayList();
        this.m = bk.c.d(new bk.d() { // from class: i9.n2
            public final void a(bk.c cVar, int i, Object obj) {
                cVar.f(7, R.layout.item_search_tv_set_num);
            }
        });
        this.o = new ObservableField<>();
        this.p = new ObservableField<>();
        Boolean bool = Boolean.FALSE;
        this.q = new ObservableField<>(bool);
        this.r = new oj.b(new oj.a() { // from class: i9.o2
            public final void call() {
                this.a.e();
            }
        });
        this.c = homecontentsearchlistviewmodel;
        ((mj.e) this).b = str;
        this.f163d = recommandVideosEntity;
        this.f164e.set(da.e.w(recommandVideosEntity.getVod_name(), str2));
        if (ak.o.b(recommandVideosEntity.getVod_director())) {
            this.g.set(new SpannableString(ak.r.a().getResources().getString(R.string.text_director) + "：" + ak.r.a().getResources().getString(R.string.text_unknow)));
        } else {
            this.g.set(da.e.w(ak.r.a().getResources().getString(R.string.text_director) + "：" + recommandVideosEntity.getVod_director(), str2));
        }
        this.h.set(recommandVideosEntity.getVod_area() + " · " + recommandVideosEntity.getVod_year());
        if (ak.o.b(recommandVideosEntity.getVod_actor())) {
            this.j.set(new SpannableString(ak.r.a().getResources().getString(R.string.text_actor) + "：" + ak.r.a().getResources().getString(R.string.text_unknow)));
        } else {
            this.j.set(da.e.w(ak.r.a().getResources().getString(R.string.text_actor) + "：" + recommandVideosEntity.getVod_actor(), str2));
        }
        if (recommandVideosEntity.getIcon_type() == 1) {
            this.n = ContextCompat.getDrawable(homecontentsearchlistviewmodel.getApplication(), R.drawable.ic_video_hot_play);
        } else if (recommandVideosEntity.getIcon_type() == 2) {
            this.n = ContextCompat.getDrawable(homecontentsearchlistviewmodel.getApplication(), R.drawable.ic_video_high_score);
        }
        if (recommandVideosEntity.getVod_isend() == 1) {
            this.k.set(recommandVideosEntity.getVod_total() + ak.r.a().getResources().getString(R.string.text_colections));
        } else {
            this.k.set(ak.r.a().getResources().getString(R.string.text_up_colections, recommandVideosEntity.getVod_serial()));
        }
        if (TextUtils.isEmpty(recommandVideosEntity.getAudio_language_tag())) {
            this.q.set(bool);
        } else {
            this.q.set(Boolean.TRUE);
            this.p.set(recommandVideosEntity.getAudio_language_tag());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        ((HOMECONTENTSEARCHLISTVIEWMODEL) ((mj.c) this).a).o.setValue(this.f163d);
    }
}
