package com.fyber.inneractive.sdk.protobuf;

import com.fyber.inneractive.sdk.protobuf.GeneratedMessageLite$ExtendableMessage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class GeneratedMessageLite$ExtendableMessage<MessageType extends GeneratedMessageLite$ExtendableMessage<MessageType, BuilderType>, BuilderType> extends a0 implements F0 {
    public N extensions = N.d;

    private <MessageType extends E0> void mergeMessageSetExtensionFromCodedStream(MessageType messagetype, w wVar, H h) throws IOException {
        int iU = 0;
        q qVarE = null;
        Y yA = null;
        while (true) {
            int iT = wVar.t();
            if (iT == 0) {
                break;
            }
            if (iT == 16) {
                iU = wVar.u();
                if (iU != 0) {
                    yA = h.a(iU, messagetype);
                }
            } else if (iT == 26) {
                if (iU == 0 || yA == null) {
                    qVarE = wVar.e();
                } else {
                    eagerlyMergeMessageSetExtension(wVar, yA, h, iU);
                    qVarE = null;
                }
            } else if (!wVar.e(iT)) {
                break;
            }
        }
        wVar.a(12);
        if (qVarE == null || iU == 0) {
            return;
        }
        if (yA != null) {
            mergeMessageSetExtensionFromBytes(qVarE, h, yA);
        } else {
            mergeLengthDelimitedField(iU, qVarE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [Type, java.util.ArrayList] */
    public final <Type> Type getExtension(E e) {
        Y yAccess$000 = a0.access$000(e);
        verifyExtensionContainingType(yAccess$000);
        Type type = (Type) this.extensions.a.get(yAccess$000.d);
        if (type == 0) {
            return (Type) yAccess$000.b;
        }
        X x = yAccess$000.d;
        if (!x.d) {
            return x.c.a() == L1.ENUM ? (Type) yAccess$000.d.a.a(((Integer) type).intValue()) : type;
        }
        if (x.c.a() != L1.ENUM) {
            return type;
        }
        ?? r1 = (Type) new ArrayList();
        for (Object objA : (List) type) {
            if (yAccess$000.d.c.a() == L1.ENUM) {
                objA = yAccess$000.d.a.a(((Integer) objA).intValue());
            }
            r1.add(objA);
        }
        return r1;
    }

    private void eagerlyMergeMessageSetExtension(w wVar, Y y, H h, int i) throws IOException {
        parseExtension(wVar, h, y, (i << 3) | 2, i);
    }

    private void mergeMessageSetExtensionFromBytes(s sVar, H h, Y y) throws IOException {
        E0 e0 = (E0) this.extensions.a.get(y.d);
        D0 builder = e0 != null ? e0.toBuilder() : null;
        if (builder == null) {
            builder = y.c.newBuilderForType();
        }
        U u = (U) builder;
        u.getClass();
        try {
            w wVarD = sVar.d();
            u.a(wVarD, h);
            wVarD.a(0);
            Object objA = u.a();
            N nEnsureExtensionsAreMutable = ensureExtensionsAreMutable();
            X x = y.d;
            if (x.c.a() == L1.ENUM) {
                objA = Integer.valueOf(((e0) objA).a());
            }
            nEnsureExtensionsAreMutable.c(x, objA);
        } catch (o0 e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException("Reading " + u.getClass().getName() + " from a ByteString threw an IOException (should never happen).", e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v24, types: [com.fyber.inneractive.sdk.protobuf.e0] */
    /* JADX WARN: Type inference failed for: r10v27, types: [java.lang.Integer] */
    private boolean parseExtension(w wVar, H h, Y y, int i, int i2) throws IOException {
        boolean z;
        Object objA;
        E0 e0;
        int i3 = i & 7;
        boolean z2 = false;
        if (y == null) {
            z = false;
            z2 = true;
        } else {
            K1 k1 = y.d.c;
            N n = N.d;
            if (i3 == k1.b()) {
                z = false;
            } else {
                X x = y.d;
                if (x.d && x.c.c()) {
                    K1 k2 = y.d.c;
                    if (i3 == 2) {
                        z = true;
                    } else {
                        z = false;
                        z2 = true;
                    }
                } else {
                    z = false;
                    z2 = true;
                }
            }
        }
        if (z2) {
            return parseUnknownField(i, wVar);
        }
        ensureExtensionsAreMutable();
        if (z) {
            int iD = wVar.d(wVar.m());
            if (y.d.c == K1.ENUM) {
                while (wVar.a() > 0) {
                    Object objA2 = y.d.a.a(wVar.g());
                    if (objA2 == 0) {
                        return true;
                    }
                    N n2 = this.extensions;
                    X x2 = y.d;
                    if (x2.c.a() == L1.ENUM) {
                        objA2 = Integer.valueOf(objA2.a());
                    }
                    n2.a(x2, objA2);
                }
            } else {
                while (wVar.a() > 0) {
                    K1 k3 = y.d.c;
                    N n3 = N.d;
                    this.extensions.a(y.d, Q1.a(wVar, k3, P1.LOOSE));
                }
            }
            wVar.c(iD);
        } else {
            int i4 = T.a[y.d.c.a().ordinal()];
            if (i4 == 1) {
                D0 d0NewBuilderForType = null;
                X x3 = y.d;
                if (!x3.d && (e0 = (E0) this.extensions.a.get(x3)) != null) {
                    d0NewBuilderForType = e0.toBuilder();
                }
                if (d0NewBuilderForType == null) {
                    d0NewBuilderForType = y.c.newBuilderForType();
                }
                X x4 = y.d;
                if (x4.c == K1.GROUP) {
                    wVar.a(x4.b, d0NewBuilderForType, h);
                } else {
                    wVar.a(d0NewBuilderForType, h);
                }
                objA = ((U) d0NewBuilderForType).a();
            } else if (i4 != 2) {
                K1 k4 = y.d.c;
                N n4 = N.d;
                objA = Q1.a(wVar, k4, P1.LOOSE);
            } else {
                int iG = wVar.g();
                e0 e0VarA = y.d.a.a(iG);
                if (e0VarA == null) {
                    mergeVarintField(i2, iG);
                    return true;
                }
                objA = e0VarA;
            }
            X x5 = y.d;
            if (x5.d) {
                N n5 = this.extensions;
                if (x5.c.a() == L1.ENUM) {
                    objA = Integer.valueOf(((e0) objA).a());
                }
                n5.a(x5, objA);
            } else {
                N n6 = this.extensions;
                if (x5.c.a() == L1.ENUM) {
                    objA = Integer.valueOf(((e0) objA).a());
                }
                n6.c(x5, objA);
            }
        }
        return true;
    }

    private void verifyExtensionContainingType(Y y) {
        if (y.a != getDefaultInstanceForType()) {
            throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
        }
    }

    public N ensureExtensionsAreMutable() {
        N n = this.extensions;
        if (n.b) {
            this.extensions = n.clone();
        }
        return this.extensions;
    }

    public boolean extensionsAreInitialized() {
        return this.extensions.c();
    }

    public int extensionsSerializedSize() {
        return this.extensions.b();
    }

    public int extensionsSerializedSizeAsMessageSet() {
        return this.extensions.a();
    }

    public final void mergeExtensionFields(MessageType messagetype) {
        N n = this.extensions;
        if (n.b) {
            this.extensions = n.clone();
        }
        this.extensions.a(messagetype.extensions);
    }

    public W newExtensionWriter() {
        return new W(this);
    }

    public W newMessageSetExtensionWriter() {
        return new W(this);
    }

    public <MessageType extends E0> boolean parseUnknownField(MessageType messagetype, w wVar, H h, int i) throws IOException {
        int i2 = i >>> 3;
        return parseExtension(wVar, h, h.a(i2, messagetype), i, i2);
    }

    public <MessageType extends E0> boolean parseUnknownFieldAsMessageSet(MessageType messagetype, w wVar, H h, int i) throws IOException {
        if (i != 11) {
            return (i & 7) == 2 ? parseUnknownField(messagetype, wVar, h, i) : wVar.e(i);
        }
        mergeMessageSetExtensionFromCodedStream(messagetype, wVar, h);
        return true;
    }

    public /* bridge */ /* synthetic */ E0 getDefaultInstanceForType() {
        return getDefaultInstanceForType();
    }

    public final <Type> int getExtensionCount(E e) {
        Y yAccess$000 = a0.access$000(e);
        verifyExtensionContainingType(yAccess$000);
        N n = this.extensions;
        X x = yAccess$000.d;
        n.getClass();
        if (x.d) {
            Object obj = n.a.get(x);
            if (obj == null) {
                return 0;
            }
            return ((List) obj).size();
        }
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public final <Type> boolean hasExtension(E e) {
        Y yAccess$000 = a0.access$000(e);
        verifyExtensionContainingType(yAccess$000);
        N n = this.extensions;
        X x = yAccess$000.d;
        n.getClass();
        if (!x.d) {
            if (n.a.get(x) != null) {
                return true;
            }
            return false;
        }
        throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
    }

    public /* bridge */ /* synthetic */ D0 newBuilderForType() {
        return newBuilderForType();
    }

    public /* bridge */ /* synthetic */ D0 toBuilder() {
        return toBuilder();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <Type> Type getExtension(E e, int i) {
        Y yAccess$000 = a0.access$000(e);
        verifyExtensionContainingType(yAccess$000);
        N n = this.extensions;
        X x = yAccess$000.d;
        n.getClass();
        if (x.d) {
            Object obj = n.a.get(x);
            if (obj != null) {
                Type type = (Type) ((List) obj).get(i);
                return yAccess$000.d.c.a() == L1.ENUM ? (Type) yAccess$000.d.a.a(((Integer) type).intValue()) : type;
            }
            throw new IndexOutOfBoundsException();
        }
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }
}
