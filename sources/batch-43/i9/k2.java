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

/* JADX INFO: compiled from: ITEMSEARCHLISTCOMICVIEWMODEL.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class k2 extends mj.e<HOMECONTENTSEARCHLISTVIEWMODEL> {
    public HOMECONTENTSEARCHLISTVIEWMODEL c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RecommandVideosEntity f153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField<SpannableString> f154e;
    public ObservableField<String> f;
    public ObservableField<SpannableString> g;
    public ObservableField<String> h;
    public ObservableField<String> i;
    public ObservableField<SpannableString> j;
    public Drawable k;
    public ObservableField<String> l;
    public ObservableList<u2> m;
    public bk.c<u2> n;
    public ObservableField<String> o;
    public ObservableField<Boolean> p;
    public oj.b q;

    public k2(@NonNull HOMECONTENTSEARCHLISTVIEWMODEL homecontentsearchlistviewmodel, RecommandVideosEntity recommandVideosEntity, String str, String str2) {
        super(homecontentsearchlistviewmodel);
        this.f154e = new ObservableField<>();
        this.f = new ObservableField<>(ak.r.a().getResources().getString(R.string.text_dongman));
        this.g = new ObservableField<>();
        this.h = new ObservableField<>("");
        this.i = new ObservableField<>("");
        this.j = new ObservableField<>();
        this.l = new ObservableField<>();
        this.m = new ObservableArrayList();
        this.n = bk.c.d(new i2());
        this.o = new ObservableField<>();
        Boolean bool = Boolean.FALSE;
        this.p = new ObservableField<>(bool);
        this.q = new oj.b(new j2(this));
        this.c = homecontentsearchlistviewmodel;
        ((mj.e) this).b = str;
        this.f153d = recommandVideosEntity;
        this.f154e.set(da.e.w(recommandVideosEntity.getVod_name(), str2));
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
            this.k = ContextCompat.getDrawable(homecontentsearchlistviewmodel.getApplication(), R.drawable.ic_video_hot_play);
        } else if (recommandVideosEntity.getIcon_type() == 2) {
            this.k = ContextCompat.getDrawable(homecontentsearchlistviewmodel.getApplication(), R.drawable.ic_video_high_score);
        }
        if (recommandVideosEntity.getVod_isend() == 1) {
            this.l.set(recommandVideosEntity.getVod_total() + ak.r.a().getResources().getString(R.string.text_colections));
        } else {
            this.l.set(ak.r.a().getResources().getString(R.string.text_up_colections, recommandVideosEntity.getVod_serial()));
        }
        if (TextUtils.isEmpty(recommandVideosEntity.getAudio_language_tag())) {
            this.p.set(bool);
        } else {
            this.p.set(Boolean.TRUE);
            this.o.set(recommandVideosEntity.getAudio_language_tag());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        ((HOMECONTENTSEARCHLISTVIEWMODEL) ((mj.c) this).a).o.setValue(this.f153d);
    }
}
