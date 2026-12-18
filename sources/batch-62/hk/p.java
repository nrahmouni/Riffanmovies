package hk;

import io.bidmachine.iab.IabError;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

/* JADX INFO: compiled from: MimeTypes.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class p {
    public static final vk.c a = vk.b.a(p.class);
    public static int b = 15;
    public static final ik.e c;
    public static final ik.e.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ik.e.a f75e;
    public static final ik.e.a f;
    public static final ik.e.a g;
    public static final ik.e.a h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ik.e.a f76i;
    public static final ik.e.a j;
    public static final ik.e.a k;
    public static final ik.e.a l;
    public static final ik.e.a m;
    public static final ik.e.a n;
    public static final ik.e.a o;
    public static final ik.e.a p;
    public static final ik.e.a q;
    public static final ik.e.a r;
    public static final ik.e.a s;
    public static final ik.e.a t;
    public static final ik.e.a u;
    public static final ik.e.a v;
    public static final ik.e.a w;
    public static final ik.e.a x;
    public static final Map y;
    public static final Map z;

    static {
        ik.e eVar = new ik.e();
        c = eVar;
        d = eVar.a("application/x-www-form-urlencoded", 1);
        f75e = eVar.a("message/http", 2);
        f = eVar.a("multipart/byteranges", 3);
        g = eVar.a("text/html", 4);
        h = eVar.a("text/plain", 5);
        f76i = eVar.a("text/xml", 6);
        j = eVar.a("text/json", 7);
        k = eVar.a("text/html;charset=ISO-8859-1", 8);
        l = eVar.a("text/plain;charset=ISO-8859-1", 9);
        m = eVar.a("text/xml;charset=ISO-8859-1", 10);
        n = eVar.a("text/html;charset=UTF-8", 11);
        o = eVar.a("text/plain;charset=UTF-8", 12);
        p = eVar.a("text/xml;charset=UTF-8", 13);
        q = eVar.a("text/json;charset=UTF-8", 14);
        r = eVar.a("text/html; charset=ISO-8859-1", 8);
        s = eVar.a("text/plain; charset=ISO-8859-1", 9);
        t = eVar.a("text/xml; charset=ISO-8859-1", 10);
        u = eVar.a("text/html; charset=UTF-8", 11);
        v = eVar.a("text/plain; charset=UTF-8", 12);
        w = eVar.a("text/xml; charset=UTF-8", 13);
        x = eVar.a("text/json; charset=UTF-8", 14);
        y = new HashMap();
        z = new HashMap();
        try {
            ResourceBundle bundle = ResourceBundle.getBundle("org/eclipse/jetty/http/mime");
            Enumeration<String> keys = bundle.getKeys();
            while (keys.hasMoreElements()) {
                String strNextElement = keys.nextElement();
                y.put(tk.o.b(strNextElement), b(bundle.getString(strNextElement)));
            }
        } catch (MissingResourceException e3) {
            vk.c cVar = a;
            cVar.g(e3.toString(), new Object[0]);
            cVar.a(e3);
        }
        try {
            ResourceBundle bundle2 = ResourceBundle.getBundle("org/eclipse/jetty/http/encoding");
            Enumeration<String> keys2 = bundle2.getKeys();
            while (keys2.hasMoreElements()) {
                ik.d dVarB = b(keys2.nextElement());
                z.put(dVarB, bundle2.getString(dVarB.toString()));
            }
        } catch (MissingResourceException e5) {
            vk.c cVar2 = a;
            cVar2.g(e5.toString(), new Object[0]);
            cVar2.a(e5);
        }
        ik.e.a aVar = g;
        ik.e.a aVar2 = k;
        aVar.f("ISO-8859-1", aVar2);
        aVar.f("ISO_8859_1", aVar2);
        aVar.f("iso-8859-1", aVar2);
        ik.e.a aVar3 = h;
        ik.e.a aVar4 = l;
        aVar3.f("ISO-8859-1", aVar4);
        aVar3.f("ISO_8859_1", aVar4);
        aVar3.f("iso-8859-1", aVar4);
        ik.e.a aVar5 = f76i;
        ik.e.a aVar6 = m;
        aVar5.f("ISO-8859-1", aVar6);
        aVar5.f("ISO_8859_1", aVar6);
        aVar5.f("iso-8859-1", aVar6);
        ik.e.a aVar7 = n;
        aVar.f("UTF-8", aVar7);
        aVar.f("UTF8", aVar7);
        aVar.f("utf8", aVar7);
        aVar.f("utf-8", aVar7);
        ik.e.a aVar8 = o;
        aVar3.f("UTF-8", aVar8);
        aVar3.f("UTF8", aVar8);
        aVar3.f("utf8", aVar8);
        aVar3.f("utf-8", aVar8);
        ik.e.a aVar9 = p;
        aVar5.f("UTF-8", aVar9);
        aVar5.f("UTF8", aVar9);
        aVar5.f("utf8", aVar9);
        aVar5.f("utf-8", aVar9);
        ik.e.a aVar10 = j;
        ik.e.a aVar11 = q;
        aVar10.f("UTF-8", aVar11);
        aVar10.f("UTF8", aVar11);
        aVar10.f("utf8", aVar11);
        aVar10.f("utf-8", aVar11);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0094 */
    public static String a(ik.d dVar) {
        if (dVar instanceof ik.e.a) {
            switch (((ik.e.a) dVar).e()) {
                case 8:
                case 9:
                case 10:
                    return "ISO-8859-1";
                case 11:
                case io.bidmachine.media3.extractor.mp4.a.FULL_HEADER_SIZE /* 12 */:
                case 13:
                case 14:
                    return "UTF-8";
            }
        }
        int index = dVar.getIndex();
        int iP = dVar.P();
        char c2 = 0;
        boolean z2 = false;
        int i2 = 0;
        while (index < iP) {
            byte bN = dVar.N(index);
            if (!z2 || c2 == '\n') {
                switch (c2) {
                    case 0:
                        if (34 == bN) {
                            z2 = true;
                        } else if (59 == bN) {
                            c2 = 1;
                        }
                        break;
                    case 1:
                        if (99 == bN) {
                            c2 = 2;
                        } else if (32 != bN) {
                            c2 = 0;
                        }
                        break;
                    case 2:
                        if (104 != bN) {
                            c2 = 0;
                        } else {
                            c2 = 3;
                        }
                        break;
                    case 3:
                        if (97 != bN) {
                            c2 = 0;
                        } else {
                            c2 = 4;
                        }
                        break;
                    case 4:
                        if (114 != bN) {
                            c2 = 0;
                        } else {
                            c2 = 5;
                        }
                        break;
                    case 5:
                        if (115 != bN) {
                            c2 = 0;
                        } else {
                            c2 = 6;
                        }
                        break;
                    case IabError.ERROR_CODE_EXPIRED /* 6 */:
                        if (101 != bN) {
                            c2 = 0;
                        } else {
                            c2 = 7;
                        }
                        break;
                    case 7:
                        if (116 != bN) {
                            c2 = 0;
                        } else {
                            c2 = '\b';
                        }
                        break;
                    case '\b':
                        if (61 == bN) {
                            c2 = '\t';
                        } else if (32 != bN) {
                            c2 = 0;
                        }
                        break;
                    case '\t':
                        if (32 != bN) {
                            if (34 != bN) {
                                i2 = index;
                                c2 = '\n';
                            } else {
                                i2 = index + 1;
                                c2 = '\n';
                                z2 = true;
                            }
                        }
                        break;
                    case '\n':
                        if ((!z2 && (59 == bN || 32 == bN)) || (z2 && 34 == bN)) {
                            return c.g(dVar.K(i2, index - i2)).toString("UTF-8");
                        }
                        break;
                        break;
                    default:
                        continue;
                }
            } else if (34 == bN) {
                z2 = false;
            }
            index++;
        }
        return c2 == '\n' ? c.g(dVar.K(i2, index - i2)).toString("UTF-8") : (String) z.get(dVar);
    }

    public static synchronized ik.d b(String str) {
        ik.e.a aVarC;
        ik.e eVar = c;
        aVarC = eVar.c(str);
        if (aVarC == null) {
            int i2 = b;
            b = i2 + 1;
            aVarC = eVar.a(str, i2);
        }
        return aVarC;
    }
}
