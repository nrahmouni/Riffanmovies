package com.inmobi.unification.sdk.model.Initialization;

import androidx.annotation.Keep;
import com.inmobi.media.Ec;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@Keep
public final class TimeoutConfigurations$ABConfig {
    private TimeoutConfigurations.AdABConfig audio;
    private TimeoutConfigurations.AdABConfig banner;

    /* JADX INFO: renamed from: int, reason: not valid java name */
    private TimeoutConfigurations.AdABConfig f0int;

    /* JADX INFO: renamed from: native, reason: not valid java name */
    private TimeoutConfigurations.AdABConfig f1native;

    public final TimeoutConfigurations.AdABConfig getAudio() {
        return this.audio;
    }

    public final TimeoutConfigurations.AdABConfig getBanner() {
        return this.banner;
    }

    public final TimeoutConfigurations.AdABConfig getInterstitial() {
        return this.f0int;
    }

    public final TimeoutConfigurations.AdABConfig getNative() {
        return this.f1native;
    }

    public final boolean isValid() {
        return this.banner.isValid() && this.f0int.isValid() && this.f1native.isValid() && this.audio.isValid();
    }

    public TimeoutConfigurations$ABConfig() {
        Ec.Companion.getClass();
        this.banner = new TimeoutConfigurations.AdABConfig(Ec.f(), Ec.e(), Ec.d());
        this.f0int = new TimeoutConfigurations.AdABConfig(Ec.i(), Ec.h(), Ec.g());
        this.f1native = new TimeoutConfigurations.AdABConfig(Ec.l(), Ec.k(), Ec.j());
        this.audio = new TimeoutConfigurations.AdABConfig(Ec.c(), Ec.b(), Ec.a());
    }
}
