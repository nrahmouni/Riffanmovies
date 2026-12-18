package com.inmobi.media;

/* JADX WARN: Enum visitor error
ny4cht.hn6rpj: Can't remove SSA var: r10v2 com.inmobi.media.V9[], still in use, count: 1, list:
  (r10v2 com.inmobi.media.V9[]) from 0x003b: INVOKE (r10v2 com.inmobi.media.V9[]) STATIC call: kotlin.enums.a.a(java.lang.Enum[]):ph.a A[MD:(java.lang.Enum[]):ph.a (s)] (LINE:62)
	at eate3n.rd23e9.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:10)
	at eate3n.aw4g8w.pe472t(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:157)
	at eate3n.aw4g8w.aw4g8w(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:22)
	at eate3n.aw4g8w.nag3n9(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
	at eate3n.aw4g8w.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
	at eate3n.ygmbt3.accept(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:10)
	at java.util.ArrayList.forEach(ArrayList.java:1621)
	at eate3n.aw4g8w.ygmbt3(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:16)
	at eate3n.aw4g8w.s7mg8m(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
	at jadx.core.dex.visitors.EnumVisitor.sy8xg2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:275)
	at jadx.core.dex.visitors.EnumVisitor.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class V9 {
    b("HIGHEST"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("HIGH"),
    c("MEDIUM"),
    /* JADX INFO: Fake field, exist only in values array */
    EF33("LOW"),
    /* JADX INFO: Fake field, exist only in values array */
    EF41("LOWEST");

    public final int a;

    static {
        kotlin.enums.a.a(v9Arr);
    }

    public static V9 valueOf(String str) {
        return (V9) Enum.valueOf(V9.class, str);
    }

    public static V9[] values() {
        return (V9[]) d.clone();
    }

    public V9(String str) {
        super(str, i);
        this.a = i;
    }
}
