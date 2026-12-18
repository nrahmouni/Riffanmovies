package y2;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.ads.nativead.MediaView;
import com.mbridge.msdk.nativex.view.MBMediaView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.OnMBMediaViewListener;
import com.mbridge.msdk.widget.MBAdChoice;
import java.util.ArrayList;
import java.util.List;
import x2.g;

/* JADX INFO: compiled from: MintegralNativeAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class d extends UnifiedNativeAdMapper implements OnMBMediaViewListener {
    public Campaign a;
    public final MediationNativeAdConfiguration b;
    public final MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> c;
    public e d = new e(this);

    /* JADX INFO: compiled from: MintegralNativeAd.java */
    public class a extends NativeAd.Image {
        public final Drawable a;
        public final Uri b;
        public final double c;

        public a(Drawable drawable, Uri uri, double d) {
            this.a = drawable;
            this.b = uri;
            this.c = d;
        }

        public Drawable getDrawable() {
            return this.a;
        }

        public double getScale() {
            return this.c;
        }

        @NonNull
        public Uri getUri() {
            return this.b;
        }
    }

    public void onFinishRedirection(Campaign campaign, String str) {
    }

    public void onRedirectionFailed(Campaign campaign, String str) {
    }

    public void onStartRedirection(Campaign campaign, String str) {
    }

    @NonNull
    public void a(@NonNull Campaign campaign) {
        this.a = campaign;
        if (campaign.getAppName() != null) {
            setHeadline(this.a.getAppName());
        }
        if (this.a.getAppDesc() != null) {
            setBody(this.a.getAppDesc());
        }
        if (this.a.getAdCall() != null) {
            setCallToAction(this.a.getAdCall());
        }
        setStarRating(Double.valueOf(this.a.getRating()));
        if (!TextUtils.isEmpty(this.a.getIconUrl())) {
            setIcon(new a(null, Uri.parse(this.a.getIconUrl()), 1.0d));
        }
        MBMediaView mBMediaView = new MBMediaView(this.b.getContext());
        mBMediaView.setVideoSoundOnOff(!g.e(this.b.getMediationExtras()));
        mBMediaView.setNativeAd(this.a);
        setMediaView(mBMediaView);
        MBAdChoice mBAdChoice = new MBAdChoice(this.b.getContext());
        mBAdChoice.setCampaign(this.a);
        setAdChoicesContent(mBAdChoice);
        setOverrideClickHandling(true);
    }

    public List b(View view) {
        ArrayList arrayList = new ArrayList();
        if (view == null) {
            return arrayList;
        }
        if (!(view instanceof MediaView) && (view instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                if (viewGroup.getChildAt(i) instanceof ViewGroup) {
                    arrayList.addAll(b(viewGroup.getChildAt(i)));
                } else {
                    arrayList.add(viewGroup.getChildAt(i));
                }
            }
        } else {
            arrayList.add(view);
        }
        return arrayList;
    }

    public void onEnterFullscreen() {
        MediationNativeAdCallback mediationNativeAdCallback = this.d.b;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.onAdOpened();
        }
    }

    public void onExitFullscreen() {
        MediationNativeAdCallback mediationNativeAdCallback = this.d.b;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.onAdClosed();
        }
    }

    public void onVideoAdClicked(Campaign campaign) {
        MediationNativeAdCallback mediationNativeAdCallback = this.d.b;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.reportAdClicked();
        }
    }

    public void onVideoStart() {
        MediationNativeAdCallback mediationNativeAdCallback = this.d.b;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.onVideoPlay();
        }
    }

    public d(@NonNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback) {
        this.b = mediationNativeAdConfiguration;
        this.c = mediationAdLoadCallback;
    }
}
