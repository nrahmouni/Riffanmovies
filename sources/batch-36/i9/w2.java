package i9;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.databinding.ObservableField;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.model.SPECIALDETAILNEWVIEWMODEL;
import com.mgs.carparking.netbean.RecommandVideosEntity;

/* JADX INFO: compiled from: ITEMSPECIALDETAILNEWVIEWMODEL.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class w2 extends mj.c<SPECIALDETAILNEWVIEWMODEL> {
    public RecommandVideosEntity b;
    public Drawable c;
    public ObservableField<SpannableString> d;
    public ObservableField<String> e;
    public ObservableField<String> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableField<String> f34g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ObservableField<String> f35h;
    public ObservableField<String> i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ObservableField<String> f36j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public oj.b f37k;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        ((SPECIALDETAILNEWVIEWMODEL) ((mj.c) this).a).y(this.b);
    }

    public w2(@NonNull SPECIALDETAILNEWVIEWMODEL specialdetailnewviewmodel, RecommandVideosEntity recommandVideosEntity) {
        super(specialdetailnewviewmodel);
        this.d = new ObservableField<>();
        this.e = new ObservableField<>("");
        this.f = new ObservableField<>("");
        this.f34g = new ObservableField<>("");
        this.f35h = new ObservableField<>("");
        this.i = new ObservableField<>("");
        this.f36j = new ObservableField<>();
        this.f37k = new oj.b(new oj.a() { // from class: i9.v2
            public final void call() {
                this.a.b();
            }
        });
        this.b = recommandVideosEntity;
        if (recommandVideosEntity.getIcon_type() == 1) {
            this.c = ContextCompat.getDrawable(specialdetailnewviewmodel.getApplication(), R.drawable.ic_video_hot_play);
        } else if (recommandVideosEntity.getIcon_type() == 2) {
            this.c = ContextCompat.getDrawable(specialdetailnewviewmodel.getApplication(), R.drawable.ic_video_high_score);
        }
        if (ak.o.b(recommandVideosEntity.getVod_director())) {
            this.e.set(ak.r.a().getResources().getString(R.string.text_director) + "：" + ak.r.a().getResources().getString(R.string.text_unknow));
        } else {
            this.e.set(ak.r.a().getResources().getString(R.string.text_director) + "：" + recommandVideosEntity.getVod_director());
        }
        if (ak.o.b(recommandVideosEntity.getVod_actor())) {
            this.f.set(ak.r.a().getResources().getString(R.string.text_actor) + "：" + ak.r.a().getResources().getString(R.string.text_unknow));
        } else {
            this.f.set(ak.r.a().getResources().getString(R.string.text_actor) + "：" + recommandVideosEntity.getVod_actor());
        }
        if (ak.o.b(recommandVideosEntity.getVod_year())) {
            this.f35h.set(ak.r.a().getResources().getString(R.string.text_unknow));
        } else {
            this.f35h.set(recommandVideosEntity.getVod_year());
        }
        if (recommandVideosEntity.getType_pid() == 1) {
            if (!ak.o.b(recommandVideosEntity.getVod_douban_score())) {
                this.d.set(da.e.m(recommandVideosEntity.getVod_douban_score()));
            }
        } else if (recommandVideosEntity.getType_pid() != 2 && recommandVideosEntity.getType_pid() != 4) {
            this.f36j.set(recommandVideosEntity.getCollection_new_title() + "");
        } else if (recommandVideosEntity.getVod_isend() == 1) {
            this.f36j.set(recommandVideosEntity.getVod_total() + ak.r.a().getResources().getString(R.string.text_colections));
        } else {
            this.f36j.set(ak.r.a().getResources().getString(R.string.text_up_colections, recommandVideosEntity.getVod_serial()));
        }
        if (!ak.o.b(recommandVideosEntity.getVod_tag())) {
            this.i.set(recommandVideosEntity.getVod_tag());
        } else {
            this.i.set(ak.r.a().getResources().getString(R.string.text_unknow));
        }
    }
}
