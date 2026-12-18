package zb;

import android.content.Context;
import com.unity3d.scar.adapter.common.scarads.UnityAdFormat;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: SignalsCollectorBase.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class e implements c {

    /* JADX INFO: compiled from: SignalsCollectorBase.java */
    public class b implements Runnable {
        public zb.b a;
        public f b;

        public b(zb.b bVar, f fVar) {
            this.a = bVar;
            this.b = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Map mapC = this.b.c();
            if (mapC.size() > 0) {
                this.a.onSignalsCollected(new JSONObject(mapC).toString());
            } else if (this.b.b() == null) {
                this.a.onSignalsCollected("");
            } else {
                this.a.onSignalsCollectionFailed(this.b.b());
            }
        }
    }

    /* JADX INFO: compiled from: SignalsCollectorBase.java */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[UnityAdFormat.values().length];
            a = iArr;
            try {
                iArr[UnityAdFormat.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[UnityAdFormat.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[UnityAdFormat.REWARDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // zb.c
    public void a(Context context, String str, UnityAdFormat unityAdFormat, zb.b bVar) {
        wb.a aVar = new wb.a();
        f fVar = new f();
        aVar.a();
        d(context, str, unityAdFormat, aVar, fVar);
        aVar.c(new b(bVar, fVar));
    }

    @Override // zb.c
    public void b(Context context, boolean z, zb.b bVar) {
        wb.a aVar = new wb.a();
        f fVar = new f();
        aVar.a();
        e(context, UnityAdFormat.INTERSTITIAL, aVar, fVar);
        aVar.a();
        e(context, UnityAdFormat.REWARDED, aVar, fVar);
        if (z) {
            aVar.a();
            e(context, UnityAdFormat.BANNER, aVar, fVar);
        }
        aVar.c(new b(bVar, fVar));
    }

    @Override // zb.c
    public void c(Context context, List<UnityAdFormat> list, zb.b bVar) {
        wb.a aVar = new wb.a();
        f fVar = new f();
        for (UnityAdFormat unityAdFormat : list) {
            aVar.a();
            e(context, unityAdFormat, aVar, fVar);
        }
        aVar.c(new b(bVar, fVar));
    }

    public String f(UnityAdFormat unityAdFormat) {
        int i = a.a[unityAdFormat.ordinal()];
        if (i == 1) {
            return "gmaScarBiddingBannerSignal";
        }
        if (i != 2) {
            return i != 3 ? "" : "gmaScarBiddingRewardedSignal";
        }
        return "gmaScarBiddingInterstitialSignal";
    }
}
