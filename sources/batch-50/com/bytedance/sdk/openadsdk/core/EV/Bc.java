package com.bytedance.sdk.openadsdk.core.EV;

import android.util.Pair;
import android.view.View;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class Bc {
    private final AdSession Cc;
    public String EO;
    public VastProperties tV;
    private final AdEvents vCE;
    private boolean Bc = false;
    public boolean IlO = false;
    public int MY = 0;

    public void EO() {
        IlO(4);
    }

    public void IlO(float f, boolean z) {
    }

    public void IlO(View view) {
        AdSession adSession;
        if (view == null || (adSession = this.Cc) == null) {
            return;
        }
        adSession.registerAdView(view);
    }

    public void IlO(boolean z) {
    }

    public void IlO(boolean z, float f) {
    }

    public void MY() {
        IlO(1);
    }

    public void MY(int i) {
    }

    public void tV() {
        IlO(3);
    }

    public Bc(AdSession adSession, AdEvents adEvents, View view) {
        this.Cc = adSession;
        this.vCE = adEvents;
        this.EO = adSession.getAdSessionId();
        IlO(view);
    }

    public void IlO(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        AdSession adSession = this.Cc;
        if (adSession != null) {
            adSession.addFriendlyObstruction(view, friendlyObstructionPurpose, null);
        }
    }

    public boolean IlO() {
        return this.IlO;
    }

    public void IlO(int i) {
        int i2;
        int i3;
        if (this.Cc == null || this.vCE == null) {
            return;
        }
        boolean z = false;
        if (Cc.EO()) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (i3 = this.MY) != 0 && i3 != 4) {
                            this.Cc.finish();
                            this.IlO = false;
                            z = true;
                        }
                    } else if (!this.Bc && ((i2 = this.MY) == 1 || i2 == 2)) {
                        this.vCE.impressionOccurred();
                        this.Bc = true;
                        z = true;
                    }
                } else if (this.MY == 0) {
                    this.Cc.start();
                    if (this.tV == null) {
                        this.tV = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
                    }
                    this.vCE.loaded(this.tV);
                    this.IlO = true;
                    this.tV = null;
                    z = true;
                }
            } else if (this.MY == 0) {
                this.Cc.start();
                this.vCE.loaded();
                this.IlO = true;
                z = true;
            }
        }
        if (z) {
            this.MY = i;
        }
    }

    public void IlO(Set<Pair<View, FriendlyObstructionPurpose>> set) {
        for (Pair<View, FriendlyObstructionPurpose> pair : set) {
            IlO((View) pair.first, (FriendlyObstructionPurpose) pair.second);
        }
    }
}
