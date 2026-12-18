package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.ads.redexgen.X.mL;
import com.facebook.ads.redexgen.X.mh;
import com.facebook.ads.redexgen.X.mj;
import com.facebook.ads.redexgen.X.oN;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7Y, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C7Y {
    public static String[] A06 = {"jkVScMAnmSDw5NjtFKaMDw93YHVTZfVV", "X8vR6FaiUrrVUV4OyPqbjTz4nTbdT", "DJqg7VUdCo9q2ysxPrWS1RTdTLsj", "4FrbkvGGO58oIWN02YSUZA4iQkwc41Il", "lEgbsVLzgPUjgc1", "ISDPu1y88m9uUW9z", "L6djBwtYOA2bka2PQ69EdZLSIG4ne", "x8MPEelqUvAzBLNZGFUUNdgpeh0HUacA"};
    public mL A00;
    public mL A01;
    public mL A02;
    public AbstractC0256Am<mL> A03 = AbstractC0256Am.A03();
    public mj<mL, Timeline> A04 = mj.A04();
    public final oN A05;

    /* JADX WARN: Code duplicated, block: B:14:0x0042 */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=17; index=17
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:246)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public static mL A00(InterfaceC00742z interfaceC00742z, AbstractC0256Am<mL> abstractC0256Am, mL mLVar, oN oNVar) {
        int iA07;
        Timeline timelineA7Y = interfaceC00742z.A7Y();
        int iA7U = interfaceC00742z.A7U();
        Object objA0M = timelineA7Y.A0N() ? null : timelineA7Y.A0M(iA7U);
        if (interfaceC00742z.AAU()) {
            iA07 = -1;
        } else {
            boolean zA0N = timelineA7Y.A0N();
            String[] strArr = A06;
            if (strArr[7].charAt(14) != strArr[3].charAt(14)) {
                throw new RuntimeException();
            }
            A06[6] = "fPIpfte6042F2VeKOBsTFTkNJVxhR";
            if (zA0N) {
                iA07 = -1;
            } else {
                iA07 = timelineA7Y.A0H(iA7U, oNVar).A07(AbstractC01014a.A0O(interfaceC00742z.A7W()) - oNVar.A0C());
            }
        }
        for (int i = 0; i < abstractC0256Am.size(); i++) {
            mL mLVar2 = abstractC0256Am.get(i);
            if (A04(mLVar2, objA0M, interfaceC00742z.AAU(), interfaceC00742z.A7Q(), interfaceC00742z.A7R(), iA07)) {
                return mLVar2;
            }
        }
        if (abstractC0256Am.isEmpty() && mLVar != null) {
            if (A04(mLVar, objA0M, interfaceC00742z.AAU(), interfaceC00742z.A7Q(), interfaceC00742z.A7R(), iA07)) {
                return mLVar;
            }
        }
        return null;
    }

    public C7Y(oN oNVar) {
        this.A05 = oNVar;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.mh != com.google.common.collect.ImmutableMap$Builder<com.facebook.ads.androidx.media3.exoplayer.source.MediaSource$MediaPeriodId, com.facebook.ads.androidx.media3.common.Timeline> */
    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "builder of ImmutableMap should be a buildOrThrow")
    private void A02(Timeline timeline) {
        mh<mL, Timeline> mhVarA03 = mj.A03();
        if (this.A03.isEmpty()) {
            A03(mhVarA03, this.A01, timeline);
            mL mLVar = this.A02;
            mL mLVar2 = this.A01;
            if (A06[4].length() == 25) {
                throw new RuntimeException();
            }
            String[] strArr = A06;
            strArr[2] = "UxUdIKnoAyUMpq9t4QIr4fpxRPT3";
            strArr[1] = "6BCX8szW2uTmGViuSf00Yq1AObOIr";
            if (!BX.A01(mLVar, mLVar2)) {
                A03(mhVarA03, this.A02, timeline);
            }
            if (!BX.A01(this.A00, this.A01) && !BX.A01(this.A00, this.A02)) {
                A03(mhVarA03, this.A00, timeline);
            }
        } else {
            for (int i = 0; i < this.A03.size(); i++) {
                A03(mhVarA03, this.A03.get(i), timeline);
            }
            if (!this.A03.contains(this.A00)) {
                A03(mhVarA03, this.A00, timeline);
            }
        }
        this.A04 = mhVarA03.A07();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.mh != com.google.common.collect.ImmutableMap$Builder<com.facebook.ads.androidx.media3.exoplayer.source.MediaSource$MediaPeriodId, com.facebook.ads.androidx.media3.common.Timeline> */
    private void A03(mh<mL, Timeline> mhVar, mL mLVar, Timeline timeline) {
        if (mLVar == null) {
            return;
        }
        if (timeline.A0A(mLVar.A04) != -1) {
            mhVar.A05(mLVar, timeline);
            return;
        }
        Timeline existingTimeline = (Timeline) this.A04.get(mLVar);
        if (existingTimeline == null) {
            return;
        }
        mhVar.A05(mLVar, existingTimeline);
    }

    public static boolean A04(mL mLVar, Object obj, boolean z, int i, int i2, int i3) {
        if (mLVar.A04.equals(obj)) {
            return (z && mLVar.A00 == i && mLVar.A01 == i2) || (!z && mLVar.A00 == -1 && mLVar.A02 == i3);
        }
        return false;
    }

    public final Timeline A05(mL mLVar) {
        return (Timeline) this.A04.get(mLVar);
    }

    public final mL A06() {
        return this.A00;
    }

    public final void A07(InterfaceC00742z interfaceC00742z) {
        this.A00 = A00(interfaceC00742z, this.A03, this.A01, this.A05);
        A02(interfaceC00742z.A7Y());
    }
}
