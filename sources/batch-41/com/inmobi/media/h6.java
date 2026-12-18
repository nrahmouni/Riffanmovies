package com.inmobi.media;

/* JADX WARN: Enum visitor error
ny4cht.hn6rpj: Can't remove SSA var: r7v4 com.inmobi.media.h6[], still in use, count: 1, list:
  (r7v4 com.inmobi.media.h6[]) from 0x008d: INVOKE (r7v4 com.inmobi.media.h6[]) STATIC call: kotlin.enums.a.a(java.lang.Enum[]):ph.a A[MD:(java.lang.Enum[]):ph.a (s)] (LINE:144)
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
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class h6 {
    LPClickStart("clickStartCalled", "sdk_click_detected", 0),
    LPStartFailed("landingsStartFailed", "valid_click_failed", 1),
    LPStartSuccess("landingsStartSuccess", "browser_open_success", 2),
    LPBrowserOpenFailed("browserOpenFailed", "browser_open_failed", 2),
    LPPageStart("landingsPageStarted", "on_page_started", 3),
    LPCompleteSuccess("landingsCompleteSuccess", "landing_success", 4),
    LPCompleteFailed("landingsCompleteFailed", "landing_failed", 4);

    public final String a;
    public final String b;
    public final int c;

    static {
        kotlin.enums.a.a(h6VarArr);
    }

    public static h6 valueOf(String str) {
        return (h6) Enum.valueOf(h6.class, str);
    }

    public static h6[] values() {
        return (h6[]) k.clone();
    }

    public h6(String str, String str2, int i) {
        super(str, i);
        this.a = str;
        this.b = str2;
        this.c = i;
    }
}
