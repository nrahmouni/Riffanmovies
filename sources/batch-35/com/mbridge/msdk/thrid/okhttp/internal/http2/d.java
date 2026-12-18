package com.mbridge.msdk.thrid.okhttp.internal.http2;

import com.mbridge.msdk.thrid.okio.s;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Hpack.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class d {
    public static final c[] a;
    public static final Map<com.mbridge.msdk.thrid.okio.f, Integer> b;

    /* JADX INFO: compiled from: Hpack.java */
    public static final class a {
        private final List<c> a;
        private final com.mbridge.msdk.thrid.okio.e b;
        private final int c;
        private int d;
        public c[] e;
        public int f;
        public int g;
        public int h;

        public a(int i, s sVar) {
            this(i, i, sVar);
        }

        private void a() {
            int i = this.d;
            int i2 = this.h;
            if (i < i2) {
                if (i == 0) {
                    b();
                } else {
                    b(i2 - i);
                }
            }
        }

        private void b() {
            Arrays.fill(this.e, (Object) null);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
        }

        private boolean d(int i) {
            return i >= 0 && i <= d.a.length - 1;
        }

        private void e(int i) throws IOException {
            if (d(i)) {
                this.a.add(d.a[i]);
                return;
            }
            int iA = a(i - d.a.length);
            if (iA >= 0) {
                c[] cVarArr = this.e;
                if (iA < cVarArr.length) {
                    this.a.add(cVarArr[iA]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private void g(int i) throws IOException {
            this.a.add(new c(c(i), e()));
        }

        public List<c> c() {
            ArrayList arrayList = new ArrayList(this.a);
            this.a.clear();
            return arrayList;
        }

        public void f() throws IOException {
            while (!this.b.f()) {
                int i = this.b.readByte() & 255;
                if (i == 128) {
                    throw new IOException("index == 0");
                }
                if ((i & 128) == 128) {
                    e(a(i, 127) - 1);
                } else if (i == 64) {
                    g();
                } else if ((i & 64) == 64) {
                    f(a(i, 63) - 1);
                } else if ((i & 32) == 32) {
                    int iA = a(i, 31);
                    this.d = iA;
                    if (iA < 0 || iA > this.c) {
                        throw new IOException("Invalid dynamic table size update " + this.d);
                    }
                    a();
                } else if (i == 16 || i == 0) {
                    h();
                } else {
                    g(a(i, 15) - 1);
                }
            }
        }

        public a(int i, int i2, s sVar) {
            this.a = new ArrayList();
            this.e = new c[8];
            this.f = 7;
            this.g = 0;
            this.h = 0;
            this.c = i;
            this.d = i2;
            this.b = com.mbridge.msdk.thrid.okio.l.a(sVar);
        }

        private int d() throws IOException {
            return this.b.readByte() & 255;
        }

        private com.mbridge.msdk.thrid.okio.f c(int i) throws IOException {
            if (d(i)) {
                return d.a[i].a;
            }
            int iA = a(i - d.a.length);
            if (iA >= 0) {
                c[] cVarArr = this.e;
                if (iA < cVarArr.length) {
                    return cVarArr[iA].a;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private void h() throws IOException {
            this.a.add(new c(d.a(e()), e()));
        }

        private int a(int i) {
            return this.f + 1 + i;
        }

        private void g() throws IOException {
            a(-1, new c(d.a(e()), e()));
        }

        private void a(int i, c cVar) {
            this.a.add(cVar);
            int i2 = cVar.c;
            if (i != -1) {
                i2 -= this.e[a(i)].c;
            }
            int i3 = this.d;
            if (i2 > i3) {
                b();
                return;
            }
            int iB = b((this.h + i2) - i3);
            if (i == -1) {
                int i4 = this.g + 1;
                c[] cVarArr = this.e;
                if (i4 > cVarArr.length) {
                    c[] cVarArr2 = new c[cVarArr.length * 2];
                    System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                    this.f = this.e.length - 1;
                    this.e = cVarArr2;
                }
                int i5 = this.f;
                this.f = i5 - 1;
                this.e[i5] = cVar;
                this.g++;
            } else {
                this.e[i + a(i) + iB] = cVar;
            }
            this.h += i2;
        }

        private int b(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.e.length;
                while (true) {
                    length--;
                    i2 = this.f;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    int i4 = this.e[length].c;
                    i -= i4;
                    this.h -= i4;
                    this.g--;
                    i3++;
                }
                c[] cVarArr = this.e;
                int i5 = i2 + 1;
                System.arraycopy(cVarArr, i5, cVarArr, i5 + i3, this.g);
                this.f += i3;
            }
            return i3;
        }

        public com.mbridge.msdk.thrid.okio.f e() throws IOException {
            int iD = d();
            boolean z = (iD & 128) == 128;
            int iA = a(iD, 127);
            if (z) {
                return com.mbridge.msdk.thrid.okio.f.a(k.b().a(this.b.c(iA)));
            }
            return this.b.b(iA);
        }

        private void f(int i) throws IOException {
            a(-1, new c(c(i), e()));
        }

        public int a(int i, int i2) throws IOException {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int iD = d();
                if ((iD & 128) == 0) {
                    return i2 + (iD << i4);
                }
                i2 += (iD & 127) << i4;
                i4 += 7;
            }
        }
    }

    /* JADX INFO: compiled from: Hpack.java */
    public static final class b {
        private final com.mbridge.msdk.thrid.okio.c a;
        private final boolean b;
        private int c;
        private boolean d;
        public int e;
        public int f;
        public c[] g;
        public int h;
        public int i;
        public int j;

        public b(com.mbridge.msdk.thrid.okio.c cVar) {
            this(4096, true, cVar);
        }

        private int a(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.g.length;
                while (true) {
                    length--;
                    i2 = this.h;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    int i4 = this.g[length].c;
                    i -= i4;
                    this.j -= i4;
                    this.i--;
                    i3++;
                }
                c[] cVarArr = this.g;
                int i5 = i2 + 1;
                System.arraycopy(cVarArr, i5, cVarArr, i5 + i3, this.i);
                c[] cVarArr2 = this.g;
                int i6 = this.h + 1;
                Arrays.fill(cVarArr2, i6, i6 + i3, (Object) null);
                this.h += i3;
            }
            return i3;
        }

        private void b() {
            Arrays.fill(this.g, (Object) null);
            this.h = this.g.length - 1;
            this.i = 0;
            this.j = 0;
        }

        public b(int i, boolean z, com.mbridge.msdk.thrid.okio.c cVar) {
            this.c = Integer.MAX_VALUE;
            this.g = new c[8];
            this.h = 7;
            this.i = 0;
            this.j = 0;
            this.e = i;
            this.f = i;
            this.b = z;
            this.a = cVar;
        }

        public void b(int i) {
            this.e = i;
            int iMin = Math.min(i, 16384);
            int i2 = this.f;
            if (i2 == iMin) {
                return;
            }
            if (iMin < i2) {
                this.c = Math.min(this.c, iMin);
            }
            this.d = true;
            this.f = iMin;
            a();
        }

        private void a(c cVar) {
            int i = cVar.c;
            int i2 = this.f;
            if (i > i2) {
                b();
                return;
            }
            a((this.j + i) - i2);
            int i3 = this.i + 1;
            c[] cVarArr = this.g;
            if (i3 > cVarArr.length) {
                c[] cVarArr2 = new c[cVarArr.length * 2];
                System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                this.h = this.g.length - 1;
                this.g = cVarArr2;
            }
            int i4 = this.h;
            this.h = i4 - 1;
            this.g[i4] = cVar;
            this.i++;
            this.j += i;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0069 */
        /* JADX WARN: Code duplicated, block: B:26:0x0070 */
        /* JADX WARN: Code duplicated, block: B:28:0x0078 */
        /* JADX WARN: Code duplicated, block: B:30:0x0084 */
        /* JADX WARN: Code duplicated, block: B:33:0x0098 */
        /* JADX WARN: Code duplicated, block: B:34:0x009a */
        /* JADX WARN: Code duplicated, block: B:37:0x00a7 */
        /* JADX WARN: Code duplicated, block: B:38:0x00af */
        /* JADX WARN: Code duplicated, block: B:40:0x00b3 */
        /* JADX WARN: Code duplicated, block: B:41:0x00c2 */
        /* JADX WARN: Code duplicated, block: B:46:0x00db */
        /* JADX WARN: Code duplicated, block: B:55:0x0090 */
        /* JADX WARN: Code duplicated, block: B:57:0x00a2 */
        /* JADX WARN: Code duplicated, block: B:58:0x00a2 */
        public void a(List<c> list) throws IOException {
            int length;
            int length2;
            int i;
            int length3;
            if (this.d) {
                int i2 = this.c;
                if (i2 < this.f) {
                    a(i2, 31, 32);
                }
                this.d = false;
                this.c = Integer.MAX_VALUE;
                a(this.f, 31, 32);
            }
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                c cVar = list.get(i3);
                com.mbridge.msdk.thrid.okio.f fVarF = cVar.a.f();
                com.mbridge.msdk.thrid.okio.f fVar = cVar.b;
                Integer num = d.b.get(fVarF);
                if (num != null) {
                    length = num.intValue() + 1;
                    if (length <= 1 || length >= 8) {
                        length2 = length;
                        length = -1;
                    } else {
                        c[] cVarArr = d.a;
                        if (!com.mbridge.msdk.thrid.okhttp.internal.c.a(cVarArr[length - 1].b, fVar)) {
                            if (com.mbridge.msdk.thrid.okhttp.internal.c.a(cVarArr[length].b, fVar)) {
                                length2 = length;
                                length++;
                            } else {
                                length2 = length;
                                length = -1;
                            }
                        }
                    }
                    if (length == -1) {
                        length3 = this.g.length;
                        for (i = this.h + 1; i < length3; i++) {
                            if (!com.mbridge.msdk.thrid.okhttp.internal.c.a(this.g[i].a, fVarF)) {
                                if (com.mbridge.msdk.thrid.okhttp.internal.c.a(this.g[i].b, fVar)) {
                                    length = d.a.length + (i - this.h);
                                    break;
                                } else if (length2 == -1) {
                                    length2 = (i - this.h) + d.a.length;
                                }
                            }
                        }
                    }
                    if (length != -1) {
                        a(length, 127, 128);
                    } else if (length2 == -1) {
                        this.a.c(64);
                        a(fVarF);
                        a(fVar);
                        a(cVar);
                    } else if (!fVarF.b(c.d) && !c.i.equals(fVarF)) {
                        a(length2, 15, 0);
                        a(fVar);
                    } else {
                        a(length2, 63, 64);
                        a(fVar);
                        a(cVar);
                    }
                } else {
                    length = -1;
                }
                length2 = length;
                if (length == -1) {
                    length3 = this.g.length;
                    while (i < length3) {
                        if (!com.mbridge.msdk.thrid.okhttp.internal.c.a(this.g[i].a, fVarF)) {
                            if (com.mbridge.msdk.thrid.okhttp.internal.c.a(this.g[i].b, fVar)) {
                                length = d.a.length + (i - this.h);
                                break;
                            } else if (length2 == -1) {
                                length2 = (i - this.h) + d.a.length;
                            }
                        }
                    }
                }
                if (length != -1) {
                    a(length, 127, 128);
                } else if (length2 == -1) {
                    this.a.c(64);
                    a(fVarF);
                    a(fVar);
                    a(cVar);
                } else if (!fVarF.b(c.d)) {
                    a(length2, 63, 64);
                    a(fVar);
                    a(cVar);
                } else {
                    a(length2, 63, 64);
                    a(fVar);
                    a(cVar);
                }
            }
        }

        public void a(int i, int i2, int i3) {
            if (i < i2) {
                this.a.c(i | i3);
                return;
            }
            this.a.c(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.a.c(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.a.c(i4);
        }

        public void a(com.mbridge.msdk.thrid.okio.f fVar) throws IOException {
            if (this.b && k.b().a(fVar) < fVar.e()) {
                com.mbridge.msdk.thrid.okio.c cVar = new com.mbridge.msdk.thrid.okio.c();
                k.b().a(fVar, cVar);
                com.mbridge.msdk.thrid.okio.f fVarO = cVar.o();
                a(fVarO.e(), 127, 128);
                this.a.a(fVarO);
                return;
            }
            a(fVar.e(), 127, 0);
            this.a.a(fVar);
        }

        private void a() {
            int i = this.f;
            int i2 = this.j;
            if (i < i2) {
                if (i == 0) {
                    b();
                } else {
                    a(i2 - i);
                }
            }
        }
    }

    private static Map<com.mbridge.msdk.thrid.okio.f, Integer> a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(a.length);
        int i = 0;
        while (true) {
            c[] cVarArr = a;
            if (i >= cVarArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(cVarArr[i].a)) {
                linkedHashMap.put(cVarArr[i].a, Integer.valueOf(i));
            }
            i++;
        }
    }

    static {
        com.mbridge.msdk.thrid.okio.f fVar = c.f;
        com.mbridge.msdk.thrid.okio.f fVar2 = c.g;
        com.mbridge.msdk.thrid.okio.f fVar3 = c.h;
        com.mbridge.msdk.thrid.okio.f fVar4 = c.e;
        a = new c[]{new c(c.i, ""), new c(fVar, "GET"), new c(fVar, "POST"), new c(fVar2, "/"), new c(fVar2, "/index.html"), new c(fVar3, "http"), new c(fVar3, "https"), new c(fVar4, "200"), new c(fVar4, "204"), new c(fVar4, "206"), new c(fVar4, "304"), new c(fVar4, "400"), new c(fVar4, "404"), new c(fVar4, "500"), new c("accept-charset", ""), new c("accept-encoding", "gzip, deflate"), new c("accept-language", ""), new c("accept-ranges", ""), new c("accept", ""), new c("access-control-allow-origin", ""), new c("age", ""), new c("allow", ""), new c("authorization", ""), new c("cache-control", ""), new c("content-disposition", ""), new c("content-encoding", ""), new c("content-language", ""), new c("content-length", ""), new c("content-location", ""), new c("content-range", ""), new c("content-type", ""), new c("cookie", ""), new c("date", ""), new c("etag", ""), new c("expect", ""), new c("expires", ""), new c("from", ""), new c("host", ""), new c("if-match", ""), new c("if-modified-since", ""), new c("if-none-match", ""), new c("if-range", ""), new c("if-unmodified-since", ""), new c("last-modified", ""), new c("link", ""), new c("location", ""), new c("max-forwards", ""), new c("proxy-authenticate", ""), new c("proxy-authorization", ""), new c("range", ""), new c("referer", ""), new c("refresh", ""), new c("retry-after", ""), new c("server", ""), new c("set-cookie", ""), new c("strict-transport-security", ""), new c("transfer-encoding", ""), new c("user-agent", ""), new c("vary", ""), new c("via", ""), new c("www-authenticate", "")};
        b = a();
    }

    public static com.mbridge.msdk.thrid.okio.f a(com.mbridge.msdk.thrid.okio.f fVar) throws IOException {
        int iE = fVar.e();
        for (int i = 0; i < iE; i++) {
            byte bA = fVar.a(i);
            if (bA >= 65 && bA <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + fVar.h());
            }
        }
        return fVar;
    }
}
