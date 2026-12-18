package com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp4;

import android.util.Log;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import java.util.ArrayList;
import java.util.Stack;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class p implements com.fyber.inneractive.sdk.player.exoplayer2.extractor.i, com.fyber.inneractive.sdk.player.exoplayer2.extractor.q {
    public static final int p = z.a("qt  ");
    public int e;
    public int f;
    public long g;
    public int h;
    public com.fyber.inneractive.sdk.player.exoplayer2.util.n i;
    public int j;
    public int k;
    public com.fyber.inneractive.sdk.player.exoplayer2.extractor.j l;
    public o[] m;
    public long n;
    public boolean o;
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n c = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(16);
    public final Stack d = new Stack();
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n a = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(com.fyber.inneractive.sdk.player.exoplayer2.util.l.a);
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n b = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(4);

    public final boolean a() {
        return true;
    }

    public final boolean a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar) {
        return r.a(bVar, false);
    }

    public final long c() {
        return this.n;
    }

    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.j jVar) {
        this.l = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:129:0x0216 */
    /* JADX WARN: Code duplicated, block: B:297:0x062c */
    /* JADX WARN: Code duplicated, block: B:299:0x0632 */
    /* JADX WARN: Code duplicated, block: B:301:0x063c */
    /* JADX WARN: Code duplicated, block: B:304:0x0641 */
    /* JADX WARN: Code duplicated, block: B:307:0x066f */
    /* JADX WARN: Code duplicated, block: B:310:0x0676 */
    /* JADX WARN: Code duplicated, block: B:311:0x0678 */
    /* JADX WARN: Code duplicated, block: B:315:0x0684 */
    /* JADX WARN: Code duplicated, block: B:317:0x068c */
    /* JADX WARN: Code duplicated, block: B:319:0x06ad */
    /* JADX WARN: Code duplicated, block: B:320:0x06af */
    /* JADX WARN: Code duplicated, block: B:322:0x06b5 */
    /* JADX WARN: Code duplicated, block: B:326:0x06c5 */
    /* JADX WARN: Code duplicated, block: B:327:0x06c7 */
    /* JADX WARN: Code duplicated, block: B:330:0x06cb */
    /* JADX WARN: Code duplicated, block: B:331:0x06ce */
    /* JADX WARN: Code duplicated, block: B:333:0x06d1 */
    /* JADX WARN: Code duplicated, block: B:334:0x06d4 */
    /* JADX WARN: Code duplicated, block: B:336:0x06d7 */
    /* JADX WARN: Code duplicated, block: B:338:0x06db */
    /* JADX WARN: Code duplicated, block: B:339:0x06de */
    /* JADX WARN: Code duplicated, block: B:343:0x06ec */
    /* JADX WARN: Code duplicated, block: B:345:0x06f9 */
    /* JADX WARN: Code duplicated, block: B:347:0x0718 */
    /* JADX WARN: Code duplicated, block: B:348:0x0727 */
    /* JADX WARN: Code duplicated, block: B:352:0x0732 */
    /* JADX WARN: Code duplicated, block: B:354:0x0755 */
    /* JADX WARN: Code duplicated, block: B:359:0x0769 */
    /* JADX WARN: Code duplicated, block: B:364:0x0788 */
    /* JADX WARN: Code duplicated, block: B:367:0x0790 */
    /* JADX WARN: Code duplicated, block: B:368:0x0792 */
    /* JADX WARN: Code duplicated, block: B:371:0x0799 */
    /* JADX WARN: Code duplicated, block: B:413:0x07a9 */
    /* JADX WARN: Code duplicated, block: B:42:0x00da */
    /* JADX WARN: Code duplicated, block: B:439:0x06bf */
    /* JADX WARN: Code duplicated, block: B:442:0x077f */
    /* JADX WARN: Code duplicated, block: B:445:0x0766 */
    /* JADX WARN: Code duplicated, block: B:447:0x075b */
    /* JADX WARN: Instruction removed from duplicated block: B:129:0x0216, please report this as an issue */
    public final void c(long j) throws com.fyber.inneractive.sdk.player.exoplayer2.r {
        com.fyber.inneractive.sdk.player.exoplayer2.metadata.b bVar;
        s sVarA;
        e hVar;
        a aVar;
        boolean z;
        long j2;
        int iM;
        int iM2;
        int iM3;
        long j3;
        boolean z2;
        s sVar;
        int i;
        int[] iArr;
        int[] iArr2;
        long[] jArr;
        long[] jArr2;
        int i2;
        long j4;
        v vVar;
        long[] jArr3;
        boolean z3;
        int i3;
        int i4;
        int i5;
        boolean z4;
        long[] jArr4;
        boolean z5;
        boolean z6;
        long[] jArr5;
        int[] iArr3;
        int[] iArr4;
        long[] jArr6;
        int i6;
        int i7;
        int i8;
        long j5;
        long[] jArr7;
        long[] jArr8;
        int[] iArr5;
        int[] iArr6;
        int i9;
        boolean z7;
        boolean z8;
        long[] jArr9;
        int[] iArr7;
        long j6;
        long j7;
        long[] jArr10;
        boolean z9;
        int[] iArr8;
        int[] iArr9;
        int[] iArr10;
        int iA;
        int iA2;
        long j8;
        int iA3;
        boolean z10;
        char c;
        int i10;
        v vVar2;
        int iM4;
        s sVar2;
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.m mVar;
        long jMax;
        ArrayList arrayList;
        int i11;
        com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.o oVarB;
        com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.o oVarA;
        int iJ;
        String str;
        p pVar = this;
        while (!pVar.d.isEmpty() && ((a) pVar.d.peek()).P0 == j) {
            a aVar2 = (a) pVar.d.pop();
            if (((c) aVar2).a == c.C) {
                ArrayList arrayList2 = new ArrayList();
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.m mVar2 = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.m();
                b bVarC = aVar2.c(c.A0);
                int i12 = 12;
                if (bVarC != null) {
                    boolean z11 = pVar.o;
                    int i13 = i.a;
                    if (z11) {
                        bVar = null;
                        break;
                    }
                    com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar = bVarC.P0;
                    nVar.e(8);
                    while (true) {
                        int i14 = nVar.c;
                        int i15 = nVar.b;
                        if (i14 - i15 >= 8) {
                            int iB = nVar.b();
                            if (nVar.b() == c.B0) {
                                nVar.e(i15);
                                int i16 = i15 + iB;
                                nVar.e(nVar.b + i12);
                                while (true) {
                                    int i17 = nVar.b;
                                    if (i17 < i16) {
                                        int iB2 = nVar.b();
                                        if (nVar.b() == c.C0) {
                                            nVar.e(i17);
                                            int i18 = i17 + iB2;
                                            nVar.e(nVar.b + 8);
                                            ArrayList arrayList3 = new ArrayList();
                                            while (true) {
                                                int i19 = nVar.b;
                                                if (i19 >= i18) {
                                                    break;
                                                }
                                                int i20 = n.a;
                                                int iB3 = nVar.b() + i19;
                                                int iB4 = nVar.b();
                                                int i21 = (iB4 >> 24) & 255;
                                                try {
                                                    if (i21 == 169 || i21 == 65533) {
                                                        int i22 = 16777215 & iB4;
                                                        if (i22 == n.c) {
                                                            oVarB = n.a(iB4, nVar);
                                                            oVarA = oVarB;
                                                            nVar.e(iB3);
                                                        } else if (i22 == n.a || i22 == n.b) {
                                                            oVarB = n.b(iB4, nVar, "TIT2");
                                                            oVarA = oVarB;
                                                            nVar.e(iB3);
                                                        } else if (i22 == n.h || i22 == n.i) {
                                                            oVarB = n.b(iB4, nVar, "TCOM");
                                                            oVarA = oVarB;
                                                            nVar.e(iB3);
                                                        } else if (i22 == n.d) {
                                                            oVarB = n.b(iB4, nVar, "TDRC");
                                                            oVarA = oVarB;
                                                            nVar.e(iB3);
                                                        } else if (i22 == n.e) {
                                                            oVarB = n.b(iB4, nVar, "TPE1");
                                                            oVarA = oVarB;
                                                            nVar.e(iB3);
                                                        } else if (i22 == n.f) {
                                                            oVarB = n.b(iB4, nVar, "TSSE");
                                                            oVarA = oVarB;
                                                            nVar.e(iB3);
                                                        } else if (i22 == n.g) {
                                                            oVarB = n.b(iB4, nVar, "TALB");
                                                            oVarA = oVarB;
                                                            nVar.e(iB3);
                                                        } else if (i22 == n.j) {
                                                            oVarB = n.b(iB4, nVar, "USLT");
                                                            oVarA = oVarB;
                                                            nVar.e(iB3);
                                                        } else if (i22 == n.k) {
                                                            oVarB = n.b(iB4, nVar, "TCON");
                                                            oVarA = oVarB;
                                                            nVar.e(iB3);
                                                        } else if (i22 == n.n) {
                                                            oVarB = n.b(iB4, nVar, "TIT1");
                                                            oVarA = oVarB;
                                                            nVar.e(iB3);
                                                        } else {
                                                            Log.d("MetadataUtil", "Skipped unknown metadata entry: " + c.a(iB4));
                                                            nVar.e(iB3);
                                                            oVarA = null;
                                                        }
                                                    } else if (iB4 == n.m) {
                                                        nVar.e(nVar.b + 4);
                                                        if (nVar.b() == c.F0) {
                                                            nVar.e(nVar.b + 8);
                                                            iJ = nVar.j();
                                                        } else {
                                                            Log.w("MetadataUtil", "Failed to parse uint8 attribute value");
                                                            iJ = -1;
                                                        }
                                                        if (iJ > 0) {
                                                            String[] strArr = n.D;
                                                            if (iJ <= strArr.length) {
                                                                str = strArr[iJ - 1];
                                                            } else {
                                                                str = null;
                                                            }
                                                        } else {
                                                            str = null;
                                                        }
                                                        if (str != null) {
                                                            oVarA = new com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.s("TCON", null, str);
                                                        } else {
                                                            Log.w("MetadataUtil", "Failed to parse standard genre code");
                                                            oVarA = null;
                                                        }
                                                        nVar.e(iB3);
                                                    } else if (iB4 == n.o) {
                                                        oVarB = n.a(iB4, nVar, "TPOS");
                                                        oVarA = oVarB;
                                                        nVar.e(iB3);
                                                    } else if (iB4 == n.p) {
                                                        oVarB = n.a(iB4, nVar, "TRCK");
                                                        oVarA = oVarB;
                                                        nVar.e(iB3);
                                                    } else if (iB4 == n.q) {
                                                        oVarB = n.a(iB4, "TBPM", nVar, true, false);
                                                        oVarA = oVarB;
                                                        nVar.e(iB3);
                                                    } else if (iB4 == n.r) {
                                                        oVarB = n.a(iB4, "TCMP", nVar, true, true);
                                                        oVarA = oVarB;
                                                        nVar.e(iB3);
                                                    } else if (iB4 == n.l) {
                                                        oVarA = n.a(nVar);
                                                        nVar.e(iB3);
                                                    } else if (iB4 == n.s) {
                                                        oVarB = n.b(iB4, nVar, "TPE2");
                                                        oVarA = oVarB;
                                                        nVar.e(iB3);
                                                    } else if (iB4 == n.t) {
                                                        oVarB = n.b(iB4, nVar, "TSOT");
                                                        oVarA = oVarB;
                                                        nVar.e(iB3);
                                                    } else if (iB4 == n.u) {
                                                        oVarB = n.b(iB4, nVar, "TSO2");
                                                        oVarA = oVarB;
                                                        nVar.e(iB3);
                                                    } else if (iB4 == n.v) {
                                                        oVarB = n.b(iB4, nVar, "TSOA");
                                                        oVarA = oVarB;
                                                        nVar.e(iB3);
                                                    } else if (iB4 == n.w) {
                                                        oVarB = n.b(iB4, nVar, "TSOP");
                                                        oVarA = oVarB;
                                                        nVar.e(iB3);
                                                    } else if (iB4 == n.x) {
                                                        oVarB = n.b(iB4, nVar, "TSOC");
                                                        oVarA = oVarB;
                                                        nVar.e(iB3);
                                                    } else if (iB4 == n.y) {
                                                        oVarB = n.a(iB4, "ITUNESADVISORY", nVar, false, false);
                                                        oVarA = oVarB;
                                                        nVar.e(iB3);
                                                    } else if (iB4 == n.z) {
                                                        oVarB = n.a(iB4, "ITUNESGAPLESS", nVar, false, true);
                                                        oVarA = oVarB;
                                                        nVar.e(iB3);
                                                    } else if (iB4 == n.A) {
                                                        oVarB = n.b(iB4, nVar, "TVSHOWSORT");
                                                        oVarA = oVarB;
                                                        nVar.e(iB3);
                                                    } else if (iB4 == n.B) {
                                                        oVarB = n.b(iB4, nVar, "TVSHOW");
                                                        oVarA = oVarB;
                                                        nVar.e(iB3);
                                                    } else if (iB4 == n.C) {
                                                        oVarB = n.b(iB3, nVar);
                                                        oVarA = oVarB;
                                                        nVar.e(iB3);
                                                    } else {
                                                        Log.d("MetadataUtil", "Skipped unknown metadata entry: " + c.a(iB4));
                                                        nVar.e(iB3);
                                                        oVarA = null;
                                                    }
                                                    if (oVarA != null) {
                                                        arrayList3.add(oVarA);
                                                    }
                                                } catch (Throwable th) {
                                                    nVar.e(iB3);
                                                    throw th;
                                                }
                                            }
                                            if (!arrayList3.isEmpty()) {
                                                bVar = new com.fyber.inneractive.sdk.player.exoplayer2.metadata.b(arrayList3);
                                                break;
                                            }
                                            break;
                                        }
                                        nVar.e(nVar.b + (iB2 - 8));
                                    }
                                }
                            } else {
                                nVar.e(nVar.b + (iB - 8));
                                i12 = 12;
                            }
                        }
                        bVar = null;
                        break;
                    }
                    if (bVar != null) {
                        mVar2.a(bVar);
                    }
                } else {
                    bVar = null;
                }
                long j9 = -9223372036854775807L;
                long j10 = Long.MAX_VALUE;
                int i23 = 0;
                while (i23 < aVar2.R0.size()) {
                    a aVar3 = (a) aVar2.R0.get(i23);
                    if (((c) aVar3).a == c.E && (sVarA = i.a(aVar3, aVar2.c(c.D), -9223372036854775807L, null, pVar.o)) != null) {
                        a aVarB = aVar3.b(c.F).b(c.G).b(c.H);
                        b bVarC2 = aVarB.c(c.q0);
                        if (bVarC2 != null) {
                            hVar = new g(bVarC2);
                        } else {
                            b bVarC3 = aVarB.c(c.r0);
                            if (bVarC3 == null) {
                                throw new com.fyber.inneractive.sdk.player.exoplayer2.r("Track has no sample table size information");
                            }
                            hVar = new h(bVarC3);
                        }
                        int iA4 = hVar.a();
                        if (iA4 == 0) {
                            aVar = aVar2;
                            vVar = new v(new long[0], new int[0], 0, new long[0], new int[0]);
                            bVar = bVar;
                            j3 = j9;
                            arrayList2 = arrayList2;
                            j2 = j10;
                            mVar2 = mVar2;
                            sVar = sVarA;
                            i23 = i23;
                        } else {
                            aVar = aVar2;
                            b bVarC4 = aVarB.c(c.s0);
                            if (bVarC4 == null) {
                                bVarC4 = aVarB.c(c.t0);
                                z = true;
                            } else {
                                z = false;
                            }
                            com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar2 = bVarC4.P0;
                            com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar3 = aVarB.c(c.p0).P0;
                            j2 = j10;
                            com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar4 = aVarB.c(c.m0).P0;
                            b bVarC5 = aVarB.c(c.n0);
                            com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar5 = bVarC5 != null ? bVarC5.P0 : null;
                            b bVarC6 = aVarB.c(c.o0);
                            com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar6 = bVarC6 != null ? bVarC6.P0 : null;
                            d dVar = new d(nVar3, nVar2, z);
                            nVar4.e(12);
                            int iM5 = nVar4.m() - 1;
                            int iM6 = nVar4.m();
                            int iM7 = nVar4.m();
                            if (nVar6 != null) {
                                nVar6.e(12);
                                iM = nVar6.m();
                            } else {
                                iM = 0;
                            }
                            if (nVar5 != null) {
                                nVar5.e(12);
                                iM2 = nVar5.m();
                                if (iM2 > 0) {
                                    iM3 = nVar5.m() - 1;
                                } else {
                                    nVar5 = null;
                                    iM3 = -1;
                                }
                            } else {
                                iM2 = 0;
                                iM3 = -1;
                            }
                            if (hVar.c()) {
                                j3 = j9;
                                if ("audio/raw".equals(sVarA.f.f) && iM5 == 0 && iM == 0 && iM2 == 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            } else {
                                j3 = j9;
                                z2 = false;
                            }
                            if (z2) {
                                sVar = sVarA;
                                i = iA4;
                                int i24 = dVar.a;
                                long[] jArr11 = new long[i24];
                                int[] iArr11 = new int[i24];
                                while (dVar.a()) {
                                    int i25 = dVar.b;
                                    jArr11[i25] = dVar.d;
                                    iArr11[i25] = dVar.c;
                                }
                                int iB5 = hVar.b();
                                long j11 = iM7;
                                int i26 = 8192 / iB5;
                                int i27 = 0;
                                for (int i28 = 0; i28 < i24; i28++) {
                                    int i29 = iArr11[i28];
                                    int i30 = z.a;
                                    i27 += ((i29 + i26) - 1) / i26;
                                }
                                long[] jArr12 = new long[i27];
                                iArr = new int[i27];
                                long[] jArr13 = new long[i27];
                                iArr2 = new int[i27];
                                int i31 = 0;
                                int i32 = 0;
                                int i33 = 0;
                                int iMax = 0;
                                while (i31 < i24) {
                                    int i34 = iArr11[i31];
                                    long j12 = jArr11[i31];
                                    int i35 = i24;
                                    int i36 = i34;
                                    while (i36 > 0) {
                                        int iMin = Math.min(i26, i36);
                                        jArr12[i33] = j12;
                                        long[] jArr14 = jArr11;
                                        int i37 = iB5 * iMin;
                                        iArr[i33] = i37;
                                        iMax = Math.max(iMax, i37);
                                        jArr13[i33] = ((long) i32) * j11;
                                        iArr2[i33] = 1;
                                        j12 += (long) iArr[i33];
                                        i32 += iMin;
                                        i36 -= iMin;
                                        i33++;
                                        iArr11 = iArr11;
                                        jArr11 = jArr14;
                                        iB5 = iB5;
                                    }
                                    i31++;
                                    i24 = i35;
                                    jArr11 = jArr11;
                                }
                                jArr = jArr12;
                                jArr2 = jArr13;
                                i2 = iMax;
                                j4 = 0;
                            } else {
                                jArr = new long[iA4];
                                int[] iArr12 = new int[iA4];
                                jArr2 = new long[iA4];
                                int[] iArr13 = new int[iA4];
                                int i38 = iM7;
                                int i39 = iM2;
                                int iM8 = iM3;
                                int i40 = iM5;
                                int i41 = 0;
                                int i42 = 0;
                                int iB6 = 0;
                                int i43 = 0;
                                long j13 = 0;
                                j4 = 0;
                                int i44 = iM;
                                int iM9 = 0;
                                int i45 = iM6;
                                while (i41 < iA4) {
                                    while (i43 == 0) {
                                        if (!dVar.a()) {
                                            throw new IllegalStateException();
                                        }
                                        j13 = dVar.d;
                                        i43 = dVar.c;
                                        iArr13 = iArr13;
                                        i38 = i38;
                                    }
                                    int i46 = i38;
                                    int[] iArr14 = iArr13;
                                    if (nVar6 != null) {
                                        while (iM9 == 0 && i44 > 0) {
                                            iM9 = nVar6.m();
                                            iB6 = nVar6.b();
                                            i44--;
                                        }
                                        iM9--;
                                    }
                                    int i47 = iB6;
                                    jArr[i41] = j13;
                                    int iB7 = hVar.b();
                                    iArr12[i41] = iB7;
                                    if (iB7 > i42) {
                                        i42 = iB7;
                                    }
                                    int i48 = iA4;
                                    jArr2[i41] = j4 + ((long) i47);
                                    iArr14[i41] = nVar5 == null ? 1 : 0;
                                    if (i41 == iM8) {
                                        iArr14[i41] = 1;
                                        i39--;
                                        if (i39 > 0) {
                                            iM8 = nVar5.m() - 1;
                                        }
                                    }
                                    com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar7 = nVar5;
                                    int i49 = iM8;
                                    j4 += (long) i46;
                                    int iM10 = i45 - 1;
                                    if (iM10 != 0 || i40 <= 0) {
                                        iM4 = i46;
                                    } else {
                                        iM10 = nVar4.m();
                                        iM4 = nVar4.m();
                                        i40--;
                                    }
                                    j13 += (long) iArr12[i41];
                                    i43--;
                                    i41++;
                                    iArr12 = iArr12;
                                    nVar5 = nVar7;
                                    iA4 = i48;
                                    iArr13 = iArr14;
                                    i45 = iM10;
                                    iB6 = i47;
                                    i38 = iM4;
                                    iM8 = i49;
                                }
                                int[] iArr15 = iArr13;
                                i = iA4;
                                int[] iArr16 = iArr12;
                                if (iM9 != 0) {
                                    throw new IllegalArgumentException();
                                }
                                while (i44 > 0) {
                                    if (nVar6.m() != 0) {
                                        throw new IllegalArgumentException();
                                    }
                                    nVar6.b();
                                    i44--;
                                }
                                if (i39 == 0 && i45 == 0 && i43 == 0 && i40 == 0) {
                                    sVar = sVarA;
                                } else {
                                    StringBuilder sb = new StringBuilder("Inconsistent stbl box for track ");
                                    sVar = sVarA;
                                    sb.append(sVar.a);
                                    sb.append(": remainingSynchronizationSamples ");
                                    sb.append(i39);
                                    sb.append(", remainingSamplesAtTimestampDelta ");
                                    sb.append(i45);
                                    sb.append(", remainingSamplesInChunk ");
                                    sb.append(i43);
                                    sb.append(", remainingTimestampDeltaChanges ");
                                    sb.append(i40);
                                    Log.w("AtomParsers", sb.toString());
                                }
                                i2 = i42;
                                iArr = iArr16;
                                iArr2 = iArr15;
                            }
                            long[] jArr15 = sVar.i;
                            if (jArr15 != null) {
                                com.fyber.inneractive.sdk.player.exoplayer2.extractor.m mVar3 = mVar2;
                                if (mVar3.a != -1 && mVar3.b != -1) {
                                    mVar2 = mVar3;
                                } else if (jArr15.length == 1 && sVar.b == 1 && jArr2.length >= 2) {
                                    long j14 = sVar.j[0];
                                    long jA = j14 + z.a(jArr15[0], sVar.c, sVar.d);
                                    long j15 = jArr2[0];
                                    if (j15 > j14 || j14 >= jArr2[1] || jArr2[jArr2.length - 1] >= jA || jA > j4) {
                                        jArr3 = sVar.i;
                                        if (jArr3.length == 1) {
                                            c = 0;
                                            if (jArr3[0] == 0) {
                                                i10 = 0;
                                                while (i10 < jArr2.length) {
                                                    jArr2[i10] = z.a(jArr2[i10] - sVar.j[c], 1000000L, sVar.c);
                                                    i10++;
                                                    c = 0;
                                                }
                                                vVar2 = new v(jArr, iArr, i2, jArr2, iArr2);
                                                vVar = vVar2;
                                                mVar2 = mVar3;
                                            }
                                        }
                                        if (sVar.b == 1) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        i3 = 0;
                                        i4 = 0;
                                        i5 = 0;
                                        z4 = false;
                                        while (true) {
                                            jArr4 = sVar.i;
                                            if (i3 >= jArr4.length) {
                                                break;
                                                break;
                                            }
                                            j8 = sVar.j[i3];
                                            if (j8 != -1) {
                                                long jA2 = z.a(jArr4[i3], sVar.c, sVar.d);
                                                iA3 = z.a(jArr2, j8, true, true);
                                                int iA5 = z.a(jArr2, j8 + jA2, z3, false);
                                                int i50 = (iA5 - iA3) + i4;
                                                if (i5 != iA3) {
                                                    z10 = true;
                                                } else {
                                                    z10 = false;
                                                }
                                                i5 = iA5;
                                                z4 = z10 | z4;
                                                i4 = i50;
                                            }
                                            i3++;
                                            mVar3 = mVar3;
                                        }
                                        mVar2 = mVar3;
                                        if (i4 != i) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        z6 = z5 | z4;
                                        if (z6) {
                                            jArr5 = new long[i4];
                                        } else {
                                            jArr5 = jArr;
                                        }
                                        if (z6) {
                                            iArr3 = new int[i4];
                                        } else {
                                            iArr3 = iArr;
                                        }
                                        if (z6) {
                                            i2 = 0;
                                        }
                                        if (z6) {
                                            iArr4 = new int[i4];
                                        } else {
                                            iArr4 = iArr2;
                                        }
                                        jArr6 = new long[i4];
                                        i6 = i2;
                                        i7 = 0;
                                        i8 = 0;
                                        j5 = 0;
                                        while (true) {
                                            jArr7 = sVar.i;
                                            if (i7 >= jArr7.length) {
                                                break;
                                                break;
                                            }
                                            jArr9 = jArr6;
                                            iArr7 = iArr3;
                                            j6 = sVar.j[i7];
                                            j7 = jArr7[i7];
                                            if (j6 != -1) {
                                                iArr10 = iArr4;
                                                long jA3 = z.a(j7, sVar.c, sVar.d) + j6;
                                                iA = z.a(jArr2, j6, true, true);
                                                iA2 = z.a(jArr2, jA3, z3, false);
                                                if (z6) {
                                                    int i51 = iA2 - iA;
                                                    System.arraycopy(jArr, iA, jArr5, i8, i51);
                                                    iArr8 = iArr7;
                                                    System.arraycopy(iArr, iA, iArr8, i8, i51);
                                                    iArr9 = iArr10;
                                                    System.arraycopy(iArr2, iA, iArr9, i8, i51);
                                                } else {
                                                    iArr8 = iArr7;
                                                    iArr9 = iArr10;
                                                }
                                                int i52 = i6;
                                                while (true) {
                                                    jArr10 = jArr;
                                                    z9 = z3;
                                                    if (iA >= iA2) {
                                                        break;
                                                        break;
                                                    }
                                                    long j16 = j6;
                                                    jArr9[i8] = z.a(j5, 1000000L, sVar.d) + z.a(jArr2[iA] - j6, 1000000L, sVar.c);
                                                    if (!z6) {
                                                    }
                                                    i8++;
                                                    iA++;
                                                    jArr = jArr10;
                                                    j6 = j16;
                                                    z3 = z9;
                                                }
                                                i6 = i52;
                                            } else {
                                                jArr10 = jArr;
                                                z9 = z3;
                                                iArr8 = iArr7;
                                                iArr9 = iArr4;
                                            }
                                            j5 += j7;
                                            i7++;
                                            iArr3 = iArr8;
                                            iArr4 = iArr9;
                                            jArr6 = jArr9;
                                            jArr = jArr10;
                                            z3 = z9;
                                        }
                                        jArr8 = jArr6;
                                        iArr5 = iArr3;
                                        iArr6 = iArr4;
                                        z7 = false;
                                        for (int i53 : iArr6) {
                                            if ((i53 & 1) != 0) {
                                                z8 = true;
                                            } else {
                                                z8 = false;
                                            }
                                            z7 |= z8;
                                        }
                                        if (!z7) {
                                            throw new com.fyber.inneractive.sdk.player.exoplayer2.r("The edited sample sequence does not contain a sync sample.");
                                        }
                                        vVar = new v(jArr5, iArr5, i6, jArr8, iArr6);
                                    } else {
                                        long jA4 = z.a(j14 - j15, sVar.f.s, sVar.c);
                                        long jA5 = z.a(j4 - jA, sVar.f.s, sVar.c);
                                        if (!(jA4 == 0 && jA5 == 0) && jA4 <= 2147483647L && jA5 <= 2147483647L) {
                                            mVar3.a = (int) jA4;
                                            mVar3.b = (int) jA5;
                                            z.a(jArr2, sVar.c);
                                            vVar2 = new v(jArr, iArr, i2, jArr2, iArr2);
                                        } else {
                                            jArr3 = sVar.i;
                                            if (jArr3.length == 1) {
                                                c = 0;
                                                if (jArr3[0] == 0) {
                                                    i10 = 0;
                                                    while (i10 < jArr2.length) {
                                                        jArr2[i10] = z.a(jArr2[i10] - sVar.j[c], 1000000L, sVar.c);
                                                        i10++;
                                                        c = 0;
                                                    }
                                                    vVar2 = new v(jArr, iArr, i2, jArr2, iArr2);
                                                }
                                            }
                                            if (sVar.b == 1) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            i3 = 0;
                                            i4 = 0;
                                            i5 = 0;
                                            z4 = false;
                                            while (true) {
                                                jArr4 = sVar.i;
                                                if (i3 >= jArr4.length) {
                                                    break;
                                                    break;
                                                }
                                                j8 = sVar.j[i3];
                                                if (j8 != -1) {
                                                    long jA6 = z.a(jArr4[i3], sVar.c, sVar.d);
                                                    iA3 = z.a(jArr2, j8, true, true);
                                                    int iA6 = z.a(jArr2, j8 + jA6, z3, false);
                                                    int i54 = (iA6 - iA3) + i4;
                                                    if (i5 != iA3) {
                                                        z10 = true;
                                                    } else {
                                                        z10 = false;
                                                    }
                                                    i5 = iA6;
                                                    z4 = z10 | z4;
                                                    i4 = i54;
                                                }
                                                i3++;
                                                mVar3 = mVar3;
                                            }
                                            mVar2 = mVar3;
                                            if (i4 != i) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                            z6 = z5 | z4;
                                            if (z6) {
                                                jArr5 = new long[i4];
                                            } else {
                                                jArr5 = jArr;
                                            }
                                            if (z6) {
                                                iArr3 = new int[i4];
                                            } else {
                                                iArr3 = iArr;
                                            }
                                            if (z6) {
                                                i2 = 0;
                                            }
                                            if (z6) {
                                                iArr4 = new int[i4];
                                            } else {
                                                iArr4 = iArr2;
                                            }
                                            jArr6 = new long[i4];
                                            i6 = i2;
                                            i7 = 0;
                                            i8 = 0;
                                            j5 = 0;
                                            while (true) {
                                                jArr7 = sVar.i;
                                                if (i7 >= jArr7.length) {
                                                    break;
                                                    break;
                                                }
                                                jArr9 = jArr6;
                                                iArr7 = iArr3;
                                                j6 = sVar.j[i7];
                                                j7 = jArr7[i7];
                                                if (j6 != -1) {
                                                    iArr10 = iArr4;
                                                    long jA7 = z.a(j7, sVar.c, sVar.d) + j6;
                                                    iA = z.a(jArr2, j6, true, true);
                                                    iA2 = z.a(jArr2, jA7, z3, false);
                                                    if (z6) {
                                                        int i55 = iA2 - iA;
                                                        System.arraycopy(jArr, iA, jArr5, i8, i55);
                                                        iArr8 = iArr7;
                                                        System.arraycopy(iArr, iA, iArr8, i8, i55);
                                                        iArr9 = iArr10;
                                                        System.arraycopy(iArr2, iA, iArr9, i8, i55);
                                                    } else {
                                                        iArr8 = iArr7;
                                                        iArr9 = iArr10;
                                                    }
                                                    int i56 = i6;
                                                    while (true) {
                                                        jArr10 = jArr;
                                                        z9 = z3;
                                                        if (iA >= iA2) {
                                                            break;
                                                            break;
                                                        }
                                                        long j17 = j6;
                                                        jArr9[i8] = z.a(j5, 1000000L, sVar.d) + z.a(jArr2[iA] - j6, 1000000L, sVar.c);
                                                        if (!z6) {
                                                        }
                                                        i8++;
                                                        iA++;
                                                        jArr = jArr10;
                                                        j6 = j17;
                                                        z3 = z9;
                                                    }
                                                    i6 = i56;
                                                } else {
                                                    jArr10 = jArr;
                                                    z9 = z3;
                                                    iArr8 = iArr7;
                                                    iArr9 = iArr4;
                                                }
                                                j5 += j7;
                                                i7++;
                                                iArr3 = iArr8;
                                                iArr4 = iArr9;
                                                jArr6 = jArr9;
                                                jArr = jArr10;
                                                z3 = z9;
                                            }
                                            jArr8 = jArr6;
                                            iArr5 = iArr3;
                                            iArr6 = iArr4;
                                            z7 = false;
                                            while (i9 < iArr6.length) {
                                                if ((i53 & 1) != 0) {
                                                    z8 = true;
                                                } else {
                                                    z8 = false;
                                                }
                                                z7 |= z8;
                                            }
                                            if (!z7) {
                                                throw new com.fyber.inneractive.sdk.player.exoplayer2.r("The edited sample sequence does not contain a sync sample.");
                                            }
                                            vVar = new v(jArr5, iArr5, i6, jArr8, iArr6);
                                        }
                                        vVar = vVar2;
                                        mVar2 = mVar3;
                                    }
                                } else {
                                    jArr3 = sVar.i;
                                    if (jArr3.length == 1) {
                                        c = 0;
                                        if (jArr3[0] == 0) {
                                            i10 = 0;
                                            while (i10 < jArr2.length) {
                                                jArr2[i10] = z.a(jArr2[i10] - sVar.j[c], 1000000L, sVar.c);
                                                i10++;
                                                c = 0;
                                            }
                                            vVar2 = new v(jArr, iArr, i2, jArr2, iArr2);
                                            vVar = vVar2;
                                            mVar2 = mVar3;
                                        }
                                    }
                                    if (sVar.b == 1) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    i3 = 0;
                                    i4 = 0;
                                    i5 = 0;
                                    z4 = false;
                                    while (true) {
                                        jArr4 = sVar.i;
                                        if (i3 >= jArr4.length) {
                                            break;
                                        }
                                        j8 = sVar.j[i3];
                                        if (j8 != -1) {
                                            long jA8 = z.a(jArr4[i3], sVar.c, sVar.d);
                                            iA3 = z.a(jArr2, j8, true, true);
                                            int iA7 = z.a(jArr2, j8 + jA8, z3, false);
                                            int i57 = (iA7 - iA3) + i4;
                                            if (i5 != iA3) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            i5 = iA7;
                                            z4 = z10 | z4;
                                            i4 = i57;
                                        }
                                        i3++;
                                        mVar3 = mVar3;
                                    }
                                    mVar2 = mVar3;
                                    if (i4 != i) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    z6 = z5 | z4;
                                    if (z6) {
                                        jArr5 = new long[i4];
                                    } else {
                                        jArr5 = jArr;
                                    }
                                    if (z6) {
                                        iArr3 = new int[i4];
                                    } else {
                                        iArr3 = iArr;
                                    }
                                    if (z6) {
                                        i2 = 0;
                                    }
                                    if (z6) {
                                        iArr4 = new int[i4];
                                    } else {
                                        iArr4 = iArr2;
                                    }
                                    jArr6 = new long[i4];
                                    i6 = i2;
                                    i7 = 0;
                                    i8 = 0;
                                    j5 = 0;
                                    while (true) {
                                        jArr7 = sVar.i;
                                        if (i7 >= jArr7.length) {
                                            break;
                                        }
                                        jArr9 = jArr6;
                                        iArr7 = iArr3;
                                        j6 = sVar.j[i7];
                                        j7 = jArr7[i7];
                                        if (j6 != -1) {
                                            iArr10 = iArr4;
                                            long jA9 = z.a(j7, sVar.c, sVar.d) + j6;
                                            iA = z.a(jArr2, j6, true, true);
                                            iA2 = z.a(jArr2, jA9, z3, false);
                                            if (z6) {
                                                int i58 = iA2 - iA;
                                                System.arraycopy(jArr, iA, jArr5, i8, i58);
                                                iArr8 = iArr7;
                                                System.arraycopy(iArr, iA, iArr8, i8, i58);
                                                iArr9 = iArr10;
                                                System.arraycopy(iArr2, iA, iArr9, i8, i58);
                                            } else {
                                                iArr8 = iArr7;
                                                iArr9 = iArr10;
                                            }
                                            int i59 = i6;
                                            while (true) {
                                                jArr10 = jArr;
                                                z9 = z3;
                                                if (iA >= iA2) {
                                                    break;
                                                }
                                                long j18 = j6;
                                                jArr9[i8] = z.a(j5, 1000000L, sVar.d) + z.a(jArr2[iA] - j6, 1000000L, sVar.c);
                                                if (!z6 && iArr8[i8] > i59) {
                                                    i59 = iArr[iA];
                                                }
                                                i8++;
                                                iA++;
                                                jArr = jArr10;
                                                j6 = j18;
                                                z3 = z9;
                                            }
                                            i6 = i59;
                                        } else {
                                            jArr10 = jArr;
                                            z9 = z3;
                                            iArr8 = iArr7;
                                            iArr9 = iArr4;
                                        }
                                        j5 += j7;
                                        i7++;
                                        iArr3 = iArr8;
                                        iArr4 = iArr9;
                                        jArr6 = jArr9;
                                        jArr = jArr10;
                                        z3 = z9;
                                    }
                                    jArr8 = jArr6;
                                    iArr5 = iArr3;
                                    iArr6 = iArr4;
                                    z7 = false;
                                    while (i9 < iArr6.length && !z7) {
                                        if ((i53 & 1) != 0) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        z7 |= z8;
                                    }
                                    if (!z7) {
                                        throw new com.fyber.inneractive.sdk.player.exoplayer2.r("The edited sample sequence does not contain a sync sample.");
                                    }
                                    vVar = new v(jArr5, iArr5, i6, jArr8, iArr6);
                                }
                            }
                            z.a(jArr2, sVar.c);
                            vVar = new v(jArr, iArr, i2, jArr2, iArr2);
                        }
                        if (vVar.a != 0) {
                            com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA = this.l.a(i23, sVar.b);
                            o oVar = new o(sVar, vVar, gVarA);
                            int i60 = vVar.d + 30;
                            com.fyber.inneractive.sdk.player.exoplayer2.o oVar2 = sVar.f;
                            String str2 = oVar2.a;
                            String str3 = oVar2.e;
                            String str4 = oVar2.f;
                            String str5 = oVar2.c;
                            int i61 = oVar2.b;
                            int i62 = oVar2.j;
                            int i63 = oVar2.k;
                            float f = oVar2.l;
                            int i64 = oVar2.m;
                            v vVar3 = vVar;
                            float f2 = oVar2.n;
                            byte[] bArr = oVar2.p;
                            int i65 = oVar2.o;
                            com.fyber.inneractive.sdk.player.exoplayer2.video.c cVar = oVar2.q;
                            int i66 = oVar2.r;
                            int i67 = oVar2.s;
                            int i68 = oVar2.t;
                            int i69 = oVar2.u;
                            int i70 = oVar2.v;
                            int i71 = oVar2.x;
                            String str6 = oVar2.y;
                            int i72 = oVar2.z;
                            long j19 = oVar2.w;
                            com.fyber.inneractive.sdk.player.exoplayer2.o oVar3 = new com.fyber.inneractive.sdk.player.exoplayer2.o(str2, str3, str4, str5, i61, i60, i62, i63, f, i64, f2, bArr, i65, cVar, i66, i67, i68, i69, i70, i71, str6, i72, j19, oVar2.h, oVar2.i, oVar2.d);
                            if (sVar.b == 1) {
                                mVar = mVar2;
                                int i73 = mVar.a;
                                sVar2 = sVar;
                                if (i73 != -1 && (i11 = mVar.b) != -1) {
                                    oVar3 = new com.fyber.inneractive.sdk.player.exoplayer2.o(str2, str3, str4, str5, i61, i60, i62, i63, f, i64, f2, bArr, i65, cVar, i66, i67, i68, i73, i11, i71, str6, i72, j19, oVar3.h, oVar3.i, oVar3.d);
                                }
                                if (bVar != null) {
                                    oVar3 = new com.fyber.inneractive.sdk.player.exoplayer2.o(oVar3.a, oVar3.e, oVar3.f, oVar3.c, oVar3.b, oVar3.g, oVar3.j, oVar3.k, oVar3.l, oVar3.m, oVar3.n, oVar3.p, oVar3.o, oVar3.q, oVar3.r, oVar3.s, oVar3.t, oVar3.u, oVar3.v, oVar3.x, oVar3.y, oVar3.z, oVar3.w, oVar3.h, oVar3.i, bVar);
                                }
                            } else {
                                sVar2 = sVar;
                                mVar = mVar2;
                            }
                            gVarA.a(oVar3);
                            jMax = Math.max(j3, sVar2.e);
                            arrayList = arrayList2;
                            arrayList.add(oVar);
                            long j20 = vVar3.b[0];
                            j10 = j20 < j2 ? j20 : j2;
                        }
                        i23++;
                        mVar2 = mVar;
                        arrayList2 = arrayList;
                        aVar2 = aVar;
                        bVar = bVar;
                        j9 = jMax;
                        pVar = this;
                    } else {
                        aVar = aVar2;
                        bVar = bVar;
                        j3 = j9;
                        arrayList2 = arrayList2;
                        j2 = j10;
                        mVar2 = mVar2;
                        i23 = i23;
                    }
                    j10 = j2;
                    arrayList = arrayList2;
                    jMax = j3;
                    mVar = mVar2;
                    i23++;
                    mVar2 = mVar;
                    arrayList2 = arrayList;
                    aVar2 = aVar;
                    bVar = bVar;
                    j9 = jMax;
                    pVar = this;
                }
                ArrayList arrayList4 = arrayList2;
                pVar.n = j9;
                pVar.m = (o[]) arrayList4.toArray(new o[arrayList4.size()]);
                pVar.l.b();
                pVar.l.a(pVar);
                pVar.d.clear();
                pVar.e = 2;
            } else if (!pVar.d.isEmpty()) {
                ((a) pVar.d.peek()).R0.add(aVar2);
            }
        }
        if (pVar.e != 2) {
            pVar.e = 0;
            pVar.h = 0;
        }
    }

    public final void a(long j, long j2) {
        int i;
        this.d.clear();
        this.h = 0;
        this.j = 0;
        this.k = 0;
        if (j == 0) {
            this.e = 0;
            this.h = 0;
            return;
        }
        o[] oVarArr = this.m;
        if (oVarArr != null) {
            for (o oVar : oVarArr) {
                v vVar = oVar.b;
                int iA = z.a(vVar.e, j2, false);
                while (true) {
                    i = -1;
                    if (iA < 0) {
                        iA = -1;
                        break;
                    } else if ((vVar.f[iA] & 1) != 0) {
                        break;
                    } else {
                        iA--;
                    }
                }
                if (iA != -1) {
                    i = iA;
                    break;
                    break;
                }
                iA = z.a(vVar.e, j2, true, false);
                while (iA < vVar.e.length) {
                    if ((vVar.f[iA] & 1) != 0) {
                        i = iA;
                        break;
                    }
                    iA++;
                }
                oVar.d = i;
            }
        }
    }

    public final int a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar, com.fyber.inneractive.sdk.player.exoplayer2.extractor.o oVar) throws com.fyber.inneractive.sdk.player.exoplayer2.r {
        o[] oVarArr;
        int i;
        boolean z;
        boolean z2;
        while (true) {
            int i2 = this.e;
            if (i2 == 0) {
                if (this.h == 0) {
                    if (!bVar.b(this.c.a, 0, 8, true)) {
                        return -1;
                    }
                    this.h = 8;
                    this.c.e(0);
                    this.g = this.c.k();
                    this.f = this.c.b();
                }
                if (this.g == 1) {
                    bVar.b(this.c.a, 8, 8, false);
                    this.h += 8;
                    this.g = this.c.n();
                }
                int i3 = this.f;
                if (i3 != c.C && i3 != c.E && i3 != c.F && i3 != c.G && i3 != c.H && i3 != c.Q) {
                    if (i3 != c.S && i3 != c.D && i3 != c.T && i3 != c.U && i3 != c.m0 && i3 != c.n0 && i3 != c.o0 && i3 != c.R && i3 != c.p0 && i3 != c.q0 && i3 != c.r0 && i3 != c.s0 && i3 != c.t0 && i3 != c.P && i3 != c.b && i3 != c.A0) {
                        this.i = null;
                        this.e = 1;
                    } else if (this.h == 8) {
                        long j = this.g;
                        if (j <= 2147483647L) {
                            com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar = new com.fyber.inneractive.sdk.player.exoplayer2.util.n((int) j);
                            this.i = nVar;
                            System.arraycopy(this.c.a, 0, nVar.a, 0, 8);
                            this.e = 1;
                        } else {
                            throw new IllegalStateException();
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                } else {
                    long j2 = (bVar.c + this.g) - ((long) this.h);
                    this.d.add(new a(this.f, j2));
                    if (this.g == this.h) {
                        c(j2);
                    } else {
                        this.e = 0;
                        this.h = 0;
                    }
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException();
                    }
                    long j3 = Long.MAX_VALUE;
                    int i4 = -1;
                    int i5 = 0;
                    while (true) {
                        oVarArr = this.m;
                        if (i5 >= oVarArr.length) {
                            break;
                        }
                        o oVar2 = oVarArr[i5];
                        int i6 = oVar2.d;
                        v vVar = oVar2.b;
                        if (i6 != vVar.a) {
                            long j4 = vVar.b[i6];
                            if (j4 < j3) {
                                i4 = i5;
                                j3 = j4;
                            }
                        }
                        i5++;
                    }
                    if (i4 == -1) {
                        return -1;
                    }
                    o oVar3 = oVarArr[i4];
                    com.fyber.inneractive.sdk.player.exoplayer2.extractor.r rVar = oVar3.c;
                    int i7 = oVar3.d;
                    v vVar2 = oVar3.b;
                    long j5 = vVar2.b[i7];
                    int i8 = vVar2.c[i7];
                    if (oVar3.a.g == 1) {
                        j5 += 8;
                        i8 -= 8;
                    }
                    int i9 = i8;
                    long j6 = (j5 - bVar.c) + ((long) this.j);
                    if (j6 >= 0 && j6 < 262144) {
                        bVar.a((int) j6);
                        int i10 = oVar3.a.k;
                        if (i10 == 0) {
                            while (true) {
                                int i11 = this.j;
                                i = i9;
                                if (i11 >= i) {
                                    break;
                                }
                                int iA = rVar.a(bVar, i - i11, false);
                                this.j += iA;
                                this.k -= iA;
                                i9 = i;
                            }
                        } else {
                            byte[] bArr = this.b.a;
                            boolean z3 = false;
                            bArr[0] = 0;
                            bArr[1] = 0;
                            bArr[2] = 0;
                            int i12 = 4 - i10;
                            i = i9;
                            while (this.j < i) {
                                int i13 = this.k;
                                if (i13 == 0) {
                                    bVar.b(this.b.a, i12, i10, z3);
                                    this.b.e(z3 ? 1 : 0);
                                    this.k = this.b.m();
                                    this.a.e(z3 ? 1 : 0);
                                    rVar.a(4, this.a);
                                    this.j += 4;
                                    i += i12;
                                } else {
                                    int iA2 = rVar.a(bVar, i13, z3);
                                    this.j += iA2;
                                    this.k -= iA2;
                                    z3 = false;
                                }
                            }
                        }
                        v vVar3 = oVar3.b;
                        rVar.a(vVar3.e[i7], vVar3.f[i7], i, 0, null);
                        oVar3.d++;
                        this.j = 0;
                        this.k = 0;
                        return 0;
                    }
                    oVar.a = j5;
                    return 1;
                }
                long j7 = this.g;
                int i14 = this.h;
                long j8 = j7 - ((long) i14);
                long j9 = bVar.c + j8;
                com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar2 = this.i;
                if (nVar2 != null) {
                    bVar.b(nVar2.a, i14, (int) j8, false);
                    if (this.f == c.b) {
                        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar3 = this.i;
                        nVar3.e(8);
                        if (nVar3.b() != p) {
                            nVar3.e(nVar3.b + 4);
                            while (true) {
                                if (nVar3.c - nVar3.b <= 0) {
                                    z2 = false;
                                    break;
                                }
                                if (nVar3.b() == p) {
                                    z2 = true;
                                    break;
                                }
                            }
                        } else {
                            z2 = true;
                            break;
                        }
                        this.o = z2;
                    } else if (!this.d.isEmpty()) {
                        ((a) this.d.peek()).Q0.add(new b(this.f, this.i));
                    }
                } else {
                    if (j8 < 262144) {
                        bVar.a((int) j8);
                    } else {
                        oVar.a = j9;
                        z = true;
                    }
                    c(j9);
                    if (z && this.e != 2) {
                        return 1;
                    }
                }
                z = false;
                c(j9);
                if (z) {
                    continue;
                }
            }
        }
    }

    public final long a(long j) {
        int i;
        long j2 = Long.MAX_VALUE;
        for (o oVar : this.m) {
            v vVar = oVar.b;
            int iA = z.a(vVar.e, j, false);
            while (true) {
                i = -1;
                if (iA < 0) {
                    iA = -1;
                    break;
                }
                if ((vVar.f[iA] & 1) != 0) {
                    break;
                }
                iA--;
            }
            if (iA != -1) {
                i = iA;
                break;
            }
            iA = z.a(vVar.e, j, true, false);
            while (iA < vVar.e.length) {
                if ((vVar.f[iA] & 1) != 0) {
                    i = iA;
                    break;
                }
                iA++;
            }
            long j3 = vVar.b[i];
            if (j3 < j2) {
                j2 = j3;
            }
        }
        return j2;
    }
}
