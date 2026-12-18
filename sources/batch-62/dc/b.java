package dc;

import android.content.Context;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.query.QueryInfo;
import com.unity3d.scar.adapter.common.scarads.UnityAdFormat;
import zb.d;
import zb.e;
import zb.f;

/* JADX INFO: compiled from: SignalsCollector.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class b extends e {
    public bc.a a;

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
                a[UnityAdFormat.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[UnityAdFormat.REWARDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public void d(Context context, String str, UnityAdFormat unityAdFormat, wb.a aVar, f fVar) {
        QueryInfo.generate(context, g(unityAdFormat), this.a.a(), new dc.a(str, new d(aVar, fVar)));
    }

    public AdFormat g(UnityAdFormat unityAdFormat) {
        int i2 = a.a[unityAdFormat.ordinal()];
        if (i2 == 1) {
            return AdFormat.BANNER;
        }
        if (i2 != 2) {
            return i2 != 3 ? AdFormat.UNKNOWN : AdFormat.REWARDED;
        }
        return AdFormat.INTERSTITIAL;
    }

    public b(bc.a aVar) {
        this.a = aVar;
    }

    public void e(Context context, UnityAdFormat unityAdFormat, wb.a aVar, f fVar) {
        d(context, f(unityAdFormat), unityAdFormat, aVar, fVar);
    }
}
