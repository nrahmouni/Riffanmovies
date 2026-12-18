package org.eclipse.jetty.http;

import hk.i;
import hk.m;
import hk.o;
import hk.p;
import ik.d;
import ik.e;
import ik.g;
import ik.h;
import ik.k;
import java.io.IOException;
import java.io.InterruptedIOException;
import org.eclipse.jetty.io.Buffers;
import org.eclipse.jetty.io.EofException;
import vk.c;

/* JADX INFO: compiled from: HttpGenerator.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class b extends hk.a {
    public static final byte[] B;
    public static final byte[] C;
    public static final byte[] D;
    public static final byte[] E;
    public static final byte[] F;
    public static final byte[] G;
    public static final byte[] H;
    public static byte[] I;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public static final c z = vk.b.a(b.class);
    public static final C0015b[] A = new C0015b[508];

    /* JADX INFO: renamed from: org.eclipse.jetty.http.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HttpGenerator.java */
    public static class C0015b {
        public d a;
        public d b;
        public d c;

        public C0015b() {
        }
    }

    static {
        int length = o.d.length();
        for (int i = 0; i < A.length; i++) {
            HttpStatus.Code codeA = HttpStatus.a(i);
            if (codeA != null) {
                String message = codeA.getMessage();
                int i2 = length + 5;
                int length2 = message.length() + i2 + 2;
                byte[] bArr = new byte[length2];
                o.d.F(0, bArr, 0, length);
                bArr[length + 0] = 32;
                bArr[length + 1] = (byte) ((i / 100) + 48);
                bArr[length + 2] = (byte) (((i % 100) / 10) + 48);
                bArr[length + 3] = (byte) ((i % 10) + 48);
                bArr[length + 4] = 32;
                for (int i3 = 0; i3 < message.length(); i3++) {
                    bArr[i2 + i3] = (byte) message.charAt(i3);
                }
                bArr[message.length() + i2] = 13;
                bArr[length + 6 + message.length()] = 10;
                C0015b[] c0015bArr = A;
                C0015b c0015b = new C0015b();
                c0015bArr[i] = c0015b;
                c0015b.a = new h(bArr, i2, (length2 - length) - 7, 0);
                c0015bArr[i].b = new h(bArr, 0, i2, 0);
                c0015bArr[i].c = new h(bArr, 0, length2, 0);
            }
        }
        B = new byte[]{48, 13, 10, 13, 10};
        C = tk.o.c("Content-Length: 0\r\n");
        D = tk.o.c("Connection: keep-alive\r\n");
        E = tk.o.c("Connection: close\r\n");
        F = tk.o.c("Connection: ");
        G = tk.o.c("\r\n");
        H = tk.o.c("Transfer-Encoding: chunked\r\n");
        I = tk.o.c("Server: Jetty(7.0.x)\r\n");
    }

    public static void I(String str) {
        I = tk.o.c("Server: Jetty(" + str + ")\r\n");
    }

    /* JADX WARN: Code duplicated, block: B:139:0x02b0 */
    /* JADX WARN: Code duplicated, block: B:141:0x02b6 */
    public void A(org.eclipse.jetty.http.a aVar, boolean z2) throws IOException {
        int i;
        int i2;
        int i3;
        int i4;
        org.eclipse.jetty.http.a.h hVar;
        StringBuilder sb;
        org.eclipse.jetty.http.a.h hVar2;
        int i5;
        int i6;
        if (((hk.a) this).c != 0) {
            return;
        }
        if (E() && ((hk.a) this).d == 0) {
            throw new EofException();
        }
        boolean z3 = ((hk.a) this).k;
        if (z3 && !z2) {
            throw new IllegalStateException("last?");
        }
        ((hk.a) this).k = z3 | z2;
        if (((hk.a) this).o == null) {
            ((hk.a) this).o = ((hk.a) this).a.b();
        }
        try {
            int i7 = 48;
            int i8 = 0;
            int i9 = 1;
            if (j()) {
                ((hk.a) this).n = Boolean.TRUE;
                if (((hk.a) this).e == 9) {
                    ((hk.a) this).j = 0L;
                    ((hk.a) this).o.R(((hk.a) this).g);
                    ((hk.a) this).o.put((byte) 32);
                    ((hk.a) this).o.U(((hk.a) this).h.getBytes("UTF-8"));
                    ((hk.a) this).o.U(m.a);
                    ((hk.a) this).c = 3;
                    ((hk.a) this).m = true;
                    return;
                }
                ((hk.a) this).o.R(((hk.a) this).g);
                ((hk.a) this).o.put((byte) 32);
                ((hk.a) this).o.U(((hk.a) this).h.getBytes("UTF-8"));
                ((hk.a) this).o.put((byte) 32);
                ((hk.a) this).o.R(((hk.a) this).e == 10 ? o.c : o.d);
                ((hk.a) this).o.U(m.a);
            } else {
                int i10 = ((hk.a) this).e;
                if (i10 == 9) {
                    ((hk.a) this).n = Boolean.FALSE;
                    ((hk.a) this).j = -1L;
                    ((hk.a) this).c = 2;
                    return;
                }
                if (((hk.a) this).n == null) {
                    ((hk.a) this).n = Boolean.valueOf(i10 > 10);
                }
                int i11 = ((hk.a) this).d;
                C0015b[] c0015bArr = A;
                C0015b c0015b = i11 < c0015bArr.length ? c0015bArr[i11] : null;
                if (c0015b == null) {
                    ((hk.a) this).o.R(o.d);
                    ((hk.a) this).o.put((byte) 32);
                    ((hk.a) this).o.put((byte) ((((hk.a) this).d / 100) + 48));
                    ((hk.a) this).o.put((byte) (((((hk.a) this).d % 100) / 10) + 48));
                    ((hk.a) this).o.put((byte) ((((hk.a) this).d % 10) + 48));
                    ((hk.a) this).o.put((byte) 32);
                    d dVar = ((hk.a) this).f;
                    if (dVar == null) {
                        ((hk.a) this).o.put((byte) ((((hk.a) this).d / 100) + 48));
                        ((hk.a) this).o.put((byte) (((((hk.a) this).d % 100) / 10) + 48));
                        ((hk.a) this).o.put((byte) ((((hk.a) this).d % 10) + 48));
                    } else {
                        ((hk.a) this).o.R(dVar);
                    }
                    ((hk.a) this).o.U(m.a);
                } else if (((hk.a) this).f == null) {
                    ((hk.a) this).o.R(c0015b.c);
                } else {
                    ((hk.a) this).o.R(c0015b.b);
                    ((hk.a) this).o.R(((hk.a) this).f);
                    ((hk.a) this).o.U(m.a);
                }
                int i12 = ((hk.a) this).d;
                if (i12 < 200 && i12 >= 100) {
                    ((hk.a) this).m = true;
                    ((hk.a) this).q = null;
                    d dVar2 = ((hk.a) this).p;
                    if (dVar2 != null) {
                        dVar2.clear();
                    }
                    if (((hk.a) this).d != 101) {
                        ((hk.a) this).o.U(m.a);
                        ((hk.a) this).c = 2;
                        return;
                    }
                } else if (i12 == 204 || i12 == 304) {
                    ((hk.a) this).m = true;
                    ((hk.a) this).q = null;
                    d dVar3 = ((hk.a) this).p;
                    if (dVar3 != null) {
                        dVar3.clear();
                    }
                }
            }
            if (((hk.a) this).d >= 200 && ((hk.a) this).r != null) {
                ((hk.a) this).o.R(i.m);
                ((hk.a) this).o.put((byte) 58);
                ((hk.a) this).o.put((byte) 32);
                ((hk.a) this).o.R(((hk.a) this).r);
                ((hk.a) this).o.U(G);
            }
            int i13 = -1;
            int i14 = 11;
            if (aVar != null) {
                int iK = aVar.K();
                int i15 = 0;
                i = 0;
                i2 = 0;
                i3 = 0;
                i4 = 0;
                sb = null;
                org.eclipse.jetty.http.a.h hVar3 = null;
                org.eclipse.jetty.http.a.h hVar4 = null;
                while (i15 < iK) {
                    org.eclipse.jetty.http.a.h hVarQ = aVar.q(i15);
                    if (hVarQ != null) {
                        int iG = hVarQ.g();
                        if (iG == i9) {
                            i6 = iK;
                            i15 = i15;
                            if (j()) {
                                hVarQ.k(((hk.a) this).o);
                            }
                            int iJ = hVarQ.j();
                            if (iJ == i13) {
                                String[] strArrSplit = hVarQ.h().split(",");
                                int i16 = 0;
                                while (strArrSplit != null && i16 < strArrSplit.length) {
                                    e.a aVarC = hk.h.d.c(strArrSplit[i16].trim());
                                    if (aVarC != null) {
                                        int iE = aVarC.e();
                                        if (iE == i9) {
                                            if (E()) {
                                                ((hk.a) this).n = Boolean.FALSE;
                                            }
                                            if (!((hk.a) this).n.booleanValue() && E() && ((hk.a) this).j == -3) {
                                                ((hk.a) this).j = -1L;
                                            }
                                            i2 = 0;
                                            i3 = 1;
                                        } else if (iE != 5) {
                                            if (sb == null) {
                                                sb = new StringBuilder();
                                            } else {
                                                sb.append(',');
                                            }
                                            sb.append(strArrSplit[i16]);
                                        } else if (((hk.a) this).e == 10) {
                                            if (E()) {
                                                ((hk.a) this).n = Boolean.TRUE;
                                            }
                                            i2 = i9;
                                        }
                                    } else {
                                        if (sb == null) {
                                            sb = new StringBuilder();
                                        } else {
                                            sb.append(',');
                                        }
                                        sb.append(strArrSplit[i16]);
                                    }
                                    i16++;
                                    i9 = 1;
                                }
                            } else if (iJ == i9) {
                                if (E()) {
                                    ((hk.a) this).n = Boolean.FALSE;
                                }
                                if (!((hk.a) this).n.booleanValue() && E() && ((hk.a) this).j == -3) {
                                    ((hk.a) this).j = -1L;
                                }
                                i3 = i9;
                            } else if (iJ != 5) {
                                if (iJ != i14) {
                                    if (sb == null) {
                                        sb = new StringBuilder();
                                    } else {
                                        sb.append(',');
                                    }
                                    sb.append(hVarQ.h());
                                } else if (E()) {
                                    hVarQ.k(((hk.a) this).o);
                                } else {
                                    if (E()) {
                                        ((hk.a) this).n = Boolean.FALSE;
                                    }
                                    if (!((hk.a) this).n.booleanValue()) {
                                        ((hk.a) this).j = -1L;
                                    }
                                    i3 = i9;
                                }
                            } else if (((hk.a) this).e == 10) {
                                if (E()) {
                                    ((hk.a) this).n = Boolean.TRUE;
                                }
                                i2 = i9;
                            }
                        } else if (iG == 5) {
                            i6 = iK;
                            i15 = i15;
                            if (((hk.a) this).e == i14) {
                                hVar4 = hVarQ;
                            }
                        } else if (iG == 12) {
                            i15 = i15;
                            long jE = hVarQ.e();
                            ((hk.a) this).j = jE;
                            i6 = iK;
                            long j4 = ((hk.a) this).i;
                            hVar3 = (jE < j4 || (((hk.a) this).k && jE != j4)) ? null : hVarQ;
                            hVarQ.k(((hk.a) this).o);
                        } else if (iG == 16) {
                            if (g.a(p.f, hVarQ.i())) {
                                ((hk.a) this).j = -4L;
                            }
                            hVarQ.k(((hk.a) this).o);
                            i = i9;
                            i6 = iK;
                        } else if (iG != i7) {
                            hVarQ.k(((hk.a) this).o);
                        } else if (f()) {
                            hVarQ.k(((hk.a) this).o);
                            i4 = i9;
                        }
                        i15++;
                        iK = i6;
                        i13 = -1;
                        i9 = 1;
                        i14 = 11;
                        i7 = 48;
                    }
                    i6 = iK;
                    i15 = i15;
                    i15++;
                    iK = i6;
                    i13 = -1;
                    i9 = 1;
                    i14 = 11;
                    i7 = 48;
                }
                hVar2 = hVar3;
                hVar = hVar4;
            } else {
                i = 0;
                i2 = 0;
                i3 = 0;
                i4 = 0;
                hVar = null;
                sb = null;
                hVar2 = null;
            }
            int i17 = (int) ((hk.a) this).j;
            if (i17 != -3) {
                if (i17 == -1) {
                    ((hk.a) this).n = Boolean.valueOf(j());
                } else if (i17 == 0 && hVar2 == null && E() && (i5 = ((hk.a) this).d) >= 200 && i5 != 204 && i5 != 304) {
                    ((hk.a) this).o.U(C);
                }
            } else if (E() && ((hk.a) this).m) {
                ((hk.a) this).j = 0L;
                ((hk.a) this).i = 0L;
            } else if (((hk.a) this).k) {
                ((hk.a) this).j = ((hk.a) this).i;
                if (hVar2 == null && ((E() || ((hk.a) this).j > 0 || i != 0) && !((hk.a) this).m)) {
                    ((hk.a) this).o.R(i.j);
                    ((hk.a) this).o.put((byte) 58);
                    ((hk.a) this).o.put((byte) 32);
                    g.d(((hk.a) this).o, ((hk.a) this).j);
                    ((hk.a) this).o.U(m.a);
                }
            } else {
                ((hk.a) this).j = (!((hk.a) this).n.booleanValue() || ((hk.a) this).e < 11) ? -1L : -2L;
                if (j() && ((hk.a) this).j == -1) {
                    ((hk.a) this).j = 0L;
                    ((hk.a) this).m = true;
                }
            }
            if (((hk.a) this).j == -2) {
                if (hVar == null || 2 == hVar.j()) {
                    ((hk.a) this).o.U(H);
                } else {
                    if (!hVar.h().endsWith("chunked")) {
                        throw new IllegalArgumentException("BAD TE");
                    }
                    hVar.k(((hk.a) this).o);
                }
            }
            if (((hk.a) this).j == -1) {
                ((hk.a) this).n = Boolean.FALSE;
            } else {
                i8 = i2;
            }
            if (E()) {
                if (!((hk.a) this).n.booleanValue() && (i3 != 0 || ((hk.a) this).e > 10)) {
                    ((hk.a) this).o.U(E);
                    if (sb != null) {
                        d dVar4 = ((hk.a) this).o;
                        dVar4.T(dVar4.P() - 2);
                        ((hk.a) this).o.put((byte) 44);
                        ((hk.a) this).o.U(sb.toString().getBytes());
                        ((hk.a) this).o.U(G);
                    }
                } else if (i8 != 0) {
                    ((hk.a) this).o.U(D);
                    if (sb != null) {
                        d dVar5 = ((hk.a) this).o;
                        dVar5.T(dVar5.P() - 2);
                        ((hk.a) this).o.put((byte) 44);
                        ((hk.a) this).o.U(sb.toString().getBytes());
                        ((hk.a) this).o.U(G);
                    }
                } else if (sb != null) {
                    ((hk.a) this).o.U(F);
                    ((hk.a) this).o.U(sb.toString().getBytes());
                    ((hk.a) this).o.U(G);
                }
            }
            if (i4 == 0 && ((hk.a) this).d > 199 && f()) {
                ((hk.a) this).o.U(I);
            }
            ((hk.a) this).o.U(m.a);
            ((hk.a) this).c = 2;
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new RuntimeException("Header>" + ((hk.a) this).o.b0(), e);
        }
    }

    public boolean D() {
        d dVar;
        d dVar2;
        d dVar3 = ((hk.a) this).o;
        return (dVar3 == null || dVar3.length() == 0) && ((dVar = ((hk.a) this).p) == null || dVar.length() == 0) && ((dVar2 = ((hk.a) this).q) == null || dVar2.length() == 0);
    }

    public boolean E() {
        return ((hk.a) this).g == null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0199 */
    /* JADX WARN: Code duplicated, block: B:103:0x019d */
    /* JADX WARN: Code duplicated, block: B:105:0x01a6 */
    /* JADX WARN: Code duplicated, block: B:107:0x01aa */
    /* JADX WARN: Code duplicated, block: B:82:0x015e */
    /* JADX WARN: Code duplicated, block: B:84:0x0162 */
    /* JADX WARN: Code duplicated, block: B:86:0x016b */
    public final void F() {
        int length;
        d dVar;
        d dVar2;
        int iH;
        byte[] bArr;
        d dVar3;
        d dVar4;
        int iH2;
        byte[] bArr2;
        d dVar5;
        d dVar6;
        d dVar7;
        d dVar8;
        d dVar9;
        if (!this.y) {
            if (!this.v && (dVar8 = ((hk.a) this).q) != null && dVar8.length() > 0 && (dVar9 = ((hk.a) this).p) != null && dVar9.H() > 0) {
                ((hk.a) this).q.skip(((hk.a) this).p.R(((hk.a) this).q));
                if (((hk.a) this).q.length() == 0) {
                    ((hk.a) this).q = null;
                }
            }
            if (((hk.a) this).j == -2) {
                if (!this.v || (!((dVar6 = ((hk.a) this).p) == null || dVar6.length() == 0) || (dVar7 = ((hk.a) this).q) == null)) {
                    d dVar10 = ((hk.a) this).p;
                    if (dVar10 != null && (length = dVar10.length()) > 0) {
                        this.y = true;
                        if (((hk.a) this).p.getIndex() == 12) {
                            d dVar11 = ((hk.a) this).p;
                            int index = dVar11.getIndex() - 2;
                            byte[] bArr3 = m.a;
                            dVar11.J(index, bArr3, 0, 2);
                            d dVar12 = ((hk.a) this).p;
                            dVar12.e0(dVar12.getIndex() - 2);
                            g.b(((hk.a) this).p, length);
                            if (this.w) {
                                d dVar13 = ((hk.a) this).p;
                                dVar13.J(dVar13.getIndex() - 2, bArr3, 0, 2);
                                d dVar14 = ((hk.a) this).p;
                                dVar14.e0(dVar14.getIndex() - 2);
                                this.w = false;
                            }
                        } else {
                            if (((hk.a) this).o == null) {
                                ((hk.a) this).o = ((hk.a) this).a.b();
                            }
                            if (this.w) {
                                if (((hk.a) this).o.length() > 0) {
                                    throw new IllegalStateException("EOC");
                                }
                                ((hk.a) this).o.U(m.a);
                                this.w = false;
                            }
                            g.e(((hk.a) this).o, length);
                            ((hk.a) this).o.U(m.a);
                        }
                        if (((hk.a) this).p.H() >= 2) {
                            ((hk.a) this).p.U(m.a);
                        } else {
                            this.w = true;
                        }
                    }
                } else {
                    int length2 = dVar7.length();
                    this.y = true;
                    if (((hk.a) this).o == null) {
                        ((hk.a) this).o = ((hk.a) this).a.b();
                    }
                    if (this.w) {
                        if (((hk.a) this).o.length() > 0) {
                            throw new IllegalStateException("EOC");
                        }
                        ((hk.a) this).o.U(m.a);
                        this.w = false;
                    }
                    g.e(((hk.a) this).o, length2);
                    ((hk.a) this).o.U(m.a);
                    this.w = true;
                }
                if (this.x && ((dVar = ((hk.a) this).q) == null || dVar.length() == 0)) {
                    if (((hk.a) this).o == null && ((hk.a) this).p == null) {
                        ((hk.a) this).o = ((hk.a) this).a.b();
                    }
                    if (this.w) {
                        if (((hk.a) this).p != null || (dVar5 = ((hk.a) this).o) == null) {
                            dVar4 = ((hk.a) this).p;
                            if (dVar4 != null) {
                                iH2 = dVar4.H();
                                bArr2 = m.a;
                                if (iH2 >= bArr2.length) {
                                    ((hk.a) this).p.U(bArr2);
                                    this.w = false;
                                }
                            }
                        } else {
                            int iH3 = dVar5.H();
                            byte[] bArr4 = m.a;
                            if (iH3 >= bArr4.length) {
                                ((hk.a) this).o.U(bArr4);
                                this.w = false;
                            } else {
                                dVar4 = ((hk.a) this).p;
                                if (dVar4 != null) {
                                    iH2 = dVar4.H();
                                    bArr2 = m.a;
                                    if (iH2 >= bArr2.length) {
                                        ((hk.a) this).p.U(bArr2);
                                        this.w = false;
                                    }
                                }
                            }
                        }
                    }
                    if (!this.w && this.x) {
                        if (((hk.a) this).p != null || (dVar3 = ((hk.a) this).o) == null) {
                            dVar2 = ((hk.a) this).p;
                            if (dVar2 != null) {
                                iH = dVar2.H();
                                bArr = B;
                                if (iH >= bArr.length) {
                                    if (!((hk.a) this).l) {
                                        ((hk.a) this).p.U(bArr);
                                        this.y = true;
                                    }
                                    this.x = false;
                                }
                            }
                        } else {
                            int iH4 = dVar3.H();
                            byte[] bArr5 = B;
                            if (iH4 >= bArr5.length) {
                                if (!((hk.a) this).l) {
                                    ((hk.a) this).o.U(bArr5);
                                    this.y = true;
                                }
                                this.x = false;
                            } else {
                                dVar2 = ((hk.a) this).p;
                                if (dVar2 != null) {
                                    iH = dVar2.H();
                                    bArr = B;
                                    if (iH >= bArr.length) {
                                        if (!((hk.a) this).l) {
                                            ((hk.a) this).p.U(bArr);
                                            this.y = true;
                                        }
                                        this.x = false;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        d dVar15 = ((hk.a) this).q;
        if (dVar15 == null || dVar15.length() != 0) {
            return;
        }
        ((hk.a) this).q = null;
    }

    public void G(int i) throws IOException {
        if (((hk.a) this).c != 0) {
            return;
        }
        if (i < 100 || i > 199) {
            throw new IllegalArgumentException("!1xx");
        }
        C0015b c0015b = A[i];
        if (c0015b == null) {
            throw new IllegalArgumentException(i + "?");
        }
        if (((hk.a) this).o == null) {
            ((hk.a) this).o = ((hk.a) this).a.b();
        }
        ((hk.a) this).o.R(c0015b.c);
        ((hk.a) this).o.U(m.a);
        while (((hk.a) this).o.length() > 0) {
            try {
                int iU = ((hk.a) this).b.u(((hk.a) this).o);
                if (iU < 0 || !((hk.a) this).b.isOpen()) {
                    throw new EofException();
                }
                if (iU == 0) {
                    Thread.sleep(100L);
                }
            } catch (InterruptedException e) {
                z.a(e);
                throw new InterruptedIOException(e.toString());
            }
        }
    }

    public void H(d dVar) throws IOException {
        d dVar2;
        if (((hk.a) this).m || ((hk.a) this).c != 0 || (((dVar2 = ((hk.a) this).q) != null && dVar2.length() > 0) || this.y || ((hk.a) this).l)) {
            throw new IllegalStateException();
        }
        ((hk.a) this).k = true;
        ((hk.a) this).q = dVar;
        this.v = true;
        ((hk.a) this).c = 3;
        long length = dVar.length();
        ((hk.a) this).i = length;
        ((hk.a) this).j = length;
    }

    public void complete() throws IOException {
        if (((hk.a) this).c == 4) {
            return;
        }
        super.complete();
        if (((hk.a) this).c < 3) {
            ((hk.a) this).c = 3;
            if (((hk.a) this).j == -2) {
                this.x = true;
            }
        }
        z();
    }

    public boolean j() {
        return ((hk.a) this).g != null;
    }

    public int m() throws IOException {
        if (((hk.a) this).m || ((hk.a) this).k || ((hk.a) this).c == 4) {
            return -1;
        }
        d dVar = ((hk.a) this).q;
        if ((dVar != null && dVar.length() > 0) || this.y) {
            z();
            if ((dVar != null && dVar.length() > 0) || this.y) {
                throw new IllegalStateException("FULL");
            }
        }
        if (((hk.a) this).p == null) {
            ((hk.a) this).p = ((hk.a) this).a.getBuffer();
        }
        ((hk.a) this).i -= (long) ((hk.a) this).p.length();
        if (((hk.a) this).l) {
            return Integer.MAX_VALUE;
        }
        return ((hk.a) this).p.H() - (((hk.a) this).j == -2 ? 12 : 0);
    }

    public final int o() {
        d dVar;
        d dVar2 = ((hk.a) this).o;
        int i = 0;
        int i2 = (dVar2 == null || dVar2.length() <= 0) ? 0 : 4;
        d dVar3 = ((hk.a) this).p;
        int i3 = i2 | ((dVar3 == null || dVar3.length() <= 0) ? 0 : 2);
        if (this.v && (dVar = ((hk.a) this).q) != null && dVar.length() > 0) {
            i = 1;
        }
        return i3 | i;
    }

    public void reset() {
        k kVar;
        Boolean bool = ((hk.a) this).n;
        if (bool != null && !bool.booleanValue() && (kVar = ((hk.a) this).b) != null && !kVar.w()) {
            try {
                ((hk.a) this).b.o();
            } catch (IOException e) {
                z.h(e);
            }
        }
        super.reset();
        d dVar = ((hk.a) this).p;
        if (dVar != null) {
            dVar.clear();
        }
        d dVar2 = ((hk.a) this).o;
        if (dVar2 != null) {
            dVar2.clear();
        }
        if (((hk.a) this).q != null) {
            ((hk.a) this).q = null;
        }
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = false;
        ((hk.a) this).g = null;
        ((hk.a) this).h = null;
        ((hk.a) this).m = false;
    }

    public String toString() {
        d dVar = ((hk.a) this).o;
        d dVar2 = ((hk.a) this).p;
        d dVar3 = ((hk.a) this).q;
        Object[] objArr = new Object[5];
        objArr[0] = getClass().getSimpleName();
        objArr[1] = Integer.valueOf(((hk.a) this).c);
        objArr[2] = Integer.valueOf(dVar == null ? -1 : dVar.length());
        objArr[3] = Integer.valueOf(dVar2 == null ? -1 : dVar2.length());
        objArr[4] = Integer.valueOf(dVar3 != null ? dVar3.length() : -1);
        return String.format("%s{s=%d,h=%d,b=%d,c=%d}", objArr);
    }

    public void w(d dVar, boolean z2) throws IOException {
        d dVar2;
        d dVarC;
        if (((hk.a) this).m) {
            throw new IllegalStateException("NO CONTENT");
        }
        if (((hk.a) this).k || ((hk.a) this).c == 4) {
            z.g("Ignoring extra content {}", new Object[]{dVar});
            dVar.clear();
            return;
        }
        ((hk.a) this).k = z2;
        d dVar3 = ((hk.a) this).q;
        if ((dVar3 != null && dVar3.length() > 0) || this.y) {
            if (((hk.a) this).b.w()) {
                throw new EofException();
            }
            z();
            d dVar4 = ((hk.a) this).q;
            if (dVar4 != null && dVar4.length() > 0) {
                if (this.y) {
                    dVarC = ((hk.a) this).a.c(((hk.a) this).q.length() + 12 + dVar.length());
                    dVarC.R(((hk.a) this).q);
                    byte[] bArr = m.a;
                    dVarC.U(bArr);
                    g.e(dVarC, dVar.length());
                    dVarC.U(bArr);
                    dVarC.R(dVar);
                } else {
                    dVarC = ((hk.a) this).a.c(((hk.a) this).q.length() + dVar.length());
                    dVarC.R(((hk.a) this).q);
                    dVarC.R(dVar);
                }
                dVar = dVarC;
            }
        }
        ((hk.a) this).q = dVar;
        ((hk.a) this).i += (long) dVar.length();
        if (((hk.a) this).l) {
            dVar.clear();
            ((hk.a) this).q = null;
            return;
        }
        if (((hk.a) this).b != null && (((dVar2 = ((hk.a) this).p) == null || dVar2.length() == 0) && ((hk.a) this).q.length() > 0 && (((hk.a) this).k || (a() && ((hk.a) this).q.length() > 1024)))) {
            this.v = true;
            return;
        }
        if (this.y) {
            return;
        }
        if (((hk.a) this).p == null) {
            ((hk.a) this).p = ((hk.a) this).a.getBuffer();
        }
        ((hk.a) this).q.skip(((hk.a) this).p.R(((hk.a) this).q));
        if (((hk.a) this).q.length() == 0) {
            ((hk.a) this).q = null;
        }
    }

    public int z() throws IOException {
        d dVar;
        Boolean bool;
        d dVar2;
        d dVar3;
        try {
            if (((hk.a) this).c == 0) {
                throw new IllegalStateException("State==HEADER");
            }
            F();
            if (((hk.a) this).b == null) {
                if (this.w && (dVar3 = ((hk.a) this).p) != null) {
                    dVar3.U(m.a);
                }
                if (this.x && (dVar2 = ((hk.a) this).p) != null && !((hk.a) this).l) {
                    dVar2.U(B);
                }
                this.w = false;
                this.x = false;
                return 0;
            }
            int iU = -1;
            int iO = o();
            int i = 0;
            while (true) {
                switch (iO) {
                    case 0:
                        d dVar4 = ((hk.a) this).o;
                        if (dVar4 != null) {
                            dVar4.clear();
                        }
                        this.v = false;
                        this.y = false;
                        d dVar5 = ((hk.a) this).p;
                        if (dVar5 != null) {
                            dVar5.clear();
                            if (((hk.a) this).j == -2) {
                                ((hk.a) this).p.T(12);
                                ((hk.a) this).p.e0(12);
                                d dVar6 = ((hk.a) this).q;
                                if (dVar6 != null && dVar6.length() < ((hk.a) this).p.H() && ((hk.a) this).c != 3) {
                                    ((hk.a) this).p.R(((hk.a) this).q);
                                    ((hk.a) this).q.clear();
                                    ((hk.a) this).q = null;
                                }
                            }
                        }
                        if (this.w || this.x || !((dVar = ((hk.a) this).q) == null || dVar.length() == 0)) {
                            F();
                        } else {
                            if (((hk.a) this).c == 3) {
                                ((hk.a) this).c = 4;
                            }
                            if (((hk.a) this).c == 4 && (bool = ((hk.a) this).n) != null && !bool.booleanValue() && ((hk.a) this).d != 100 && ((hk.a) this).g == null) {
                                ((hk.a) this).b.o();
                            }
                        }
                        iU = 0;
                        break;
                    case 1:
                        iU = ((hk.a) this).b.u(((hk.a) this).q);
                        break;
                    case 2:
                        iU = ((hk.a) this).b.u(((hk.a) this).p);
                        break;
                    case 3:
                        iU = ((hk.a) this).b.A(((hk.a) this).p, ((hk.a) this).q, null);
                        break;
                    case 4:
                        iU = ((hk.a) this).b.u(((hk.a) this).o);
                        break;
                    case 5:
                        iU = ((hk.a) this).b.A(((hk.a) this).o, ((hk.a) this).q, null);
                        break;
                    case 6:
                        iU = ((hk.a) this).b.A(((hk.a) this).o, ((hk.a) this).p, null);
                        break;
                    case 7:
                        throw new IllegalStateException();
                }
                if (iU > 0) {
                    i += iU;
                }
                int iO2 = o();
                if (iU <= 0 && (iO2 == 0 || iO != 0)) {
                    return i;
                }
                iO = iO2;
            }
        } catch (IOException e) {
            z.h(e);
            if (e instanceof EofException) {
                throw e;
            }
            throw new EofException(e);
        }
    }

    public b(Buffers buffers, k kVar) {
        super(buffers, kVar);
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = false;
    }

    public boolean h() {
        d dVar;
        if (!super.h() && !this.y && !this.v && (((hk.a) this).j != -2 || (dVar = ((hk.a) this).p) == null || dVar.H() >= 12)) {
            return false;
        }
        return true;
    }
}
