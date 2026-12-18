package com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts;

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class j implements h {
    public static final double[] n = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public com.fyber.inneractive.sdk.player.exoplayer2.extractor.r b;
    public boolean c;
    public long d;
    public final boolean[] e = new boolean[4];
    public final i f = new i();
    public boolean g;
    public long h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a() {
        com.fyber.inneractive.sdk.player.exoplayer2.util.l.a(this.e);
        i iVar = this.f;
        iVar.a = false;
        iVar.b = 0;
        iVar.c = 0;
        this.j = false;
        this.g = false;
        this.h = 0L;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void b() {
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.j jVar, E e) {
        e.a();
        e.b();
        this.a = e.e;
        e.b();
        this.b = jVar.a(e.d, 2);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a(boolean z, long j) {
        boolean z2 = j != -9223372036854775807L;
        this.j = z2;
        if (z2) {
            this.i = j;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0109 */
    /* JADX WARN: Code duplicated, block: B:50:0x010d */
    /* JADX WARN: Code duplicated, block: B:52:0x011d */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar) {
        boolean z;
        float f;
        int i;
        float f2;
        long j;
        int i2;
        double[] dArr;
        double d;
        int i3;
        int i4;
        int i5 = nVar.b;
        int i6 = nVar.c;
        byte[] bArr = nVar.a;
        int i7 = i6 - i5;
        this.h += (long) i7;
        this.b.a(i7, nVar);
        int i8 = i5;
        while (true) {
            int iA = com.fyber.inneractive.sdk.player.exoplayer2.util.l.a(bArr, i5, i6, this.e);
            if (iA == i6) {
                break;
            }
            int i9 = iA + 3;
            boolean z2 = nVar.a[i9] & 255;
            if (!this.c) {
                int i10 = iA - i8;
                if (i10 > 0) {
                    i iVar = this.f;
                    if (iVar.a) {
                        byte[] bArr2 = iVar.d;
                        int length = bArr2.length;
                        int i11 = iVar.b + i10;
                        if (length < i11) {
                            iVar.d = Arrays.copyOf(bArr2, i11 * 2);
                        }
                        System.arraycopy(bArr, i8, iVar.d, iVar.b, i10);
                        iVar.b += i10;
                    }
                }
                int i12 = i10 < 0 ? -i10 : 0;
                i iVar2 = this.f;
                if (iVar2.a) {
                    if (iVar2.c == 0 && (z2 ? 1 : 0) == 181) {
                        iVar2.c = iVar2.b;
                    } else {
                        int i13 = iVar2.b - i12;
                        iVar2.b = i13;
                        iVar2.a = false;
                        String str = this.a;
                        byte[] bArrCopyOf = Arrays.copyOf(iVar2.d, i13);
                        int i14 = bArrCopyOf[4] & 255;
                        byte b = bArrCopyOf[5];
                        int i15 = (i14 << 4) | ((b & 255) >> 4);
                        int i16 = ((b & 15) << 8) | (bArrCopyOf[6] & 255);
                        int i17 = (bArrCopyOf[7] & 240) >> 4;
                        if (i17 == 2) {
                            f = i16 * 4;
                            i = i15 * 3;
                        } else if (i17 != 3) {
                            if (i17 != 4) {
                                f2 = 1.0f;
                            } else {
                                f = i16 * 121;
                                i = i15 * 100;
                            }
                            com.fyber.inneractive.sdk.player.exoplayer2.o oVarA = com.fyber.inneractive.sdk.player.exoplayer2.o.a(str, "video/mpeg2", -1, i15, i16, Collections.singletonList(bArrCopyOf), -1, f2, null, -1, null, null);
                            j = 0;
                            i2 = (bArrCopyOf[7] & 15) - 1;
                            if (i2 >= 0) {
                                dArr = n;
                                if (i2 < 8) {
                                    d = dArr[i2];
                                    byte b2 = bArrCopyOf[iVar2.c + 9];
                                    i3 = (b2 & 96) >> 5;
                                    i4 = b2 & 31;
                                    if (i3 != i4) {
                                        d *= (((double) i3) + 1.0d) / ((double) (i4 + 1));
                                    }
                                    j = (long) (1000000.0d / d);
                                }
                            }
                            Pair pairCreate = Pair.create(oVarA, Long.valueOf(j));
                            this.b.a((com.fyber.inneractive.sdk.player.exoplayer2.o) pairCreate.first);
                            this.d = ((Long) pairCreate.second).longValue();
                            this.c = true;
                        } else {
                            f = i16 * 16;
                            i = i15 * 9;
                        }
                        f2 = f / i;
                        com.fyber.inneractive.sdk.player.exoplayer2.o oVarA2 = com.fyber.inneractive.sdk.player.exoplayer2.o.a(str, "video/mpeg2", -1, i15, i16, Collections.singletonList(bArrCopyOf), -1, f2, null, -1, null, null);
                        j = 0;
                        i2 = (bArrCopyOf[7] & 15) - 1;
                        if (i2 >= 0) {
                            dArr = n;
                            if (i2 < 8) {
                                d = dArr[i2];
                                byte b3 = bArrCopyOf[iVar2.c + 9];
                                i3 = (b3 & 96) >> 5;
                                i4 = b3 & 31;
                                if (i3 != i4) {
                                    d *= (((double) i3) + 1.0d) / ((double) (i4 + 1));
                                }
                                j = (long) (1000000.0d / d);
                            }
                        }
                        Pair pairCreate2 = Pair.create(oVarA2, Long.valueOf(j));
                        this.b.a((com.fyber.inneractive.sdk.player.exoplayer2.o) pairCreate2.first);
                        this.d = ((Long) pairCreate2.second).longValue();
                        this.c = true;
                    }
                } else if ((z2 ? 1 : 0) == 179) {
                    iVar2.a = true;
                }
            }
            if (this.c && ((z2 ? 1 : 0) == 184 || (z2 ? 1 : 0) == 0)) {
                int i18 = i6 - iA;
                if (this.g) {
                    this.b.a(this.m, this.k ? 1 : 0, ((int) (this.h - this.l)) - i18, i18, null);
                    z = false;
                    this.k = false;
                } else {
                    z = false;
                }
                if ((z2 ? 1 : 0) == 184) {
                    this.g = z;
                    this.k = true;
                } else {
                    this.m = this.j ? this.i : this.m + this.d;
                    this.l = this.h - ((long) i18);
                    this.j = false;
                    this.g = true;
                }
            }
            i8 = iA;
            i5 = i9;
        }
        if (this.c) {
            return;
        }
        i iVar3 = this.f;
        if (iVar3.a) {
            int i19 = i6 - i8;
            byte[] bArr3 = iVar3.d;
            int length2 = bArr3.length;
            int i20 = iVar3.b + i19;
            if (length2 < i20) {
                iVar3.d = Arrays.copyOf(bArr3, i20 * 2);
            }
            System.arraycopy(bArr, i8, iVar3.d, iVar3.b, i19);
            iVar3.b += i19;
        }
    }
}
