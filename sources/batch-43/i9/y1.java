package i9;

import android.text.SpannableString;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.model.LOOKCHANNELVIEWMODEL;
import com.mgs.carparking.netbean.RecommandVideosEntity;

/* JADX INFO: compiled from: ITEMLOOKCHANNELSEARCHRESULTVIEWMODEL.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class y1 extends mj.c<LOOKCHANNELVIEWMODEL> {
    public RecommandVideosEntity b;
    public ObservableField<SpannableString> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableField<String> f178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField<String> f179e;
    public ObservableField<String> f;
    public ObservableField<Boolean> g;
    public oj.b h;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        ((LOOKCHANNELVIEWMODEL) ((mj.c) this).a).W(this.b);
    }

    public y1(@NonNull LOOKCHANNELVIEWMODEL lookchannelviewmodel, RecommandVideosEntity recommandVideosEntity) {
        super(lookchannelviewmodel);
        this.c = new ObservableField<>();
        this.f178d = new ObservableField<>();
        this.f179e = new ObservableField<>();
        this.f = new ObservableField<>();
        Boolean bool = Boolean.FALSE;
        this.g = new ObservableField<>(bool);
        this.h = new oj.b(new oj.a() { // from class: i9.x1
            public final void call() {
                this.a.b();
            }
        });
        this.b = recommandVideosEntity;
        if (recommandVideosEntity.getType_pid() == 1) {
            if (!ak.o.b(recommandVideosEntity.getVod_douban_score())) {
                this.c.set(da.e.m(recommandVideosEntity.getVod_douban_score()));
            }
        } else if (recommandVideosEntity.getType_pid() != 2 && recommandVideosEntity.getType_pid() != 4) {
            this.f178d.set(recommandVideosEntity.getCollection_new_title() + "");
        } else if (recommandVideosEntity.getVod_isend() == 1) {
            this.f178d.set(recommandVideosEntity.getVod_total() + ak.r.a().getResources().getString(R.string.text_colections));
        } else {
            this.f178d.set(ak.r.a().getResources().getString(R.string.text_up_colections, recommandVideosEntity.getVod_serial()));
        }
        if (!TextUtils.isEmpty(recommandVideosEntity.getAudio_language_tag())) {
            this.g.set(Boolean.TRUE);
            this.f.set(recommandVideosEntity.getAudio_language_tag());
        } else {
            this.g.set(bool);
        }
    }
}
