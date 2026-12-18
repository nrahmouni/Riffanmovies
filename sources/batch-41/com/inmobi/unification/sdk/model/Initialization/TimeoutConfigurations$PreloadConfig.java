package com.inmobi.unification.sdk.model.Initialization;

import androidx.annotation.Keep;
import com.inmobi.media.Ec;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@Keep
public final class TimeoutConfigurations$PreloadConfig {
    private TimeoutConfigurations$AdPreloadConfig audio;
    private TimeoutConfigurations$AdPreloadConfig banner;

    /* JADX INFO: renamed from: int, reason: not valid java name */
    private TimeoutConfigurations$AdPreloadConfig f0int;

    /* JADX INFO: renamed from: native, reason: not valid java name */
    private TimeoutConfigurations$AdPreloadConfig f1native;

    public final TimeoutConfigurations$AdPreloadConfig getAudio() {
        return this.audio;
    }

    public final TimeoutConfigurations$AdPreloadConfig getBanner() {
        return this.banner;
    }

    public final TimeoutConfigurations$AdPreloadConfig getInterstitial() {
        return this.f0int;
    }

    public final TimeoutConfigurations$AdPreloadConfig getNative() {
        return this.f1native;
    }

    public final boolean isValid() {
        return this.banner.isValid() && this.f0int.isValid() && this.f1native.isValid() && this.audio.isValid();
    }

    public TimeoutConfigurations$PreloadConfig() {
        Ec.Companion.getClass();
        this.banner = new TimeoutConfigurations$AdPreloadConfig(Ec.K(), Ec.J(), Ec.H(), Ec.L(), Ec.I());
        this.f0int = new TimeoutConfigurations$AdPreloadConfig(Ec.O(), Ec.N(), Ec.Q(), Ec.P(), Ec.M());
        this.f1native = new TimeoutConfigurations$AdPreloadConfig(Ec.T(), Ec.S(), Ec.V(), Ec.U(), Ec.R());
        this.audio = new TimeoutConfigurations$AdPreloadConfig(Ec.E(), Ec.D(), Ec.G(), Ec.F(), Ec.C());
    }
}
