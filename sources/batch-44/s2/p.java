package s2;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.google.ads.mediation.inmobi.InMobiMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: InMobiUnifiedNativeAdMapper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class p extends UnifiedNativeAdMapper {
    public final n a;
    public final boolean b;
    public final MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> c;
    public final t2.c d;

    /* JADX INFO: compiled from: InMobiUnifiedNativeAdMapper.java */
    public class a implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ RelativeLayout b;

        public a(Context context, RelativeLayout relativeLayout) {
            this.a = context;
            this.b = relativeLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            n nVar = p.this.a;
            Context context = this.a;
            RelativeLayout relativeLayout = this.b;
            View viewG = nVar.g(context, null, relativeLayout, Integer.valueOf(relativeLayout.getWidth()));
            if (viewG == null) {
                return;
            }
            this.b.addView(viewG);
            int i = viewG.getLayoutParams().height;
            if (i > 0) {
                p.this.setMediaContentAspectRatio(viewG.getLayoutParams().width / i);
            }
        }
    }

    /* JADX INFO: compiled from: InMobiUnifiedNativeAdMapper.java */
    public class b implements s2.b.InterfaceC0020b {
        public final /* synthetic */ Uri a;

        public b(Uri uri) {
            this.a = uri;
        }

        @Override // s2.b.InterfaceC0020b
        public void a(HashMap<String, Drawable> map) {
            Drawable drawable = map.get("icon_key");
            p.this.setIcon(new m(drawable, this.a, 1.0d));
            ArrayList arrayList = new ArrayList();
            arrayList.add(new m(new ColorDrawable(0), null, 1.0d));
            p.this.setImages(arrayList);
            if (drawable != null && p.this.c != null) {
                p.this.d.d = (MediationNativeAdCallback) p.this.c.onSuccess(p.this);
            } else {
                AdError adErrorA = h.a(109, "InMobi SDK failed to download native ad image assets.");
                Log.w(InMobiMediationAdapter.TAG, adErrorA.toString());
                p.this.c.onFailure(adErrorA);
            }
        }

        @Override // s2.b.InterfaceC0020b
        public void b() {
            AdError adErrorA = h.a(109, "InMobi SDK failed to download native ad image assets.");
            Log.w(InMobiMediationAdapter.TAG, adErrorA.toString());
            p.this.c.onFailure(adErrorA);
        }
    }

    public void d(Context context) {
        if (!e.h(this.a)) {
            AdError adErrorA = h.a(107, "InMobi native ad returned with a missing asset.");
            Log.w(InMobiMediationAdapter.TAG, adErrorA.toString());
            this.c.onFailure(adErrorA);
            return;
        }
        setHeadline(this.a.e());
        setBody(this.a.b());
        setCallToAction(this.a.a());
        try {
            URL url = new URL(this.a.c());
            Uri uri = Uri.parse(url.toURI().toString());
            HashMap map = new HashMap();
            String strD = this.a.d();
            Bundle bundle = new Bundle();
            bundle.putString("landingURL", strD);
            setExtras(bundle);
            if (this.b) {
                setIcon(new m(null, uri, 1.0d));
                List arrayList = new ArrayList();
                arrayList.add(new m(new ColorDrawable(0), null, 1.0d));
                setImages(arrayList);
            } else {
                map.put("icon_key", url);
            }
            if (this.a.f() != null) {
                JSONObject jSONObjectF = this.a.f();
                try {
                    if (jSONObjectF.has("rating")) {
                        setStarRating(Double.valueOf(Double.parseDouble(jSONObjectF.getString("rating"))));
                    }
                    if (jSONObjectF.has("price")) {
                        setPrice(jSONObjectF.getString("price"));
                    }
                } catch (JSONException unused) {
                    Log.w(InMobiMediationAdapter.TAG, "InMobi custom native ad content payload could not be parsed. The returned native ad will not have star rating or price values.");
                }
                if (jSONObjectF.has("package_name")) {
                    setStore("Google Play");
                } else {
                    setStore("Others");
                }
            }
            s2.a aVar = new s2.a(context);
            aVar.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            aVar.setGravity(17);
            aVar.post(new a(context, aVar));
            setMediaView(aVar);
            setHasVideoContent(this.a.h() == null ? false : this.a.h().booleanValue());
            if (!this.b) {
                new s2.b(new b(uri)).execute(map);
                return;
            }
            MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback = this.c;
            if (mediationAdLoadCallback != null) {
                this.d.d = (MediationNativeAdCallback) mediationAdLoadCallback.onSuccess(this);
            }
        } catch (MalformedURLException | URISyntaxException e) {
            AdError adErrorA2 = h.a(108, e.getLocalizedMessage());
            Log.w(InMobiMediationAdapter.TAG, adErrorA2.toString());
            this.c.onFailure(adErrorA2);
        }
    }

    public void handleClick(View view) {
        this.a.l();
    }

    public void trackViews(View view, Map<String, View> map, Map<String, View> map2) {
        this.a.m();
    }

    public void untrackView(View view) {
        this.a.k();
    }

    public p(@NonNull n nVar, Boolean bool, MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback, t2.c cVar) {
        this.a = nVar;
        this.b = bool.booleanValue();
        this.c = mediationAdLoadCallback;
        this.d = cVar;
        setOverrideImpressionRecording(true);
    }
}
