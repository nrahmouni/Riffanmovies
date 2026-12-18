package i9;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.dbtable.VideoLookHistoryEntry;
import com.mgs.carparking.model.HISTORYVIEWMODEL;

/* JADX INFO: compiled from: ITEMHISTORYVIEWMODEL.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class v1 extends mj.c<HISTORYVIEWMODEL> {
    public VideoLookHistoryEntry b;
    public ObservableField<String> c;
    public ObservableField<Boolean> d;
    public HISTORYVIEWMODEL e;
    public oj.b f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public oj.b f33g;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        if (this.e.n.get()) {
            ObservableField<Boolean> observableField = this.d;
            observableField.set(Boolean.valueOf(!((Boolean) observableField.get()).booleanValue()));
            if (!((Boolean) this.d.get()).booleanValue()) {
                this.e.r.remove(this);
                this.e.o.set(ak.r.a().getResources().getString(R.string.text_all_select));
            } else {
                this.e.r.add(this);
                if (this.e.s.size() == this.e.r.size()) {
                    this.e.o.set(ak.r.a().getResources().getString(R.string.text_unall_select));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        if (this.e.n.get()) {
            return;
        }
        this.e.p(this.b);
    }

    public v1(@NonNull HISTORYVIEWMODEL historyviewmodel, VideoLookHistoryEntry videoLookHistoryEntry) {
        super(historyviewmodel);
        this.c = new ObservableField<>("");
        this.d = new ObservableField<>(Boolean.FALSE);
        this.f = new oj.b(new t1(this));
        this.f33g = new oj.b(new u1(this));
        this.e = historyviewmodel;
        this.b = videoLookHistoryEntry;
        if (videoLookHistoryEntry.getDuration() - videoLookHistoryEntry.getContentPosition() <= 100) {
            if (videoLookHistoryEntry.getDuration() - videoLookHistoryEntry.getContentPosition() == 0) {
                this.c.set("0% " + ak.r.a().getResources().getString(R.string.str_look_time));
                return;
            }
            this.c.set("100% " + ak.r.a().getResources().getString(R.string.str_look_time));
            return;
        }
        this.c.set(ak.r.a().getResources().getString(R.string.str_leave) + da.i0.b(videoLookHistoryEntry.getDuration() - videoLookHistoryEntry.getContentPosition()));
    }
}
