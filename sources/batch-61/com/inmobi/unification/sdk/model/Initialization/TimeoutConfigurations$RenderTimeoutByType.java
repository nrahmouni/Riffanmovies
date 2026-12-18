package com.inmobi.unification.sdk.model.Initialization;

import androidx.annotation.Keep;
import androidx.annotation.VisibleForTesting;
import com.inmobi.media.Dc;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@Keep
public final class TimeoutConfigurations$RenderTimeoutByType {
    public static final Dc Companion = new Dc();
    private int audio;
    private int banner;

    /* JADX INFO: renamed from: int, reason: not valid java name */
    private int f2int;

    /* JADX INFO: renamed from: native, reason: not valid java name */
    private int f3native;

    public /* synthetic */ TimeoutConfigurations$RenderTimeoutByType(i iVar) {
        this();
    }

    private TimeoutConfigurations$RenderTimeoutByType() {
    }

    public final int getAudio$media_release() {
        return this.audio;
    }

    public final int getBanner$media_release() {
        return this.banner;
    }

    public final int getInt$media_release() {
        return this.f2int;
    }

    public final int getNative$media_release() {
        return this.f3native;
    }

    public final int getTimeoutByType$media_release(String str, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        p.g(str, "adType");
        int iHashCode = str.hashCode();
        if (iHashCode != -1396342996) {
            if (iHashCode != -1052618729) {
                if (iHashCode != 104431) {
                    if (iHashCode == 93166550 && str.equals("audio") && (i5 = this.audio) > 0) {
                        return i5;
                    }
                } else if (str.equals("int") && (i4 = this.f2int) > 0) {
                    return i4;
                }
            } else if (str.equals("native") && (i3 = this.f3native) > 0) {
                return i3;
            }
        } else if (str.equals("banner") && (i2 = this.banner) > 0) {
            return i2;
        }
        return i;
    }

    public final void setAudio$media_release(int i) {
        this.audio = i;
    }

    public final void setBanner$media_release(int i) {
        this.banner = i;
    }

    public final void setInt$media_release(int i) {
        this.f2int = i;
    }

    public final void setNative$media_release(int i) {
        this.f3native = i;
    }

    @VisibleForTesting(otherwise = 5)
    public final void setTimeoutByType(String str, int i) {
        p.g(str, "adType");
        int iHashCode = str.hashCode();
        if (iHashCode == -1396342996) {
            if (str.equals("banner")) {
                this.banner = i;
            }
        } else if (iHashCode == -1052618729) {
            if (str.equals("native")) {
                this.f3native = i;
            }
        } else if (iHashCode == 104431) {
            if (str.equals("int")) {
                this.f2int = i;
            }
        } else if (iHashCode == 93166550 && str.equals("audio")) {
            this.audio = i;
        }
    }
}
