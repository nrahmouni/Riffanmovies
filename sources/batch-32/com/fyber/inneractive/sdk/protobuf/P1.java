package com.fyber.inneractive.sdk.protobuf;

/* JADX WARN: Enum visitor error
java.lang.NullPointerException: Attempt to invoke interface method 'java.util.Iterator java.util.List.iterator()' on a null object reference
	at jadx.core.dex.visitors.EnumVisitor.mekf7f(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:5)
	at jadx.core.dex.visitors.EnumVisitor.rkbyg9(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:56)
	at jadx.core.dex.visitors.EnumVisitor.gr6q53(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:80)
	at jadx.core.dex.visitors.EnumVisitor.z3rbmy(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
	at jadx.core.dex.visitors.EnumVisitor.s7mg8m(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:46)
	at jadx.core.dex.visitors.EnumVisitor.sy8xg2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:139)
	at jadx.core.dex.visitors.EnumVisitor.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class P1 {
    private static final /* synthetic */ P1[] $VALUES;
    public static final P1 LAZY;
    public static final P1 LOOSE;
    public static final P1 STRICT;

    public abstract Object a(w wVar);

    static {
        P1 p1 = new P1() { // from class: com.fyber.inneractive.sdk.protobuf.M1
            @Override // com.fyber.inneractive.sdk.protobuf.P1
            public final Object a(w wVar) {
                return wVar.r();
            }
        };
        LOOSE = p1;
        P1 p2 = new P1() { // from class: com.fyber.inneractive.sdk.protobuf.N1
            @Override // com.fyber.inneractive.sdk.protobuf.P1
            public final Object a(w wVar) {
                return wVar.s();
            }
        };
        STRICT = p2;
        P1 p3 = new P1() { // from class: com.fyber.inneractive.sdk.protobuf.O1
            @Override // com.fyber.inneractive.sdk.protobuf.P1
            public final Object a(w wVar) {
                return wVar.e();
            }
        };
        LAZY = p3;
        $VALUES = new P1[]{p1, p2, p3};
    }

    public static P1 valueOf(String str) {
        return (P1) Enum.valueOf(P1.class, str);
    }

    public static P1[] values() {
        return (P1[]) $VALUES.clone();
    }

    public P1(String str, int i) {
        super(str, i);
    }
}
