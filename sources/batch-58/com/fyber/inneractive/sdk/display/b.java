package com.fyber.inneractive.sdk.display;

import android.app.Activity;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.fyber.inneractive.sdk.activities.InneractiveFullscreenAdActivity;
import com.fyber.inneractive.sdk.config.enums.Orientation;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdSpotManager;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.flow.N;
import com.fyber.inneractive.sdk.interfaces.e;
import com.fyber.inneractive.sdk.interfaces.f;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b extends a implements e {
    public InneractiveAdSpot a;
    public f b;

    public final void destroy() {
    }

    public final void disableCloseButton() {
    }

    public final View getCloseButton() {
        return null;
    }

    public final ViewGroup getLayout() {
        return null;
    }

    public final boolean isCloseButtonDisplay() {
        return false;
    }

    public final void secondEndCardWasDisplayed() {
    }

    public final void setActivityOrientation(boolean z, Orientation orientation) {
    }

    public final void showCloseButton(boolean z, int i, int i2) {
    }

    public final void showCloseCountdown() {
    }

    public final void updateCloseCountdown(int i) {
    }

    public final boolean wasDismissedByUser() {
        return false;
    }

    @Override // com.fyber.inneractive.sdk.display.a
    public final void a(Activity activity, InneractiveAdSpot inneractiveAdSpot, String str) {
        InneractiveAdSpot spot;
        if (TextUtils.isEmpty(str) || (spot = InneractiveAdSpotManager.get().getSpot(str)) == null || spot.getAdContent() == null) {
            spot = null;
        }
        this.a = spot;
        if (spot != null) {
            InneractiveUnitController selectedUnitController = spot.getSelectedUnitController();
            if (selectedUnitController instanceof InneractiveFullscreenAdActivity.FullScreenRendererProvider) {
                f fullscreenRenderer = ((InneractiveFullscreenAdActivity.FullScreenRendererProvider) selectedUnitController).getFullscreenRenderer();
                this.b = fullscreenRenderer;
                if (fullscreenRenderer != null) {
                    ((N) fullscreenRenderer).initialize(this.a);
                    try {
                        this.b.a(this, activity);
                    } catch (Resources.NotFoundException e) {
                        IAlog.f("Interstitial Activity: %s", new Object[]{e.getMessage()});
                    } catch (InneractiveUnitController.AdDisplayError e2) {
                        IAlog.f("Interstitial Activity: %s", new Object[]{e2.getMessage()});
                    }
                }
            }
        }
    }

    public final void dismissAd(boolean z) {
        f fVar = this.b;
        if (fVar != null) {
            fVar.destroy();
            this.b = null;
        }
    }
}
