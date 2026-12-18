package sg.bigo.ads.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.LinkedHashMap;
import java.util.Map;
import sg.bigo.ads.api.a.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class IconAdsRequest extends sg.bigo.ads.api.b implements sg.bigo.ads.api.b.c {
    private final l h;
    private final sg.bigo.ads.api.core.c i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f33j;
    private final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f34l;
    private final b m;

    public static class a extends c<a, IconAdsRequest> {
        public l a;
        public sg.bigo.ads.api.core.c b;
        public int c;
        public int d = 1;
        public int e = 20;
        public b f;

        public final /* synthetic */ sg.bigo.ads.api.b createAdRequest() {
            if (this.a == null) {
                return null;
            }
            return new IconAdsRequest(this, (byte) 0);
        }
    }

    public interface b {
        int a();
    }

    private IconAdsRequest(@NonNull a aVar) {
        super(((c) aVar).mSlotId, null);
        this.h = aVar.a;
        this.i = aVar.b;
        this.f33j = aVar.c;
        this.k = aVar.d;
        this.f34l = aVar.e;
        this.m = aVar.f;
    }

    public /* synthetic */ IconAdsRequest(a aVar, byte b2) {
        this(aVar);
    }

    public final int c() {
        return this.h.b();
    }

    @Nullable
    public final Map<String, Object> d() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        sg.bigo.ads.api.core.c cVar = this.i;
        if (cVar != null) {
            linkedHashMap.put("host_slot", cVar.b());
            linkedHashMap.put("host_placement", this.i.c());
            linkedHashMap.put("host_ad_type", Integer.valueOf(this.i.x()));
            linkedHashMap.put("host_adx_type", Integer.valueOf(this.i.w()));
            linkedHashMap.put("dsp_source", this.i.v());
            linkedHashMap.put("main_domain", this.i.i());
            linkedHashMap.put("main_bundle", this.i.n());
            linkedHashMap.put("main_adx_sid", Long.valueOf(this.i.y()));
            linkedHashMap.put("main_ad_id", this.i.r());
            linkedHashMap.put("dsp_extra", this.i.an());
        }
        linkedHashMap.put("adx_type", 5);
        linkedHashMap.put("ad_type", Integer.valueOf(c()));
        linkedHashMap.put("icon_ads_type", Integer.valueOf(this.k));
        linkedHashMap.put("scene_page", Integer.valueOf(this.f33j));
        linkedHashMap.put("icon_num", Integer.valueOf(this.f34l));
        return linkedHashMap;
    }

    public final boolean e() {
        return true;
    }

    public final boolean f() {
        return true;
    }

    public final boolean g() {
        return true;
    }

    public final l h() {
        return this.h;
    }

    public final sg.bigo.ads.api.core.c i() {
        return this.i;
    }

    public final int j() {
        return this.f34l;
    }

    public final int k() {
        return this.f33j;
    }

    public final int l() {
        b bVar = this.m;
        if (bVar != null) {
            return bVar.a();
        }
        return 1;
    }
}
