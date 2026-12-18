package com.unity3d.ads.core.data.repository;

import com.google.protobuf.ByteString;
import com.unity3d.ads.core.data.model.AdObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import jh.x;
import kotlin.collections.a;
import wh.p;

/* JADX INFO: compiled from: AndroidAdRepository.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class AndroidAdRepository implements AdRepository {
    private final ConcurrentHashMap<ByteString, AdObject> loadedAds = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, List<ByteString>> placementsLoadedAds = new ConcurrentHashMap<>();

    public void addAd(ByteString byteString, AdObject adObject) {
        p.g(byteString, "opportunityId");
        p.g(adObject, "adObject");
        this.loadedAds.put(byteString, adObject);
    }

    public void enqueueOpportunityForPlacement(String str, ByteString byteString) {
        List<ByteString> listPutIfAbsent;
        p.g(str, "placementId");
        p.g(byteString, "opportunityId");
        ConcurrentHashMap<String, List<ByteString>> concurrentHashMap = this.placementsLoadedAds;
        List<ByteString> arrayList = concurrentHashMap.get(str);
        if (arrayList == null && (listPutIfAbsent = concurrentHashMap.putIfAbsent(str, (arrayList = new ArrayList<>()))) != null) {
            arrayList = listPutIfAbsent;
        }
        arrayList.add(byteString);
    }

    public AdObject getAd(ByteString byteString) {
        p.g(byteString, "opportunityId");
        return this.loadedAds.get(byteString);
    }

    public Map<ByteString, AdObject> getAllAds() {
        return a.x(this.loadedAds);
    }

    public boolean hasOpportunityId(ByteString byteString) {
        p.g(byteString, "opportunityId");
        return this.loadedAds.containsKey(byteString);
    }

    public ByteString pollOpportunityIdForPlacement(String str) {
        p.g(str, "placementId");
        List<ByteString> list = this.placementsLoadedAds.get(str);
        if (list != null) {
            return (ByteString) x.C(list);
        }
        return null;
    }

    public void removeAd(ByteString byteString) {
        p.g(byteString, "opportunityId");
        this.loadedAds.remove(byteString);
    }
}
