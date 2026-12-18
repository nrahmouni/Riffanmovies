package androidx.core.os;

import android.os.PersistableBundle;
import androidx.annotation.RequiresApi;
import androidx.core.view.MotionEventCompat;
import java.util.Map;
import kotlin.Pair;
import wh.p;

/* JADX INFO: compiled from: PersistableBundle.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class PersistableBundleKt {
    @RequiresApi(MotionEventCompat.AXIS_WHEEL)
    public static final PersistableBundle persistableBundleOf(Pair<String, ? extends Object>... pairArr) {
        p.g(pairArr, "pairs");
        PersistableBundle persistableBundleCreatePersistableBundle = PersistableBundleApi21ImplKt.createPersistableBundle(pairArr.length);
        for (Pair<String, ? extends Object> pair : pairArr) {
            PersistableBundleApi21ImplKt.putValue(persistableBundleCreatePersistableBundle, (String) pair.component1(), pair.component2());
        }
        return persistableBundleCreatePersistableBundle;
    }

    @RequiresApi(MotionEventCompat.AXIS_WHEEL)
    public static final PersistableBundle toPersistableBundle(Map<String, ? extends Object> map) {
        p.g(map, "<this>");
        PersistableBundle persistableBundleCreatePersistableBundle = PersistableBundleApi21ImplKt.createPersistableBundle(map.size());
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            PersistableBundleApi21ImplKt.putValue(persistableBundleCreatePersistableBundle, entry.getKey(), entry.getValue());
        }
        return persistableBundleCreatePersistableBundle;
    }

    @RequiresApi(MotionEventCompat.AXIS_WHEEL)
    public static final PersistableBundle persistableBundleOf() {
        return PersistableBundleApi21ImplKt.createPersistableBundle(0);
    }
}
