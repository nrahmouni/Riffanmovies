package sg.bigo.ads.core.e.a;

import android.annotation.SuppressLint;
import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.api.core.r;
import sg.bigo.ads.common.k;
import sg.bigo.ads.common.utils.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class c {
    private static boolean f;
    private static final c g = new c();
    public r c;
    public k d;
    public Context e;
    public final Set<e> a = p.a(50);
    public final AtomicBoolean b = new AtomicBoolean(false);
    private final Runnable h = new Runnable() { // from class: sg.bigo.ads.core.e.a.c.2
        /* JADX WARN: Code duplicated, block: B:107:0x02ad */
        /* JADX WARN: Code duplicated, block: B:109:0x02a1 */
        /* JADX WARN: Code duplicated, block: B:22:0x00b5 */
        /* JADX WARN: Code duplicated, block: B:24:0x00ba */
        /* JADX WARN: Code duplicated, block: B:25:0x00bd */
        /* JADX WARN: Code duplicated, block: B:27:0x00c5 */
        /* JADX WARN: Code duplicated, block: B:28:0x00d6 */
        /* JADX WARN: Code duplicated, block: B:31:0x00ec */
        /* JADX WARN: Code duplicated, block: B:33:0x00fa */
        /* JADX WARN: Code duplicated, block: B:34:0x00fd */
        /* JADX WARN: Code duplicated, block: B:42:0x013a */
        /* JADX WARN: Code duplicated, block: B:44:0x013f */
        /* JADX WARN: Code duplicated, block: B:45:0x0144 */
        /* JADX WARN: Code duplicated, block: B:47:0x014c */
        /* JADX WARN: Code duplicated, block: B:48:0x015d */
        /* JADX WARN: Code duplicated, block: B:51:0x0173 */
        /* JADX WARN: Code duplicated, block: B:53:0x0183 */
        /* JADX WARN: Code duplicated, block: B:54:0x018a */
        /* JADX WARN: Code duplicated, block: B:56:0x019c */
        /* JADX WARN: Code duplicated, block: B:62:0x01c8 */
        /* JADX WARN: Code duplicated, block: B:64:0x01cf */
        /* JADX WARN: Code duplicated, block: B:66:0x01d7 */
        /* JADX WARN: Code duplicated, block: B:67:0x01e8 */
        /* JADX WARN: Code duplicated, block: B:70:0x01fe */
        /* JADX WARN: Code duplicated, block: B:72:0x020c */
        /* JADX WARN: Code duplicated, block: B:73:0x0215 */
        /* JADX WARN: Code duplicated, block: B:75:0x0227 */
        /* JADX WARN: Code duplicated, block: B:81:0x025f */
        /* JADX WARN: Code duplicated, block: B:88:0x027f */
        /* JADX WARN: Code duplicated, block: B:90:0x0282 */
        /* JADX WARN: Code duplicated, block: B:92:0x02a6 */
        /* JADX WARN: Instruction removed from duplicated block: B:27:0x00c5, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:47:0x014c, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:66:0x01d7, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:90:0x0282, please report this as an issue */
        @Override // java.lang.Runnable
        @SuppressLint({"ConcurrentModification", "IteratorRemove"})
        public final void run() {
            int i;
            int i2;
            int i3;
            int i4;
            int size;
            String str;
            int size2;
            int iB;
            int i5;
            String str2;
            int size3;
            int i6;
            int iC;
            int i7;
            String str3;
            int size4;
            int i8;
            String str4;
            int i9;
            boolean z;
            int iD = 0;
            int i10 = 3;
            sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "mRetryTrackerRunnable. maybe trackInfoNum=" + c.this.a.size());
            Iterator it = c.this.a.iterator();
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = iD;
                    i2 = i10;
                    break;
                }
                e eVar = (e) it.next();
                Context context = c.this.e;
                if (eVar.s == null) {
                    sg.bigo.ads.common.t.a.b("TrackerInfo", "retryThirdTrackImpl mThirdImpressionTrack is error.");
                } else {
                    if (eVar.a(eVar.i)) {
                        size = eVar.s.size();
                        sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryThirdTrackImpl implTrackNum = ".concat(String.valueOf(size)));
                        if (size != 0) {
                            if (eVar.q.a(eVar.j, System.currentTimeMillis())) {
                                eVar.j = System.currentTimeMillis();
                                eVar.i++;
                                sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryThirdTrackImpl mTrytimes = " + eVar.i);
                                eVar.a(context);
                            } else {
                                str = "retryThirdTrackImpl interval limit";
                            }
                        }
                        if (eVar.f54t == null) {
                            str2 = "retryThirdTrackClick not perform trackThirdClick";
                        } else if (eVar.a(eVar.k)) {
                            size2 = eVar.f54t.size();
                            sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryThirdTrackClick clickTrackNum = ".concat(String.valueOf(size2)));
                            if (size2 != 0) {
                                iB = iD;
                            } else if (eVar.q.a(eVar.f52l, System.currentTimeMillis())) {
                                eVar.f52l = System.currentTimeMillis();
                                eVar.k++;
                                iB = eVar.b(context);
                                if (iB == 0 && (i5 = eVar.k) > 0) {
                                    eVar.k = i5 - 1;
                                }
                                sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryThirdTrackClick Real clickTrackNum = ".concat(String.valueOf(iB)));
                                sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryThirdTrackClick mTrytimes = " + eVar.k);
                            } else {
                                str2 = "retryThirdTrackClick interval limit";
                            }
                            if (eVar.u == null) {
                                str3 = "retryBiddingNUrl not perform.";
                            } else {
                                if (eVar.a(eVar.m)) {
                                    size3 = eVar.u.size();
                                    sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryBiddingNUrl trackNum = ".concat(String.valueOf(size3)));
                                    if (size3 == 0) {
                                        iC = iD;
                                        i6 = size;
                                    } else {
                                        i6 = size;
                                        if (eVar.q.a(eVar.n, System.currentTimeMillis())) {
                                            eVar.n = System.currentTimeMillis();
                                            eVar.m++;
                                            iC = eVar.c(context);
                                            if (iC == 0 && (i7 = eVar.m) > 0) {
                                                eVar.m = i7 - 1;
                                            }
                                            sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryBiddingNUrl Real trackNum = ".concat(String.valueOf(iC)));
                                            sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryBiddingNUrl mTrytimes = " + eVar.m);
                                        } else {
                                            sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryBiddingNUrl interval limit");
                                            iC = iD;
                                        }
                                    }
                                } else {
                                    str3 = "retryBiddingNUrl times limit. mTrytimes = " + eVar.m;
                                }
                                if (eVar.v == null) {
                                    str4 = "retryBiddingLUrl not perform.";
                                } else {
                                    if (eVar.a(eVar.o)) {
                                        size4 = eVar.v.size();
                                        sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryBiddingLUrl trackNum = ".concat(String.valueOf(size4)));
                                        if (size4 != 0) {
                                            if (eVar.q.a(eVar.f53p, System.currentTimeMillis())) {
                                                eVar.f53p = System.currentTimeMillis();
                                                eVar.o++;
                                                iD = eVar.d(context);
                                                if (iD == 0 && (i8 = eVar.o) > 0) {
                                                    eVar.o = i8 - 1;
                                                }
                                                sg.bigo.ads.common.t.a.a(0, 3, "TrackerInfo", "retryBiddingLUrl Real trackNum = ".concat(String.valueOf(iD)));
                                                sg.bigo.ads.common.t.a.a(0, 3, "TrackerInfo", "retryBiddingLUrl mTrytimes = " + eVar.o);
                                            } else {
                                                sg.bigo.ads.common.t.a.a(0, 3, "TrackerInfo", "retryBiddingLUrl interval limit");
                                                iD = 0;
                                            }
                                        }
                                    } else {
                                        str4 = "retryBiddingLUrl times limit. mTrytimes = " + eVar.o;
                                    }
                                    i9 = iD + i6 + iB + iC;
                                    if (!eVar.a(eVar.s, eVar.i) && eVar.a(eVar.f54t, eVar.k) && eVar.a(eVar.u, eVar.m) && eVar.a(eVar.v, eVar.o)) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        i2 = 3;
                                        i = 0;
                                        sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "allThirdTrackDone trackInfo=" + eVar.toString());
                                        f fVar = f.a.a;
                                        f.b(eVar);
                                        it.remove();
                                    } else {
                                        i2 = 3;
                                        i = 0;
                                        i12 += i9;
                                        if (i12 > 20) {
                                            sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "track num exceeded the limit. trackNum=".concat(String.valueOf(i12)));
                                            i11 = i9;
                                            break;
                                        }
                                    }
                                    i11 = i9;
                                    i10 = i2;
                                    iD = i;
                                }
                                sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", str4);
                                i9 = iD + i6 + iB + iC;
                                if (!eVar.a(eVar.s, eVar.i)) {
                                    z = false;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    i2 = 3;
                                    i = 0;
                                    sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "allThirdTrackDone trackInfo=" + eVar.toString());
                                    f fVar2 = f.a.a;
                                    f.b(eVar);
                                    it.remove();
                                } else {
                                    i2 = 3;
                                    i = 0;
                                    i12 += i9;
                                    if (i12 > 20) {
                                        sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "track num exceeded the limit. trackNum=".concat(String.valueOf(i12)));
                                        i11 = i9;
                                        break;
                                    }
                                }
                                i11 = i9;
                                i10 = i2;
                                iD = i;
                            }
                            sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", str3);
                            iC = iD;
                            i6 = size;
                            if (eVar.v == null) {
                                str4 = "retryBiddingLUrl not perform.";
                            } else {
                                if (eVar.a(eVar.o)) {
                                    str4 = "retryBiddingLUrl times limit. mTrytimes = " + eVar.o;
                                } else {
                                    size4 = eVar.v.size();
                                    sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryBiddingLUrl trackNum = ".concat(String.valueOf(size4)));
                                    if (size4 != 0) {
                                        if (eVar.q.a(eVar.f53p, System.currentTimeMillis())) {
                                            sg.bigo.ads.common.t.a.a(0, 3, "TrackerInfo", "retryBiddingLUrl interval limit");
                                            iD = 0;
                                        } else {
                                            eVar.f53p = System.currentTimeMillis();
                                            eVar.o++;
                                            iD = eVar.d(context);
                                            if (iD == 0) {
                                                eVar.o = i8 - 1;
                                            }
                                            sg.bigo.ads.common.t.a.a(0, 3, "TrackerInfo", "retryBiddingLUrl Real trackNum = ".concat(String.valueOf(iD)));
                                            sg.bigo.ads.common.t.a.a(0, 3, "TrackerInfo", "retryBiddingLUrl mTrytimes = " + eVar.o);
                                        }
                                    }
                                }
                                i9 = iD + i6 + iB + iC;
                                if (!eVar.a(eVar.s, eVar.i)) {
                                    z = false;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    i2 = 3;
                                    i = 0;
                                    sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "allThirdTrackDone trackInfo=" + eVar.toString());
                                    f fVar3 = f.a.a;
                                    f.b(eVar);
                                    it.remove();
                                } else {
                                    i2 = 3;
                                    i = 0;
                                    i12 += i9;
                                    if (i12 > 20) {
                                        sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "track num exceeded the limit. trackNum=".concat(String.valueOf(i12)));
                                        i11 = i9;
                                        break;
                                    }
                                }
                                i11 = i9;
                                i10 = i2;
                                iD = i;
                            }
                            sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", str4);
                            i9 = iD + i6 + iB + iC;
                            if (!eVar.a(eVar.s, eVar.i)) {
                                z = false;
                            } else {
                                z = false;
                            }
                            if (z) {
                                i2 = 3;
                                i = 0;
                                sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "allThirdTrackDone trackInfo=" + eVar.toString());
                                f fVar4 = f.a.a;
                                f.b(eVar);
                                it.remove();
                            } else {
                                i2 = 3;
                                i = 0;
                                i12 += i9;
                                if (i12 > 20) {
                                    sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "track num exceeded the limit. trackNum=".concat(String.valueOf(i12)));
                                    i11 = i9;
                                    break;
                                }
                            }
                            i11 = i9;
                            i10 = i2;
                            iD = i;
                        } else {
                            str2 = "retryThirdTrackClick times limit. mTrytimes = " + eVar.k;
                        }
                        sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", str2);
                        iB = iD;
                        if (eVar.u == null) {
                            str3 = "retryBiddingNUrl not perform.";
                        } else {
                            if (eVar.a(eVar.m)) {
                                str3 = "retryBiddingNUrl times limit. mTrytimes = " + eVar.m;
                            } else {
                                size3 = eVar.u.size();
                                sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryBiddingNUrl trackNum = ".concat(String.valueOf(size3)));
                                if (size3 == 0) {
                                    iC = iD;
                                    i6 = size;
                                } else {
                                    i6 = size;
                                    if (eVar.q.a(eVar.n, System.currentTimeMillis())) {
                                        sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryBiddingNUrl interval limit");
                                        iC = iD;
                                    } else {
                                        eVar.n = System.currentTimeMillis();
                                        eVar.m++;
                                        iC = eVar.c(context);
                                        if (iC == 0) {
                                            eVar.m = i7 - 1;
                                        }
                                        sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryBiddingNUrl Real trackNum = ".concat(String.valueOf(iC)));
                                        sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryBiddingNUrl mTrytimes = " + eVar.m);
                                    }
                                }
                            }
                            if (eVar.v == null) {
                                str4 = "retryBiddingLUrl not perform.";
                            } else {
                                if (eVar.a(eVar.o)) {
                                    str4 = "retryBiddingLUrl times limit. mTrytimes = " + eVar.o;
                                } else {
                                    size4 = eVar.v.size();
                                    sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryBiddingLUrl trackNum = ".concat(String.valueOf(size4)));
                                    if (size4 != 0) {
                                        if (eVar.q.a(eVar.f53p, System.currentTimeMillis())) {
                                            sg.bigo.ads.common.t.a.a(0, 3, "TrackerInfo", "retryBiddingLUrl interval limit");
                                            iD = 0;
                                        } else {
                                            eVar.f53p = System.currentTimeMillis();
                                            eVar.o++;
                                            iD = eVar.d(context);
                                            if (iD == 0) {
                                                eVar.o = i8 - 1;
                                            }
                                            sg.bigo.ads.common.t.a.a(0, 3, "TrackerInfo", "retryBiddingLUrl Real trackNum = ".concat(String.valueOf(iD)));
                                            sg.bigo.ads.common.t.a.a(0, 3, "TrackerInfo", "retryBiddingLUrl mTrytimes = " + eVar.o);
                                        }
                                    }
                                }
                                i9 = iD + i6 + iB + iC;
                                if (!eVar.a(eVar.s, eVar.i)) {
                                    z = false;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    i2 = 3;
                                    i = 0;
                                    sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "allThirdTrackDone trackInfo=" + eVar.toString());
                                    f fVar5 = f.a.a;
                                    f.b(eVar);
                                    it.remove();
                                } else {
                                    i2 = 3;
                                    i = 0;
                                    i12 += i9;
                                    if (i12 > 20) {
                                        sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "track num exceeded the limit. trackNum=".concat(String.valueOf(i12)));
                                        i11 = i9;
                                        break;
                                    }
                                }
                                i11 = i9;
                                i10 = i2;
                                iD = i;
                            }
                            sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", str4);
                            i9 = iD + i6 + iB + iC;
                            if (!eVar.a(eVar.s, eVar.i)) {
                                z = false;
                            } else {
                                z = false;
                            }
                            if (z) {
                                i2 = 3;
                                i = 0;
                                sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "allThirdTrackDone trackInfo=" + eVar.toString());
                                f fVar6 = f.a.a;
                                f.b(eVar);
                                it.remove();
                            } else {
                                i2 = 3;
                                i = 0;
                                i12 += i9;
                                if (i12 > 20) {
                                    sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "track num exceeded the limit. trackNum=".concat(String.valueOf(i12)));
                                    i11 = i9;
                                    break;
                                }
                            }
                            i11 = i9;
                            i10 = i2;
                            iD = i;
                        }
                        sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", str3);
                        iC = iD;
                        i6 = size;
                        if (eVar.v == null) {
                            str4 = "retryBiddingLUrl not perform.";
                        } else {
                            if (eVar.a(eVar.o)) {
                                str4 = "retryBiddingLUrl times limit. mTrytimes = " + eVar.o;
                            } else {
                                size4 = eVar.v.size();
                                sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryBiddingLUrl trackNum = ".concat(String.valueOf(size4)));
                                if (size4 != 0) {
                                    if (eVar.q.a(eVar.f53p, System.currentTimeMillis())) {
                                        sg.bigo.ads.common.t.a.a(0, 3, "TrackerInfo", "retryBiddingLUrl interval limit");
                                        iD = 0;
                                    } else {
                                        eVar.f53p = System.currentTimeMillis();
                                        eVar.o++;
                                        iD = eVar.d(context);
                                        if (iD == 0) {
                                            eVar.o = i8 - 1;
                                        }
                                        sg.bigo.ads.common.t.a.a(0, 3, "TrackerInfo", "retryBiddingLUrl Real trackNum = ".concat(String.valueOf(iD)));
                                        sg.bigo.ads.common.t.a.a(0, 3, "TrackerInfo", "retryBiddingLUrl mTrytimes = " + eVar.o);
                                    }
                                }
                            }
                            i9 = iD + i6 + iB + iC;
                            if (!eVar.a(eVar.s, eVar.i)) {
                                z = false;
                            } else {
                                z = false;
                            }
                            if (z) {
                                i2 = 3;
                                i = 0;
                                sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "allThirdTrackDone trackInfo=" + eVar.toString());
                                f fVar7 = f.a.a;
                                f.b(eVar);
                                it.remove();
                            } else {
                                i2 = 3;
                                i = 0;
                                i12 += i9;
                                if (i12 > 20) {
                                    sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "track num exceeded the limit. trackNum=".concat(String.valueOf(i12)));
                                    i11 = i9;
                                    break;
                                }
                            }
                            i11 = i9;
                            i10 = i2;
                            iD = i;
                        }
                        sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", str4);
                        i9 = iD + i6 + iB + iC;
                        if (!eVar.a(eVar.s, eVar.i)) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (z) {
                            i2 = 3;
                            i = 0;
                            sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "allThirdTrackDone trackInfo=" + eVar.toString());
                            f fVar8 = f.a.a;
                            f.b(eVar);
                            it.remove();
                        } else {
                            i2 = 3;
                            i = 0;
                            i12 += i9;
                            if (i12 > 20) {
                                sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "track num exceeded the limit. trackNum=".concat(String.valueOf(i12)));
                                i11 = i9;
                                break;
                            }
                        }
                        i11 = i9;
                        i10 = i2;
                        iD = i;
                    } else {
                        str = "retryThirdTrackImpl times limit. mTrytimes = " + eVar.i;
                    }
                    sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", str);
                }
                size = iD;
                if (eVar.f54t == null) {
                    str2 = "retryThirdTrackClick not perform trackThirdClick";
                } else if (eVar.a(eVar.k)) {
                    str2 = "retryThirdTrackClick times limit. mTrytimes = " + eVar.k;
                } else {
                    size2 = eVar.f54t.size();
                    sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryThirdTrackClick clickTrackNum = ".concat(String.valueOf(size2)));
                    if (size2 != 0) {
                        iB = iD;
                    } else if (eVar.q.a(eVar.f52l, System.currentTimeMillis())) {
                        str2 = "retryThirdTrackClick interval limit";
                    } else {
                        eVar.f52l = System.currentTimeMillis();
                        eVar.k++;
                        iB = eVar.b(context);
                        if (iB == 0) {
                            eVar.k = i5 - 1;
                        }
                        sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryThirdTrackClick Real clickTrackNum = ".concat(String.valueOf(iB)));
                        sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryThirdTrackClick mTrytimes = " + eVar.k);
                    }
                    if (eVar.u == null) {
                        str3 = "retryBiddingNUrl not perform.";
                    } else {
                        if (eVar.a(eVar.m)) {
                            str3 = "retryBiddingNUrl times limit. mTrytimes = " + eVar.m;
                        } else {
                            size3 = eVar.u.size();
                            sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryBiddingNUrl trackNum = ".concat(String.valueOf(size3)));
                            if (size3 == 0) {
                                iC = iD;
                                i6 = size;
                            } else {
                                i6 = size;
                                if (eVar.q.a(eVar.n, System.currentTimeMillis())) {
                                    sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryBiddingNUrl interval limit");
                                    iC = iD;
                                } else {
                                    eVar.n = System.currentTimeMillis();
                                    eVar.m++;
                                    iC = eVar.c(context);
                                    if (iC == 0) {
                                        eVar.m = i7 - 1;
                                    }
                                    sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryBiddingNUrl Real trackNum = ".concat(String.valueOf(iC)));
                                    sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryBiddingNUrl mTrytimes = " + eVar.m);
                                }
                            }
                        }
                        if (eVar.v == null) {
                            str4 = "retryBiddingLUrl not perform.";
                        } else {
                            if (eVar.a(eVar.o)) {
                                str4 = "retryBiddingLUrl times limit. mTrytimes = " + eVar.o;
                            } else {
                                size4 = eVar.v.size();
                                sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryBiddingLUrl trackNum = ".concat(String.valueOf(size4)));
                                if (size4 != 0) {
                                    if (eVar.q.a(eVar.f53p, System.currentTimeMillis())) {
                                        sg.bigo.ads.common.t.a.a(0, 3, "TrackerInfo", "retryBiddingLUrl interval limit");
                                        iD = 0;
                                    } else {
                                        eVar.f53p = System.currentTimeMillis();
                                        eVar.o++;
                                        iD = eVar.d(context);
                                        if (iD == 0) {
                                            eVar.o = i8 - 1;
                                        }
                                        sg.bigo.ads.common.t.a.a(0, 3, "TrackerInfo", "retryBiddingLUrl Real trackNum = ".concat(String.valueOf(iD)));
                                        sg.bigo.ads.common.t.a.a(0, 3, "TrackerInfo", "retryBiddingLUrl mTrytimes = " + eVar.o);
                                    }
                                }
                            }
                            i9 = iD + i6 + iB + iC;
                            if (!eVar.a(eVar.s, eVar.i)) {
                                z = false;
                            } else {
                                z = false;
                            }
                            if (z) {
                                i2 = 3;
                                i = 0;
                                sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "allThirdTrackDone trackInfo=" + eVar.toString());
                                f fVar9 = f.a.a;
                                f.b(eVar);
                                it.remove();
                            } else {
                                i2 = 3;
                                i = 0;
                                i12 += i9;
                                if (i12 > 20) {
                                    sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "track num exceeded the limit. trackNum=".concat(String.valueOf(i12)));
                                    i11 = i9;
                                    break;
                                }
                            }
                            i11 = i9;
                            i10 = i2;
                            iD = i;
                        }
                        sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", str4);
                        i9 = iD + i6 + iB + iC;
                        if (!eVar.a(eVar.s, eVar.i)) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (z) {
                            i2 = 3;
                            i = 0;
                            sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "allThirdTrackDone trackInfo=" + eVar.toString());
                            f fVar10 = f.a.a;
                            f.b(eVar);
                            it.remove();
                        } else {
                            i2 = 3;
                            i = 0;
                            i12 += i9;
                            if (i12 > 20) {
                                sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "track num exceeded the limit. trackNum=".concat(String.valueOf(i12)));
                                i11 = i9;
                                break;
                            }
                        }
                        i11 = i9;
                        i10 = i2;
                        iD = i;
                    }
                    sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", str3);
                    iC = iD;
                    i6 = size;
                    if (eVar.v == null) {
                        str4 = "retryBiddingLUrl not perform.";
                    } else {
                        if (eVar.a(eVar.o)) {
                            str4 = "retryBiddingLUrl times limit. mTrytimes = " + eVar.o;
                        } else {
                            size4 = eVar.v.size();
                            sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryBiddingLUrl trackNum = ".concat(String.valueOf(size4)));
                            if (size4 != 0) {
                                if (eVar.q.a(eVar.f53p, System.currentTimeMillis())) {
                                    sg.bigo.ads.common.t.a.a(0, 3, "TrackerInfo", "retryBiddingLUrl interval limit");
                                    iD = 0;
                                } else {
                                    eVar.f53p = System.currentTimeMillis();
                                    eVar.o++;
                                    iD = eVar.d(context);
                                    if (iD == 0) {
                                        eVar.o = i8 - 1;
                                    }
                                    sg.bigo.ads.common.t.a.a(0, 3, "TrackerInfo", "retryBiddingLUrl Real trackNum = ".concat(String.valueOf(iD)));
                                    sg.bigo.ads.common.t.a.a(0, 3, "TrackerInfo", "retryBiddingLUrl mTrytimes = " + eVar.o);
                                }
                            }
                        }
                        i9 = iD + i6 + iB + iC;
                        if (!eVar.a(eVar.s, eVar.i)) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (z) {
                            i2 = 3;
                            i = 0;
                            sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "allThirdTrackDone trackInfo=" + eVar.toString());
                            f fVar11 = f.a.a;
                            f.b(eVar);
                            it.remove();
                        } else {
                            i2 = 3;
                            i = 0;
                            i12 += i9;
                            if (i12 > 20) {
                                sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "track num exceeded the limit. trackNum=".concat(String.valueOf(i12)));
                                i11 = i9;
                                break;
                            }
                        }
                        i11 = i9;
                        i10 = i2;
                        iD = i;
                    }
                    sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", str4);
                    i9 = iD + i6 + iB + iC;
                    if (!eVar.a(eVar.s, eVar.i)) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i2 = 3;
                        i = 0;
                        sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "allThirdTrackDone trackInfo=" + eVar.toString());
                        f fVar12 = f.a.a;
                        f.b(eVar);
                        it.remove();
                    } else {
                        i2 = 3;
                        i = 0;
                        i12 += i9;
                        if (i12 > 20) {
                            sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "track num exceeded the limit. trackNum=".concat(String.valueOf(i12)));
                            i11 = i9;
                            break;
                        }
                    }
                    i11 = i9;
                    i10 = i2;
                    iD = i;
                }
                sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", str2);
                iB = iD;
                if (eVar.u == null) {
                    str3 = "retryBiddingNUrl not perform.";
                } else {
                    if (eVar.a(eVar.m)) {
                        str3 = "retryBiddingNUrl times limit. mTrytimes = " + eVar.m;
                    } else {
                        size3 = eVar.u.size();
                        sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryBiddingNUrl trackNum = ".concat(String.valueOf(size3)));
                        if (size3 == 0) {
                            iC = iD;
                            i6 = size;
                        } else {
                            i6 = size;
                            if (eVar.q.a(eVar.n, System.currentTimeMillis())) {
                                sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryBiddingNUrl interval limit");
                                iC = iD;
                            } else {
                                eVar.n = System.currentTimeMillis();
                                eVar.m++;
                                iC = eVar.c(context);
                                if (iC == 0) {
                                    eVar.m = i7 - 1;
                                }
                                sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryBiddingNUrl Real trackNum = ".concat(String.valueOf(iC)));
                                sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryBiddingNUrl mTrytimes = " + eVar.m);
                            }
                        }
                    }
                    if (eVar.v == null) {
                        str4 = "retryBiddingLUrl not perform.";
                    } else {
                        if (eVar.a(eVar.o)) {
                            str4 = "retryBiddingLUrl times limit. mTrytimes = " + eVar.o;
                        } else {
                            size4 = eVar.v.size();
                            sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryBiddingLUrl trackNum = ".concat(String.valueOf(size4)));
                            if (size4 != 0) {
                                if (eVar.q.a(eVar.f53p, System.currentTimeMillis())) {
                                    sg.bigo.ads.common.t.a.a(0, 3, "TrackerInfo", "retryBiddingLUrl interval limit");
                                    iD = 0;
                                } else {
                                    eVar.f53p = System.currentTimeMillis();
                                    eVar.o++;
                                    iD = eVar.d(context);
                                    if (iD == 0) {
                                        eVar.o = i8 - 1;
                                    }
                                    sg.bigo.ads.common.t.a.a(0, 3, "TrackerInfo", "retryBiddingLUrl Real trackNum = ".concat(String.valueOf(iD)));
                                    sg.bigo.ads.common.t.a.a(0, 3, "TrackerInfo", "retryBiddingLUrl mTrytimes = " + eVar.o);
                                }
                            }
                        }
                        i9 = iD + i6 + iB + iC;
                        if (!eVar.a(eVar.s, eVar.i)) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (z) {
                            i2 = 3;
                            i = 0;
                            sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "allThirdTrackDone trackInfo=" + eVar.toString());
                            f fVar13 = f.a.a;
                            f.b(eVar);
                            it.remove();
                        } else {
                            i2 = 3;
                            i = 0;
                            i12 += i9;
                            if (i12 > 20) {
                                sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "track num exceeded the limit. trackNum=".concat(String.valueOf(i12)));
                                i11 = i9;
                                break;
                            }
                        }
                        i11 = i9;
                        i10 = i2;
                        iD = i;
                    }
                    sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", str4);
                    i9 = iD + i6 + iB + iC;
                    if (!eVar.a(eVar.s, eVar.i)) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i2 = 3;
                        i = 0;
                        sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "allThirdTrackDone trackInfo=" + eVar.toString());
                        f fVar14 = f.a.a;
                        f.b(eVar);
                        it.remove();
                    } else {
                        i2 = 3;
                        i = 0;
                        i12 += i9;
                        if (i12 > 20) {
                            sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "track num exceeded the limit. trackNum=".concat(String.valueOf(i12)));
                            i11 = i9;
                            break;
                        }
                    }
                    i11 = i9;
                    i10 = i2;
                    iD = i;
                }
                sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", str3);
                iC = iD;
                i6 = size;
                if (eVar.v == null) {
                    str4 = "retryBiddingLUrl not perform.";
                } else {
                    if (eVar.a(eVar.o)) {
                        str4 = "retryBiddingLUrl times limit. mTrytimes = " + eVar.o;
                    } else {
                        size4 = eVar.v.size();
                        sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", "retryBiddingLUrl trackNum = ".concat(String.valueOf(size4)));
                        if (size4 != 0) {
                            if (eVar.q.a(eVar.f53p, System.currentTimeMillis())) {
                                sg.bigo.ads.common.t.a.a(0, 3, "TrackerInfo", "retryBiddingLUrl interval limit");
                                iD = 0;
                            } else {
                                eVar.f53p = System.currentTimeMillis();
                                eVar.o++;
                                iD = eVar.d(context);
                                if (iD == 0) {
                                    eVar.o = i8 - 1;
                                }
                                sg.bigo.ads.common.t.a.a(0, 3, "TrackerInfo", "retryBiddingLUrl Real trackNum = ".concat(String.valueOf(iD)));
                                sg.bigo.ads.common.t.a.a(0, 3, "TrackerInfo", "retryBiddingLUrl mTrytimes = " + eVar.o);
                            }
                        }
                    }
                    i9 = iD + i6 + iB + iC;
                    if (!eVar.a(eVar.s, eVar.i)) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i2 = 3;
                        i = 0;
                        sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "allThirdTrackDone trackInfo=" + eVar.toString());
                        f fVar15 = f.a.a;
                        f.b(eVar);
                        it.remove();
                    } else {
                        i2 = 3;
                        i = 0;
                        i12 += i9;
                        if (i12 > 20) {
                            sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "track num exceeded the limit. trackNum=".concat(String.valueOf(i12)));
                            i11 = i9;
                            break;
                        }
                    }
                    i11 = i9;
                    i10 = i2;
                    iD = i;
                }
                sg.bigo.ads.common.t.a.a(iD, i10, "TrackerInfo", str4);
                i9 = iD + i6 + iB + iC;
                if (!eVar.a(eVar.s, eVar.i)) {
                    z = false;
                } else {
                    z = false;
                }
                if (z) {
                    i2 = 3;
                    i = 0;
                    sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "allThirdTrackDone trackInfo=" + eVar.toString());
                    f fVar16 = f.a.a;
                    f.b(eVar);
                    it.remove();
                } else {
                    i2 = 3;
                    i = 0;
                    i12 += i9;
                    if (i12 > 20) {
                        sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "track num exceeded the limit. trackNum=".concat(String.valueOf(i12)));
                        i11 = i9;
                        break;
                    }
                }
                i11 = i9;
                i10 = i2;
                iD = i;
            }
            sg.bigo.ads.common.t.a.a(i, i2, "RetryTrackerManager", "mRetryTrackerRunnable. actually trackNum=".concat(String.valueOf(i11)));
            if (c.this.a.size() == 0) {
                Set set = c.this.a;
                f fVar17 = f.a.a;
                set.addAll(f.a(1800000L, c.this.c));
                i3 = 3;
                i4 = 0;
                sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "mRetryTrackerRunnable. append, trackers=" + c.this.a.size());
            } else {
                i3 = 3;
                i4 = 0;
            }
            sg.bigo.ads.common.t.a.a(i4, i3, "RetryTrackerManager", "mRetryTrackerRunnable.trackers=" + c.this.a.size());
            if (c.this.a.size() > 0) {
                sg.bigo.ads.common.n.d.a(1, c.this.h, 20000L);
            } else {
                sg.bigo.ads.common.t.a.a(i4, i3, "RetryTrackerManager", "mRetryTrackerRunnable. stop looping");
                c.c();
            }
        }
    };

    /* JADX INFO: renamed from: sg.bigo.ads.core.e.a.c$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "init retry tracker");
            Set set = c.this.a;
            f fVar = f.a.a;
            set.addAll(f.a(0L, c.this.c));
            c.this.d();
        }
    }

    public static c a() {
        return g;
    }

    public static /* synthetic */ boolean c() {
        f = false;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        f = true;
        b();
        sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "startCheckRetryTrack");
        sg.bigo.ads.common.n.d.a(1, this.h, 20000L);
    }

    public final void a(e eVar) {
        if (!f) {
            d();
        }
        this.a.add(eVar);
        f fVar = f.a.a;
        f.a(eVar);
    }

    public final void b() {
        sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "stopCheckRetryTrack");
        sg.bigo.ads.common.n.d.a(this.h);
    }

    public final void b(final e eVar) {
        sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.core.e.a.c.1
            @Override // java.lang.Runnable
            public final void run() {
                f fVar = f.a.a;
                f.b(eVar);
            }
        });
    }
}
