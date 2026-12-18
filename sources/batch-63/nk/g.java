package nk;

import java.util.Locale;
import javax.servlet.http.Cookie;
import org.eclipse.jetty.util.LazyList;

/* JADX INFO: compiled from: CookieCutter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class g {
    public static final vk.c e = vk.b.a(g.class);
    public Cookie[] a;
    public Cookie[] b;
    public Object c;
    public int d;

    public void d() {
        this.a = null;
        this.d = 0;
    }

    public void a(String str) {
        if (str == null) {
            return;
        }
        String strTrim = str.trim();
        if (strTrim.length() == 0) {
            return;
        }
        int size = LazyList.size(this.c);
        int i = this.d;
        if (size > i) {
            if (!strTrim.equals(LazyList.get(this.c, i))) {
                while (true) {
                    int size2 = LazyList.size(this.c);
                    int i2 = this.d;
                    if (size2 <= i2) {
                        break;
                    } else {
                        this.c = LazyList.remove(this.c, i2);
                    }
                }
            } else {
                this.d++;
                return;
            }
        }
        this.a = null;
        this.b = null;
        Object obj = this.c;
        int i3 = this.d;
        this.d = i3 + 1;
        this.c = LazyList.add(obj, i3, strTrim);
    }

    public Cookie[] b() {
        Object obj;
        Cookie[] cookieArr = this.a;
        if (cookieArr != null) {
            return cookieArr;
        }
        if (this.b == null || (obj = this.c) == null || this.d != LazyList.size(obj)) {
            c();
        } else {
            this.a = this.b;
        }
        Cookie[] cookieArr2 = this.a;
        this.b = cookieArr2;
        return cookieArr2;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0180 */
    /* JADX WARN: Code duplicated, block: B:104:0x0185 */
    /* JADX WARN: Code duplicated, block: B:74:0x00fc */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v16 */
    /* JADX WARN: Type inference failed for: r16v17 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v19 */
    /* JADX WARN: Type inference failed for: r16v20 */
    /* JADX WARN: Type inference failed for: r16v21 */
    /* JADX WARN: Type inference failed for: r16v22 */
    /* JADX WARN: Type inference failed for: r16v23 */
    /* JADX WARN: Type inference failed for: r16v24 */
    /* JADX WARN: Type inference failed for: r16v27 */
    /* JADX WARN: Type inference failed for: r16v28 */
    /* JADX WARN: Type inference failed for: r16v29 */
    /* JADX WARN: Type inference failed for: r16v30 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v13 */
    /* JADX WARN: Type inference failed for: r17v14 */
    /* JADX WARN: Type inference failed for: r17v15 */
    /* JADX WARN: Type inference failed for: r17v16 */
    /* JADX WARN: Type inference failed for: r17v17 */
    /* JADX WARN: Type inference failed for: r17v19 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v20 */
    /* JADX WARN: Type inference failed for: r17v21 */
    /* JADX WARN: Type inference failed for: r17v22 */
    /* JADX WARN: Type inference failed for: r17v23 */
    /* JADX WARN: Type inference failed for: r17v24 */
    /* JADX WARN: Type inference failed for: r17v25 */
    /* JADX WARN: Type inference failed for: r17v28 */
    /* JADX WARN: Type inference failed for: r17v29 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v30 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    public void c() {
        String strSubstring;
        ?? r17;
        ?? r16;
        ?? Substring;
        ?? r18;
        String strSubstring2;
        Exception e2;
        ?? r19;
        ?? r110;
        Cookie cookie = null;
        this.b = null;
        this.a = null;
        while (true) {
            int size = LazyList.size(this.c);
            int i = this.d;
            if (size <= i) {
                break;
            } else {
                this.c = LazyList.remove(this.c, i);
            }
        }
        Object obj = null;
        int i2 = 0;
        int i3 = 0;
        while (i2 < this.d) {
            String str = (String) LazyList.get(this.c, i2);
            int length = str.length();
            int i4 = length - 1;
            Cookie cookie2 = cookie;
            ?? r111 = cookie2;
            int i5 = i3;
            int i6 = 0;
            boolean z = false;
            boolean z2 = false;
            int i7 = -1;
            i6 = -1;
            Object objAdd = obj;
            boolean z3 = false;
            ?? Substring2 = cookie2;
            while (i6 < length) {
                char cCharAt = str.charAt(i6);
                if (z3) {
                    if (z2) {
                        z2 = false;
                    } else if (cCharAt == '\"') {
                        if (i6 != i4) {
                            r110 = Substring2;
                            r19 = Substring;
                        } else if (z) {
                            Substring = str.substring(i7, i6 + 1);
                            r110 = Substring2;
                            r19 = Substring;
                        } else {
                            String strSubstring3 = str.substring(i7, i6 + 1);
                            r19 = kf.b.ANONYMOUS_REGION_ID;
                            r110 = strSubstring3;
                        }
                        z3 = false;
                        Substring2 = r110;
                        r111 = r19;
                        if (r111 != 0 || Substring2 == 0) {
                            z3 = z3;
                        } else {
                            String strG = tk.m.g(Substring2);
                            String strG2 = tk.m.g(r111);
                            boolean z4 = z3;
                            try {
                                if (strG.startsWith("$")) {
                                    String lowerCase = strG.toLowerCase(Locale.ENGLISH);
                                    if ("$path".equals(lowerCase)) {
                                        if (cookie != null) {
                                            cookie.setPath(strG2);
                                        }
                                    } else if ("$domain".equals(lowerCase)) {
                                        if (cookie != null) {
                                            cookie.setDomain(strG2);
                                        }
                                    } else if ("$port".equals(lowerCase)) {
                                        if (cookie != null) {
                                            cookie.setComment("$port=" + strG2);
                                        }
                                    } else if ("$version".equals(lowerCase)) {
                                        i5 = Integer.parseInt(strG2);
                                    }
                                } else {
                                    Cookie cookie3 = new Cookie(strG, strG2);
                                    try {
                                        if (i5 > 0) {
                                            cookie3.setVersion(i5);
                                        }
                                        objAdd = LazyList.add(objAdd, cookie3);
                                        cookie = cookie3;
                                    } catch (Exception e3) {
                                        e2 = e3;
                                        cookie = cookie3;
                                        e.a(e2);
                                    }
                                }
                            } catch (Exception e4) {
                                e2 = e4;
                            }
                            z3 = z4;
                            Substring2 = 0;
                            r111 = 0;
                        }
                    } else if (cCharAt == '\\') {
                        z2 = true;
                    }
                } else if (z) {
                    if (cCharAt != '\t' && cCharAt != ' ') {
                        if (cCharAt == '\"') {
                            if (i7 < 0) {
                                i7 = i6;
                                z3 = true;
                            }
                            if (i6 == i4) {
                                strSubstring2 = str.substring(i7, i6 + 1);
                                z3 = z3;
                                i6 = i6;
                                Substring2 = Substring2;
                                r111 = strSubstring2;
                                if (r111 != 0) {
                                    z3 = z3;
                                } else {
                                    z3 = z3;
                                }
                            } else {
                                i6 = i6;
                            }
                        } else if (cCharAt != ';') {
                            if (i7 < 0) {
                                i7 = i6;
                            }
                            if (i6 == i4) {
                                strSubstring2 = str.substring(i7, i6 + 1);
                                z3 = z3;
                                i6 = i6;
                                Substring2 = Substring2;
                                r111 = strSubstring2;
                                if (r111 != 0) {
                                    z3 = z3;
                                } else {
                                    z3 = z3;
                                }
                            } else {
                                i6 = i6;
                            }
                        } else {
                            z = false;
                            r18 = Substring2;
                            Substring = i7 >= 0 ? str.substring(i7, i6 + 1) : kf.b.ANONYMOUS_REGION_ID;
                            i7 = -1;
                            Substring2 = r18;
                            r111 = Substring;
                            if (r111 != 0) {
                                z3 = z3;
                            } else {
                                z3 = z3;
                            }
                        }
                    }
                } else if (cCharAt != '\t' && cCharAt != ' ') {
                    if (cCharAt == '\"') {
                        if (i7 < 0) {
                            i7 = i6;
                            z3 = true;
                        }
                        if (i6 == i4) {
                            strSubstring = str.substring(i7, i6 + 1);
                            z3 = z3;
                            i6 = i6;
                            r111 = kf.b.ANONYMOUS_REGION_ID;
                            Substring2 = strSubstring;
                            if (r111 != 0) {
                                z3 = z3;
                            } else {
                                z3 = z3;
                            }
                        } else {
                            i6 = i6;
                        }
                    } else if (cCharAt == ';') {
                        if (i7 >= 0) {
                            String strSubstring4 = str.substring(i7, i6 + 1);
                            r17 = kf.b.ANONYMOUS_REGION_ID;
                            r16 = strSubstring4;
                        }
                        r18 = r16;
                        Substring = r17;
                        i7 = -1;
                        Substring2 = r18;
                        r111 = Substring;
                        if (r111 != 0) {
                            z3 = z3;
                        } else {
                            z3 = z3;
                        }
                    } else if (cCharAt != '=') {
                        if (i7 < 0) {
                            i7 = i6;
                        }
                        if (i6 == i4) {
                            strSubstring = str.substring(i7, i6 + 1);
                            z3 = z3;
                            i6 = i6;
                            r111 = kf.b.ANONYMOUS_REGION_ID;
                            Substring2 = strSubstring;
                            if (r111 != 0) {
                                z3 = z3;
                            } else {
                                z3 = z3;
                            }
                        } else {
                            i6 = i6;
                        }
                    } else {
                        if (i7 >= 0) {
                            Substring2 = str.substring(i7, i6 + 1);
                        }
                        z = true;
                        i7 = -1;
                    }
                }
                i6++;
                Substring2 = Substring2;
                r111 = r111;
            }
            i2++;
            obj = objAdd;
            i3 = i5;
            cookie = null;
        }
        Cookie[] cookieArr = (Cookie[]) LazyList.toArray(obj, Cookie.class);
        this.a = cookieArr;
        this.b = cookieArr;
    }
}
