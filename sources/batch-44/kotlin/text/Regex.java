package kotlin.text;

import ei.g;
import ei.n;
import fi.b0;
import fi.j;
import fi.m;
import ih.s;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import jh.r;
import jh.x;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.internal.FunctionReferenceImpl;
import mh.c;
import oh.d;
import vh.l;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: Regex.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class Regex implements Serializable {
    public static final a Companion = new a(null);
    private Set<? extends RegexOption> _options;
    private final Pattern nativePattern;

    /* JADX INFO: compiled from: Regex.kt */
    public static final class Serialized implements Serializable {
        public static final a Companion = new a(null);
        private static final long serialVersionUID = 0;
        private final int flags;
        private final String pattern;

        /* JADX INFO: compiled from: Regex.kt */
        public static final class a {
            public a() {
            }

            public /* synthetic */ a(i iVar) {
                this();
            }
        }

        public Serialized(String str, int i) {
            p.g(str, "pattern");
            this.pattern = str;
            this.flags = i;
        }

        private final Object readResolve() {
            Pattern patternCompile = Pattern.compile(this.pattern, this.flags);
            p.f(patternCompile, "compile(...)");
            return new Regex(patternCompile);
        }

        public final int getFlags() {
            return this.flags;
        }

        public final String getPattern() {
            return this.pattern;
        }
    }

    /* JADX INFO: compiled from: Regex.kt */
    public static final class b implements l<RegexOption, Boolean> {
        public final /* synthetic */ int a;

        public b(int i) {
            this.a = i;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Boolean invoke(RegexOption regexOption) {
            RegexOption regexOption2 = regexOption;
            return Boolean.valueOf((this.a & regexOption2.getMask()) == regexOption2.getValue());
        }
    }

    /* JADX INFO: renamed from: kotlin.text.Regex$findAll$2, reason: invalid class name */
    /* JADX INFO: compiled from: Regex.kt */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements l<fi.i, fi.i> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1, fi.i.class, "next", "next()Lkotlin/text/MatchResult;", 0);
        }

        public final fi.i invoke(fi.i iVar) {
            p.g(iVar, "p0");
            return iVar.next();
        }
    }

    public Regex(Pattern pattern) {
        p.g(pattern, "nativePattern");
        this.nativePattern = pattern;
    }

    public final String replace(CharSequence charSequence, String str) {
        p.g(charSequence, "input");
        p.g(str, "replacement");
        String strReplaceAll = this.nativePattern.matcher(charSequence).replaceAll(str);
        p.f(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    /* JADX INFO: compiled from: Regex.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(i iVar) {
            this();
        }

        public final int b(int i) {
            return (i & 2) != 0 ? i | 64 : i;
        }
    }

    /* JADX INFO: renamed from: kotlin.text.Regex$splitToSequence$1, reason: invalid class name */
    /* JADX INFO: compiled from: Regex.kt */
    @d(c = "kotlin.text.Regex$splitToSequence$1", f = "Regex.kt", l = {275, 283, 287}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements vh.p<ei.i<? super String>, c<? super s>, Object> {
        public final /* synthetic */ CharSequence $input;
        public final /* synthetic */ int $limit;
        public int I$0;
        private /* synthetic */ Object L$0;
        public Object L$1;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CharSequence charSequence, int i, c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$input = charSequence;
            this.$limit = i;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            AnonymousClass1 anonymousClass1 = Regex.this.new AnonymousClass1(this.$input, this.$limit, cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(ei.i<? super String> iVar, c<? super s> cVar) {
            return ((AnonymousClass1) create(iVar, cVar)).invokeSuspend(s.a);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0072 */
        /* JADX WARN: Code duplicated, block: B:23:0x007d */
        /* JADX WARN: Code duplicated, block: B:27:0x009e */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0070 -> B:21:0x0073). Please report as a decompilation issue!!! */
        public final Object invokeSuspend(Object obj) {
            Matcher matcher;
            AnonymousClass1 anonymousClass1;
            ei.i iVar;
            int i;
            String string;
            String string2;
            Object objF = nh.a.f();
            int i2 = this.label;
            int iEnd = 0;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            kotlin.c.b(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        int i3 = this.I$0;
                        Matcher matcher2 = (Matcher) this.L$1;
                        iVar = (ei.i) this.L$0;
                        kotlin.c.b(obj);
                        anonymousClass1 = this;
                        i = i3;
                        matcher = matcher2;
                        iEnd = matcher.end();
                        i++;
                        if (i != anonymousClass1.$limit - 1 || !matcher.find()) {
                            CharSequence charSequence = anonymousClass1.$input;
                            string2 = charSequence.subSequence(iEnd, charSequence.length()).toString();
                            anonymousClass1.L$0 = null;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.label = 3;
                            if (iVar.a(string2, anonymousClass1) == objF) {
                                return objF;
                            }
                        }
                        string = anonymousClass1.$input.subSequence(iEnd, matcher.start()).toString();
                        anonymousClass1.L$0 = iVar;
                        anonymousClass1.L$1 = matcher;
                        anonymousClass1.I$0 = i;
                        anonymousClass1.label = 2;
                        if (iVar.a(string, anonymousClass1) == objF) {
                            return objF;
                        }
                        iEnd = matcher.end();
                        i++;
                        if (i != anonymousClass1.$limit - 1) {
                        }
                        CharSequence charSequence2 = anonymousClass1.$input;
                        string2 = charSequence2.subSequence(iEnd, charSequence2.length()).toString();
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.label = 3;
                        if (iVar.a(string2, anonymousClass1) == objF) {
                            return objF;
                        }
                    }
                    return s.a;
                }
                kotlin.c.b(obj);
            } else {
                kotlin.c.b(obj);
                ei.i iVar2 = (ei.i) this.L$0;
                matcher = Regex.this.nativePattern.matcher(this.$input);
                if (this.$limit != 1 && matcher.find()) {
                    anonymousClass1 = this;
                    iVar = iVar2;
                    i = 0;
                    string = anonymousClass1.$input.subSequence(iEnd, matcher.start()).toString();
                    anonymousClass1.L$0 = iVar;
                    anonymousClass1.L$1 = matcher;
                    anonymousClass1.I$0 = i;
                    anonymousClass1.label = 2;
                    if (iVar.a(string, anonymousClass1) == objF) {
                        return objF;
                    }
                    iEnd = matcher.end();
                    i++;
                    if (i != anonymousClass1.$limit - 1) {
                    }
                    CharSequence charSequence3 = anonymousClass1.$input;
                    string2 = charSequence3.subSequence(iEnd, charSequence3.length()).toString();
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 3;
                    if (iVar.a(string2, anonymousClass1) == objF) {
                        return objF;
                    }
                    return s.a;
                }
                String string3 = this.$input.toString();
                this.label = 1;
                if (iVar2.a(string3, this) == objF) {
                    return objF;
                }
            }
            return s.a;
        }
    }

    public static /* synthetic */ fi.i find$default(Regex regex, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return regex.find(charSequence, i);
    }

    public static /* synthetic */ g findAll$default(Regex regex, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return regex.findAll(charSequence, i);
    }

    public static /* synthetic */ List split$default(Regex regex, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return regex.split(charSequence, i);
    }

    public static /* synthetic */ g splitToSequence$default(Regex regex, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return regex.splitToSequence(charSequence, i);
    }

    private final Object writeReplace() {
        String strPattern = this.nativePattern.pattern();
        p.f(strPattern, "pattern(...)");
        return new Serialized(strPattern, this.nativePattern.flags());
    }

    public final boolean containsMatchIn(CharSequence charSequence) {
        p.g(charSequence, "input");
        return this.nativePattern.matcher(charSequence).find();
    }

    public final fi.i find(CharSequence charSequence, int i) {
        p.g(charSequence, "input");
        Matcher matcher = this.nativePattern.matcher(charSequence);
        p.f(matcher, "matcher(...)");
        return m.a(matcher, i, charSequence);
    }

    public final g<fi.i> findAll(CharSequence charSequence, int i) {
        p.g(charSequence, "input");
        if (i >= 0 && i <= charSequence.length()) {
            return n.j(new fi.l(this, charSequence, i), AnonymousClass2.INSTANCE);
        }
        throw new IndexOutOfBoundsException("Start index out of bounds: " + i + ", input length: " + charSequence.length());
    }

    public final Set<RegexOption> getOptions() {
        Set set = this._options;
        if (set != null) {
            return set;
        }
        int iFlags = this.nativePattern.flags();
        EnumSet enumSetAllOf = EnumSet.allOf(RegexOption.class);
        p.d(enumSetAllOf);
        x.F(enumSetAllOf, new b(iFlags));
        Set<RegexOption> setUnmodifiableSet = Collections.unmodifiableSet(enumSetAllOf);
        p.f(setUnmodifiableSet, "unmodifiableSet(...)");
        this._options = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    public final String getPattern() {
        String strPattern = this.nativePattern.pattern();
        p.f(strPattern, "pattern(...)");
        return strPattern;
    }

    public final fi.i matchAt(CharSequence charSequence, int i) {
        p.g(charSequence, "input");
        Matcher matcherRegion = this.nativePattern.matcher(charSequence).useAnchoringBounds(false).useTransparentBounds(true).region(i, charSequence.length());
        if (!matcherRegion.lookingAt()) {
            return null;
        }
        p.d(matcherRegion);
        return new j(matcherRegion, charSequence);
    }

    public final fi.i matchEntire(CharSequence charSequence) {
        p.g(charSequence, "input");
        Matcher matcher = this.nativePattern.matcher(charSequence);
        p.f(matcher, "matcher(...)");
        return m.b(matcher, charSequence);
    }

    public final boolean matches(CharSequence charSequence) {
        p.g(charSequence, "input");
        return this.nativePattern.matcher(charSequence).matches();
    }

    public final boolean matchesAt(CharSequence charSequence, int i) {
        p.g(charSequence, "input");
        return this.nativePattern.matcher(charSequence).useAnchoringBounds(false).useTransparentBounds(true).region(i, charSequence.length()).lookingAt();
    }

    public final String replace(CharSequence charSequence, l<? super fi.i, ? extends CharSequence> lVar) {
        p.g(charSequence, "input");
        p.g(lVar, "transform");
        int iIntValue = 0;
        fi.i iVarFind$default = find$default(this, charSequence, 0, 2, null);
        if (iVarFind$default == null) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        StringBuilder sb2 = new StringBuilder(length);
        do {
            sb2.append(charSequence, iIntValue, iVarFind$default.c().m().intValue());
            sb2.append((CharSequence) lVar.invoke(iVarFind$default));
            iIntValue = iVarFind$default.c().l().intValue() + 1;
            iVarFind$default = iVarFind$default.next();
            if (iIntValue >= length) {
                break;
            }
        } while (iVarFind$default != null);
        if (iIntValue < length) {
            sb2.append(charSequence, iIntValue, length);
        }
        String string = sb2.toString();
        p.f(string, "toString(...)");
        return string;
    }

    public final String replaceFirst(CharSequence charSequence, String str) {
        p.g(charSequence, "input");
        p.g(str, "replacement");
        String strReplaceFirst = this.nativePattern.matcher(charSequence).replaceFirst(str);
        p.f(strReplaceFirst, "replaceFirst(...)");
        return strReplaceFirst;
    }

    public final List<String> split(CharSequence charSequence, int i) {
        p.g(charSequence, "input");
        b0.F0(i);
        Matcher matcher = this.nativePattern.matcher(charSequence);
        if (i == 1 || !matcher.find()) {
            return r.b(charSequence.toString());
        }
        ArrayList arrayList = new ArrayList(i > 0 ? ci.i.d(i, 10) : 10);
        int iEnd = 0;
        int i2 = i - 1;
        do {
            arrayList.add(charSequence.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i2 >= 0 && arrayList.size() == i2) {
                break;
            }
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(iEnd, charSequence.length()).toString());
        return arrayList;
    }

    public final g<String> splitToSequence(CharSequence charSequence, int i) {
        p.g(charSequence, "input");
        b0.F0(i);
        return ei.j.b(new AnonymousClass1(charSequence, i, null));
    }

    public final Pattern toPattern() {
        return this.nativePattern;
    }

    public String toString() {
        String string = this.nativePattern.toString();
        p.f(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(String str) {
        p.g(str, "pattern");
        Pattern patternCompile = Pattern.compile(str);
        p.f(patternCompile, "compile(...)");
        this(patternCompile);
    }

    public static final fi.i b(Regex regex, CharSequence charSequence, int i) {
        return regex.find(charSequence, i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(String str, RegexOption regexOption) {
        p.g(str, "pattern");
        p.g(regexOption, "option");
        Pattern patternCompile = Pattern.compile(str, Companion.b(regexOption.getValue()));
        p.f(patternCompile, "compile(...)");
        this(patternCompile);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(String str, Set<? extends RegexOption> set) {
        p.g(str, "pattern");
        p.g(set, "options");
        Pattern patternCompile = Pattern.compile(str, Companion.b(m.e(set)));
        p.f(patternCompile, "compile(...)");
        this(patternCompile);
    }
}
