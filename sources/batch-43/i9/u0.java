package i9;

import android.text.Html;
import android.text.Spanned;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.mgs.carparking.model.VIDEOPLAYDETAILVIEWMODEL;
import com.mgs.carparking.netbean.DiscussListEntry;

/* JADX INFO: compiled from: ITEMCOMMENTVIDEOSECONDVIEWMODEL.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class u0 extends mj.c<VIDEOPLAYDETAILVIEWMODEL> {
    public DiscussListEntry b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField<Spanned> f175e;
    public String f;
    public String g;
    public oj.b h;

    public u0(@NonNull VIDEOPLAYDETAILVIEWMODEL videoplaydetailviewmodel, DiscussListEntry discussListEntry, int i, int i2) {
        super(videoplaydetailviewmodel);
        this.f175e = new ObservableField<>();
        this.f = "";
        this.g = "";
        this.h = new oj.b(new oj.c() { // from class: i9.t0
            public final void call(Object obj) {
                this.a.b((View) obj);
            }
        });
        this.b = discussListEntry;
        this.c = i;
        this.f174d = i2;
        this.f = "<font color=\"#999999\">" + discussListEntry.getNickname() + "</font>";
        this.g = "<font color=\"#000000\">：" + discussListEntry.getContent() + "</font>";
        this.f175e.set(Html.fromHtml(this.f + this.g));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        if (da.l0.Q() == this.b.getUser_id()) {
            ((VIDEOPLAYDETAILVIEWMODEL) ((mj.c) this).a).R.set(this);
            ((VIDEOPLAYDETAILVIEWMODEL) ((mj.c) this).a).Q.postValue(view);
        }
    }
}
