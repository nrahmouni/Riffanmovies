package com.unity3d.services.ads.offerwall;

import com.unity3d.ads.core.domain.offerwall.OfferwallEventData;
import hi.i0;
import ih.s;
import java.util.HashMap;
import ki.g;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import oh.d;
import vh.p;

/* JADX INFO: compiled from: OfferwallAdapterBridge.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@d(c = "com.unity3d.services.ads.offerwall.OfferwallAdapterBridge$tapjoyPlacementListener$1$1", f = "OfferwallAdapterBridge.kt", l = {77, 83}, m = "invokeSuspend")
public final class OfferwallAdapterBridge$tapjoyPlacementListener$1$1 extends SuspendLambda implements p<i0, c<? super s>, Object> {
    public final /* synthetic */ boolean $placementAvailable;
    public final /* synthetic */ String $placementName;
    public int label;
    public final /* synthetic */ OfferwallAdapterBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfferwallAdapterBridge$tapjoyPlacementListener$1$1(boolean z, OfferwallAdapterBridge offerwallAdapterBridge, String str, c<? super OfferwallAdapterBridge$tapjoyPlacementListener$1$1> cVar) {
        super(2, cVar);
        this.$placementAvailable = z;
        this.this$0 = offerwallAdapterBridge;
        this.$placementName = str;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        return new OfferwallAdapterBridge$tapjoyPlacementListener$1$1(this.$placementAvailable, this.this$0, this.$placementName, cVar);
    }

    public final Object invoke(i0 i0Var, c<? super s> cVar) {
        return ((OfferwallAdapterBridge$tapjoyPlacementListener$1$1) create(i0Var, cVar)).invokeSuspend(s.a);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        Object objF = nh.a.f();
        int i = this.label;
        if (i != 0) {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
        } else {
            kotlin.c.b(obj);
            if (this.$placementAvailable) {
                g gVar = this.this$0._offerwallEventFlow;
                OfferwallEvent offerwallEvent = OfferwallEvent.REQUEST_SUCCESS;
                String str3 = this.$placementName;
                if (str3 == null) {
                    str2 = "";
                } else {
                    str2 = str3;
                }
                OfferwallEventData offerwallEventData = new OfferwallEventData(offerwallEvent, str2, null, null, 12, null);
                this.label = 1;
                if (gVar.emit(offerwallEventData, this) == objF) {
                    return objF;
                }
            } else {
                HashMap map = this.this$0.placementsMap;
                String str4 = this.$placementName;
                if (str4 == null) {
                    str4 = "";
                }
                map.remove(str4);
                g gVar2 = this.this$0._offerwallEventFlow;
                OfferwallEvent offerwallEvent2 = OfferwallEvent.REQUEST_FAILED;
                String str5 = this.$placementName;
                if (str5 == null) {
                    str = "";
                } else {
                    str = str5;
                }
                OfferwallEventData offerwallEventData2 = new OfferwallEventData(offerwallEvent2, str, null, null, 12, null);
                this.label = 2;
                if (gVar2.emit(offerwallEventData2, this) == objF) {
                    return objF;
                }
            }
        }
        return s.a;
    }
}
