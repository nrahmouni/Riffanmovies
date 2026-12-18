package i9;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.databinding.ObservableField;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.model.CHANNELVIEWMODEL;
import com.mgs.carparking.netbean.RecommandVideosEntity;

/* JADX INFO: compiled from: ITEMCHANNELSEARCHRESULTVIEWMODEL.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class p0 extends mj.c<CHANNELVIEWMODEL> {
    public RecommandVideosEntity b;
    public Drawable c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableField<SpannableString> f161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField<String> f162e;
    public oj.b f;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        ((CHANNELVIEWMODEL) ((mj.c) this).a).T(this.b);
    }

    public p0(@NonNull CHANNELVIEWMODEL channelviewmodel, RecommandVideosEntity recommandVideosEntity) {
        super(channelviewmodel);
        this.f161d = new ObservableField<>();
        this.f162e = new ObservableField<>();
        this.f = new oj.b(new oj.a() { // from class: i9.o0
            public final void call() {
                this.a.b();
            }
        });
        this.b = recommandVideosEntity;
        if (recommandVideosEntity.getIcon_type() == 1) {
            this.c = ContextCompat.getDrawable(channelviewmodel.getApplication(), R.drawable.ic_video_hot_play);
        } else if (recommandVideosEntity.getIcon_type() == 2) {
            this.c = ContextCompat.getDrawable(channelviewmodel.getApplication(), R.drawable.ic_video_high_score);
        }
        if (recommandVideosEntity.getType_pid() == 1) {
            if (!ak.o.b(recommandVideosEntity.getVod_douban_score())) {
                this.f161d.set(da.e.m(recommandVideosEntity.getVod_douban_score()));
                return;
            }
            return;
        }
        if (recommandVideosEntity.getType_pid() != 2 && recommandVideosEntity.getType_pid() != 4) {
            this.f162e.set(recommandVideosEntity.getCollection_new_title() + "");
            return;
        }
        if (recommandVideosEntity.getVod_isend() == 1) {
            this.f162e.set(recommandVideosEntity.getVod_total() + ak.r.a().getResources().getString(R.string.text_colections));
            return;
        }
        this.f162e.set(ak.r.a().getResources().getString(R.string.text_up_colections, recommandVideosEntity.getVod_serial()));
    }
}
