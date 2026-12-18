package bc;

import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdRequest;

/* JADX INFO: compiled from: AdRequestFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xb.a f94a;

    public AdRequest.Builder c() {
        return new AdRequest.Builder().setRequestAgent(this.f94a.b()).addNetworkExtrasBundle(AdMobAdapter.class, this.f94a.a());
    }

    public a(xb.a aVar) {
        this.f94a = aVar;
    }

    public AdRequest a() {
        return c().build();
    }

    public AdRequest b(String str) {
        if (str.isEmpty()) {
            return a();
        }
        return c().setAdString(str).build();
    }
}
