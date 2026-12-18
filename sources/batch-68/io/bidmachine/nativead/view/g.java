package io.bidmachine.nativead.view;

import android.view.View;
import io.bidmachine.Executable;
import java.util.Set;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class g implements Executable {
    public final /* synthetic */ Set a;

    public /* synthetic */ g(Set set) {
        this.a = set;
    }

    public final void execute(Object obj) {
        this.a.add((View) obj);
    }
}
