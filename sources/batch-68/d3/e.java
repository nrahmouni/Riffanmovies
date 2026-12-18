package d3;

import android.content.Context;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.metadata.MediationMetaData;

/* JADX INFO: compiled from: UnityInitializer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class e {
    public static e b;
    public final b a = new b();

    public static synchronized e a() {
        if (b == null) {
            b = new e();
        }
        return b;
    }

    public void b(Context context, String str, IUnityAdsInitializationListener iUnityAdsInitializationListener) {
        if (this.a.d()) {
            iUnityAdsInitializationListener.onInitializationComplete();
            return;
        }
        MediationMetaData mediationMetaDataA = this.a.a(context);
        mediationMetaDataA.setName("AdMob");
        mediationMetaDataA.setVersion(this.a.b());
        mediationMetaDataA.set("adapter_version", "4.15.0.0");
        mediationMetaDataA.commit();
        this.a.c(context, str, iUnityAdsInitializationListener);
    }
}
