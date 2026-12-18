package com.vungle.ads.internal.model;

import android.util.Base64;
import ih.s;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.zip.GZIPInputStream;
import ri.b;
import ri.f;
import ri.h;
import ui.d;
import vi.k1;
import vi.p0;
import vi.u1;
import vi.z1;
import wh.i;
import wh.p;
import wi.a;
import wi.c;
import wi.l;

/* JADX INFO: compiled from: BidPayload.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@f
public final class BidPayload {
    public static final Companion Companion = new Companion(null);
    private final AdPayload ad;
    private final String adunit;
    private final List<String> impression;
    private final a json;
    private final Integer version;

    /* JADX INFO: compiled from: BidPayload.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final b<BidPayload> serializer() {
            return BidPayload$$serializer.INSTANCE;
        }
    }

    public BidPayload() {
        this(null, null, null, 7, null);
    }

    public /* synthetic */ BidPayload(int i, Integer num, String str, List list, AdPayload adPayload, u1 u1Var) {
        String decodedAdsResponse;
        if ((i & 0) != 0) {
            k1.a(i, 0, BidPayload$$serializer.INSTANCE.getDescriptor());
        }
        AdPayload adPayload2 = null;
        if ((i & 1) == 0) {
            this.version = null;
        } else {
            this.version = num;
        }
        if ((i & 2) == 0) {
            this.adunit = null;
        } else {
            this.adunit = str;
        }
        if ((i & 4) == 0) {
            this.impression = null;
        } else {
            this.impression = list;
        }
        a aVarB = l.b(null, new vh.l<c, s>() { // from class: com.vungle.ads.internal.model.BidPayload.1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((c) obj);
                return s.a;
            }

            public final void invoke(c cVar) {
                p.g(cVar, "$this$Json");
                cVar.f(true);
                cVar.d(true);
                cVar.e(false);
            }
        }, 1, null);
        this.json = aVarB;
        if ((i & 8) != 0) {
            this.ad = adPayload;
            return;
        }
        if (this.adunit != null && (decodedAdsResponse = getDecodedAdsResponse()) != null) {
            b bVarB = h.b(aVarB.a(), wh.s.k(AdPayload.class));
            p.e(bVarB, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            adPayload2 = (AdPayload) aVarB.b(bVarB, decodedAdsResponse);
        }
        this.ad = adPayload2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BidPayload copy$default(BidPayload bidPayload, Integer num, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            num = bidPayload.version;
        }
        if ((i & 2) != 0) {
            str = bidPayload.adunit;
        }
        if ((i & 4) != 0) {
            list = bidPayload.impression;
        }
        return bidPayload.copy(num, str, list);
    }

    private static /* synthetic */ void getJson$annotations() {
    }

    public final Integer component1() {
        return this.version;
    }

    public final String component2() {
        return this.adunit;
    }

    public final List<String> component3() {
        return this.impression;
    }

    public final BidPayload copy(Integer num, String str, List<String> list) {
        return new BidPayload(num, str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BidPayload)) {
            return false;
        }
        BidPayload bidPayload = (BidPayload) obj;
        return p.b(this.version, bidPayload.version) && p.b(this.adunit, bidPayload.adunit) && p.b(this.impression, bidPayload.impression);
    }

    public int hashCode() {
        Integer num = this.version;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.adunit;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.impression;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "BidPayload(version=" + this.version + ", adunit=" + this.adunit + ", impression=" + this.impression + ')';
    }

    private final String gzipDecode(byte[] bArr) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream, 1024);
            try {
                byte[] bArr2 = new byte[1024];
                while (true) {
                    int i = gZIPInputStream.read(bArr2);
                    if (i == -1) {
                        s sVar = s.a;
                        th.b.a(gZIPInputStream, null);
                        th.b.a(byteArrayInputStream, null);
                        String string = byteArrayOutputStream.toString();
                        p.f(string, "result.toString()");
                        return string;
                    }
                    byteArrayOutputStream.write(bArr2, 0, i);
                    try {
                        throw th;
                    } catch (Throwable th) {
                        th.b.a(byteArrayInputStream, th);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    th.b.a(gZIPInputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                th.b.a(byteArrayInputStream, th4);
                throw th5;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0063 */
    public static final void write$Self(BidPayload bidPayload, d dVar, ti.f fVar) {
        String decodedAdsResponse;
        boolean z;
        p.g(bidPayload, "self");
        p.g(dVar, "output");
        p.g(fVar, "serialDesc");
        if (dVar.h(fVar, 0) || bidPayload.version != null) {
            dVar.G(fVar, 0, p0.a, bidPayload.version);
        }
        if (dVar.h(fVar, 1) || bidPayload.adunit != null) {
            dVar.G(fVar, 1, z1.a, bidPayload.adunit);
        }
        if (dVar.h(fVar, 2) || bidPayload.impression != null) {
            dVar.G(fVar, 2, new vi.f(z1.a), bidPayload.impression);
        }
        if (!dVar.h(fVar, 3)) {
            AdPayload adPayload = bidPayload.ad;
            AdPayload adPayload2 = null;
            if (bidPayload.adunit != null && (decodedAdsResponse = bidPayload.getDecodedAdsResponse()) != null) {
                a aVar = bidPayload.json;
                b bVarB = h.b(aVar.a(), wh.s.k(AdPayload.class));
                p.e(bVarB, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                adPayload2 = (AdPayload) aVar.b(bVarB, decodedAdsResponse);
            }
            z = p.b(adPayload, adPayload2) ? false : true;
        }
        if (z) {
            dVar.G(fVar, 3, AdPayload$.serializer.INSTANCE, bidPayload.ad);
        }
    }

    public final AdPayload getAdPayload() {
        return this.ad;
    }

    public final String getAdunit() {
        return this.adunit;
    }

    public final String getCreativeId() {
        AdPayload adPayload = this.ad;
        if (adPayload != null) {
            return adPayload.getCreativeId();
        }
        return null;
    }

    public final String getDecodedAdsResponse() throws Throwable {
        byte[] bArrDecode = Base64.decode(this.adunit, 0);
        if (bArrDecode != null) {
            return gzipDecode(bArrDecode);
        }
        return null;
    }

    public final String getEventId() {
        AdPayload adPayload = this.ad;
        if (adPayload != null) {
            return adPayload.eventId();
        }
        return null;
    }

    public final List<String> getImpression() {
        return this.impression;
    }

    public final String getPlacementId() {
        AdPayload adPayload = this.ad;
        if (adPayload != null) {
            return adPayload.placementId();
        }
        return null;
    }

    public final Integer getVersion() {
        return this.version;
    }

    public BidPayload(Integer num, String str, List<String> list) {
        String decodedAdsResponse;
        this.version = num;
        this.adunit = str;
        this.impression = list;
        AdPayload adPayload = null;
        a aVarB = l.b(null, new vh.l<c, s>() { // from class: com.vungle.ads.internal.model.BidPayload$json$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((c) obj);
                return s.a;
            }

            public final void invoke(c cVar) {
                p.g(cVar, "$this$Json");
                cVar.f(true);
                cVar.d(true);
                cVar.e(false);
            }
        }, 1, null);
        this.json = aVarB;
        if (str != null && (decodedAdsResponse = getDecodedAdsResponse()) != null) {
            b bVarB = h.b(aVarB.a(), wh.s.k(AdPayload.class));
            p.e(bVarB, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            adPayload = (AdPayload) aVarB.b(bVarB, decodedAdsResponse);
        }
        this.ad = adPayload;
    }

    public /* synthetic */ BidPayload(Integer num, String str, List list, int i, i iVar) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : list);
    }
}
