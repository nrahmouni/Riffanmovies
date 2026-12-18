package com.fyber.inneractive.sdk.protobuf;

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class K0 implements U0 {
    public final E0 a;
    public final p1 b;
    public final boolean c;
    public final J d;

    @Override // com.fyber.inneractive.sdk.protobuf.U0
    public final Object a() {
        return ((U) this.a.newBuilderForType()).b();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.U0
    public final boolean b(Object obj, Object obj2) {
        this.b.getClass();
        o1 o1Var = ((a0) obj).unknownFields;
        this.b.getClass();
        if (!o1Var.equals(((a0) obj2).unknownFields)) {
            return false;
        }
        if (!this.c) {
            return true;
        }
        this.d.getClass();
        N n = ((GeneratedMessageLite.ExtendableMessage) obj).extensions;
        this.d.getClass();
        return n.equals(((GeneratedMessageLite.ExtendableMessage) obj2).extensions);
    }

    @Override // com.fyber.inneractive.sdk.protobuf.U0
    public final void c(Object obj) {
        this.b.getClass();
        ((a0) obj).unknownFields.e = false;
        this.d.getClass();
        ((GeneratedMessageLite.ExtendableMessage) obj).extensions.e();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.U0
    public final int d(Object obj) {
        this.b.getClass();
        int iHashCode = ((a0) obj).unknownFields.hashCode();
        if (!this.c) {
            return iHashCode;
        }
        this.d.getClass();
        return (iHashCode * 53) + ((GeneratedMessageLite.ExtendableMessage) obj).extensions.a.hashCode();
    }

    public K0(p1 p1Var, J j, E0 e0) {
        this.b = p1Var;
        j.getClass();
        this.c = e0 instanceof GeneratedMessageLite.ExtendableMessage;
        this.d = j;
        this.a = e0;
    }

    @Override // com.fyber.inneractive.sdk.protobuf.U0
    public final void a(Object obj, Object obj2) {
        p1 p1Var = this.b;
        Class cls = V0.a;
        p1Var.getClass();
        a0 a0Var = (a0) obj;
        o1 o1VarA = a0Var.unknownFields;
        o1 o1Var = ((a0) obj2).unknownFields;
        if (!o1Var.equals(o1.f)) {
            o1VarA = o1.a(o1VarA, o1Var);
        }
        a0Var.unknownFields = o1VarA;
        if (this.c) {
            this.d.getClass();
            N n = ((GeneratedMessageLite.ExtendableMessage) obj2).extensions;
            if (n.a.isEmpty()) {
                return;
            }
            ((GeneratedMessageLite.ExtendableMessage) obj).ensureExtensionsAreMutable().a(n);
        }
    }

    @Override // com.fyber.inneractive.sdk.protobuf.U0
    public final int b(Object obj) {
        this.b.getClass();
        o1 o1Var = ((a0) obj).unknownFields;
        int i = o1Var.d;
        if (i == -1) {
            int iA = 0;
            for (int i2 = 0; i2 < o1Var.a; i2++) {
                int i3 = o1Var.b[i2] >>> 3;
                iA += B.a((s) o1Var.c[i2]) + B.b(3) + B.c(i3) + B.b(2) + (B.b(1) * 2);
            }
            o1Var.d = iA;
            i = iA;
        }
        if (!this.c) {
            return i;
        }
        this.d.getClass();
        return i + ((GeneratedMessageLite.ExtendableMessage) obj).extensions.a();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.U0
    public final void a(Object obj, C c) {
        this.d.getClass();
        Iterator itD = ((GeneratedMessageLite.ExtendableMessage) obj).extensions.d();
        while (itD.hasNext()) {
            Map.Entry entry = (Map.Entry) itD.next();
            X x = (X) entry.getKey();
            if (x.c.a() == L1.MESSAGE && !x.d && !x.e) {
                int i = x.b;
                Object value = entry.getValue();
                c.getClass();
                if (value instanceof s) {
                    c.a.b(i, (s) value);
                } else {
                    c.a.a(i, (E0) value);
                }
            } else {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
        }
        this.b.getClass();
        o1 o1Var = ((a0) obj).unknownFields;
        o1Var.getClass();
        c.getClass();
        if (R1.ASCENDING == R1.DESCENDING) {
            for (int i2 = o1Var.a - 1; i2 >= 0; i2--) {
                int i3 = o1Var.b[i2] >>> 3;
                Object obj2 = o1Var.c[i2];
                if (obj2 instanceof s) {
                    c.a.b(i3, (s) obj2);
                } else {
                    c.a.a(i3, (E0) obj2);
                }
            }
            return;
        }
        for (int i4 = 0; i4 < o1Var.a; i4++) {
            int i5 = o1Var.b[i4] >>> 3;
            Object obj3 = o1Var.c[i4];
            if (obj3 instanceof s) {
                c.a.b(i5, (s) obj3);
            } else {
                c.a.a(i5, (E0) obj3);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ca */
    /* JADX WARN: Code duplicated, block: B:65:0x00c8 */
    @Override // com.fyber.inneractive.sdk.protobuf.U0
    public final void a(Object obj, byte[] bArr, int i, int i2, f fVar) throws o0 {
        a0 a0Var = (a0) obj;
        o1 o1Var = a0Var.unknownFields;
        if (o1Var == o1.f) {
            o1Var = new o1();
            a0Var.unknownFields = o1Var;
        }
        N nEnsureExtensionsAreMutable = ((GeneratedMessageLite.ExtendableMessage) obj).ensureExtensionsAreMutable();
        Y yA = null;
        while (i < i2) {
            int iD = g.d(bArr, i, fVar);
            int i3 = fVar.a;
            if (i3 == 11) {
                int i4 = 0;
                s sVar = null;
                while (iD < i2) {
                    int iA = iD + 1;
                    byte b = bArr[iD];
                    if (b >= 0) {
                        fVar.a = b;
                    } else {
                        iA = g.a(b, bArr, iA, fVar);
                    }
                    int i5 = fVar.a;
                    int i6 = i5 >>> 3;
                    int i7 = i5 & 7;
                    if (i6 != 2) {
                        if (i6 == 3) {
                            if (yA != null) {
                                iD = g.a(Q0.c.a(yA.c.getClass()), bArr, iA, i2, fVar);
                                nEnsureExtensionsAreMutable.c(yA.d, fVar.c);
                            } else if (i7 == 2) {
                                iD = g.a(bArr, iA, fVar);
                                sVar = (s) fVar.c;
                            }
                        }
                        if (i5 == 12) {
                            iD = iA;
                            break;
                        }
                        iD = g.a(i5, bArr, iA, i2, fVar);
                    } else if (i7 == 0) {
                        int iA2 = iA + 1;
                        byte b2 = bArr[iA];
                        if (b2 >= 0) {
                            fVar.a = b2;
                        } else {
                            iA2 = g.a(b2, bArr, iA2, fVar);
                        }
                        iD = iA2;
                        i4 = fVar.a;
                        J j = this.d;
                        H h = fVar.d;
                        E0 e0 = this.a;
                        j.getClass();
                        yA = h.a(i4, e0);
                    } else {
                        if (i5 == 12) {
                            iD = iA;
                            break;
                        }
                        iD = g.a(i5, bArr, iA, i2, fVar);
                    }
                }
                if (sVar != null) {
                    o1Var.a((i4 << 3) | 2, sVar);
                }
                i = iD;
            } else if ((i3 & 7) == 2) {
                J j2 = this.d;
                H h2 = fVar.d;
                E0 e1 = this.a;
                j2.getClass();
                Y yA2 = h2.a(i3 >>> 3, e1);
                if (yA2 != null) {
                    i = g.a(Q0.c.a(yA2.c.getClass()), bArr, iD, i2, fVar);
                    nEnsureExtensionsAreMutable.c(yA2.d, fVar.c);
                } else {
                    i = g.a(i3, bArr, iD, i2, o1Var, fVar);
                }
                yA = yA2;
            } else {
                i = g.a(i3, bArr, iD, i2, fVar);
            }
        }
        if (i != i2) {
            throw new o0("Failed to parse the message.");
        }
    }

    @Override // com.fyber.inneractive.sdk.protobuf.U0
    public final void a(Object obj, T0 t0, H h) {
        p1 p1Var = this.b;
        J j = this.d;
        p1Var.getClass();
        a0 a0Var = (a0) obj;
        o1 o1Var = a0Var.unknownFields;
        if (o1Var == o1.f) {
            o1Var = new o1();
            a0Var.unknownFields = o1Var;
        }
        o1 o1Var2 = o1Var;
        j.getClass();
        N nEnsureExtensionsAreMutable = ((GeneratedMessageLite.ExtendableMessage) obj).ensureExtensionsAreMutable();
        while (t0.s() != Integer.MAX_VALUE && a(t0, h, j, nEnsureExtensionsAreMutable, p1Var, o1Var2)) {
            try {
            } finally {
                a0Var.unknownFields = o1Var2;
            }
        }
    }

    public final boolean a(T0 t0, H h, J j, N n, p1 p1Var, o1 o1Var) throws o0 {
        byte[] bArr;
        int iE = t0.e();
        if (iE != 11) {
            if ((iE & 7) == 2) {
                E0 e0 = this.a;
                j.getClass();
                Y yA = h.a(iE >>> 3, e0);
                if (yA != null) {
                    n.c(yA.d, t0.b(yA.c.getClass(), h));
                    return true;
                }
                p1Var.getClass();
                return p1.a(o1Var, t0);
            }
            return t0.i();
        }
        int iC = 0;
        Y yA2 = null;
        s sVarA = null;
        while (t0.s() != Integer.MAX_VALUE) {
            int iE2 = t0.e();
            if (iE2 == 16) {
                iC = t0.c();
                E0 e1 = this.a;
                j.getClass();
                yA2 = h.a(iC, e1);
            } else if (iE2 == 26) {
                if (yA2 != null) {
                    j.getClass();
                    n.c(yA2.d, t0.b(yA2.c.getClass(), h));
                } else {
                    sVarA = t0.a();
                }
            } else if (!t0.i()) {
                break;
            }
        }
        if (t0.e() != 12) {
            throw new o0("Protocol message end-group tag did not match expected tag.");
        }
        if (sVarA != null) {
            if (yA2 != null) {
                j.getClass();
                a0 a0VarB = ((U) yA2.c.newBuilderForType()).b();
                int size = sVarA.size();
                if (size == 0) {
                    bArr = m0.b;
                } else {
                    byte[] bArr2 = new byte[size];
                    sVarA.a(size, bArr2);
                    bArr = bArr2;
                }
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                if (byteBufferWrap.hasArray()) {
                    h hVar = new h(byteBufferWrap);
                    Q0 q0 = Q0.c;
                    q0.getClass();
                    q0.a(a0VarB.getClass()).a(a0VarB, hVar, h);
                    n.c(yA2.d, a0VarB);
                    if (hVar.s() != Integer.MAX_VALUE) {
                        throw new o0("Protocol message end-group tag did not match expected tag.");
                    }
                } else {
                    throw new IllegalArgumentException("Direct buffers not yet supported");
                }
            } else {
                p1Var.getClass();
                o1Var.a((iC << 3) | 2, sVarA);
            }
        }
        return true;
    }

    @Override // com.fyber.inneractive.sdk.protobuf.U0
    public final boolean a(Object obj) {
        this.d.getClass();
        return ((GeneratedMessageLite.ExtendableMessage) obj).extensions.c();
    }
}
