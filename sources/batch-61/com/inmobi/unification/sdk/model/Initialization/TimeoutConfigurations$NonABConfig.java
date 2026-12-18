package com.inmobi.unification.sdk.model.Initialization;

import androidx.annotation.Keep;
import com.inmobi.media.Ec;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@Keep
public final class TimeoutConfigurations$NonABConfig {
    private TimeoutConfigurations.AdNonABConfig audio;
    private TimeoutConfigurations.AdNonABConfig banner;

    /* JADX INFO: renamed from: int, reason: not valid java name */
    private TimeoutConfigurations.AdNonABConfig f0int;

    /* JADX INFO: renamed from: native, reason: not valid java name */
    private TimeoutConfigurations.AdNonABConfig f1native;

    public final TimeoutConfigurations.AdNonABConfig getAudio() {
        return this.audio;
    }

    public final TimeoutConfigurations.AdNonABConfig getBanner() {
        return this.banner;
    }

    public final TimeoutConfigurations.AdNonABConfig getInterstitial() {
        return this.f0int;
    }

    public final TimeoutConfigurations.AdNonABConfig getNative() {
        return this.f1native;
    }

    public final boolean isValid() {
        return this.banner.isValid() && this.f0int.isValid() && this.f1native.isValid() && this.audio.isValid();
    }

    public TimeoutConfigurations$NonABConfig() {
        Ec.Companion.getClass();
        this.banner = new TimeoutConfigurations.AdNonABConfig(Ec.t(), Ec.r(), Ec.s(), Ec.q());
        this.f0int = new TimeoutConfigurations.AdNonABConfig(Ec.x(), Ec.v(), Ec.w(), Ec.u());
        this.f1native = new TimeoutConfigurations.AdNonABConfig(Ec.B(), Ec.z(), Ec.A(), Ec.y());
        this.audio = new TimeoutConfigurations.AdNonABConfig(Ec.p(), Ec.n(), Ec.o(), Ec.m());
    }
}
