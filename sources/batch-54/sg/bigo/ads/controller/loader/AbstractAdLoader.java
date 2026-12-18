package sg.bigo.ads.controller.loader;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.CallSuper;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.BigoAdSdk;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdConfig;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdLoadListener;
import sg.bigo.ads.api.AdLoader;
import sg.bigo.ads.api.a.h;
import sg.bigo.ads.api.a.i;
import sg.bigo.ads.api.a.l;
import sg.bigo.ads.api.b;
import sg.bigo.ads.api.b.d;
import sg.bigo.ads.api.core.c;
import sg.bigo.ads.api.core.f;
import sg.bigo.ads.api.core.g;
import sg.bigo.ads.api.core.p;
import sg.bigo.ads.api.core.q;
import sg.bigo.ads.common.utils.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class AbstractAdLoader<U extends Ad, T extends sg.bigo.ads.api.b> implements AdLoader<T>, d.a<U> {
    private static final Map<String, Long> a = new ConcurrentHashMap();
    private static final ConcurrentHashMap<String, List<a>> b = new ConcurrentHashMap<>();

    @NonNull
    private final f<U> c;
    private final String d;

    public abstract class a implements sg.bigo.ads.controller.d<U> {

        @Nullable
        public c[] e;

        @Nullable
        public c[] f;
        public String h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @Nullable
        public sg.bigo.ads.controller.e.a.a<sg.bigo.ads.api.b> f77j;
        public sg.bigo.ads.api.b k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final AbstractAdLoader f78l;
        public boolean c = false;
        public boolean d = false;
        public boolean g = false;
        private boolean a = false;
        public final Runnable m = new Runnable() { // from class: sg.bigo.ads.controller.loader.AbstractAdLoader.a.1
            @Override // java.lang.Runnable
            public final void run() {
                int i;
                sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "The request is timeout.");
                a aVar = a.this;
                sg.bigo.ads.controller.e.a.a<sg.bigo.ads.api.b> aVar2 = aVar.f77j;
                if (aVar2 == null || aVar.g) {
                    return;
                }
                aVar.c = true;
                aVar2.c = true;
                if (aVar2.f == 0) {
                    aVar2.f = aVar2.e;
                }
                if (k.a(aVar.e)) {
                    a aVar3 = a.this;
                    sg.bigo.ads.controller.loader.a.a(aVar3.e, aVar3.f77j.f);
                    a aVar4 = a.this;
                    if (aVar4.c) {
                        i = 2;
                    } else {
                        i = aVar4.d ? 4 : 1;
                    }
                    sg.bigo.ads.controller.e.a.a<sg.bigo.ads.api.b> aVar5 = aVar4.f77j;
                    sg.bigo.ads.controller.loader.a.a(aVar4.e, i, aVar5 == null ? 1 : aVar5.f, true);
                }
                AbstractAdLoader<U, T>.a aVar6 = a.this;
                AbstractAdLoader.this.a(aVar6, 1011, 10206, "Ad request is timeout due to bad network.", new Pair<>((sg.bigo.ads.api.b) aVar6.f77j.a, null));
            }
        };
        public final long i = SystemClock.elapsedRealtime();

        public a(AbstractAdLoader abstractAdLoader, sg.bigo.ads.api.b bVar, String str) {
            this.h = str;
            this.f78l = abstractAdLoader;
            this.k = bVar;
        }

        public final void a() {
            sg.bigo.ads.common.n.d.a(this.m);
            if (this.a) {
                return;
            }
            this.a = true;
            StringBuilder sb = new StringBuilder("Remove timeout task for session id: ");
            sg.bigo.ads.controller.e.a.a<sg.bigo.ads.api.b> aVar = this.f77j;
            sb.append(aVar == null ? "unknown" : ((sg.bigo.ads.api.b) aVar.a).g.b);
            sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", sb.toString());
        }

        public final String b() {
            sg.bigo.ads.controller.e.a.a<sg.bigo.ads.api.b> aVar = this.f77j;
            String str = aVar == null ? null : ((sg.bigo.ads.api.b) aVar.a).a;
            return TextUtils.isEmpty(str) ? this.h : str;
        }
    }

    public interface b<U extends Ad, T extends sg.bigo.ads.api.b> extends d.a<U> {
        AbstractAdLoader<U, T> a();
    }

    public AbstractAdLoader(AdLoadListener<U> adLoadListener, String str) {
        if (adLoadListener == null) {
            this.c = new f<>();
        } else {
            this.c = new f<>(adLoadListener);
        }
        this.d = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(String str, AbstractAdLoader<U, T>.a aVar, U u, int i, int i2, String str2) {
        if (!TextUtils.isEmpty(str)) {
            a.remove(str);
        }
        aVar.a();
        aVar.g = true;
        b(aVar.b(), aVar);
        if (aVar.c || aVar.d) {
            sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "The error ad has been timeout or assign");
        } else {
            a(str, aVar, sg.bigo.ads.controller.loader.a.a(u), 0, i, i2, str2, false, u);
            a(u, i, i2, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, final AbstractAdLoader<U, T>.a aVar, final c[] cVarArr, final int i, final int i2, final int i3, final String str2, final boolean z, final Ad ad) {
        final boolean z2;
        final String strD;
        h hVar;
        final String strB = TextUtils.isEmpty(str) ? aVar.b() : str;
        if (TextUtils.isEmpty(strB) || (hVar = i.a) == null) {
            z2 = false;
            strD = null;
        } else {
            sg.bigo.ads.api.a.b bVarQ = hVar.q();
            boolean zC = bVarQ.c(strB);
            strD = bVarQ.d(strB);
            z2 = zC;
        }
        sg.bigo.ads.common.n.d.a(3, new Runnable() { // from class: sg.bigo.ads.controller.loader.AbstractAdLoader.7
            /* JADX WARN: Code duplicated, block: B:100:0x013c */
            /* JADX WARN: Code duplicated, block: B:103:0x014a */
            /* JADX WARN: Code duplicated, block: B:106:0x014e */
            /* JADX WARN: Code duplicated, block: B:112:0x016b */
            /* JADX WARN: Code duplicated, block: B:117:0x0175 */
            /* JADX WARN: Code duplicated, block: B:119:0x0179 */
            /* JADX WARN: Code duplicated, block: B:122:0x017f */
            /* JADX WARN: Code duplicated, block: B:123:0x0184 */
            /* JADX WARN: Code duplicated, block: B:67:0x00d2 */
            /* JADX WARN: Code duplicated, block: B:68:0x00d7 */
            /* JADX WARN: Code duplicated, block: B:70:0x00da */
            /* JADX WARN: Code duplicated, block: B:72:0x00e4 */
            /* JADX WARN: Code duplicated, block: B:73:0x00e6 */
            /* JADX WARN: Code duplicated, block: B:76:0x00f4 */
            /* JADX WARN: Code duplicated, block: B:77:0x00f6 */
            /* JADX WARN: Code duplicated, block: B:79:0x00fc */
            /* JADX WARN: Code duplicated, block: B:81:0x0100 */
            /* JADX WARN: Code duplicated, block: B:82:0x0102 */
            /* JADX WARN: Code duplicated, block: B:87:0x0115 */
            /* JADX WARN: Code duplicated, block: B:88:0x0117 */
            /* JADX WARN: Code duplicated, block: B:90:0x011d */
            /* JADX WARN: Code duplicated, block: B:92:0x0123 */
            /* JADX WARN: Code duplicated, block: B:93:0x0125 */
            /* JADX WARN: Code duplicated, block: B:96:0x012d */
            /* JADX WARN: Code duplicated, block: B:97:0x0136 */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                int i4;
                int i5;
                int i6;
                String str3;
                boolean z3;
                int i7;
                int iA;
                c cVar;
                sg.bigo.ads.api.core.h hVarAa;
                a aVar2;
                sg.bigo.ads.controller.e.a.a<sg.bigo.ads.api.b> aVar3;
                sg.bigo.ads.api.b bVar;
                String strC;
                String str4;
                c cVar2;
                q qVarY;
                Ad ad2;
                p pVarC_;
                boolean z4;
                boolean z5;
                String str5;
                sg.bigo.ads.controller.e.a.a<sg.bigo.ads.api.b> aVar4;
                sg.bigo.ads.controller.e.a.a<sg.bigo.ads.api.b> aVar5;
                Object[] objArr = !z && i3 == 10206;
                if ((i3 == 10213) == true) {
                    i4 = 3;
                } else {
                    a aVar6 = aVar;
                    if (aVar6.c) {
                        i4 = 2;
                    } else {
                        i4 = aVar6.d ? 4 : 1;
                    }
                }
                a aVar7 = aVar;
                sg.bigo.ads.controller.e.a.a<sg.bigo.ads.api.b> aVar8 = aVar7.f77j;
                int i8 = aVar8 == null ? 0 : aVar8.f;
                c[] cVarArr2 = cVarArr;
                if (cVarArr2 == null) {
                    cVarArr2 = aVar7.e;
                }
                if (cVarArr2 != null) {
                    sg.bigo.ads.controller.loader.a.a(cVarArr2, i4, i8, false);
                    c cVar3 = (c) k.b(cVarArr2);
                    boolean zU = cVar3 != null ? cVar3.U() : false;
                    c cVar4 = (c) k.b(cVarArr2);
                    int iR = cVar4 != null ? cVar4.R() : 0;
                    c cVar5 = (c) k.b(cVarArr2);
                    String strValueOf = String.valueOf(cVar5 != null ? cVar5.V() : 0);
                    if (zU && i4 == 1) {
                        i6 = 4;
                    } else if (zU && iR == 0) {
                        i5 = 1;
                        i6 = i4;
                        str3 = strValueOf;
                        z3 = zU;
                    } else {
                        i6 = i4;
                    }
                    str3 = strValueOf;
                    z3 = zU;
                    i5 = iR;
                } else {
                    i5 = 0;
                    i6 = i4;
                    str3 = "0";
                    z3 = false;
                }
                if (k.a(aVar.f)) {
                    if (k.a(aVar.e)) {
                        i7 = 0;
                    } else {
                        iA = sg.bigo.ads.controller.loader.a.a(aVar.e);
                    }
                    if (!z2 || z3 || objArr == true) {
                        cVar = (c) k.b(cVarArr);
                        if (cVar != null) {
                            hVarAa = cVar.aa();
                        } else {
                            hVarAa = null;
                        }
                        if (hVarAa != null) {
                            strC = hVarAa.c();
                            aVar5 = aVar.f77j;
                            if (aVar5 == null) {
                                str4 = "0";
                            } else {
                                str4 = ((sg.bigo.ads.api.b) aVar5.a).g.b;
                            }
                            if (TextUtils.equals(strC, str4)) {
                                str4 = "0";
                            }
                        } else {
                            aVar2 = aVar;
                            aVar3 = aVar2.f77j;
                            if (aVar3 == null) {
                                bVar = aVar2.k;
                                if (bVar == null) {
                                    strC = "0";
                                }
                                str4 = null;
                            } else {
                                bVar = (sg.bigo.ads.api.b) aVar3.a;
                            }
                            strC = bVar.g.b;
                            str4 = null;
                        }
                        cVar2 = (c) k.b(cVarArr);
                        if (cVar2 == null) {
                            qVarY = null;
                        } else {
                            qVarY = cVar2.Y();
                        }
                        if (qVarY == null) {
                            aVar4 = aVar.f77j;
                            if (aVar4 == null) {
                                qVarY = null;
                            } else {
                                qVarY = aVar4.g;
                            }
                        }
                        ad2 = ad;
                        if (ad2 instanceof sg.bigo.ads.api.b.a) {
                            pVarC_ = ((sg.bigo.ads.api.b.a) ad2).c_();
                        } else {
                            pVarC_ = null;
                        }
                        String str6 = strB;
                        if (cVar2 == null) {
                            cVar2 = (c) k.b(aVar.e);
                        }
                        String str7 = strD;
                        if (strC == null) {
                            strC = "0";
                        }
                        String str8 = str4 != null ? str4 : "0";
                        int i9 = i;
                        int i10 = i2;
                        int i11 = i3;
                        String str9 = str2;
                        long jElapsedRealtime = SystemClock.elapsedRealtime() - aVar.i;
                        if (qVarY == null && qVarY.a) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (qVarY == null && qVarY.b) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        int i12 = qVarY != null ? qVarY.c : 4;
                        if (qVarY != null) {
                            str5 = qVarY.d;
                        } else {
                            str5 = null;
                        }
                        sg.bigo.ads.core.d.b.a(str6, cVar2, str7, strC, str8, i9, i10, i11, str9, jElapsedRealtime, z3 ? 1 : 0, str3, i5, i6, i8, i7, z4, z5, i12, str5, pVarC_);
                    }
                    return;
                }
                iA = sg.bigo.ads.controller.loader.a.a(aVar.f);
                i7 = iA;
                if (z2) {
                }
                cVar = (c) k.b(cVarArr);
                if (cVar != null) {
                    hVarAa = cVar.aa();
                } else {
                    hVarAa = null;
                }
                if (hVarAa != null) {
                    strC = hVarAa.c();
                    aVar5 = aVar.f77j;
                    if (aVar5 == null) {
                        str4 = "0";
                    } else {
                        str4 = ((sg.bigo.ads.api.b) aVar5.a).g.b;
                    }
                    if (TextUtils.equals(strC, str4)) {
                        str4 = "0";
                    }
                } else {
                    aVar2 = aVar;
                    aVar3 = aVar2.f77j;
                    if (aVar3 == null) {
                        bVar = aVar2.k;
                        if (bVar == null) {
                            strC = "0";
                        }
                        str4 = null;
                    } else {
                        bVar = (sg.bigo.ads.api.b) aVar3.a;
                    }
                    strC = bVar.g.b;
                    str4 = null;
                }
                cVar2 = (c) k.b(cVarArr);
                if (cVar2 == null) {
                    qVarY = null;
                } else {
                    qVarY = cVar2.Y();
                }
                if (qVarY == null) {
                    aVar4 = aVar.f77j;
                    if (aVar4 == null) {
                        qVarY = null;
                    } else {
                        qVarY = aVar4.g;
                    }
                }
                ad2 = ad;
                if (ad2 instanceof sg.bigo.ads.api.b.a) {
                    pVarC_ = ((sg.bigo.ads.api.b.a) ad2).c_();
                } else {
                    pVarC_ = null;
                }
                String str10 = strB;
                if (cVar2 == null) {
                    cVar2 = (c) k.b(aVar.e);
                }
                String str11 = strD;
                if (strC == null) {
                    strC = "0";
                }
                if (str4 != null) {
                }
                int i13 = i;
                int i14 = i2;
                int i15 = i3;
                String str12 = str2;
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - aVar.i;
                if (qVarY == null) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                if (qVarY == null) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                int i16 = qVarY != null ? qVarY.c : 4;
                if (qVarY != null) {
                    str5 = qVarY.d;
                } else {
                    str5 = null;
                }
                sg.bigo.ads.core.d.b.a(str10, cVar2, str11, strC, str8, i13, i14, i15, str12, jElapsedRealtime2, z3 ? 1 : 0, str3, i5, i6, i8, i7, z4, z5, i16, str5, pVarC_);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final l lVar, final String str, @NonNull final AbstractAdLoader<U, T>.a aVar, final Ad ad) {
        sg.bigo.ads.common.n.d.a(3, new Runnable() { // from class: sg.bigo.ads.controller.loader.AbstractAdLoader.4
            @Override // java.lang.Runnable
            public final void run() {
                if (aVar.c) {
                    sg.bigo.ads.ad.b.a.a.a(lVar, ad);
                    sg.bigo.ads.controller.e.a.a<sg.bigo.ads.api.b> aVar2 = aVar.f77j;
                    sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "The request has been timeout before get ad from cache for session id: " + (aVar2 == null ? "unknown" : ((sg.bigo.ads.api.b) aVar2.a).g.b) + ", ad: " + String.valueOf(ad));
                    return;
                }
                if (!TextUtils.isEmpty(str)) {
                    AbstractAdLoader.a.remove(str);
                }
                sg.bigo.ads.controller.e.a.a<sg.bigo.ads.api.b> aVar3 = aVar.f77j;
                sg.bigo.ads.controller.loader.a.a(ad, aVar3 == null ? "0" : ((sg.bigo.ads.api.b) aVar3.a).g.b);
                a aVar4 = aVar;
                sg.bigo.ads.controller.e.a.a<sg.bigo.ads.api.b> aVar5 = aVar4.f77j;
                if (aVar5 != null) {
                    aVar5.d = true;
                    if (aVar5.f == 0) {
                        aVar5.f = aVar5.e;
                    }
                }
                aVar4.g = true;
                AbstractAdLoader.b(str, aVar4);
                aVar.a();
                aVar.d = true;
                c[] cVarArrA = sg.bigo.ads.controller.loader.a.a(ad);
                a aVar6 = aVar;
                aVar6.f = cVarArrA;
                sg.bigo.ads.controller.e.a.a<sg.bigo.ads.api.b> aVar7 = aVar6.f77j;
                sg.bigo.ads.controller.loader.a.a(cVarArrA, 4, aVar7 == null ? 1 : aVar7.f, true);
                AbstractAdLoader.this.a(str, aVar, cVarArrA, 1, 0, 0, null, true, ad);
                sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.controller.loader.AbstractAdLoader.4.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                        aVar.f78l.a(ad, true);
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x0078 */
    /* JADX WARN: Multi-variable type inference failed */
    public void a(T t) {
        long jE;
        h hVar;
        t.c = 0;
        t.a(this.d);
        final String str = t.a;
        AbstractAdLoader<U, T>.a aVar = new AbstractAdLoader<U, T>.a(this, t, str) { // from class: sg.bigo.ads.controller.loader.AbstractAdLoader.1
            @Override // sg.bigo.ads.controller.e
            public final /* synthetic */ void a(final int i, final int i2, final int i3, @NonNull final String str2, @Nullable Pair<sg.bigo.ads.api.b, l> pair) {
                final Pair<sg.bigo.ads.api.b, l> pair2 = pair;
                sg.bigo.ads.common.n.d.a(3, new Runnable() { // from class: sg.bigo.ads.controller.loader.AbstractAdLoader.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        h hVar2;
                        h hVar3;
                        int i4 = i3;
                        if (AnonymousClass1.this.c && (hVar3 = i.a) != null) {
                            boolean zB = hVar3.q().b(str);
                            int iF = hVar3.q().f(str);
                            if (!zB || iF > 2) {
                                sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "Ad data request stop due to tmax strategy.");
                                if (i4 != 10207 && i4 != 10208) {
                                    i4 = 10211;
                                }
                                int i5 = i4;
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                AbstractAdLoader.this.a(this, 1011, i5, str2, anonymousClass1.f77j == null ? null : new Pair<>(AnonymousClass1.this.f77j.a, null));
                                return;
                            }
                        }
                        if (AnonymousClass1.this.d && (hVar2 = i.a) != null) {
                            boolean zB2 = hVar2.q().b(str);
                            int iG = hVar2.q().g(str);
                            if (!zB2 || iG > 2) {
                                sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "Ad data request stop due to assign strategy.");
                                if (i4 != 10207 && i4 != 10208) {
                                    i4 = 10212;
                                }
                                int i6 = i4;
                                AnonymousClass1 anonymousClass2 = AnonymousClass1.this;
                                AbstractAdLoader.this.a(this, 1011, i6, str2, anonymousClass2.f77j == null ? null : new Pair<>(AnonymousClass1.this.f77j.a, null));
                                return;
                            }
                        }
                        AbstractAdLoader.this.a(this, i2, i4, str2, pair2);
                    }
                });
            }

            @Override // sg.bigo.ads.controller.e
            public final /* synthetic */ void a(int i, @NonNull sg.bigo.ads.api.b bVar, @NonNull g[] gVarArr) {
                q qVar;
                q qVar2;
                q qVar3;
                q qVar4;
                g gVar;
                h hVar2;
                h hVar3;
                sg.bigo.ads.api.b bVar2 = bVar;
                g[] gVarArr2 = gVarArr;
                c[] cVarArrA = sg.bigo.ads.controller.loader.a.a(gVarArr2);
                this.e = cVarArrA;
                sg.bigo.ads.controller.e.a.a<sg.bigo.ads.api.b> aVar2 = this.f77j;
                boolean z = false;
                if (aVar2 != null) {
                    sg.bigo.ads.controller.loader.a.a(cVarArrA, aVar2.f);
                    c[] cVarArr = this.e;
                    q qVar5 = this.f77j.g;
                    if (!k.a(cVarArr)) {
                        for (c cVar : cVarArr) {
                            if (cVar != null) {
                                cVar.a(qVar5);
                            }
                        }
                    }
                }
                bVar2.g.a();
                if (this.c && (hVar3 = i.a) != null) {
                    boolean zB = hVar3.q().b(str);
                    int iF = hVar3.q().f(str);
                    if (!zB || iF > 2) {
                        sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "Ad data request stop due to tmax strategy.");
                        AbstractAdLoader.this.a(this, 1011, 10209, "no fill", this.f77j == null ? null : new Pair<>(this.f77j.a, null));
                        return;
                    }
                }
                if (this.d && (hVar2 = i.a) != null) {
                    boolean zB2 = hVar2.q().b(str);
                    int iG = hVar2.q().g(str);
                    if (!zB2 || iG > 2) {
                        sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "Ad data request stop due to assign strateg   y.");
                        AbstractAdLoader.this.a(this, 1011, 10210, "no fill", this.f77j == null ? null : new Pair<>(this.f77j.a, null));
                        return;
                    }
                }
                l lVarH = bVar2.h();
                if (lVarH == null && (gVar = (g) k.b(gVarArr2)) != null) {
                    lVarH = gVar.b;
                }
                l lVar = lVarH;
                c[] cVarArrA2 = sg.bigo.ads.controller.loader.a.a(gVarArr2);
                c cVar2 = (c) k.b(cVarArrA2);
                if (lVar != null && cVar2 != null) {
                    boolean z2 = lVar.s() && cVar2.ac();
                    int i2 = this.c ? 2 : this.d ? 4 : 1;
                    sg.bigo.ads.controller.e.a.a<sg.bigo.ads.api.b> aVar3 = this.f77j;
                    int i3 = aVar3 != null ? aVar3.f : 0;
                    int i4 = (aVar3 == null || (qVar4 = aVar3.g) == null) ? 3 : qVar4.a ? 1 : 0;
                    if (aVar3 != null && (qVar3 = aVar3.g) != null && qVar3.b) {
                        z = true;
                    }
                    sg.bigo.ads.core.d.b.a(cVarArrA2, bVar2, z2, i2, i3, i4, z, (aVar3 == null || (qVar2 = aVar3.g) == null) ? 4 : qVar2.c, (aVar3 == null || (qVar = aVar3.g) == null) ? null : qVar.d);
                }
                AbstractAdLoader.this.a(this, i, lVar, bVar2, gVarArr2);
            }

            @Override // sg.bigo.ads.controller.d
            public final void a(@NonNull l lVar, @NonNull U u) {
                sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "Get ad from cache.");
                AbstractAdLoader.this.a(lVar, str, this, u);
            }
        };
        if (a(str)) {
            a((AbstractAdLoader<U, T>.a) aVar, 1012, 10213, "The ad is loading", (Pair<sg.bigo.ads.api.b, l>) new Pair(t, null));
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            a.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
        }
        if (TextUtils.isEmpty(str) || (hVar = i.a) == null) {
            jE = -1;
        } else {
            sg.bigo.ads.api.a.b bVarQ = hVar.q();
            if (bVarQ.b(str)) {
                ConcurrentHashMap<String, List<a>> concurrentHashMap = b;
                List<a> copyOnWriteArrayList = concurrentHashMap.get(str);
                if (copyOnWriteArrayList == null) {
                    copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                    concurrentHashMap.put(str, copyOnWriteArrayList);
                }
                copyOnWriteArrayList.add(0, aVar);
                jE = bVarQ.e(str);
                sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "Prepare for ad load, the tmax switch is on.");
            } else {
                jE = -1;
            }
        }
        sg.bigo.ads.controller.e.a.a<sg.bigo.ads.api.b> aVarA = BigoAdSdk.a(t, aVar);
        if (aVarA != null) {
            aVar.f77j = aVarA;
            if (jE > -1) {
                sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "Start timeout task for " + jE + "s");
                a(aVar, jE);
            }
        }
    }

    private static void a(AbstractAdLoader<U, T>.a aVar, long j4) {
        sg.bigo.ads.common.n.d.a(3, aVar.m, j4 * 1000);
    }

    private static boolean a(String str) {
        h hVar;
        if (!TextUtils.isEmpty(str) && (hVar = i.a) != null && hVar.q().i(str)) {
            long j4 = i.a.q().j(str);
            if (j4 < 0) {
                return false;
            }
            if (j4 == 0 && a.containsKey(str)) {
                sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "The slot request stop due to single ad mode.");
                return true;
            }
            long j5 = j4 * 1000;
            Long l2 = a.get(str);
            if (l2 != null && SystemClock.elapsedRealtime() - l2.longValue() < j5) {
                sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "The slot request stop due to single ad mode.");
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, AbstractAdLoader<U, T>.a aVar) {
        List<a> list;
        if (TextUtils.isEmpty(str) || (list = b.get(str)) == null || list.size() <= 0) {
            return;
        }
        list.remove(aVar);
    }

    private boolean b(final T t) {
        String[] strArrSplit;
        String str;
        boolean z = !BigoAdSdk.isInitialized();
        String str2 = "";
        Context applicationContext = null;
        if (z) {
            Activity activityB = sg.bigo.ads.common.f.b.b();
            applicationContext = activityB != null ? activityB.getApplicationContext() : null;
            if (applicationContext == null) {
                applicationContext = sg.bigo.ads.common.f.b.a();
            }
            z = applicationContext != null;
        }
        if (z) {
            String str3 = t.a;
            if (str3 != null && !str3.isEmpty() && (strArrSplit = str3.split("-")) != null && strArrSplit.length >= 2 && (str = strArrSplit[0]) != null && !str.isEmpty()) {
                str2 = strArrSplit[0];
            }
            z = (str2 == null || str2.isEmpty()) ? false : true;
        }
        if (z) {
            sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "Initialize bigo sdk before requesting ad.");
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: sg.bigo.ads.controller.loader.AbstractAdLoader.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (atomicBoolean.compareAndSet(false, true)) {
                        AbstractAdLoader.this.a(t);
                    }
                }
            }, 1000L);
            try {
                AdConfig.Builder builder = new AdConfig.Builder();
                builder.setAppId(str2);
                BigoAdSdk.initialize(applicationContext.getApplicationContext(), builder.build(), new BigoAdSdk.InitListener() { // from class: sg.bigo.ads.controller.loader.AbstractAdLoader.3
                    public final void onInitialized() {
                        sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "Bigo ads sdk initialized before ad load.");
                        if (atomicBoolean.compareAndSet(false, true)) {
                            AbstractAdLoader.this.a(t);
                        }
                    }
                });
            } catch (Exception unused) {
                if (atomicBoolean.compareAndSet(false, true)) {
                    a(t);
                }
            }
        }
        return z;
    }

    public U a(@NonNull sg.bigo.ads.api.b bVar, g... gVarArr) {
        return null;
    }

    public U a(g gVar) {
        return null;
    }

    public final void a(U u) {
        a((Ad) u, true);
    }

    public final void a(U u, int i, int i2, String str) {
        if (u instanceof sg.bigo.ads.api.b.a) {
            ((sg.bigo.ads.api.b.a) u).a(i, i2, str);
        }
        sg.bigo.ads.common.t.a.a(2, 5, "", "Failed to load ads: (" + i + ") " + str);
        this.c.onError(new AdError(i, str));
    }

    public final void a(Ad ad, boolean z) {
        boolean z2 = ad instanceof sg.bigo.ads.api.b.a;
        if (z2) {
            ((sg.bigo.ads.api.b.a) ad).b();
        }
        if (z) {
            if (z2) {
                ((sg.bigo.ads.api.b.a) ad).c();
            }
            this.c.onAdLoaded(ad);
        }
    }

    public final void a(U u, boolean z, int i, int i2, String str, boolean z2) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(AbstractAdLoader<U, T>.a aVar, int i, int i2, @NonNull String str, @Nullable Pair<sg.bigo.ads.api.b, l> pair) {
        l lVar;
        sg.bigo.ads.api.b bVar;
        int i3;
        int i4;
        q qVar;
        q qVar2;
        q qVar3;
        q qVar4;
        String str2 = null;
        if (pair != null) {
            bVar = (sg.bigo.ads.api.b) pair.first;
            lVar = (l) pair.second;
        } else {
            lVar = null;
            bVar = null;
        }
        if (bVar != null) {
            bVar.g.a();
        }
        String strL = lVar != null ? lVar.l() : null;
        if (TextUtils.isEmpty(strL) && bVar != null) {
            strL = bVar.a;
        }
        if (TextUtils.isEmpty(strL)) {
            strL = aVar.h;
        }
        boolean z = i2 == 10213;
        if (!z && !TextUtils.isEmpty(strL)) {
            a.remove(strL);
        }
        boolean z2 = i == 1011;
        boolean z3 = i2 == 10206;
        if (!z3) {
            int i5 = 4;
            if (z) {
                i3 = 3;
            } else if (aVar.c) {
                i3 = 2;
            } else {
                i3 = aVar.d ? 4 : 1;
            }
            sg.bigo.ads.controller.e.a.a<sg.bigo.ads.api.b> aVar2 = aVar.f77j;
            int i6 = aVar2 != null ? aVar2.f : 0;
            if (aVar2 == null || (qVar4 = aVar2.g) == null) {
                i4 = 3;
            } else {
                i4 = qVar4.a ? 1 : 0;
            }
            boolean z4 = (aVar2 == null || (qVar3 = aVar2.g) == null || !qVar3.b) ? false : true;
            if (aVar2 != null && (qVar2 = aVar2.g) != null) {
                i5 = qVar2.c;
            }
            int i7 = i5;
            if (aVar2 != null && (qVar = aVar2.g) != null) {
                str2 = qVar.d;
            }
            sg.bigo.ads.core.d.b.a(lVar, bVar, i, i2, str, i3, i6, i4, z4, i7, str2);
        }
        aVar.a();
        aVar.g = 1;
        b(aVar.b(), aVar);
        if (!z3 && (aVar.c || aVar.d || z2)) {
            sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "The error ad has been timeout or assign");
        } else {
            a(strL, aVar, null, 0, i, i2, str, false, null);
            this.c.onError(new AdError(i, str));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CallSuper
    public final void a(final AbstractAdLoader<U, T>.a aVar, final int i, final l lVar, @NonNull sg.bigo.ads.api.b bVar, @NonNull g... gVarArr) {
        int i2;
        Ad adA = bVar.e() ? a(bVar, gVarArr) : a((g) k.b(gVarArr));
        if (adA == null) {
            a(aVar.b(), (AbstractAdLoader<U, T>.a) aVar, (Ad) null, 1005, 1009, "Unmatched ad type.");
            return;
        }
        if (!(adA instanceof d)) {
            a(lVar == null ? null : lVar.l(), (AbstractAdLoader<U, T>.a) aVar, adA, 1024, 1010, "Unknown ad.");
            return;
        }
        sg.bigo.ads.controller.e.a.a<sg.bigo.ads.api.b> aVar2 = aVar.f77j;
        if (aVar2 != null) {
            aVar2.e = 3;
        }
        c[] cVarArrA = sg.bigo.ads.controller.loader.a.a(adA);
        if (aVar.c) {
            i2 = 2;
        } else {
            i2 = aVar.d ? 4 : 1;
        }
        sg.bigo.ads.controller.e.a.a<sg.bigo.ads.api.b> aVar3 = aVar.f77j;
        sg.bigo.ads.controller.loader.a.a(cVarArrA, i2, aVar3 == null ? 0 : aVar3.f, false);
        ((d) adA).a(new b<U, T>() { // from class: sg.bigo.ads.controller.loader.AbstractAdLoader.5
            @Override // sg.bigo.ads.controller.loader.AbstractAdLoader.b
            public final AbstractAdLoader<U, T> a() {
                return AbstractAdLoader.this;
            }

            public final void a(final U u) {
                final AbstractAdLoader abstractAdLoader = AbstractAdLoader.this;
                final a aVar4 = aVar;
                final int i3 = i;
                final l lVar2 = lVar;
                sg.bigo.ads.common.n.d.a(3, new Runnable() { // from class: sg.bigo.ads.controller.loader.AbstractAdLoader.6
                    @Override // java.lang.Runnable
                    public final void run() {
                        l lVar3 = lVar2;
                        String strL = lVar3 == null ? null : lVar3.l();
                        if (!TextUtils.isEmpty(strL)) {
                            AbstractAdLoader.a.remove(strL);
                        }
                        a aVar5 = aVar4;
                        aVar5.g = true;
                        AbstractAdLoader.b(strL, aVar5);
                        aVar4.a();
                        AbstractAdLoader<U, T>.a aVar6 = aVar4;
                        if (aVar6.c) {
                            AbstractAdLoader.this.a(aVar6, lVar2, u, 1);
                        } else if (aVar6.d) {
                            AbstractAdLoader.this.a(aVar6, lVar2, u, 2);
                        } else {
                            AbstractAdLoader.this.a(strL, aVar6, sg.bigo.ads.controller.loader.a.a(u), 1, 0, 0, null, true, u);
                            AbstractAdLoader.this.a(u, true);
                        }
                    }
                });
            }

            public final void a(U u, int i3, int i4, String str) {
                AbstractAdLoader abstractAdLoader = AbstractAdLoader.this;
                l lVar2 = lVar;
                abstractAdLoader.a(lVar2 == null ? null : lVar2.l(), aVar, u, i3, i4, str);
            }

            public final void a(U u, boolean z, int i3, int i4, String str, boolean z2) {
            }
        });
    }

    @CallSuper
    public final void a(AbstractAdLoader<U, T>.a aVar, l lVar, @NonNull Ad ad, int i) {
        List<a> list;
        sg.bigo.ads.controller.e.a.a<sg.bigo.ads.api.b> aVar2 = aVar.f77j;
        String str = aVar2 == null ? "unknown" : ((sg.bigo.ads.api.b) aVar2.a).g.b;
        sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "The ad timeout for session id: ".concat(String.valueOf(str)));
        if (lVar != null) {
            String strL = lVar.l();
            if (TextUtils.isEmpty(strL)) {
                strL = aVar.b();
            }
            if (TextUtils.isEmpty(strL)) {
                return;
            }
            c[] cVarArrA = sg.bigo.ads.controller.loader.a.a(ad);
            for (int i2 = 0; cVarArrA != null && i2 < cVarArrA.length; i2++) {
                c cVar = cVarArrA[i2];
                cVar.T();
                cVar.c(i);
                cVar.S();
            }
            a aVarRemove = (TextUtils.isEmpty(strL) || (list = b.get(strL)) == null || list.size() <= 0) ? null : list.remove(0);
            if (aVarRemove != null) {
                a(lVar, strL, aVarRemove, ad);
                sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "The timeout ad fill to another request for session id: ".concat(String.valueOf(str)));
                return;
            }
            sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "The timeout ad put in cache for session id: " + str + ", ad: " + String.valueOf(ad));
            a(ad, false);
            sg.bigo.ads.ad.b.a.a.a(lVar, ad);
        }
    }

    @Keep
    @CallSuper
    public void loadAd(T t) {
        if (b(t)) {
            return;
        }
        a(t);
    }
}
