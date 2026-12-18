package j9;

import androidx.databinding.ObservableBoolean;

/* JADX INFO: compiled from: SelectModeEvent.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class x {
    public int a;
    public ObservableBoolean b;

    public x(int i, ObservableBoolean observableBoolean) {
        wh.p.g(observableBoolean, "isSelectMode");
        this.a = i;
        this.b = observableBoolean;
    }

    public final int a() {
        return this.a;
    }

    public final ObservableBoolean b() {
        return this.b;
    }
}
