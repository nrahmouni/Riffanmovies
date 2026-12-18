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

/* JADX INFO: compiled from: ITEMSEARCHLISTMOVIEVIEWMODEL.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class m2 extends mj.e<HOMECONTENTSEARCHLISTVIEWMODEL> {
    public HOMECONTENTSEARCHLISTVIEWMODEL c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RecommandVideosEntity f157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField<SpannableString> f158e;
    public ObservableField<String> f;
    public ObservableField<SpannableString> g;
    public ObservableField<String> h;
    public ObservableField<String> i;
    public ObservableField<SpannableString> j;
    public Drawable k;
    public ObservableField<SpannableString> l;
    public ObservableField<String> m;
    public ObservableField<Boolean> n;
    public oj.b o;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        ((HOMECONTENTSEARCHLISTVIEWMODEL) ((mj.c) this).a).o.setValue(this.f157d);
    }

    public m2(@NonNull HOMECONTENTSEARCHLISTVIEWMODEL homecontentsearchlistviewmodel, RecommandVideosEntity recommandVideosEntity, String str, String str2) {
        super(homecontentsearchlistviewmodel);
        this.f158e = new ObservableField<>();
        this.f = new ObservableField<>(ak.r.a().getResources().getString(R.string.text_movie));
        this.g = new ObservableField<>();
        this.h = new ObservableField<>("");
        this.i = new ObservableField<>("");
        this.j = new ObservableField<>();
        this.l = new ObservableField<>();
        this.m = new ObservableField<>();
        Boolean bool = Boolean.FALSE;
        this.n = new ObservableField<>(bool);
        this.o = new oj.b(new oj.a() { // from class: i9.l2
            public final void call() {
                this.a.c();
            }
        });
        this.c = homecontentsearchlistviewmodel;
        ((mj.e) this).b = str;
        this.f157d = recommandVideosEntity;
        this.f158e.set(da.e.w(recommandVideosEntity.getVod_name(), str2));
        if (!ak.o.b(recommandVideosEntity.getVod_director())) {
            this.g.set(da.e.w(ak.r.a().getResources().getString(R.string.text_director) + "：" + recommandVideosEntity.getVod_director(), str2));
        } else {
            this.g.set(new SpannableString(ak.r.a().getResources().getString(R.string.text_director) + "：" + ak.r.a().getResources().getString(R.string.text_unknow)));
        }
        this.h.set(recommandVideosEntity.getVod_year());
        if (!ak.o.b(recommandVideosEntity.getVod_actor())) {
            this.j.set(da.e.w(ak.r.a().getResources().getString(R.string.text_actor) + "：" + recommandVideosEntity.getVod_actor(), str2));
        } else {
            this.j.set(new SpannableString(ak.r.a().getResources().getString(R.string.text_actor) + "：" + ak.r.a().getResources().getString(R.string.text_unknow)));
        }
        if (recommandVideosEntity.getIcon_type() == 1) {
            this.k = ContextCompat.getDrawable(homecontentsearchlistviewmodel.getApplication(), R.drawable.ic_video_hot_play);
        } else if (recommandVideosEntity.getIcon_type() == 2) {
            this.k = ContextCompat.getDrawable(homecontentsearchlistviewmodel.getApplication(), R.drawable.ic_video_high_score);
        }
        if (!ak.o.b(recommandVideosEntity.getVod_douban_score())) {
            this.l.set(da.e.m(recommandVideosEntity.getVod_douban_score()));
        }
        if (!TextUtils.isEmpty(recommandVideosEntity.getAudio_language_tag())) {
            this.n.set(Boolean.TRUE);
            this.m.set(recommandVideosEntity.getAudio_language_tag());
        } else {
            this.n.set(bool);
        }
    }
}
