package org.eclipse.jetty.http;

import hk.i;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.eclipse.jetty.util.StringMap;
import tk.m;
import tk.o;

/* JADX INFO: compiled from: HttpFields.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class a {
    public static final vk.c c = vk.b.a(a.class);
    public static final TimeZone d;
    public static final ik.f e;
    public static final String[] f;
    public static final String[] g;
    public static final ThreadLocal<f> h;
    public static final String[] i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ThreadLocal<g> f38j;
    public static final String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ik.d f39l;
    public static final String m;
    public static ConcurrentMap<String, ik.d> n;
    public static int o;
    public static final Float p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Float f40q;
    public static final StringMap r;
    public final ArrayList<h> a = new ArrayList<>(20);
    public final HashMap<ik.d, h> b = new HashMap<>(32);

    /* JADX INFO: renamed from: org.eclipse.jetty.http.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HttpFields.java */
    public static class C0014a extends ThreadLocal<f> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public f initialValue() {
            return new f(null);
        }
    }

    /* JADX INFO: compiled from: HttpFields.java */
    public static class b extends ThreadLocal<g> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public g initialValue() {
            return new g(null);
        }
    }

    /* JADX INFO: compiled from: HttpFields.java */
    public class c implements Enumeration<String> {
        public final /* synthetic */ Enumeration a;

        public c(Enumeration enumeration) {
            this.a = enumeration;
        }

        @Override // java.util.Enumeration
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public String nextElement() {
            return this.a.nextElement().toString();
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.a.hasMoreElements();
        }
    }

    /* JADX INFO: compiled from: HttpFields.java */
    public class d implements Enumeration<String> {
        public h a;
        public final /* synthetic */ h b;

        public d(h hVar) {
            this.b = hVar;
            this.a = hVar;
        }

        @Override // java.util.Enumeration
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public String nextElement() throws NoSuchElementException {
            h hVar = this.a;
            if (hVar == null) {
                throw new NoSuchElementException();
            }
            this.a = hVar.c;
            return hVar.h();
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.a != null;
        }
    }

    /* JADX INFO: compiled from: HttpFields.java */
    public class e implements Enumeration<String> {
        public h a;
        public final /* synthetic */ h b;

        public e(h hVar) {
            this.b = hVar;
            this.a = hVar;
        }

        @Override // java.util.Enumeration
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public String nextElement() throws NoSuchElementException {
            h hVar = this.a;
            if (hVar == null) {
                throw new NoSuchElementException();
            }
            this.a = hVar.c;
            return hVar.h();
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.a != null;
        }
    }

    /* JADX INFO: compiled from: HttpFields.java */
    public static class f {
        public final StringBuilder a;
        public final GregorianCalendar b;

        public f() {
            this.a = new StringBuilder(32);
            this.b = new GregorianCalendar(a.d);
        }

        public void a(StringBuilder sb, long j4) {
            this.b.setTimeInMillis(j4);
            int i = this.b.get(7);
            int i2 = this.b.get(5);
            int i3 = this.b.get(2);
            int i4 = this.b.get(1) % 10000;
            int i5 = (int) ((j4 / 1000) % 86400);
            int i6 = i5 % 60;
            int i7 = i5 / 60;
            sb.append(a.f[i]);
            sb.append(',');
            sb.append(' ');
            o.a(sb, i2);
            sb.append('-');
            sb.append(a.g[i3]);
            sb.append('-');
            o.a(sb, i4 / 100);
            o.a(sb, i4 % 100);
            sb.append(' ');
            o.a(sb, i7 / 60);
            sb.append(':');
            o.a(sb, i7 % 60);
            sb.append(':');
            o.a(sb, i6);
            sb.append(" GMT");
        }

        public String b(long j4) {
            this.a.setLength(0);
            this.b.setTimeInMillis(j4);
            int i = this.b.get(7);
            int i2 = this.b.get(5);
            int i3 = this.b.get(2);
            int i4 = this.b.get(1);
            int i5 = this.b.get(11);
            int i6 = this.b.get(12);
            int i7 = this.b.get(13);
            this.a.append(a.f[i]);
            this.a.append(',');
            this.a.append(' ');
            o.a(this.a, i2);
            this.a.append(' ');
            this.a.append(a.g[i3]);
            this.a.append(' ');
            o.a(this.a, i4 / 100);
            o.a(this.a, i4 % 100);
            this.a.append(' ');
            o.a(this.a, i5);
            this.a.append(':');
            o.a(this.a, i6);
            this.a.append(':');
            o.a(this.a, i7);
            this.a.append(" GMT");
            return this.a.toString();
        }

        public /* synthetic */ f(C0014a c0014a) {
            this();
        }
    }

    /* JADX INFO: compiled from: HttpFields.java */
    public static final class h {
        public ik.d a;
        public ik.d b;
        public h c;

        public /* synthetic */ h(ik.d dVar, ik.d dVar2, C0014a c0014a) {
            this(dVar, dVar2);
        }

        public h(ik.d dVar, ik.d dVar2) {
            this.a = dVar;
            this.b = dVar2;
            this.c = null;
        }

        public long e() {
            return ik.g.i(this.b);
        }

        public String f() {
            return ik.g.f(this.a);
        }

        public int g() {
            return i.d.e(this.a);
        }

        public String h() {
            return ik.g.f(this.b);
        }

        public ik.d i() {
            return this.b;
        }

        public int j() {
            return hk.h.d.e(this.b);
        }

        public void k(ik.d dVar) throws IOException {
            ik.d dVar2 = this.a;
            if ((dVar2 instanceof ik.e.a ? ((ik.e.a) dVar2).e() : -1) >= 0) {
                dVar.R(this.a);
            } else {
                int index = this.a.getIndex();
                int iP = this.a.P();
                while (index < iP) {
                    int i = index + 1;
                    byte bN = this.a.N(index);
                    if (bN != 10 && bN != 13 && bN != 58) {
                        dVar.put(bN);
                    }
                    index = i;
                }
            }
            dVar.put((byte) 58);
            dVar.put((byte) 32);
            ik.d dVar3 = this.b;
            if ((dVar3 instanceof ik.e.a ? ((ik.e.a) dVar3).e() : -1) >= 0) {
                dVar.R(this.b);
            } else {
                int index2 = this.b.getIndex();
                int iP2 = this.b.P();
                while (index2 < iP2) {
                    int i2 = index2 + 1;
                    byte bN2 = this.b.N(index2);
                    if (bN2 != 10 && bN2 != 13) {
                        dVar.put(bN2);
                    }
                    index2 = i2;
                }
            }
            ik.g.c(dVar);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            sb.append(f());
            sb.append("=");
            sb.append(this.b);
            sb.append(this.c == null ? "" : "->");
            sb.append("]");
            return sb.toString();
        }
    }

    public static String L(String str, Map<String, String> map) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(59);
        if (iIndexOf < 0) {
            return str;
        }
        if (map == null) {
            return str.substring(0, iIndexOf).trim();
        }
        m mVar = new m(str.substring(iIndexOf), ";", false, true);
        while (mVar.hasMoreTokens()) {
            m mVar2 = new m(mVar.nextToken(), "= ");
            if (mVar2.hasMoreTokens()) {
                map.put(mVar2.nextToken(), mVar2.hasMoreTokens() ? mVar2.nextToken() : null);
            }
        }
        return str.substring(0, iIndexOf).trim();
    }

    public void g(String str, String str2, String str3, String str4, long j4, String str5, boolean z, boolean z2, int i2) {
        boolean z3;
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Bad cookie name");
        }
        StringBuilder sb = new StringBuilder(128);
        m.d(sb, str, "\"\\\n\r\t\f\b%+ ;=");
        sb.append('=');
        String string = sb.toString();
        if (str2 != null && str2.length() > 0) {
            m.d(sb, str2, "\"\\\n\r\t\f\b%+ ;=");
        }
        if (str5 != null && str5.length() > 0) {
            sb.append(";Comment=");
            m.d(sb, str5, "\"\\\n\r\t\f\b%+ ;=");
        }
        boolean z4 = true;
        if (str4 == null || str4.length() <= 0) {
            z3 = false;
        } else {
            sb.append(";Path=");
            if (str4.trim().startsWith("\"")) {
                sb.append(str4);
            } else {
                m.d(sb, str4, "\"\\\n\r\t\f\b%+ ;=");
            }
            z3 = true;
        }
        if (str3 == null || str3.length() <= 0) {
            z4 = false;
        } else {
            sb.append(";Domain=");
            m.d(sb, str3.toLowerCase(Locale.ENGLISH), "\"\\\n\r\t\f\b%+ ;=");
        }
        if (j4 >= 0) {
            sb.append(";Expires=");
            if (j4 == 0) {
                sb.append(m);
            } else {
                m(sb, System.currentTimeMillis() + (1000 * j4));
            }
            if (i2 > 0) {
                sb.append(";Max-Age=");
                sb.append(j4);
            }
        }
        if (z) {
            sb.append(";Secure");
        }
        if (z2) {
            sb.append(";HttpOnly");
        }
        String string2 = sb.toString();
        h hVarS = s("Set-Cookie");
        h hVar = null;
        while (true) {
            if (hVarS != null) {
                String string3 = hVarS.b == null ? null : hVarS.b.toString();
                if (string3 != null && string3.startsWith(string)) {
                    if (z4 || string3.contains("Domain")) {
                        if (z4) {
                            if (!string3.contains("Domain=" + str3)) {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    }
                    if (!z3 && !string3.contains("Path")) {
                        break;
                    }
                    if (z3) {
                        if (string3.contains("Path=" + str4)) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
                hVar = hVarS;
                hVarS = hVarS.c;
            }
            d(i.i0, new ik.h(string2));
            B(i.A, f39l);
        }
        this.a.remove(hVarS);
        if (hVar == null) {
            this.b.put(i.i0, hVarS.c);
        } else {
            hVar.c = hVarS.c;
        }
        d(i.i0, new ik.h(string2));
        B(i.A, f39l);
    }

    /* JADX INFO: compiled from: HttpFields.java */
    public static class g {
        public final SimpleDateFormat[] a;

        public g() {
            this.a = new SimpleDateFormat[a.i.length];
        }

        public long a(String str) {
            int i = 0;
            int i2 = 0;
            while (true) {
                SimpleDateFormat[] simpleDateFormatArr = this.a;
                if (i2 < simpleDateFormatArr.length) {
                    if (simpleDateFormatArr[i2] == null) {
                        simpleDateFormatArr[i2] = new SimpleDateFormat(a.i[i2], Locale.US);
                        this.a[i2].setTimeZone(a.d);
                    }
                    try {
                        continue;
                        return ((Date) this.a[i2].parseObject(str)).getTime();
                    } catch (Exception unused) {
                        i2++;
                    }
                } else {
                    if (!str.endsWith(" GMT")) {
                        return -1L;
                    }
                    String strSubstring = str.substring(i, str.length() - 4);
                    while (true) {
                        SimpleDateFormat[] simpleDateFormatArr2 = this.a;
                        if (i >= simpleDateFormatArr2.length) {
                            return -1L;
                        }
                        try {
                            return ((Date) simpleDateFormatArr2[i].parseObject(strSubstring)).getTime();
                        } catch (Exception unused2) {
                            i++;
                        }
                    }
                }
            }
        }

        public /* synthetic */ g(C0014a c0014a) {
            this();
        }
    }

    static {
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        d = timeZone;
        ik.f fVar = new ik.f("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        e = fVar;
        timeZone.setID("GMT");
        fVar.e(timeZone);
        f = new String[]{"Sat", "Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        g = new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec", "Jan"};
        h = new C0014a();
        i = new String[]{"EEE, dd MMM yyyy HH:mm:ss zzz", "EEE, dd-MMM-yy HH:mm:ss", "EEE MMM dd HH:mm:ss yyyy", "EEE, dd MMM yyyy HH:mm:ss", "EEE dd MMM yyyy HH:mm:ss zzz", "EEE dd MMM yyyy HH:mm:ss", "EEE MMM dd yyyy HH:mm:ss zzz", "EEE MMM dd yyyy HH:mm:ss", "EEE MMM-dd-yyyy HH:mm:ss zzz", "EEE MMM-dd-yyyy HH:mm:ss", "dd MMM yyyy HH:mm:ss zzz", "dd MMM yyyy HH:mm:ss", "dd-MMM-yy HH:mm:ss zzz", "dd-MMM-yy HH:mm:ss", "MMM dd HH:mm:ss yyyy zzz", "MMM dd HH:mm:ss yyyy", "EEE MMM dd HH:mm:ss yyyy zzz", "EEE, MMM dd HH:mm:ss yyyy zzz", "EEE, MMM dd HH:mm:ss yyyy", "EEE, dd-MMM-yy HH:mm:ss zzz", "EEE dd-MMM-yy HH:mm:ss zzz", "EEE dd-MMM-yy HH:mm:ss"};
        f38j = new b();
        String strN = n(0L);
        k = strN;
        f39l = new ik.h(strN);
        m = l(0L).trim();
        n = new ConcurrentHashMap();
        o = Integer.getInteger("org.eclipse.jetty.http.HttpFields.CACHE", 2000).intValue();
        Float f2 = new Float("1.0");
        p = f2;
        Float f3 = new Float("0.0");
        f40q = f3;
        StringMap stringMap = new StringMap();
        r = stringMap;
        stringMap.put((String) null, (Object) f2);
        stringMap.put("1.0", (Object) f2);
        stringMap.put("1", (Object) f2);
        stringMap.put("0.9", (Object) new Float("0.9"));
        stringMap.put("0.8", (Object) new Float("0.8"));
        stringMap.put("0.7", (Object) new Float("0.7"));
        stringMap.put("0.66", (Object) new Float("0.66"));
        stringMap.put("0.6", (Object) new Float("0.6"));
        stringMap.put("0.5", (Object) new Float("0.5"));
        stringMap.put("0.4", (Object) new Float("0.4"));
        stringMap.put("0.33", (Object) new Float("0.33"));
        stringMap.put("0.3", (Object) new Float("0.3"));
        stringMap.put("0.2", (Object) new Float("0.2"));
        stringMap.put("0.1", (Object) new Float("0.1"));
        stringMap.put("0", (Object) f3);
        stringMap.put("0.0", (Object) f3);
    }

    public static String l(long j4) {
        StringBuilder sb = new StringBuilder(28);
        m(sb, j4);
        return sb.toString();
    }

    public static void m(StringBuilder sb, long j4) {
        h.get().a(sb, j4);
    }

    public static String n(long j4) {
        return h.get().b(j4);
    }

    public void C(ik.d dVar, String str) {
        B(i.d.g(dVar), k(str));
    }

    public void D(String str, String str2) {
        if (str2 == null) {
            J(str);
        } else {
            B(i.d.h(str), k(str2));
        }
    }

    public void F(String str, long j4) {
        E(i.d.h(str), j4);
    }

    public void H(String str, long j4) {
        B(i.d.h(str), ik.g.g(j4));
    }

    public void I(ik.d dVar) {
        if (!(dVar instanceof ik.e.a)) {
            dVar = i.d.g(dVar);
        }
        for (h hVarRemove = this.b.remove(dVar); hVarRemove != null; hVarRemove = hVarRemove.c) {
            this.a.remove(hVarRemove);
        }
    }

    public void J(String str) {
        I(i.d.h(str));
    }

    public int K() {
        return this.a.size();
    }

    public void d(ik.d dVar, ik.d dVar2) throws IllegalArgumentException {
        if (dVar2 == null) {
            throw new IllegalArgumentException("null value");
        }
        if (!(dVar instanceof ik.e.a)) {
            dVar = i.d.g(dVar);
        }
        ik.d dVarF0 = dVar.f0();
        if (!(dVar2 instanceof ik.e.a) && hk.h.i(i.d.e(dVarF0))) {
            dVar2 = hk.h.d.g(dVar2);
        }
        ik.d dVarF1 = dVar2.f0();
        C0014a c0014a = null;
        h hVar = null;
        for (h hVar2 = this.b.get(dVarF0); hVar2 != null; hVar2 = hVar2.c) {
            hVar = hVar2;
        }
        h hVar3 = new h(dVarF0, dVarF1, c0014a);
        this.a.add(hVar3);
        if (hVar != null) {
            hVar.c = hVar3;
        } else {
            this.b.put(dVarF0, hVar3);
        }
    }

    public void e(String str, String str2) throws IllegalArgumentException {
        if (str2 == null) {
            return;
        }
        d(i.d.h(str), k(str2));
    }

    public void h() {
        this.a.clear();
        this.b.clear();
    }

    public boolean i(ik.d dVar) {
        return this.b.containsKey(i.d.g(dVar));
    }

    public boolean j(String str) {
        return this.b.containsKey(i.d.h(str));
    }

    public final ik.d k(String str) {
        ik.d dVar = n.get(str);
        if (dVar != null) {
            return dVar;
        }
        try {
            ik.h hVar = new ik.h(str, "ISO-8859-1");
            if (o <= 0) {
                return hVar;
            }
            if (n.size() > o) {
                n.clear();
            }
            ik.d dVarPutIfAbsent = n.putIfAbsent(str, hVar);
            return dVarPutIfAbsent != null ? dVarPutIfAbsent : hVar;
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException(e2);
        }
    }

    public h q(int i2) {
        return this.a.get(i2);
    }

    public final h r(ik.d dVar) {
        return this.b.get(i.d.g(dVar));
    }

    public final h s(String str) {
        return this.b.get(i.d.h(str));
    }

    public Enumeration<String> t() {
        return new c(Collections.enumeration(this.b.keySet()));
    }

    public String toString() {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            for (int i2 = 0; i2 < this.a.size(); i2++) {
                h hVar = this.a.get(i2);
                if (hVar != null) {
                    String strF = hVar.f();
                    if (strF != null) {
                        stringBuffer.append(strF);
                    }
                    stringBuffer.append(": ");
                    String strH = hVar.h();
                    if (strH != null) {
                        stringBuffer.append(strH);
                    }
                    stringBuffer.append("\r\n");
                }
            }
            stringBuffer.append("\r\n");
            return stringBuffer.toString();
        } catch (Exception e2) {
            c.e(e2);
            return e2.toString();
        }
    }

    public Collection<String> u() {
        ArrayList arrayList = new ArrayList(this.a.size());
        for (h hVar : this.a) {
            if (hVar != null) {
                arrayList.add(ik.g.f(hVar.a));
            }
        }
        return arrayList;
    }

    public Collection<String> A(String str) {
        h hVarS = s(str);
        if (hVarS == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (hVarS != null) {
            arrayList.add(hVarS.h());
            hVarS = hVarS.c;
        }
        return arrayList;
    }

    public void B(ik.d dVar, ik.d dVar2) {
        I(dVar);
        if (dVar2 == null) {
            return;
        }
        if (!(dVar instanceof ik.e.a)) {
            dVar = i.d.g(dVar);
        }
        if (!(dVar2 instanceof ik.e.a)) {
            dVar2 = hk.h.d.g(dVar2).f0();
        }
        h hVar = new h(dVar, dVar2, null);
        this.a.add(hVar);
        this.b.put(dVar, hVar);
    }

    public void E(ik.d dVar, long j4) {
        B(dVar, new ik.h(n(j4)));
    }

    public void G(ik.d dVar, long j4) {
        B(dVar, ik.g.g(j4));
    }

    public void f(hk.g gVar) {
        g(gVar.d(), gVar.f(), gVar.b(), gVar.e(), gVar.c(), gVar.a(), gVar.i(), gVar.h(), gVar.g());
    }

    public ik.d o(ik.d dVar) {
        h hVarR = r(dVar);
        if (hVarR != null) {
            return hVarR.b;
        }
        return null;
    }

    public long p(String str) {
        String strL;
        h hVarS = s(str);
        if (hVarS == null || (strL = L(ik.g.f(hVarS.b), null)) == null) {
            return -1L;
        }
        long jA = f38j.get().a(strL);
        if (jA != -1) {
            return jA;
        }
        throw new IllegalArgumentException("Cannot convert date: " + strL);
    }

    public long v(ik.d dVar) throws NumberFormatException {
        h hVarR = r(dVar);
        if (hVarR == null) {
            return -1L;
        }
        return hVarR.e();
    }

    public String w(ik.d dVar) {
        h hVarR = r(dVar);
        if (hVarR == null) {
            return null;
        }
        return hVarR.h();
    }

    public String x(String str) {
        h hVarS = s(str);
        if (hVarS == null) {
            return null;
        }
        return hVarS.h();
    }

    public Enumeration<String> y(ik.d dVar) {
        h hVarR = r(dVar);
        if (hVarR == null) {
            return Collections.enumeration(Collections.emptyList());
        }
        return new e(hVarR);
    }

    public Enumeration<String> z(String str) {
        h hVarS = s(str);
        if (hVarS == null) {
            return Collections.enumeration(Collections.emptyList());
        }
        return new d(hVarS);
    }
}
