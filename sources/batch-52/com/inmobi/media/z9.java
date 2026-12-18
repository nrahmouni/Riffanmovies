package com.inmobi.media;

import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.AdEvents;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.AdSessionConfiguration;
import com.iab.omid.library.inmobi.adsession.AdSessionContext;
import com.iab.omid.library.inmobi.adsession.CreativeType;
import com.iab.omid.library.inmobi.adsession.ErrorType;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.inmobi.adsession.ImpressionType;
import com.iab.omid.library.inmobi.adsession.Owner;
import com.iab.omid.library.inmobi.adsession.media.InteractionType;
import com.iab.omid.library.inmobi.adsession.media.MediaEvents;
import com.iab.omid.library.inmobi.adsession.media.PlayerState;
import com.iab.omid.library.inmobi.adsession.media.VastProperties;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class z9 {
    public final String a;
    public final ImpressionType b;
    public AdSessionContext c;
    public final boolean d;
    public byte e;
    public AdSession f;
    public y g;

    public static boolean a(byte b, byte b2) {
        if (b == b2) {
            return true;
        }
        w5 w5Var = w5.a;
        d2 d2Var = new d2(new Exception("Omid AdSession State Error currentState :: " + ((int) b) + ", expectedState :: " + ((int) b2)));
        wh.p.g(d2Var, "event");
        w5.d.a(d2Var);
        return false;
    }

    public z9(String str, ImpressionType impressionType, AdSessionContext adSessionContext, boolean z) {
        wh.p.g(str, "mAdSessionType");
        wh.p.g(impressionType, "impressionType");
        this.a = str;
        this.b = impressionType;
        this.c = adSessionContext;
        this.d = z;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void a(View view, Map map, View view2) {
        AdSession adSession;
        wh.p.g(view, "trackingView");
        if (this.f == null) {
            boolean z = this.d;
            Owner owner = Owner.JAVASCRIPT;
            Owner owner2 = null;
            CreativeType creativeType = CreativeType.DEFINED_BY_JAVASCRIPT;
            String str = this.a;
            switch (str.hashCode()) {
                case -2139264536:
                    if (str.equals("native_display_ad")) {
                        owner = Owner.NATIVE;
                        owner2 = Owner.NONE;
                        creativeType = CreativeType.NATIVE_DISPLAY;
                    }
                    break;
                case -1329992236:
                    if (str.equals("html_display_ad")) {
                        owner2 = Owner.NONE;
                        creativeType = CreativeType.HTML_DISPLAY;
                    }
                    break;
                case -1191784049:
                    if (str.equals("native_video_ad")) {
                        owner = Owner.NATIVE;
                        creativeType = CreativeType.VIDEO;
                        owner2 = owner;
                        break;
                    }
                    break;
                case 363190080:
                    if (str.equals("html_audio_ad")) {
                        creativeType = CreativeType.AUDIO;
                        owner2 = owner;
                        break;
                    }
                    break;
                case 538665083:
                    if (str.equals("html_video_ad")) {
                        creativeType = CreativeType.VIDEO;
                        owner2 = owner;
                        break;
                    }
                    break;
            }
            AdSession adSessionCreateAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(creativeType, this.b, owner, owner2, z), this.c);
            wh.p.f(adSessionCreateAdSession, "createAdSession(...)");
            this.f = adSessionCreateAdSession;
            if (adSessionCreateAdSession != null) {
                this.g = new y(adSessionCreateAdSession, this.a);
                this.e = (byte) 1;
            }
        }
        wh.p.g(view, "view");
        if (a(this.e, (byte) 1) && (adSession = this.f) != null) {
            adSession.registerAdView(view);
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                a((View) entry.getKey(), (FriendlyObstructionPurpose) entry.getValue());
            }
        }
        if (view2 != null && (view2 instanceof ViewGroup)) {
            a(view, map, (ViewGroup) view2);
        }
        if (a(this.e, (byte) 1)) {
            AdSession adSession2 = this.f;
            if (adSession2 != null) {
                adSession2.start();
            }
            this.e = (byte) 2;
        }
        AdSession adSession3 = this.f;
        wh.p.d(adSession3);
        adSession3.getAdSessionId();
    }

    public final void a(int i, int i2, float f, VastProperties vastProperties) {
        y yVar;
        AdEvents adEvents;
        AdSession adSession;
        wh.p.g(vastProperties, "vastProperties");
        if (a(this.e, (byte) 2)) {
            byte b = (byte) i;
            if (b == 17) {
                ErrorType errorType = ErrorType.VIDEO;
                wh.p.g(errorType, "errorType");
                wh.p.g("Unknown Player error", "errorMsg");
                if (a(this.e, (byte) 2) && (adSession = this.f) != null) {
                    adSession.error(errorType, "Unknown Player error");
                }
            } else if (b == 0 && (yVar = this.g) != null && (adEvents = yVar.a) != null) {
                adEvents.impressionOccurred();
            }
            y yVar2 = this.g;
            if (yVar2 != null) {
                wh.p.g(vastProperties, "vastProps");
                MediaEvents mediaEvents = yVar2.b;
                if (mediaEvents == null) {
                    return;
                }
                if (b == 7) {
                    mediaEvents.pause();
                    return;
                }
                if (b == 5) {
                    AdEvents adEvents2 = yVar2.a;
                    if (adEvents2 != null) {
                        adEvents2.loaded(vastProperties);
                        return;
                    }
                    return;
                }
                if (b == 6) {
                    mediaEvents.start(i2, f);
                    return;
                }
                if (b == 8 || b == 16) {
                    mediaEvents.resume();
                    return;
                }
                if (b == 15) {
                    mediaEvents.skipped();
                    return;
                }
                if (b == 9) {
                    mediaEvents.firstQuartile();
                    return;
                }
                if (b == 10) {
                    mediaEvents.midpoint();
                    return;
                }
                if (b == 11) {
                    mediaEvents.thirdQuartile();
                    return;
                }
                if (b == 12) {
                    mediaEvents.complete();
                    return;
                }
                if (b == 13) {
                    mediaEvents.volumeChange(0.0f);
                    return;
                }
                if (b == 14) {
                    mediaEvents.volumeChange(f);
                    return;
                }
                if (b == 1) {
                    mediaEvents.playerStateChange(PlayerState.FULLSCREEN);
                    return;
                }
                if (b == 2) {
                    mediaEvents.playerStateChange(PlayerState.NORMAL);
                } else if (b == 4) {
                    mediaEvents.adUserInteraction(InteractionType.CLICK);
                } else if (b == 18) {
                    mediaEvents.adUserInteraction(InteractionType.INVITATION_ACCEPTED);
                }
            }
        }
    }

    public final void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        wh.p.g(view, "childView");
        wh.p.g(friendlyObstructionPurpose, "obstructionCode");
        byte b = this.e;
        if (b > 0) {
            AdSession adSession = this.f;
            if (adSession != null) {
                adSession.addFriendlyObstruction(view, friendlyObstructionPurpose, null);
                return;
            }
            return;
        }
        w5 w5Var = w5.a;
        d2 d2Var = new d2(new Exception("Omid AdSession State Error currentState :: " + ((int) b) + ", expectedState :: 1"));
        wh.p.g(d2Var, "event");
        w5.d.a(d2Var);
    }

    public final void a() {
        AdSession adSession = this.f;
        if (adSession != null) {
            adSession.getAdSessionId();
        }
        if (a(this.e, (byte) 2)) {
            AdSession adSession2 = this.f;
            if (adSession2 != null) {
                adSession2.finish();
            }
            this.f = null;
            this.e = (byte) 3;
        }
    }

    public final void a(View view, Map map, ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (!wh.p.b(childAt, view)) {
                if (map == null || !map.containsKey(childAt)) {
                    wh.p.d(childAt);
                    a(childAt, FriendlyObstructionPurpose.OTHER);
                }
                if (childAt instanceof ViewGroup) {
                    ViewGroup viewGroup2 = (ViewGroup) childAt;
                    if (viewGroup2.getChildCount() > 0) {
                        a(view, map, viewGroup2);
                    }
                }
            }
        }
    }
}
