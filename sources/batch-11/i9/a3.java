package i9;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.mgs.carparking.model.VIDEOPLAYDETAILVIEWMODEL;
import com.mgs.carparking.netbean.SeriesInfoEntry;

/* JADX INFO: compiled from: ITEMVIDEOSEASONVIEWMODEL.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a3 extends mj.c<VIDEOPLAYDETAILVIEWMODEL> {
    public SeriesInfoEntry b;
    public ObservableField<Boolean> c;
    public oj.b d;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        ((VIDEOPLAYDETAILVIEWMODEL) ((mj.c) this).a).V0(this.b.getVod_id());
    }

    public a3(@NonNull VIDEOPLAYDETAILVIEWMODEL videoplaydetailviewmodel, SeriesInfoEntry seriesInfoEntry) {
        super(videoplaydetailviewmodel);
        Boolean bool = Boolean.FALSE;
        this.c = new ObservableField<>(bool);
        this.d = new oj.b(new z2(this));
        this.b = seriesInfoEntry;
        if (seriesInfoEntry.getDefault().booleanValue()) {
            this.c.set(Boolean.TRUE);
        } else {
            this.c.set(bool);
        }
    }
}
