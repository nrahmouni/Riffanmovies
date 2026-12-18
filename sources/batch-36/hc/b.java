package hc;

import android.content.Context;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.query.QueryInfo;
import com.unity3d.scar.adapter.common.scarads.UnityAdFormat;
import zb.d;
import zb.e;
import zb.f;

/* JADX INFO: compiled from: SignalsCollector.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class b extends e {
    public fc.a a;

    /* JADX INFO: compiled from: SignalsCollector.java */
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
                a[UnityAdFormat.REWARDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public void d(Context context, String str, UnityAdFormat unityAdFormat, wb.a aVar, f fVar) {
        QueryInfo.generate(context, g(unityAdFormat), this.a.a(), new hc.a(str, new d(aVar, fVar)));
    }

    public AdFormat g(UnityAdFormat unityAdFormat) {
        int i = a.a[unityAdFormat.ordinal()];
        if (i != 1) {
            return i != 2 ? AdFormat.INTERSTITIAL : AdFormat.REWARDED;
        }
        return AdFormat.BANNER;
    }

    public b(fc.a aVar) {
        this.a = aVar;
    }

    public void e(Context context, UnityAdFormat unityAdFormat, wb.a aVar, f fVar) {
        d(context, f(unityAdFormat), unityAdFormat, aVar, fVar);
    }
}
