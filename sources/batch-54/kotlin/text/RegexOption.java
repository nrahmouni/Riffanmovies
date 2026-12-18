package kotlin.text;

import fi.e;
import ph.a;
import wh.i;

/* JADX WARN: Enum visitor error
ny4cht.hn6rpj: Init of enum field 'IGNORE_CASE' uses external variables
	at b88de4.kjvsq2.tfmhk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:3)
	at jadx.core.dex.visitors.EnumVisitor.rkbyg9(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:133)
	at jadx.core.dex.visitors.EnumVisitor.bu48yw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:70)
	at jadx.core.dex.visitors.EnumVisitor.k9tktj(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
	at jadx.core.dex.visitors.EnumVisitor.z3rbmy(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:39)
	at jadx.core.dex.visitors.EnumVisitor.s7mg8m(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:46)
	at jadx.core.dex.visitors.EnumVisitor.v3uzmn(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:50)
	at jadx.core.dex.visitors.EnumVisitor.s7mg8m(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:41)
	at jadx.core.dex.visitors.EnumVisitor.sy8xg2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:158)
	at jadx.core.dex.visitors.EnumVisitor.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: Regex.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class RegexOption implements e {
    public static final RegexOption CANON_EQ;
    public static final RegexOption COMMENTS;
    public static final RegexOption DOT_MATCHES_ALL;
    public static final RegexOption IGNORE_CASE;
    public static final RegexOption LITERAL;
    public static final RegexOption MULTILINE;
    public static final RegexOption UNIX_LINES;
    public static final /* synthetic */ RegexOption[] a;
    public static final /* synthetic */ a b;
    private final int mask;
    private final int value;

    public RegexOption(String str, int i, int i2, int i3) {
        super(str, i);
        this.value = i2;
        this.mask = i3;
    }

    public static final /* synthetic */ RegexOption[] a() {
        return new RegexOption[]{IGNORE_CASE, MULTILINE, LITERAL, UNIX_LINES, COMMENTS, DOT_MATCHES_ALL, CANON_EQ};
    }

    public static a<RegexOption> getEntries() {
        return b;
    }

    static {
        int i = 2;
        IGNORE_CASE = new RegexOption("IGNORE_CASE", 0, i, 0, 2, null);
        int i2 = 0;
        int i3 = 2;
        i iVar = null;
        MULTILINE = new RegexOption("MULTILINE", 1, 8, i2, i3, iVar);
        int i4 = 0;
        int i5 = 2;
        i iVar2 = null;
        LITERAL = new RegexOption("LITERAL", i, 16, i4, i5, iVar2);
        UNIX_LINES = new RegexOption("UNIX_LINES", 3, 1, i2, i3, iVar);
        COMMENTS = new RegexOption("COMMENTS", 4, 4, i4, i5, iVar2);
        DOT_MATCHES_ALL = new RegexOption("DOT_MATCHES_ALL", 5, 32, i2, i3, iVar);
        CANON_EQ = new RegexOption("CANON_EQ", 6, 128, i4, i5, iVar2);
        RegexOption[] regexOptionArrA = a();
        a = regexOptionArrA;
        b = kotlin.enums.a.a(regexOptionArrA);
    }

    public /* synthetic */ RegexOption(String str, int i, int i2, int i3, int i4, i iVar) {
        this(str, i, i2, (i4 & 2) != 0 ? i2 : i3);
    }

    public static RegexOption valueOf(String str) {
        return (RegexOption) Enum.valueOf(RegexOption.class, str);
    }

    public static RegexOption[] values() {
        return (RegexOption[]) a.clone();
    }

    public int getMask() {
        return this.mask;
    }

    public int getValue() {
        return this.value;
    }
}
