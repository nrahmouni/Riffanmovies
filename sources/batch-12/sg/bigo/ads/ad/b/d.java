package sg.bigo.ads.ad.b;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.bigosg.adsession.media.MediaEvents;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.HttpUrl;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.AdOptionsView;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.VideoController;
import sg.bigo.ads.api.a.h;
import sg.bigo.ads.api.a.i;
import sg.bigo.ads.api.a.m;
import sg.bigo.ads.api.core.o;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.core.f.a.j;
import sg.bigo.ads.core.f.a.k;
import sg.bigo.ads.core.f.a.l;
import sg.bigo.ads.core.f.a.n;
import sg.bigo.ads.core.f.a.p;
import xyz.doikki.videoplayer.player.BaseVideoView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class d extends c {

    @Nullable
    public sg.bigo.ads.core.player.c I;

    @Nullable
    public p J;
    public boolean K;
    private final a W;
    private g X;
    private final sg.bigo.ads.core.g.c Y;
    private sg.bigo.ads.core.player.b.a w;
    private Pair<Boolean, Boolean> x;
    private AtomicBoolean y;

    /* JADX INFO: renamed from: sg.bigo.ads.ad.b.d$4, reason: invalid class name */
    public class AnonymousClass4 implements Runnable {
        public final /* synthetic */ int a;
        public final /* synthetic */ sg.bigo.ads.api.b.d.a b;
        public final /* synthetic */ sg.bigo.ads.core.a.a c;
        public final /* synthetic */ sg.bigo.ads.api.core.c d;

        public AnonymousClass4(int i, sg.bigo.ads.api.b.d.a aVar, sg.bigo.ads.core.a.a aVar2, sg.bigo.ads.api.core.c cVar) {
            this.a = i;
            this.b = aVar;
            this.c = aVar2;
            this.d = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a != 0) {
                d.this.z();
                this.b.a(d.this, 1006, this.a, "Invalid media video.");
                return;
            }
            d.this.y();
            d dVar = d.this;
            p pVar = dVar.J;
            if (!d.a(dVar, (int) ((pVar != null ? pVar.s : 0L) / 1000))) {
                this.b.a(d.this, 1032, 1402, "Invalid video duration.");
                return;
            }
            d.this.w = new sg.bigo.ads.core.player.b.a() { // from class: sg.bigo.ads.ad.b.d.4.1
                public final void a() {
                    if (d.this.y.get() || AnonymousClass4.this.c.bf() == 3 || AnonymousClass4.this.c.bg() != null) {
                        sg.bigo.ads.common.t.a.a(0, 3, "onResourceDownloadBackup", "downloading or backup img is ready, stop to download img");
                        return;
                    }
                    sg.bigo.ads.common.t.a.a(0, 3, "onResourceDownloadBackup", "begin to download backup img");
                    d.this.y.set(true);
                    final Pair<Boolean, Boolean> pairD = d.this.D();
                    ArrayList arrayList = new ArrayList();
                    if (((Boolean) pairD.first).booleanValue()) {
                        arrayList.add(AnonymousClass4.this.c.bl().b);
                    }
                    String strAS = ((sg.bigo.ads.core.a.a) d.this.f()).aS();
                    if (!TextUtils.isEmpty(strAS) && URLUtil.isNetworkUrl(strAS)) {
                        arrayList.add(AnonymousClass4.this.c.aS());
                    }
                    if (arrayList.size() == 0 && !((Boolean) pairD.second).booleanValue()) {
                        AnonymousClass4.this.c.k(0);
                        return;
                    }
                    AnonymousClass4.this.c.k(3);
                    AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                    sg.bigo.ads.common.p.e.a(d.this.b.e, arrayList, anonymousClass4.c.al(), new sg.bigo.ads.common.p.g() { // from class: sg.bigo.ads.ad.b.d.4.1.1
                        public final void a(int i, @NonNull String str, String str2) {
                            AnonymousClass4.this.c.k(1);
                            if (((Boolean) pairD.second).booleanValue()) {
                                VideoController videoController = d.this.getVideoController();
                                if (videoController == null || videoController.getLoadHTMLCallback() == null) {
                                    AnonymousClass4.this.c.bi();
                                } else {
                                    videoController.getLoadHTMLCallback().a();
                                }
                            }
                        }

                        public final void a(@NonNull Bitmap bitmap, @NonNull sg.bigo.ads.common.p.f fVar) {
                            AnonymousClass4.this.c.k(2);
                            AnonymousClass4.this.c.a(new Pair(bitmap, fVar.e));
                            VideoController videoController = d.this.getVideoController();
                            if (videoController != null) {
                                videoController.notifyBackupResourceReady();
                            }
                        }
                    });
                }

                public final void a(int i) {
                    AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                    d dVar2 = d.this;
                    sg.bigo.ads.core.a.a aVar = anonymousClass4.c;
                    if (!dVar2.G() && !((e) dVar2).L && aVar != null && aVar.aQ()) {
                        ((e) dVar2).L = true;
                        sg.bigo.ads.common.n.d.a(1, new e.1(dVar2, aVar));
                    }
                    d.this.a("is_cache", Boolean.valueOf(i == 0));
                    AnonymousClass4.this.c.aZ();
                    d.a(d.this);
                    d dVar3 = d.this;
                    if (dVar3.e || dVar3.f) {
                        return;
                    }
                    d.b(dVar3, i);
                    AnonymousClass4 anonymousClass5 = AnonymousClass4.this;
                    anonymousClass5.b.a(d.this);
                }

                public final void a(String str, sg.bigo.ads.common.h.a aVar) {
                    AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                    d dVar2 = d.this;
                    if (dVar2.e || dVar2.f) {
                        return;
                    }
                    anonymousClass4.c.h(2);
                    if (AnonymousClass4.this.d.x() != 1) {
                        AnonymousClass4 anonymousClass5 = AnonymousClass4.this;
                        anonymousClass5.b.a(d.this, aVar.d(), 1033, 10202, "video download failed and no backup creative resource.", true);
                    } else if (AnonymousClass4.this.c.bg() != null || aVar.d()) {
                        AnonymousClass4 anonymousClass6 = AnonymousClass4.this;
                        anonymousClass6.b.a(d.this);
                    } else {
                        sg.bigo.ads.core.d.b.a(AnonymousClass4.this.c, aVar.b, str, 0L, aVar.g / 1024, 2, "video", aVar.o);
                        AnonymousClass4 anonymousClass7 = AnonymousClass4.this;
                        anonymousClass7.b.a(d.this, 1033, 10202, "video download failed and no backup creative resource.");
                    }
                }

                public final void b(int i) {
                    sg.bigo.ads.core.a.a aVar;
                    int i2;
                    AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                    d dVar2 = d.this;
                    if (dVar2.e || dVar2.f) {
                        return;
                    }
                    if (anonymousClass4.c.aN()) {
                        aVar = AnonymousClass4.this.c;
                        i2 = 3;
                    } else {
                        aVar = AnonymousClass4.this.c;
                        i2 = 4;
                    }
                    aVar.h(i2);
                    AnonymousClass4 anonymousClass5 = AnonymousClass4.this;
                    anonymousClass5.b.a(d.this, 1034, i, "Failed to download media video.");
                }
            };
            sg.bigo.ads.core.player.b bVarA = sg.bigo.ads.core.player.b.a();
            d dVar2 = d.this;
            bVarA.a(dVar2.b.e, this.c, dVar2.w);
        }
    }

    public class a implements AdInteractionListener {

        @Nullable
        public AdInteractionListener a;

        public a() {
        }

        public final void onAdClicked() {
            AdInteractionListener adInteractionListener = this.a;
            if (adInteractionListener != null) {
                adInteractionListener.onAdClicked();
            }
        }

        public final void onAdClosed() {
            AdInteractionListener adInteractionListener = this.a;
            if (adInteractionListener != null) {
                adInteractionListener.onAdClosed();
            }
        }

        public final void onAdError(@NonNull AdError adError) {
            if (this.a != null) {
                if (adError.getCode() == 2002 && d.this.n()) {
                    sg.bigo.ads.common.t.a.a(0, 3, "NativeVideoAdImpl", "don't call onAdError when video has impressed");
                } else {
                    this.a.onAdError(adError);
                }
            }
        }

        public final void onAdImpression() {
            AdInteractionListener adInteractionListener = this.a;
            if (adInteractionListener != null) {
                adInteractionListener.onAdImpression();
            }
        }

        public final void onAdOpened() {
            AdInteractionListener adInteractionListener = this.a;
            if (adInteractionListener != null) {
                adInteractionListener.onAdOpened();
            }
        }
    }

    public d(@NonNull sg.bigo.ads.api.core.g gVar) {
        super(gVar);
        this.y = new AtomicBoolean(false);
        this.W = new a();
        this.Y = new sg.bigo.ads.core.g.c() { // from class: sg.bigo.ads.ad.b.d.1
            public final void a(String str, @Nullable Object obj, @Nullable int[] iArr) {
                d.a(d.this, str, obj, iArr);
            }

            public final void a(String str, @Nullable int[] iArr) {
                d.a(d.this, str, iArr);
            }
        };
    }

    public static /* synthetic */ int a(d dVar, String str) {
        if (q.a(str)) {
            return 10074;
        }
        sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) dVar.f();
        k kVarE = dVar.E();
        p pVarA = kVarE.a(dVar.b.e, str);
        int i = kVarE.a;
        String str2 = kVarE.c;
        long j2 = kVarE.b;
        if (i.a.n().a(9) && URLUtil.isHttpUrl(str2)) {
            sg.bigo.ads.core.d.b.a(aVar, i, str2, j2, 10076, "Invalid http url");
            return 10076;
        }
        if (pVarA != null && pVarA.n != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(pVarA.n.c.hashCode());
            pVarA.o = sb.toString();
            dVar.I = new sg.bigo.ads.core.player.c(dVar.b.e, pVarA, dVar.d);
            aVar.a(pVarA);
            dVar.J = pVarA;
            dVar.D();
            sg.bigo.ads.core.d.b.a(aVar, i, j2);
            return 0;
        }
        sg.bigo.ads.core.f.a.e eVar = kVarE.d;
        List list = kVarE.e;
        if (eVar == null) {
            return 10075;
        }
        int i2 = eVar.a;
        if (i2 != 10062) {
        }
        Context context = dVar.b.e;
        sg.bigo.ads.core.f.a.f fVar = sg.bigo.ads.core.f.a.f.a;
        sg.bigo.ads.core.player.c.a(context, list);
        sg.bigo.ads.core.d.b.a(aVar, i, str2, j2, i2, eVar.b);
        return i2;
    }

    public static /* synthetic */ void a(d dVar) {
        VideoController videoController = dVar.getVideoController();
        if (videoController != null) {
            videoController.notifyResourceReady();
        }
    }

    public static /* synthetic */ void a(d dVar, String str, Object obj, int[] iArr) {
        sg.bigo.ads.api.b.d.a aVar;
        sg.bigo.ads.core.a.a aVar2 = (sg.bigo.ads.core.a.a) dVar.f();
        str.hashCode();
        switch (str) {
            case "AdLoaded":
                g gVar = dVar.X;
                if (gVar != null && (aVar = gVar.e) != null) {
                    aVar.a(gVar.a);
                    break;
                }
                break;
            case "AdVideoThirdQuartile":
                sg.bigo.ads.core.player.c cVar = dVar.I;
                if (cVar != null) {
                    Iterator it = cVar.j.iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Integer) it.next()).intValue();
                        if (75 >= iIntValue) {
                            if (iIntValue == 75) {
                                sg.bigo.ads.core.c.b bVar = cVar.f;
                                if (bVar != null) {
                                    bVar.a(sg.bigo.ads.core.c.b.b.c);
                                }
                                iIntValue = 5;
                            }
                            sg.bigo.ads.core.player.c.a(aVar2, iIntValue);
                            it.remove();
                        }
                    }
                    break;
                }
                break;
            case "AdVideoMidpoint":
                sg.bigo.ads.core.player.c cVar2 = dVar.I;
                if (cVar2 != null) {
                    Iterator it2 = cVar2.j.iterator();
                    while (it2.hasNext()) {
                        int iIntValue2 = ((Integer) it2.next()).intValue();
                        if (50 >= iIntValue2) {
                            if (iIntValue2 == 50) {
                                sg.bigo.ads.core.c.b bVar2 = cVar2.f;
                                if (bVar2 != null) {
                                    bVar2.a(sg.bigo.ads.core.c.b.b.b);
                                }
                                iIntValue2 = 4;
                            }
                            sg.bigo.ads.core.player.c.a(aVar2, iIntValue2);
                            it2.remove();
                        }
                    }
                    break;
                }
                break;
            case "AdVideoFirstQuartile":
                sg.bigo.ads.core.player.c cVar3 = dVar.I;
                if (cVar3 != null) {
                    Iterator it3 = cVar3.j.iterator();
                    while (it3.hasNext()) {
                        int iIntValue3 = ((Integer) it3.next()).intValue();
                        if (25 >= iIntValue3) {
                            if (iIntValue3 == 25) {
                                sg.bigo.ads.core.c.b bVar3 = cVar3.f;
                                if (bVar3 != null) {
                                    bVar3.a(sg.bigo.ads.core.c.b.b.a);
                                }
                                iIntValue3 = 3;
                            }
                            sg.bigo.ads.core.player.c.a(aVar2, iIntValue3);
                            it3.remove();
                        }
                    }
                    break;
                }
                break;
            case "AdVPAIDClickThru":
                if (iArr != null && iArr.length > 0) {
                    dVar.a(obj instanceof sg.bigo.ads.common.i ? (sg.bigo.ads.common.i) obj : null, 12, 5);
                    break;
                }
                break;
            case "AdError":
                g gVar2 = dVar.X;
                if (gVar2 != null) {
                    String str2 = obj instanceof String ? (String) obj : "VPAID error";
                    sg.bigo.ads.api.b.d.a aVar3 = gVar2.e;
                    if (aVar3 != null) {
                        aVar3.a(gVar2.a, 1006, 10222, str2);
                    }
                    break;
                }
                break;
            case "AdVPAIDImpression":
                g gVar3 = dVar.X;
                if (gVar3 != null && gVar3.a()) {
                    sg.bigo.ads.common.t.a.a(0, 3, "NativeVideoAdImpl", "vpaid impression method");
                    super.a_();
                    break;
                }
                break;
            case "AdVideoStart":
                sg.bigo.ads.core.player.c cVar4 = dVar.I;
                if (cVar4 != null) {
                    Iterator it4 = cVar4.j.iterator();
                    while (it4.hasNext()) {
                        int iIntValue4 = ((Integer) it4.next()).intValue();
                        if (iIntValue4 <= 0) {
                            if (iIntValue4 == 0) {
                                sg.bigo.ads.core.c.b bVar4 = cVar4.f;
                                if (bVar4 != null) {
                                    bVar4.a(cVar4.a.s, cVar4.g ? 0.0f : 1.0f);
                                }
                                iIntValue4 = 2;
                            }
                            sg.bigo.ads.core.player.c.a(aVar2, iIntValue4);
                            it4.remove();
                        }
                    }
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:8:0x0035 */
    public static /* synthetic */ void a(d dVar, String str, int[] iArr) {
        VideoController.d progressChangeListener;
        VideoController.a backupLoadCallback;
        byte b;
        byte b2;
        VideoController videoController = dVar.getVideoController();
        VideoController.VideoLifeCallback videoLifeCallback = null;
        if (videoController != null) {
            videoLifeCallback = videoController.getVideoLifeCallback();
            progressChangeListener = videoController.getProgressChangeListener();
            backupLoadCallback = videoController.getBackupLoadCallback();
        } else {
            progressChangeListener = null;
            backupLoadCallback = null;
        }
        sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) dVar.f();
        str.hashCode();
        boolean z = true;
        switch (str.hashCode()) {
            case -2104076401:
                if (!str.equals("AdClosed")) {
                    b = -1;
                } else {
                    b = 0;
                }
                break;
            case -1928311131:
                if (!str.equals("AdBackupImgReady")) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case -1844074968:
                if (!str.equals("AdLoaded")) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case -799585545:
                if (!str.equals("AdVideoBuffered")) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case 123005777:
                if (!str.equals("AdVideoComplete")) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            case 227130189:
                if (!str.equals("AdVolumeChange")) {
                    b = -1;
                } else {
                    b = 5;
                }
                break;
            case 479049069:
                if (!str.equals("AdSkipped")) {
                    b = -1;
                } else {
                    b = 6;
                }
                break;
            case 488344453:
                if (!str.equals("AdError")) {
                    b = -1;
                } else {
                    b = 7;
                }
                break;
            case 739506502:
                if (!str.equals("AdVideoPaused")) {
                    b = -1;
                } else {
                    b2 = 8;
                    b = b2;
                }
                break;
            case 858456394:
                if (!str.equals("AdVideoStart")) {
                    b = -1;
                } else {
                    b2 = 9;
                    b = b2;
                }
                break;
            case 982656138:
                if (!str.equals("AdVideoBuffering")) {
                    b = -1;
                } else {
                    b2 = 10;
                    b = b2;
                }
                break;
            case 1099014402:
                if (!str.equals("AdVideoTooLate")) {
                    b = -1;
                } else {
                    b = 11;
                }
                break;
            case 1746498326:
                if (!str.equals("AdVideoPlaying")) {
                    b = -1;
                } else {
                    b = 12;
                }
                break;
            case 1766207024:
                if (!str.equals("AdRemainingTimeChange")) {
                    b = -1;
                } else {
                    b = 13;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                sg.bigo.ads.core.player.c cVar = dVar.I;
                if (cVar != null) {
                    cVar.a(cVar.a.e, "va_close");
                }
                break;
            case 1:
                if (backupLoadCallback != null) {
                    backupLoadCallback.i(((iArr == null || iArr.length <= 0) ? 0 : iArr[0]) != 0);
                }
                break;
            case 2:
                sg.bigo.ads.core.player.c cVar2 = dVar.I;
                if (cVar2 != null) {
                    cVar2.c = true;
                }
                break;
            case 3:
                if (videoLifeCallback instanceof VideoController.b) {
                    ((VideoController.b) videoLifeCallback).b();
                }
                break;
            case 4:
                if (videoLifeCallback != null) {
                    videoLifeCallback.onVideoEnd();
                }
                sg.bigo.ads.core.player.c cVar3 = dVar.I;
                if (cVar3 != null) {
                    cVar3.a(cVar3.a.d, "va_comp");
                    cVar3.a(cVar3.a.b, "va_prog1");
                    cVar3.a(cVar3.a.c, "va_prog2");
                    if (!cVar3.i) {
                        cVar3.i = true;
                        sg.bigo.ads.core.player.c.a(aVar, 6);
                        sg.bigo.ads.core.c.b bVar = cVar3.f;
                        if (bVar != null) {
                            bVar.a(sg.bigo.ads.core.c.b.b.d);
                        }
                    }
                }
                boolean z2 = dVar instanceof sg.bigo.ads.ad.b.a.b;
                if (!(sg.bigo.ads.api.core.b.e(aVar.x()) && dVar.b.b.h()) && !z2 && !dVar.K) {
                    z = false;
                }
                if (z && videoController != null) {
                    videoController.play();
                    break;
                }
                break;
            case 5:
                if (iArr != null && iArr.length > 0) {
                    int i = iArr[0];
                    if (videoLifeCallback != null) {
                        videoLifeCallback.onMuteChange(i == 0);
                    }
                    sg.bigo.ads.core.player.c cVar4 = dVar.I;
                    if (cVar4 != null) {
                        sg.bigo.ads.core.player.c.a(aVar, i != 0 ? 17 : 7);
                        p pVar = cVar4.a;
                        if (pVar != null) {
                            Iterator it = pVar.g.iterator();
                            while (it.hasNext()) {
                                j jVar = (j) it.next();
                                if ((i == 0 && jVar.a) || (i == 100 && !jVar.a)) {
                                    cVar4.a(jVar, "va_mst");
                                    it.remove();
                                }
                            }
                        }
                        cVar4.g = i / 100 == 0;
                        sg.bigo.ads.core.c.b bVar2 = cVar4.f;
                        if (bVar2 != null) {
                            float f = i / 100.0f;
                            MediaEvents mediaEvents = bVar2.a;
                            if (mediaEvents != null && bVar2.b) {
                                mediaEvents.volumeChange(f);
                                bVar2.a("video volume change: ".concat(String.valueOf(f)));
                                break;
                            }
                        }
                    }
                }
                break;
            case 6:
                sg.bigo.ads.core.player.c cVar5 = dVar.I;
                if (cVar5 != null) {
                    cVar5.a(cVar5.a.f, "va_skip");
                    sg.bigo.ads.core.c.b bVar3 = cVar5.f;
                    if (bVar3 != null) {
                        bVar3.b(sg.bigo.ads.core.c.b.a.e);
                    }
                }
                break;
            case 7:
            case BaseVideoView.PLAYER_FULL_SCREEN /* 11 */:
                sg.bigo.ads.core.player.c cVar6 = dVar.I;
                if (cVar6 != null) {
                    String str2 = sg.bigo.ads.core.f.a.f.d.g;
                    ArrayList arrayList = cVar6.a.k;
                    if (arrayList != null) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            n nVar = (n) it2.next();
                            String str3 = nVar.b;
                            if (q.a(str3) || (nVar.c && !nVar.d)) {
                                sg.bigo.ads.common.t.a.a(0, "VASTController", "invalidate tracking url or is tracked");
                            } else {
                                String strA = sg.bigo.ads.core.player.c.a(str3);
                                String strA2 = q.a(strA) ? HttpUrl.FRAGMENT_ENCODE_SET : q.a(strA, "[ERRORCODE]", str2, false);
                                nVar.c = true;
                                if (!q.a(strA2)) {
                                    cVar6.e.a(cVar6.h, "va_err", strA2, "bigoad");
                                    sg.bigo.ads.common.t.a.a(0, 3, "VASTController", "Send track info, action: va_err, url: ".concat(String.valueOf(strA2)));
                                }
                            }
                            it2.remove();
                        }
                    }
                    sg.bigo.ads.core.player.c.a(aVar, 16);
                    if (iArr != null) {
                        dVar.a(2002, "Video error: " + iArr[0]);
                    }
                }
                break;
            case 8:
                if (videoLifeCallback != null) {
                    videoLifeCallback.onVideoPause();
                }
                sg.bigo.ads.core.player.c cVar7 = dVar.I;
                if (cVar7 != null) {
                    cVar7.d = true;
                    Iterator it3 = cVar7.a.h.iterator();
                    while (it3.hasNext()) {
                        cVar7.a((n) it3.next(), "va_pau");
                    }
                    sg.bigo.ads.core.c.b bVar4 = cVar7.f;
                    if (bVar4 != null) {
                        bVar4.b(sg.bigo.ads.core.c.b.a.a);
                    }
                }
                break;
            case 9:
                if (videoLifeCallback != null) {
                    videoLifeCallback.onVideoStart();
                }
                break;
            case BaseVideoView.PLAYER_NORMAL /* 10 */:
                if (videoLifeCallback instanceof VideoController.b) {
                    ((VideoController.b) videoLifeCallback).a();
                }
                break;
            case BaseVideoView.PLAYER_TINY_SCREEN /* 12 */:
                if (videoLifeCallback != null) {
                    videoLifeCallback.onVideoPlay();
                }
                sg.bigo.ads.core.player.c cVar8 = dVar.I;
                if (cVar8 != null && cVar8.d) {
                    cVar8.d = false;
                    Iterator it4 = cVar8.a.i.iterator();
                    while (it4.hasNext()) {
                        cVar8.a((n) it4.next(), "va_res");
                    }
                    sg.bigo.ads.core.c.b bVar5 = cVar8.f;
                    if (bVar5 != null) {
                        bVar5.b(sg.bigo.ads.core.c.b.a.b);
                    }
                    break;
                }
                break;
            case 13:
                if (iArr != null && iArr.length > 2) {
                    sg.bigo.ads.core.player.c cVar9 = dVar.I;
                    if (cVar9 != null && iArr.length > 2) {
                        int i2 = iArr[0];
                        int i3 = iArr[2];
                        Iterator it5 = cVar9.a.b.iterator();
                        while (it5.hasNext()) {
                            l lVar = (l) it5.next();
                            if (i3 >= lVar.a) {
                                cVar9.a(lVar, "va_prog1");
                                it5.remove();
                            }
                        }
                        Iterator it6 = cVar9.a.c.iterator();
                        while (it6.hasNext()) {
                            sg.bigo.ads.core.f.a.c cVar10 = (sg.bigo.ads.core.f.a.c) it6.next();
                            if (i2 >= cVar10.a) {
                                cVar9.a(cVar10, "va_prog2");
                                it6.remove();
                            }
                        }
                        Iterator it7 = cVar9.k.iterator();
                        while (it7.hasNext()) {
                            int iIntValue = ((Integer) it7.next()).intValue();
                            if (i2 >= iIntValue) {
                                if (iIntValue == 2000) {
                                    iIntValue = 11;
                                } else if (iIntValue == 3000) {
                                    iIntValue = 12;
                                } else if (iIntValue == 5000) {
                                    iIntValue = 13;
                                } else if (iIntValue == 8000) {
                                    iIntValue = 14;
                                } else if (iIntValue == 10000) {
                                    iIntValue = 15;
                                }
                                sg.bigo.ads.core.player.c.a(aVar, iIntValue);
                                it7.remove();
                            }
                        }
                        Iterator it8 = cVar9.j.iterator();
                        while (it8.hasNext()) {
                            int iIntValue2 = ((Integer) it8.next()).intValue();
                            if (i3 >= iIntValue2) {
                                if (iIntValue2 == 0) {
                                    sg.bigo.ads.core.c.b bVar6 = cVar9.f;
                                    if (bVar6 != null) {
                                        bVar6.a(cVar9.a.s, cVar9.g ? 0.0f : 1.0f);
                                    }
                                    iIntValue2 = 2;
                                } else if (iIntValue2 == 25) {
                                    sg.bigo.ads.core.c.b bVar7 = cVar9.f;
                                    if (bVar7 != null) {
                                        bVar7.a(sg.bigo.ads.core.c.b.b.a);
                                    }
                                    iIntValue2 = 3;
                                } else if (iIntValue2 == 50) {
                                    sg.bigo.ads.core.c.b bVar8 = cVar9.f;
                                    if (bVar8 != null) {
                                        bVar8.a(sg.bigo.ads.core.c.b.b.b);
                                    }
                                    iIntValue2 = 4;
                                } else if (iIntValue2 == 75) {
                                    sg.bigo.ads.core.c.b bVar9 = cVar9.f;
                                    if (bVar9 != null) {
                                        bVar9.a(sg.bigo.ads.core.c.b.b.c);
                                    }
                                    iIntValue2 = 5;
                                }
                                sg.bigo.ads.core.player.c.a(aVar, iIntValue2);
                                it8.remove();
                            }
                        }
                    }
                    if (progressChangeListener != null) {
                        progressChangeListener.a(iArr[0], iArr[1]);
                    }
                    break;
                }
                break;
        }
    }

    public static /* synthetic */ boolean a(d dVar, int i) {
        return ((sg.bigo.ads.core.a.a) dVar.f()).x() != 4 || i >= 5;
    }

    public static /* synthetic */ void b(d dVar, int i) {
        sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) dVar.f();
        int i2 = 1;
        if (i != 0) {
            if (i != 1) {
                i2 = i != 2 ? 0 : 3;
            } else {
                i2 = 4;
            }
        }
        aVar.h(i2);
    }

    @Override // sg.bigo.ads.ad.b.c
    public final List<sg.bigo.ads.core.c.a> A() {
        List<sg.bigo.ads.core.c.a> list;
        p pVar = this.J;
        return (pVar == null || (list = pVar.C) == null || list.size() <= 0) ? super.A() : list;
    }

    @Override // sg.bigo.ads.ad.b.c
    public final boolean C() {
        return ((sg.bigo.ads.core.a.a) f()).aQ();
    }

    public final Pair<Boolean, Boolean> D() {
        boolean z;
        sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) f();
        Pair<Boolean, Boolean> pair = this.x;
        if (pair != null) {
            return pair;
        }
        p pVar = this.J;
        boolean z2 = false;
        if (pVar != null) {
            z = false;
            for (sg.bigo.ads.core.f.a.a aVar2 : pVar.A) {
                if (aVar2 != null) {
                    sg.bigo.ads.core.f.a.a.a aVarA = sg.bigo.ads.core.f.a.a.a(aVar2.b);
                    if (!z2 && aVarA != null && aVarA.a()) {
                        aVar.a(aVarA);
                        z2 = true;
                    }
                    sg.bigo.ads.core.f.a.a.a aVarA2 = sg.bigo.ads.core.f.a.a.a(aVar2.a);
                    if (!z && aVarA2 != null && aVarA2.a()) {
                        aVar.b(aVarA2);
                        z = true;
                    }
                }
            }
        } else {
            z = false;
        }
        Pair<Boolean, Boolean> pair2 = new Pair<>(Boolean.valueOf(z2), Boolean.valueOf(z));
        this.x = pair2;
        return pair2;
    }

    @NonNull
    public k E() {
        int iG = this.b.b.g();
        h hVar = i.a;
        return new k(iG, (hVar == null || hVar.r() == null) ? 0 : hVar.r().a());
    }

    @Override // sg.bigo.ads.ad.b.c, sg.bigo.ads.ad.c
    public final void a(Point point, int i, int i2, @NonNull sg.bigo.ads.api.core.e eVar) {
        super.a(point, i, i2, eVar);
        sg.bigo.ads.core.player.c cVar = this.I;
        if (cVar != null) {
            cVar.a();
        }
    }

    @Override // sg.bigo.ads.ad.b.c
    public final void a(@NonNull ViewGroup viewGroup, MediaView mediaView, @Nullable ImageView imageView, @Nullable AdOptionsView adOptionsView, @Nullable List<View> list, int i, @Nullable View... viewArr) {
        super.a(viewGroup, mediaView, imageView, adOptionsView, list, i, viewArr);
        sg.bigo.ads.core.player.c cVar = this.I;
        if (cVar != null) {
            cVar.f = this.C;
        }
    }

    @Override // sg.bigo.ads.ad.b.c
    public void a(@Nullable MediaView mediaView) {
        g gVar;
        if (this.J == null || mediaView == null) {
            return;
        }
        sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) f();
        if (!aVar.aR() || (gVar = this.X) == null) {
            mediaView.a(aVar, this.J, this.Y);
            VideoController videoController = mediaView.getVideoController();
            if (videoController != null) {
                videoController.mute(this.b.b.i());
                return;
            }
            return;
        }
        boolean zI = this.b.b.i();
        if (gVar.d != null) {
            mediaView.a(gVar.h);
            VideoController videoController2 = mediaView.getVideoController();
            if (videoController2 != null) {
                videoController2.mute(zI);
            }
        }
    }

    @Override // sg.bigo.ads.ad.b.c
    public void a(@NonNull final sg.bigo.ads.api.b.d.a<NativeAd> aVar, int i) {
        sg.bigo.ads.api.a.j jVarN;
        final sg.bigo.ads.api.core.c cVar = this.b.a;
        if (!(cVar instanceof sg.bigo.ads.core.a.a)) {
            aVar.a(this, 1030, 1400, "NativeVideo with invalid AdData class type.");
            return;
        }
        o.c cVarAx = ((sg.bigo.ads.core.a.a) cVar).ax();
        if (cVarAx == null) {
            aVar.a(this, 1031, 1401, "Missing media video.");
            return;
        }
        final String strC = cVarAx.c();
        h hVar = i.a;
        if (hVar == null || (jVarN = hVar.n()) == null || !jVarN.a(14)) {
            sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.ad.b.d.3
                @Override // java.lang.Runnable
                public final void run() {
                    d.this.a(aVar, cVar, d.a(d.this, strC), false);
                }
            });
        } else {
            sg.bigo.ads.common.u.a.e.f().execute(new Runnable() { // from class: sg.bigo.ads.ad.b.d.2
                @Override // java.lang.Runnable
                public final void run() {
                    d.this.a(aVar, cVar, d.a(d.this, strC), true);
                }
            });
        }
    }

    public void a(@NonNull sg.bigo.ads.api.b.d.a<NativeAd> aVar, @NonNull sg.bigo.ads.api.core.c cVar, int i, boolean z) {
        m mVarE;
        sg.bigo.ads.core.a.a aVar2 = (sg.bigo.ads.core.a.a) f();
        if (!aVar2.aR()) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(i, aVar, aVar2, cVar);
            if (z) {
                sg.bigo.ads.common.n.d.a(1, anonymousClass4);
                return;
            } else {
                anonymousClass4.run();
                return;
            }
        }
        ((sg.bigo.ads.api.b.a) this).V.a = aVar2.bn();
        g gVar = new g(this.b.e, this.Y, aVar2, this.J, aVar, this);
        this.X = gVar;
        int iX = gVar.c.x();
        boolean z2 = false;
        if (iX != 1 && iX != 2 && (iX == 3 || iX == 4 || (iX == 12 ? !((mVarE = gVar.c.e()) == null || 6 != mVarE.a("video_play_page.ad_component_layout", 1)) : iX == 20))) {
            z2 = true;
        }
        if (!z2) {
            gVar.e.a(gVar.a, 1006, 10066, "Failed to support VPAID.");
            return;
        }
        g.1 r10 = new g.1(gVar, i);
        if (z) {
            sg.bigo.ads.common.n.d.a(1, r10);
        } else {
            r10.run();
        }
    }

    @Override // sg.bigo.ads.ad.c
    public final void a_() {
        g gVar = this.X;
        if (gVar == null || !gVar.a()) {
            super.a_();
            sg.bigo.ads.common.t.a.a(0, 3, "NativeVideoAdImpl", "BIGOAds impression method");
        }
    }

    @Override // sg.bigo.ads.ad.b.c, sg.bigo.ads.ad.c
    public void destroyInMainThread() {
        VideoController videoController = getVideoController();
        if (videoController != null) {
            videoController.setVideoLifeCallback(null);
        }
        super.destroyInMainThread();
        sg.bigo.ads.core.player.c cVar = this.I;
        if (cVar != null) {
            if (cVar.c && !cVar.b) {
                cVar.b = true;
            }
            p pVar = cVar.a;
            if (pVar != null) {
                Iterator it = pVar.l.iterator();
                while (it.hasNext()) {
                    cVar.a((n) it.next(), "va_des");
                }
            }
            sg.bigo.ads.common.t.a.a(0, 3, "AdTracker", "destroy");
            cVar.f = null;
        }
        g gVar = this.X;
        if (gVar != null) {
            sg.bigo.ads.core.player.b.d dVar = gVar.h;
            if (dVar != null) {
                u.b(dVar);
                gVar.h.d();
                gVar.h = null;
            }
            gVar.a = null;
            gVar.c = null;
            gVar.g = null;
            gVar.d = null;
            this.X = null;
        }
        this.w = null;
    }

    @Override // sg.bigo.ads.ad.b.c
    public NativeAd.CreativeType getCreativeType() {
        return NativeAd.CreativeType.VIDEO;
    }

    @Override // sg.bigo.ads.ad.b.c
    @Nullable
    public VideoController getVideoController() {
        MediaView mediaView = this.E;
        if (mediaView != null) {
            return mediaView.getVideoController();
        }
        return null;
    }

    @Override // sg.bigo.ads.ad.b.c, sg.bigo.ads.ad.c
    public void h() {
        super.h();
        sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) f();
        sg.bigo.ads.core.player.c cVar = this.I;
        if (cVar != null) {
            if (!cVar.b) {
                cVar.b = true;
            }
            sg.bigo.ads.core.player.c.a(aVar, 1);
            Iterator it = cVar.a.a.iterator();
            while (it.hasNext()) {
                cVar.a((n) it.next(), "va_show");
            }
        }
    }

    @Override // sg.bigo.ads.ad.c, sg.bigo.ads.api.Ad
    @CallSuper
    public void setAdInteractionListener(AdInteractionListener adInteractionListener) {
        super.setAdInteractionListener(this.W);
        this.W.a = adInteractionListener;
    }
}
