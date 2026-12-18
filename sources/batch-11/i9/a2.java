package i9;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.mgs.carparking.model.LOOKCHANNELVIEWMODEL;
import com.mgs.carparking.netbean.ChannnelFilterEntry;

/* JADX INFO: compiled from: ITEMLOOKCHANNELTYPECHANNELVIEWMODEL.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a2 extends mj.c<LOOKCHANNELVIEWMODEL> {
    public ChannnelFilterEntry b;
    public int c;
    public ObservableField<Boolean> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public oj.b f64e;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        ((LOOKCHANNELVIEWMODEL) ((mj.c) this).a).z(this.c, this.b);
    }

    public a2(@NonNull LOOKCHANNELVIEWMODEL lookchannelviewmodel, ChannnelFilterEntry channnelFilterEntry, int i, int i2) {
        super(lookchannelviewmodel);
        this.d = new ObservableField<>(Boolean.FALSE);
        this.f64e = new oj.b(new z1(this));
        this.b = channnelFilterEntry;
        this.c = i;
        if (i == 0) {
            this.d.set(Boolean.TRUE);
        }
    }
}
