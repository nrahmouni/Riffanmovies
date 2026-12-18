package androidx.core.content;

import android.content.ComponentName;
import androidx.core.util.Predicate;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class s implements Predicate {
    public final /* synthetic */ ComponentName a;

    public /* synthetic */ s(ComponentName componentName) {
        this.a = componentName;
    }

    public final boolean test(Object obj) {
        return this.a.equals((ComponentName) obj);
    }
}
