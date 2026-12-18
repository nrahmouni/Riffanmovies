package androidx.lifecycle.viewmodel;

import java.util.LinkedHashMap;
import java.util.Map;
import wh.p;

/* JADX INFO: compiled from: CreationExtras.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class CreationExtras {
    private final Map<Key<?>, Object> map = new LinkedHashMap();

    /* JADX INFO: compiled from: CreationExtras.kt */
    public interface Key<T> {
    }

    public abstract <T> T get(Key<T> key);

    /* JADX INFO: compiled from: CreationExtras.kt */
    public static final class Empty extends CreationExtras {
        public static final Empty INSTANCE = new Empty();

        @Override // androidx.lifecycle.viewmodel.CreationExtras
        public <T> T get(Key<T> key) {
            p.g(key, "key");
            return null;
        }

        private Empty() {
        }
    }

    public final Map<Key<?>, Object> getMap$lifecycle_viewmodel_release() {
        return this.map;
    }
}
