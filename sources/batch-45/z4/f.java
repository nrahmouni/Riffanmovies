package z4;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import e5.h0;
import e5.k;
import e5.r;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: WebvttCueParser.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class f {
    public static final Pattern b = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");
    public static final Pattern c = Pattern.compile("(\\S+?):(\\S+)");
    public final StringBuilder a = new StringBuilder();

    /* JADX INFO: compiled from: WebvttCueParser.java */
    public static final class a {
        public static final String[] e = new String[0];
        public final String a;
        public final int b;
        public final String c;
        public final String[] d;

        public static a b() {
            return new a("", 0, "", new String[0]);
        }

        public a(String str, int i, String str2, String[] strArr) {
            this.b = i;
            this.a = str;
            this.c = str2;
            this.d = strArr;
        }

        public static a a(String str, int i) {
            String str2;
            String[] strArr;
            String strTrim = str.trim();
            e5.a.a(!strTrim.isEmpty());
            int iIndexOf = strTrim.indexOf(" ");
            if (iIndexOf == -1) {
                str2 = "";
            } else {
                String strTrim2 = strTrim.substring(iIndexOf).trim();
                strTrim = strTrim.substring(0, iIndexOf);
                str2 = strTrim2;
            }
            String[] strArrU0 = h0.u0(strTrim, "\\.");
            String str3 = strArrU0[0];
            if (strArrU0.length > 1) {
                strArr = (String[]) h0.l0(strArrU0, 1, strArrU0.length);
            } else {
                strArr = e;
            }
            return new a(str3, i, str2, strArr);
        }
    }

    /* JADX INFO: compiled from: WebvttCueParser.java */
    public static final class b implements Comparable<b> {
        public final int a;
        public final d b;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public int compareTo(@NonNull b bVar) {
            return this.a - bVar.a;
        }

        public b(int i, d dVar) {
            this.a = i;
            this.b = dVar;
        }
    }

    public static boolean i(@Nullable String str, Matcher matcher, r rVar, e.b bVar, StringBuilder sb, List<d> list) {
        try {
            bVar.n(h.d(matcher.group(1))).h(h.d(matcher.group(2)));
            j(matcher.group(3), bVar);
            sb.setLength(0);
            String strL = rVar.l();
            while (!TextUtils.isEmpty(strL)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(strL.trim());
                strL = rVar.l();
            }
            k(str, sb.toString(), bVar, list);
            return true;
        } catch (NumberFormatException unused) {
            k.h("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return false;
        }
    }

    public static void b(@Nullable String str, a aVar, SpannableStringBuilder spannableStringBuilder, List<d> list, List<b> list2) {
        int i = aVar.b;
        int length = spannableStringBuilder.length();
        String str2 = aVar.a;
        str2.hashCode();
        switch (str2) {
            case "":
            case "c":
            case "v":
            case "lang":
                break;
            case "b":
                spannableStringBuilder.setSpan(new StyleSpan(1), i, length, 33);
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i, length, 33);
                break;
            default:
                return;
        }
        list2.clear();
        e(list, str, aVar, list2);
        int size = list2.size();
        for (int i2 = 0; i2 < size; i2++) {
            c(spannableStringBuilder, list2.get(i2).b, i, length);
        }
    }

    public static void c(SpannableStringBuilder spannableStringBuilder, d dVar, int i, int i2) {
        if (dVar == null) {
            return;
        }
        if (dVar.g() != -1) {
            spannableStringBuilder.setSpan(new StyleSpan(dVar.g()), i, i2, 33);
        }
        if (dVar.k()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (dVar.l()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (dVar.j()) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(dVar.b()), i, i2, 33);
        }
        if (dVar.i()) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(dVar.a()), i, i2, 33);
        }
        if (dVar.c() != null) {
            spannableStringBuilder.setSpan(new TypefaceSpan(dVar.c()), i, i2, 33);
        }
        Layout.Alignment alignmentH = dVar.h();
        if (alignmentH != null) {
            spannableStringBuilder.setSpan(new AlignmentSpan.Standard(alignmentH), i, i2, 33);
        }
        int iE = dVar.e();
        if (iE == 1) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) dVar.d(), true), i, i2, 33);
        } else if (iE == 2) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(dVar.d()), i, i2, 33);
        } else {
            if (iE != 3) {
                return;
            }
            spannableStringBuilder.setSpan(new RelativeSizeSpan(dVar.d() / 100.0f), i, i2, 33);
        }
    }

    public static int d(String str, int i) {
        int iIndexOf = str.indexOf(62, i);
        return iIndexOf == -1 ? str.length() : iIndexOf + 1;
    }

    public static void j(String str, e.b bVar) {
        Matcher matcher = c.matcher(str);
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            try {
                if ("line".equals(strGroup)) {
                    l(strGroup2, bVar);
                } else if ("align".equals(strGroup)) {
                    bVar.p(o(strGroup2));
                } else if ("position".equals(strGroup)) {
                    n(strGroup2, bVar);
                } else if ("size".equals(strGroup)) {
                    bVar.q(h.c(strGroup2));
                } else {
                    k.h("WebvttCueParser", "Unknown cue setting " + strGroup + ":" + strGroup2);
                }
            } catch (NumberFormatException unused) {
                k.h("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    public static void k(@Nullable String str, String str2, e.b bVar, List<d> list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < str2.length()) {
            char cCharAt = str2.charAt(i);
            if (cCharAt == '&') {
                i++;
                int iIndexOf = str2.indexOf(59, i);
                int iIndexOf2 = str2.indexOf(32, i);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    a(str2.substring(i, iIndexOf), spannableStringBuilder);
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i++;
            } else {
                int iD = i + 1;
                if (iD < str2.length()) {
                    boolean z = str2.charAt(iD) == '/';
                    iD = d(str2, iD);
                    int i2 = iD - 2;
                    boolean z2 = str2.charAt(i2) == '/';
                    int i3 = i + (z ? 2 : 1);
                    if (!z2) {
                        i2 = iD - 1;
                    }
                    String strSubstring = str2.substring(i3, i2);
                    if (!strSubstring.trim().isEmpty()) {
                        String strF = f(strSubstring);
                        if (g(strF)) {
                            if (z) {
                                while (!arrayDeque.isEmpty()) {
                                    a aVar = (a) arrayDeque.pop();
                                    b(str, aVar, spannableStringBuilder, list, arrayList);
                                    if (aVar.a.equals(strF)) {
                                        break;
                                    }
                                }
                            } else if (!z2) {
                                arrayDeque.push(a.a(strSubstring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i = iD;
            }
        }
        while (!arrayDeque.isEmpty()) {
            b(str, (a) arrayDeque.pop(), spannableStringBuilder, list, arrayList);
        }
        b(str, a.b(), spannableStringBuilder, list, arrayList);
        bVar.o(spannableStringBuilder);
    }

    public static void l(String str, e.b bVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            bVar.j(m(str.substring(iIndexOf + 1)));
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            bVar.i(h.c(str)).k(0);
            return;
        }
        int i = Integer.parseInt(str);
        if (i < 0) {
            i--;
        }
        bVar.i(i).k(1);
    }

    public static void n(String str, e.b bVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            bVar.m(m(str.substring(iIndexOf + 1)));
            str = str.substring(0, iIndexOf);
        }
        bVar.l(h.c(str));
    }

    public static void a(String str, SpannableStringBuilder spannableStringBuilder) {
        str.hashCode();
        switch (str) {
            case "gt":
                spannableStringBuilder.append('>');
                break;
            case "lt":
                spannableStringBuilder.append('<');
                break;
            case "amp":
                spannableStringBuilder.append('&');
                break;
            case "nbsp":
                spannableStringBuilder.append(' ');
                break;
            default:
                k.h("WebvttCueParser", "ignoring unsupported entity: '&" + str + ";'");
                break;
        }
    }

    public static void e(List<d> list, @Nullable String str, a aVar, List<b> list2) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            d dVar = list.get(i);
            int iF = dVar.f(str, aVar.a, aVar.d, aVar.c);
            if (iF > 0) {
                list2.add(new b(iF, dVar));
            }
        }
        Collections.sort(list2);
    }

    public static String f(String str) {
        String strTrim = str.trim();
        e5.a.a(!strTrim.isEmpty());
        return h0.v0(strTrim, "[ \\.]")[0];
    }

    public static boolean g(String str) {
        str.hashCode();
        switch (str) {
            case "b":
            case "c":
            case "i":
            case "u":
            case "v":
            case "lang":
                return true;
            default:
                return false;
        }
    }

    public static int m(String str) {
        str.hashCode();
        switch (str) {
            case "center":
            case "middle":
                return 1;
            case "end":
                return 2;
            case "start":
                return 0;
            default:
                k.h("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    public static int o(String str) {
        str.hashCode();
        switch (str) {
            case "center":
            case "middle":
                return 2;
            case "end":
                return 3;
            case "left":
                return 4;
            case "right":
                return 5;
            case "start":
                return 1;
            default:
                k.h("WebvttCueParser", "Invalid alignment value: " + str);
                return 2;
        }
    }

    public boolean h(r rVar, e.b bVar, List<d> list) {
        String strL = rVar.l();
        if (strL == null) {
            return false;
        }
        Pattern pattern = b;
        Matcher matcher = pattern.matcher(strL);
        if (matcher.matches()) {
            return i(null, matcher, rVar, bVar, this.a, list);
        }
        String strL2 = rVar.l();
        if (strL2 == null) {
            return false;
        }
        Matcher matcher2 = pattern.matcher(strL2);
        if (!matcher2.matches()) {
            return false;
        }
        return i(strL.trim(), matcher2, rVar, bVar, this.a, list);
    }
}
