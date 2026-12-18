package com.inmobi.media;

import android.util.SparseArray;

/* JADX WARN: Enum visitor error
ny4cht.hn6rpj: Can't remove SSA var: r3v21 com.inmobi.media.c4[], still in use, count: 1, list:
  (r3v21 com.inmobi.media.c4[]) from 0x01fe: INVOKE (r3v21 com.inmobi.media.c4[]) STATIC call: kotlin.enums.a.a(java.lang.Enum[]):ph.a A[MD:(java.lang.Enum[]):ph.a (s)] (LINE:513)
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
public final class c4 {
    d("NETWORK_UNAVAILABLE_ERROR"),
    e("UNKNOWN_ERROR"),
    f("NETWORK_IO_ERROR"),
    g("OUT_OF_MEMORY_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF8("INVALID_ENCRYPTED_RESPONSE_RECEIVED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF10("RESPONSE_EXCEEDS_SPECIFIED_SIZE_LIMIT"),
    h("GZIP_DECOMPRESSION_FAILED"),
    i("BAD_REQUEST"),
    j("GDPR_COMPLIANCE_ENFORCED"),
    k("GENERIC_HTTP_2XX"),
    l("RESPONSE_PARSING_ERROR"),
    m("RETRY_ATTEMPTED"),
    n("NETWORK_UNAVAILABLE_CONTEXT_LOSS"),
    o("NETWORK_UNAVAILABLE_IDLE_MODE"),
    p("NETWORK_UNAVAILABLE_NO_CONNECTION_M_OR_ABOVE"),
    q("NETWORK_UNAVAILABLE_NO_CONNECTION_BELOW_M"),
    r("NETWORK_UNAVAILABLE_EXCEPTION"),
    s("NETWORK_PREPARE_FAIL"),
    t("NETWORK_UNAVAILABLE_CUSTOM_VALIDATOR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("HTTP_NO_CONTENT"),
    /* JADX INFO: Fake field, exist only in values array */
    EF3("HTTP_NOT_MODIFIED"),
    u("HTTP_SEE_OTHER"),
    v("HTTP_SERVER_NOT_FOUND"),
    w("HTTP_MOVED_TEMP"),
    /* JADX INFO: Fake field, exist only in values array */
    EF3("HTTP_INTERNAL_SERVER_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("HTTP_NOT_IMPLEMENTED"),
    x("HTTP_BAD_GATEWAY"),
    y("HTTP_SERVER_NOT_AVAILABLE"),
    z("HTTP_GATEWAY_TIMEOUT"),
    /* JADX INFO: Fake field, exist only in values array */
    EF389("HTTP_VERSION_NOT_SUPPORTED");

    public static final b4 b;
    public static final SparseArray c;
    public final int a;

    static {
        kotlin.enums.a.a(new c4[]{r0, r2, r4, r6, r8, r10, r12, r14, r11, r9, r7, r5, r3, r1, r3, r1, r3, r1, r3, r1, r3, r1, r3, r1, r3, r1, r3, r1, r3, new c4("HTTP_VERSION_NOT_SUPPORTED")});
        b = new b4();
        c = new SparseArray();
        for (c4 c4Var : values()) {
            c.put(c4Var.a, c4Var);
        }
    }

    public static c4 valueOf(String str) {
        return (c4) Enum.valueOf(c4.class, str);
    }

    public static c4[] values() {
        return (c4[]) A.clone();
    }

    public c4(String str) {
        super(str, i);
        this.a = i;
    }
}
