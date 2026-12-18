package i9;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.mgs.carparking.model.CHANNELVIEWMODEL;

/* JADX INFO: compiled from: ITEMCHANNELTYPECOMMONVIEWMODEL.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class s0 extends mj.c<CHANNELVIEWMODEL> {
    public String b;
    public ObservableField<Boolean> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f169e;
    public oj.b f;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        int i = this.f169e;
        if (i == 1) {
            ((CHANNELVIEWMODEL) ((mj.c) this).a).y(this.f168d, this.b);
            return;
        }
        if (i == 2) {
            ((CHANNELVIEWMODEL) ((mj.c) this).a).z(this.f168d, this.b);
        } else if (i == 3) {
            ((CHANNELVIEWMODEL) ((mj.c) this).a).A(this.f168d, this.b);
        } else if (i == 4) {
            ((CHANNELVIEWMODEL) ((mj.c) this).a).B(this.f168d, this.b);
        }
    }

    public s0(@NonNull CHANNELVIEWMODEL channelviewmodel, String str, int i, int i2) {
        super(channelviewmodel);
        this.c = new ObservableField<>(Boolean.FALSE);
        this.f = new oj.b(new oj.a() { // from class: i9.r0
            public final void call() {
                this.a.b();
            }
        });
        this.b = str;
        this.f168d = i;
        this.f169e = i2;
        if (i2 != 1 && i == 0) {
            this.c.set(Boolean.TRUE);
        }
    }
}
