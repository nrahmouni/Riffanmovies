package i9;

import android.text.SpannableString;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.mgs.carparking.model.SEARCHCONTENTVIDEOVIEWMODEL;

/* JADX INFO: compiled from: ITEMSEARCHEXTENDLISTVIEWMODEL.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class f2 extends mj.c<SEARCHCONTENTVIDEOVIEWMODEL> {
    public String b;
    public ObservableField<SpannableString> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public oj.b f152d;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        ((SEARCHCONTENTVIDEOVIEWMODEL) ((mj.c) this).a).g.set(this.b);
        ((SEARCHCONTENTVIDEOVIEWMODEL) ((mj.c) this).a).C.b();
    }

    public f2(@NonNull SEARCHCONTENTVIDEOVIEWMODEL searchcontentvideoviewmodel, String str, String str2) {
        super(searchcontentvideoviewmodel);
        this.c = new ObservableField<>();
        this.f152d = new oj.b(new oj.a() { // from class: i9.e2
            public final void call() {
                this.a.b();
            }
        });
        this.b = str;
        this.c.set(da.e.w(str, str2));
    }
}
