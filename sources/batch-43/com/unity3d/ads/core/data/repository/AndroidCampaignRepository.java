package com.unity3d.ads.core.data.repository;

import com.google.protobuf.ByteString;
import com.google.protobuf.GeneratedMessageLite;
import com.unity3d.ads.core.domain.GetSharedDataTimestamps;
import gatewayprotocol.v1.CampaignKt;
import gatewayprotocol.v1.CampaignStateKt;
import gatewayprotocol.v1.CampaignStateOuterClass;
import ih.i;
import ih.s;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import ki.h;
import ki.r;
import kotlin.Pair;
import kotlin.collections.a;
import wh.p;

/* JADX INFO: compiled from: AndroidCampaignRepository.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class AndroidCampaignRepository implements CampaignRepository {
    private final h<Map<String, CampaignStateOuterClass.Campaign>> campaigns;
    private final GetSharedDataTimestamps getSharedDataTimestamps;

    public AndroidCampaignRepository(GetSharedDataTimestamps getSharedDataTimestamps) {
        p.g(getSharedDataTimestamps, "getSharedDataTimestamps");
        this.getSharedDataTimestamps = getSharedDataTimestamps;
        this.campaigns = r.a(a.h());
    }

    public CampaignStateOuterClass.Campaign getCampaign(ByteString byteString) {
        p.g(byteString, "opportunityId");
        return (CampaignStateOuterClass.Campaign) ((Map) this.campaigns.getValue()).get(byteString.toStringUtf8());
    }

    public CampaignStateOuterClass.CampaignState getCampaignState() {
        Collection collectionValues = ((Map) this.campaigns.getValue()).values();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionValues) {
            if (((CampaignStateOuterClass.Campaign) obj).hasShowTimestamp()) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list = (List) pair.component1();
        List list2 = (List) pair.component2();
        CampaignStateKt.Dsl.Companion companion = CampaignStateKt.Dsl.Companion;
        CampaignStateOuterClass.CampaignState.Builder builderNewBuilder = CampaignStateOuterClass.CampaignState.newBuilder();
        p.f(builderNewBuilder, "newBuilder()");
        CampaignStateKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.addAllShownCampaigns(dsl_create.getShownCampaigns(), list);
        dsl_create.addAllLoadedCampaigns(dsl_create.getLoadedCampaigns(), list2);
        return dsl_create._build();
    }

    public void removeState(ByteString byteString) {
        Object value;
        String stringUtf8;
        p.g(byteString, "opportunityId");
        h<Map<String, CampaignStateOuterClass.Campaign>> hVar = this.campaigns;
        do {
            value = hVar.getValue();
            stringUtf8 = byteString.toStringUtf8();
            p.f(stringUtf8, "opportunityId.toStringUtf8()");
        } while (!hVar.a(value, a.l((Map) value, stringUtf8)));
    }

    public void setCampaign(ByteString byteString, CampaignStateOuterClass.Campaign campaign) {
        Object value;
        p.g(byteString, "opportunityId");
        p.g(campaign, "campaign");
        h<Map<String, CampaignStateOuterClass.Campaign>> hVar = this.campaigns;
        do {
            value = hVar.getValue();
        } while (!hVar.a(value, a.p((Map) value, i.a(byteString.toStringUtf8(), campaign))));
    }

    public void setLoadTimestamp(ByteString byteString) {
        p.g(byteString, "opportunityId");
        CampaignStateOuterClass.Campaign campaign = getCampaign(byteString);
        if (campaign != null) {
            CampaignKt.Dsl.Companion companion = CampaignKt.Dsl.Companion;
            GeneratedMessageLite.Builder builder = campaign.toBuilder();
            p.f(builder, "this.toBuilder()");
            CampaignKt.Dsl dsl_create = companion._create((CampaignStateOuterClass.Campaign.Builder) builder);
            dsl_create.setLoadTimestamp(this.getSharedDataTimestamps.invoke());
            s sVar = s.a;
            setCampaign(byteString, dsl_create._build());
        }
    }

    public void setShowTimestamp(ByteString byteString) {
        p.g(byteString, "opportunityId");
        CampaignStateOuterClass.Campaign campaign = getCampaign(byteString);
        if (campaign != null) {
            CampaignKt.Dsl.Companion companion = CampaignKt.Dsl.Companion;
            GeneratedMessageLite.Builder builder = campaign.toBuilder();
            p.f(builder, "this.toBuilder()");
            CampaignKt.Dsl dsl_create = companion._create((CampaignStateOuterClass.Campaign.Builder) builder);
            dsl_create.setShowTimestamp(this.getSharedDataTimestamps.invoke());
            s sVar = s.a;
            setCampaign(byteString, dsl_create._build());
        }
    }
}
