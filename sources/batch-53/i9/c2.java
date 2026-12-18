package i9;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.mgs.carparking.model.LOOKCHANNELVIEWMODEL;

/* JADX INFO: compiled from: ITEMLOOKCHANNELTYPECOMMONVIEWMODEL.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class c2 extends mj.c<LOOKCHANNELVIEWMODEL> {
    public String b;
    public ObservableField<Boolean> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f152e;
    public oj.b f;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        int i = this.f152e;
        if (i == 1) {
            ((LOOKCHANNELVIEWMODEL) ((mj.c) this).a).A(this.f151d, this.b);
            return;
        }
        if (i == 2) {
            ((LOOKCHANNELVIEWMODEL) ((mj.c) this).a).B(this.f151d, this.b);
        } else if (i == 3) {
            ((LOOKCHANNELVIEWMODEL) ((mj.c) this).a).C(this.f151d, this.b);
        } else if (i == 4) {
            ((LOOKCHANNELVIEWMODEL) ((mj.c) this).a).D(this.f151d, this.b);
        }
    }

    public c2(@NonNull LOOKCHANNELVIEWMODEL lookchannelviewmodel, String str, int i, int i2) {
        super(lookchannelviewmodel);
        this.c = new ObservableField<>(Boolean.FALSE);
        this.f = new oj.b(new b2(this));
        this.b = str;
        this.f151d = i;
        this.f152e = i2;
        if (i == 0) {
            this.c.set(Boolean.TRUE);
        }
    }
}
