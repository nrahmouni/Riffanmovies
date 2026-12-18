package com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp4;

import android.util.Pair;
import com.facebook.common.R$styleable;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class i {
    public static final int a = z.a("vide");
    public static final int b = z.a("soun");
    public static final int c = z.a("text");
    public static final int d = z.a("sbtl");
    public static final int e = z.a("subt");
    public static final int f = z.a("clcp");
    public static final int g = z.a("cenc");
    public static final int h = z.a("meta");

    public static s a(a aVar, b bVar, long j, com.fyber.inneractive.sdk.player.exoplayer2.drm.d dVar, boolean z) {
        int i;
        long jK;
        int i2;
        s sVar;
        Pair pairCreate;
        b bVarC;
        long j2;
        List list;
        int i3;
        int iRound;
        int iIntValue;
        String str;
        int i4;
        String str2;
        String str3;
        String str4;
        long j3;
        List listSingletonList;
        a aVarB = aVar.b(c.F);
        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar = aVarB.c(c.T).P0;
        nVar.e(16);
        int iB = nVar.b();
        if (iB == b) {
            i = 1;
        } else if (iB == a) {
            i = 2;
        } else if (iB == c || iB == d || iB == e || iB == f) {
            i = 3;
        } else {
            i = iB == h ? 4 : -1;
        }
        if (i == -1) {
            return null;
        }
        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar2 = aVar.c(c.P).P0;
        nVar2.e(8);
        int iB2 = (nVar2.b() >> 24) & 255;
        nVar2.e(nVar2.b + (iB2 == 0 ? 8 : 16));
        int iB3 = nVar2.b();
        nVar2.e(nVar2.b + 4);
        int i5 = nVar2.b;
        int i6 = iB2 == 0 ? 4 : 8;
        int i7 = 0;
        while (true) {
            if (i7 >= i6) {
                nVar2.e(nVar2.b + i6);
            } else {
                if (nVar2.a[i5 + i7] != -1) {
                    jK = iB2 == 0 ? nVar2.k() : nVar2.n();
                    if (jK != 0) {
                        break;
                    }
                    break;
                }
                i7++;
            }
            jK = -9223372036854775807L;
            break;
        }
        nVar2.e(nVar2.b + 16);
        int iB4 = nVar2.b();
        int iB5 = nVar2.b();
        nVar2.e(nVar2.b + 4);
        int iB6 = nVar2.b();
        int iB7 = nVar2.b();
        if (iB4 == 0 && iB5 == 65536 && iB6 == -65536 && iB7 == 0) {
            i2 = 90;
        } else if (iB4 == 0 && iB5 == -65536 && iB6 == 65536 && iB7 == 0) {
            i2 = 270;
        } else {
            i2 = (iB4 == -65536 && iB5 == 0 && iB6 == 0 && iB7 == -65536) ? 180 : 0;
        }
        long j4 = j == -9223372036854775807L ? jK : j;
        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar3 = bVar.P0;
        nVar3.e(8);
        int iB8 = nVar3.b();
        int i8 = c.b;
        nVar3.e(nVar3.b + (((iB8 >> 24) & 255) == 0 ? 8 : 16));
        long jK2 = nVar3.k();
        long jA = j4 != -9223372036854775807L ? z.a(j4, 1000000L, jK2) : -9223372036854775807L;
        a aVarB2 = aVarB.b(c.G).b(c.H);
        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar4 = aVarB.c(c.S).P0;
        nVar4.e(8);
        int iB9 = (nVar4.b() >> 24) & 255;
        nVar4.e(nVar4.b + (iB9 == 0 ? 8 : 16));
        long jK3 = nVar4.k();
        nVar4.e(nVar4.b + (iB9 == 0 ? 4 : 8));
        int iO = nVar4.o();
        Pair pairCreate2 = Pair.create(Long.valueOf(jK3), "" + ((char) (((iO >> 10) & 31) + 96)) + ((char) (((iO >> 5) & 31) + 96)) + ((char) ((iO & 31) + 96)));
        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar5 = aVarB2.c(c.U).P0;
        String str5 = (String) pairCreate2.second;
        nVar5.e(12);
        int iB10 = nVar5.b();
        f fVar = new f(iB10);
        int i9 = 0;
        while (i9 < iB10) {
            int i10 = nVar5.b;
            int iB11 = nVar5.b();
            String str6 = "childAtomSize should be positive";
            com.fyber.inneractive.sdk.player.exoplayer2.util.a.a(iB11 > 0, "childAtomSize should be positive");
            int iB12 = nVar5.b();
            int i11 = iB10;
            if (iB12 == c.c || iB12 == c.d || iB12 == c.a0 || iB12 == c.l0 || iB12 == c.e || iB12 == c.f || iB12 == c.g || iB12 == c.K0 || iB12 == c.L0) {
                pairCreate2 = pairCreate2;
                Object obj = "childAtomSize should be positive";
                i2 = i2;
                j2 = jK2;
                i = i;
                nVar5.e(i10 + 16);
                nVar5.e(nVar5.b + 16);
                int iO2 = nVar5.o();
                int iO3 = nVar5.o();
                nVar5.e(nVar5.b + 50);
                int i12 = nVar5.b;
                if (iB12 == c.a0) {
                    iB11 = iB11;
                    iB12 = a(nVar5, i10, iB11, fVar, i9);
                    nVar5.e(i12);
                } else {
                    iB11 = iB11;
                }
                float fM = 1.0f;
                int i13 = -1;
                boolean z2 = false;
                String str7 = null;
                List listSingletonList2 = null;
                byte[] bArrCopyOfRange = null;
                while (i12 - i10 < iB11) {
                    nVar5.e(i12);
                    int i14 = nVar5.b;
                    int iB13 = nVar5.b();
                    if (iB13 == 0 && nVar5.b - i10 == iB11) {
                        break;
                    }
                    com.fyber.inneractive.sdk.player.exoplayer2.util.a.a(iB13 > 0, obj);
                    int iB14 = nVar5.b();
                    if (iB14 != c.I) {
                        if (iB14 != c.J) {
                            if (iB14 == c.M0) {
                                if (str7 != null) {
                                    throw new IllegalStateException();
                                }
                                str7 = iB12 == c.K0 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                            } else if (iB14 == c.h) {
                                if (str7 != null) {
                                    throw new IllegalStateException();
                                }
                                str7 = "video/3gpp";
                            } else if (iB14 == c.K) {
                                if (str7 != null) {
                                    throw new IllegalStateException();
                                }
                                Pair pairA = a(i14, nVar5);
                                str7 = (String) pairA.first;
                                listSingletonList2 = Collections.singletonList((byte[]) pairA.second);
                            } else if (iB14 == c.j0) {
                                nVar5.e(i14 + 8);
                                fM = nVar5.m() / nVar5.m();
                                z2 = true;
                            } else if (iB14 == c.I0) {
                                int i15 = i14 + 8;
                                while (true) {
                                    if (i15 - i14 >= iB13) {
                                        bArrCopyOfRange = null;
                                        break;
                                    }
                                    nVar5.e(i15);
                                    int iB15 = nVar5.b();
                                    boolean z3 = z2;
                                    if (nVar5.b() == c.J0) {
                                        bArrCopyOfRange = Arrays.copyOfRange(nVar5.a, i15, iB15 + i15);
                                        z2 = z3;
                                    } else {
                                        i15 += iB15;
                                        z2 = z3;
                                    }
                                }
                            } else {
                                boolean z4 = z2;
                                if (iB14 == c.H0) {
                                    int iJ = nVar5.j();
                                    nVar5.e(nVar5.b + 3);
                                    if (iJ == 0) {
                                        int iJ2 = nVar5.j();
                                        if (iJ2 == 0) {
                                            i13 = 0;
                                        } else if (iJ2 == 1) {
                                            z2 = z4;
                                            i13 = 1;
                                        } else if (iJ2 == 2) {
                                            i13 = 2;
                                        } else if (iJ2 == 3) {
                                            i13 = 3;
                                        }
                                    }
                                }
                                z2 = z4;
                            }
                            break;
                        }
                        if (str7 != null) {
                            throw new IllegalStateException();
                        }
                        nVar5.e(i14 + 8);
                        com.fyber.inneractive.sdk.player.exoplayer2.video.d dVarA = com.fyber.inneractive.sdk.player.exoplayer2.video.d.a(nVar5);
                        list = dVarA.a;
                        fVar.c = dVarA.b;
                        str7 = "video/hevc";
                        i12 += iB13;
                        obj = obj;
                    } else {
                        if (str7 != null) {
                            throw new IllegalStateException();
                        }
                        nVar5.e(i14 + 8);
                        com.fyber.inneractive.sdk.player.exoplayer2.video.a aVarA = com.fyber.inneractive.sdk.player.exoplayer2.video.a.a(nVar5);
                        list = aVarA.a;
                        fVar.c = aVarA.b;
                        if (!z2) {
                            fM = aVarA.e;
                        }
                        str7 = "video/avc";
                    }
                    listSingletonList2 = list;
                    break;
                    i12 += iB13;
                    obj = obj;
                }
                if (str7 != null) {
                    fVar.b = com.fyber.inneractive.sdk.player.exoplayer2.o.a(Integer.toString(iB3), str7, -1, iO2, iO3, listSingletonList2, i2, fM, bArrCopyOfRange, i13, null, dVar);
                }
            } else if (iB12 == c.j || iB12 == c.b0 || iB12 == c.o || iB12 == c.q || iB12 == c.s || iB12 == c.v || iB12 == c.t || iB12 == c.u || iB12 == c.y0 || iB12 == c.z0 || iB12 == c.m || iB12 == c.n || iB12 == c.k || iB12 == c.O0) {
                nVar5.e(i10 + 16);
                if (z) {
                    int iO4 = nVar5.o();
                    nVar5.e(nVar5.b + 6);
                    i3 = iO4;
                } else {
                    nVar5.e(nVar5.b + 8);
                    i3 = 0;
                }
                j2 = jK2;
                if (i3 == 0 || i3 == 1) {
                    int iO5 = nVar5.o();
                    nVar5.e(nVar5.b + 6);
                    byte[] bArr = nVar5.a;
                    int i16 = nVar5.b;
                    iRound = (bArr[i16 + 1] & 255) | ((bArr[i16] & 255) << 8);
                    nVar5.b = i16 + 4;
                    if (i3 == 1) {
                        nVar5.e(i16 + 20);
                    }
                    iIntValue = iO5;
                } else if (i3 == 2) {
                    nVar5.e(nVar5.b + 16);
                    iRound = (int) Math.round(Double.longBitsToDouble(nVar5.g()));
                    iIntValue = nVar5.m();
                    nVar5.e(nVar5.b + 20);
                }
                int i17 = nVar5.b;
                if (iB12 == c.b0) {
                    iB12 = a(nVar5, i10, iB11, fVar, i9);
                    nVar5.e(i17);
                }
                int i18 = iRound;
                if (iB12 == c.o) {
                    str = "audio/ac3";
                } else if (iB12 == c.q) {
                    str = "audio/eac3";
                } else if (iB12 == c.s) {
                    str = "audio/vnd.dts";
                } else if (iB12 == c.t || iB12 == c.u) {
                    str = "audio/vnd.dts.hd";
                } else if (iB12 == c.v) {
                    str = "audio/vnd.dts.hd;profile=lbr";
                } else if (iB12 == c.y0) {
                    str = "audio/3gpp";
                } else if (iB12 == c.z0) {
                    str = "audio/amr-wb";
                } else if (iB12 == c.m || iB12 == c.n) {
                    str = "audio/raw";
                } else if (iB12 == c.k) {
                    str = "audio/mpeg";
                } else {
                    str = iB12 == c.O0 ? "audio/alac" : null;
                }
                pairCreate2 = pairCreate2;
                int iIntValue2 = i18;
                byte[] bArr2 = null;
                while (i17 - i10 < iB11) {
                    nVar5.e(i17);
                    int iB16 = nVar5.b();
                    com.fyber.inneractive.sdk.player.exoplayer2.util.a.a(iB16 > 0, str6);
                    int iB17 = nVar5.b();
                    int i19 = i2;
                    int i20 = c.K;
                    int i21 = iB11;
                    if (iB17 == i20 || (z && iB17 == c.l)) {
                        if (iB17 != i20) {
                            i4 = nVar5.b;
                            while (true) {
                                if (i4 - i17 >= iB16) {
                                    str2 = str6;
                                    i4 = -1;
                                    break;
                                }
                                nVar5.e(i4);
                                int iB18 = nVar5.b();
                                com.fyber.inneractive.sdk.player.exoplayer2.util.a.a(iB18 > 0, str6);
                                str2 = str6;
                                if (nVar5.b() == c.K) {
                                    break;
                                }
                                i4 += iB18;
                                str6 = str2;
                            }
                        } else {
                            str2 = str6;
                            i4 = i17;
                        }
                        if (i4 != -1) {
                            Pair pairA2 = a(i4, nVar5);
                            str = (String) pairA2.first;
                            bArr2 = (byte[]) pairA2.second;
                            if ("audio/mp4a-latm".equals(str)) {
                                Pair pairA3 = com.fyber.inneractive.sdk.player.exoplayer2.util.d.a(bArr2);
                                iIntValue2 = ((Integer) pairA3.first).intValue();
                                iIntValue = ((Integer) pairA3.second).intValue();
                            }
                        }
                    } else {
                        if (iB17 == c.p) {
                            nVar5.e(i17 + 8);
                            String string = Integer.toString(iB3);
                            int i22 = com.fyber.inneractive.sdk.player.exoplayer2.audio.a.b[(nVar5.j() & 192) >> 6];
                            int iJ3 = nVar5.j();
                            int i23 = com.fyber.inneractive.sdk.player.exoplayer2.audio.a.d[(iJ3 & 56) >> 3];
                            if ((iJ3 & 4) != 0) {
                                i23++;
                            }
                            fVar.b = com.fyber.inneractive.sdk.player.exoplayer2.o.a(string, "audio/ac3", -1, -1, i23, i22, null, dVar, str5);
                        } else if (iB17 == c.r) {
                            nVar5.e(i17 + 8);
                            String string2 = Integer.toString(iB3);
                            nVar5.e(nVar5.b + 2);
                            int i24 = com.fyber.inneractive.sdk.player.exoplayer2.audio.a.b[(nVar5.j() & 192) >> 6];
                            int iJ4 = nVar5.j();
                            int i25 = com.fyber.inneractive.sdk.player.exoplayer2.audio.a.d[(iJ4 & 14) >> 1];
                            if ((iJ4 & 1) != 0) {
                                i25++;
                            }
                            fVar.b = com.fyber.inneractive.sdk.player.exoplayer2.o.a(string2, "audio/eac3", -1, -1, i25, i24, null, dVar, str5);
                        } else if (iB17 == c.w) {
                            fVar.b = com.fyber.inneractive.sdk.player.exoplayer2.o.a(Integer.toString(iB3), str, -1, -1, iIntValue, iIntValue2, null, dVar, str5);
                        } else if (iB17 == c.O0) {
                            byte[] bArr3 = new byte[iB16];
                            nVar5.e(i17);
                            nVar5.a(bArr3, 0, iB16);
                            bArr2 = bArr3;
                            str2 = str6;
                        }
                        str2 = str6;
                    }
                    i17 += iB16;
                    str6 = str2;
                    i2 = i19;
                    iB11 = i21;
                }
                i2 = i2;
                int i26 = iB11;
                if (fVar.b == null && str != null) {
                    fVar.b = com.fyber.inneractive.sdk.player.exoplayer2.o.a(Integer.toString(iB3), str, -1, -1, iIntValue, iIntValue2, "audio/raw".equals(str) ? 2 : -1, -1, -1, bArr2 == null ? null : Collections.singletonList(bArr2), dVar, 0, str5, null);
                }
                iB11 = i26;
            } else {
                int i27 = c.k0;
                if (iB12 == i27 || iB12 == c.u0 || iB12 == c.v0 || iB12 == c.w0 || iB12 == c.x0) {
                    nVar5.e(i10 + 16);
                    if (iB12 == i27) {
                        j3 = Long.MAX_VALUE;
                        listSingletonList = null;
                        str4 = "application/ttml+xml";
                    } else if (iB12 == c.u0) {
                        int i28 = iB11 - 16;
                        byte[] bArr4 = new byte[i28];
                        nVar5.a(bArr4, 0, i28);
                        listSingletonList = Collections.singletonList(bArr4);
                        j3 = Long.MAX_VALUE;
                        str4 = "application/x-quicktime-tx3g";
                    } else {
                        if (iB12 == c.v0) {
                            str3 = "application/x-mp4-vtt";
                        } else if (iB12 == c.w0) {
                            str4 = "application/ttml+xml";
                            j3 = 0;
                            listSingletonList = null;
                        } else {
                            if (iB12 != c.x0) {
                                throw new IllegalStateException();
                            }
                            fVar.d = 1;
                            str3 = "application/x-mp4-cea-608";
                        }
                        j3 = Long.MAX_VALUE;
                        listSingletonList = null;
                        str4 = str3;
                    }
                    fVar.b = com.fyber.inneractive.sdk.player.exoplayer2.o.a(Integer.toString(iB3), str4, 0, str5, -1, dVar, j3, listSingletonList);
                } else if (iB12 == c.N0) {
                    fVar.b = com.fyber.inneractive.sdk.player.exoplayer2.o.a(Integer.toString(iB3), "application/x-camera-motion", dVar);
                }
                j2 = jK2;
            }
            nVar5.e(i10 + iB11);
            i9++;
            iB10 = i11;
            jK2 = j2;
            i = i;
            pairCreate2 = pairCreate2;
            i2 = i2;
        }
        Pair pair = pairCreate2;
        long j5 = jK2;
        int i29 = i;
        a aVarB3 = aVar.b(c.Q);
        if (aVarB3 == null || (bVarC = aVarB3.c(c.R)) == null) {
            sVar = null;
            pairCreate = Pair.create(null, null);
        } else {
            com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar6 = bVarC.P0;
            nVar6.e(8);
            int iB19 = (nVar6.b() >> 24) & 255;
            int iM = nVar6.m();
            long[] jArr = new long[iM];
            long[] jArr2 = new long[iM];
            for (int i30 = 0; i30 < iM; i30++) {
                jArr[i30] = iB19 == 1 ? nVar6.n() : nVar6.k();
                jArr2[i30] = iB19 == 1 ? nVar6.g() : nVar6.b();
                byte[] bArr5 = nVar6.a;
                int i31 = nVar6.b;
                int i32 = (bArr5[i31] & 255) << 8;
                nVar6.b = i31 + 2;
                if (((short) ((bArr5[i31 + 1] & 255) | i32)) != 1) {
                    throw new IllegalArgumentException("Unsupported media rate.");
                }
                nVar6.e(i31 + 4);
            }
            pairCreate = Pair.create(jArr, jArr2);
            sVar = null;
        }
        return fVar.b == null ? sVar : new s(iB3, i29, ((Long) pair.first).longValue(), j5, jA, fVar.b, fVar.d, fVar.a, fVar.c, (long[]) pairCreate.first, (long[]) pairCreate.second);
    }

    public static int a(com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar, int i, int i2, f fVar, int i3) {
        int i4 = nVar.b;
        while (true) {
            if (i4 - i >= i2) {
                return 0;
            }
            nVar.e(i4);
            int iB = nVar.b();
            com.fyber.inneractive.sdk.player.exoplayer2.util.a.a(iB > 0, "childAtomSize should be positive");
            if (nVar.b() == c.W) {
                int i5 = i4 + 8;
                Pair pairCreate = null;
                boolean z = false;
                Integer numValueOf = null;
                t tVar = null;
                while (i5 - i4 < iB) {
                    nVar.e(i5);
                    int iB2 = nVar.b();
                    int iB3 = nVar.b();
                    if (iB3 == c.c0) {
                        numValueOf = Integer.valueOf(nVar.b());
                    } else if (iB3 == c.X) {
                        nVar.e(nVar.b + 4);
                        z = nVar.b() == g;
                    } else if (iB3 == c.Y) {
                        int i6 = i5 + 8;
                        while (true) {
                            if (i6 - i5 >= iB2) {
                                tVar = null;
                                break;
                            }
                            nVar.e(i6);
                            int iB4 = nVar.b();
                            if (nVar.b() == c.Z) {
                                nVar.e(nVar.b + 6);
                                nVar.j();
                                int iJ = nVar.j();
                                byte[] bArr = new byte[16];
                                nVar.a(bArr, 0, 16);
                                tVar = new t(iJ, bArr);
                                break;
                            }
                            i6 += iB4;
                        }
                    }
                    i5 += iB2;
                }
                if (z) {
                    com.fyber.inneractive.sdk.player.exoplayer2.util.a.a(numValueOf != null, "frma atom is mandatory");
                    com.fyber.inneractive.sdk.player.exoplayer2.util.a.a(tVar != null, "schi->tenc atom is mandatory");
                    pairCreate = Pair.create(numValueOf, tVar);
                }
                if (pairCreate != null) {
                    fVar.a[i3] = (t) pairCreate.second;
                    return ((Integer) pairCreate.first).intValue();
                }
            }
            i4 += iB;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008a */
    public static Pair a(int i, com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar) {
        nVar.e(i + 12);
        nVar.e(nVar.b + 1);
        a(nVar);
        nVar.e(nVar.b + 2);
        int iJ = nVar.j();
        if ((iJ & 128) != 0) {
            nVar.e(nVar.b + 2);
        }
        if ((iJ & 64) != 0) {
            nVar.e(nVar.b + nVar.o());
        }
        if ((iJ & 32) != 0) {
            nVar.e(nVar.b + 2);
        }
        nVar.e(nVar.b + 1);
        a(nVar);
        int iJ2 = nVar.j();
        String str = null;
        if (iJ2 == 32) {
            str = "video/mp4v-es";
        } else if (iJ2 == 33) {
            str = "video/avc";
        } else if (iJ2 == 35) {
            str = "video/hevc";
        } else if (iJ2 == 64) {
            str = "audio/mp4a-latm";
        } else {
            if (iJ2 == 107) {
                return Pair.create("audio/mpeg", null);
            }
            if (iJ2 == 165) {
                str = "audio/ac3";
            } else if (iJ2 != 166) {
                switch (iJ2) {
                    case R$styleable.AppCompatTheme_textAppearanceLargePopupMenu /* 102 */:
                    case R$styleable.AppCompatTheme_textAppearanceListItem /* 103 */:
                    case R$styleable.AppCompatTheme_textAppearanceListItemSecondary /* 104 */:
                        str = "audio/mp4a-latm";
                        break;
                    default:
                        switch (iJ2) {
                            case 169:
                            case 172:
                                return Pair.create("audio/vnd.dts", null);
                            case 170:
                            case 171:
                                return Pair.create("audio/vnd.dts.hd", null);
                        }
                }
            } else {
                str = "audio/eac3";
            }
        }
        nVar.e(nVar.b + 12);
        nVar.e(nVar.b + 1);
        int iA = a(nVar);
        byte[] bArr = new byte[iA];
        nVar.a(bArr, 0, iA);
        return Pair.create(str, bArr);
    }

    public static int a(com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar) {
        int iJ = nVar.j();
        int i = iJ & 127;
        while ((iJ & 128) == 128) {
            iJ = nVar.j();
            i = (i << 7) | (iJ & 127);
        }
        return i;
    }
}
