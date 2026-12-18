package com.unity3d.ads.core.domain;

import com.google.protobuf.kotlin.ByteStringsKt;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.AdRepository;
import wh.p;

/* JADX INFO: compiled from: CommonGetAdObject.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class CommonGetAdObject implements GetAdObject {
    private final AdRepository adRepository;

    public CommonGetAdObject(AdRepository adRepository) {
        p.g(adRepository, "adRepository");
        this.adRepository = adRepository;
    }

    public AdObject invoke(String str) {
        p.g(str, "opportunityId");
        return this.adRepository.getAd(ByteStringsKt.toByteStringUtf8(str));
    }
}
