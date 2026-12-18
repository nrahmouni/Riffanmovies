package kotlin.enums;

import java.io.Serializable;
import java.lang.Enum;
import jh.d;
import jh.n;
import wh.p;

/* JADX INFO: compiled from: EnumEntries.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class EnumEntriesList<T extends Enum<T>> extends d<T> implements ph.a<T>, Serializable {
    private final T[] entries;

    @Override // java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return contains((Enum) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return indexOf((Enum) obj);
        }
        return -1;
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return lastIndexOf((Enum) obj);
        }
        return -1;
    }

    public EnumEntriesList(T[] tArr) {
        p.g(tArr, "entries");
        this.entries = tArr;
    }

    private final Object writeReplace() {
        return new EnumEntriesSerializationProxy(this.entries);
    }

    public boolean contains(T t3) {
        p.g(t3, "element");
        return ((Enum) n.F(this.entries, t3.ordinal())) == t3;
    }

    @Override // java.util.List
    public T get(int i) {
        d.Companion.b(i, this.entries.length);
        return this.entries[i];
    }

    public int getSize() {
        return this.entries.length;
    }

    public int indexOf(T t3) {
        p.g(t3, "element");
        int iOrdinal = t3.ordinal();
        if (((Enum) n.F(this.entries, iOrdinal)) == t3) {
            return iOrdinal;
        }
        return -1;
    }

    public int lastIndexOf(T t3) {
        p.g(t3, "element");
        return indexOf((Object) t3);
    }
}
