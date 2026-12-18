package kotlin.enums;

import wh.p;

/* JADX INFO: compiled from: EnumEntries.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class a {
    public static final <E extends Enum<E>> ph.a<E> a(E[] eArr) {
        p.g(eArr, "entries");
        return new EnumEntriesList(eArr);
    }
}
