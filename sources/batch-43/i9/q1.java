package i9;

import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableList;
import com.mgs.carparking.model.FEEDBACKVIEWMODEL;
import com.mgs.carparking.netbean.FeedbackTypeEntry;

/* JADX INFO: compiled from: ITEMFEEDBACKTYPEVIEWMODEL.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class q1 extends mj.c<FEEDBACKVIEWMODEL> {
    public int b;
    public FEEDBACKVIEWMODEL c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FeedbackTypeEntry f166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField<Boolean> f167e;
    public ObservableList<q1> f;
    public oj.b g;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        if (((Boolean) this.f167e.get()).booleanValue()) {
            return;
        }
        this.f167e.set(Boolean.TRUE);
        for (int i = 0; i < this.f.size(); i++) {
            if (i != this.b) {
                ((q1) this.f.get(i)).f167e.set(Boolean.FALSE);
            }
        }
    }

    public q1(@NonNull FEEDBACKVIEWMODEL feedbackviewmodel, FeedbackTypeEntry feedbackTypeEntry, ObservableList<q1> observableList, int i) {
        super(feedbackviewmodel);
        this.f167e = new ObservableField<>(Boolean.FALSE);
        this.g = new oj.b(new oj.a() { // from class: i9.p1
            public final void call() {
                this.a.b();
            }
        });
        this.c = feedbackviewmodel;
        this.f166d = feedbackTypeEntry;
        this.b = i;
        this.f = observableList;
        this.f167e.set(Boolean.valueOf(feedbackTypeEntry.isFlag()));
    }
}
