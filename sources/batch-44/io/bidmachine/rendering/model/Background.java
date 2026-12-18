package io.bidmachine.rendering.model;

import androidx.annotation.FloatRange;
import wh.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class Background {
    private final float a;
    private final BackgroundSource b;
    private final Placeholder c;

    public Background(@FloatRange(from = 0.0d, to = 1.0d) float f, BackgroundSource backgroundSource, Placeholder placeholder) {
        this.a = f;
        this.b = backgroundSource;
        this.c = placeholder;
    }

    public final float getOpacity() {
        return this.a;
    }

    public final Placeholder getPlaceholder() {
        return this.c;
    }

    public final BackgroundSource getSource() {
        return this.b;
    }

    public /* synthetic */ Background(float f, BackgroundSource backgroundSource, Placeholder placeholder, int i, i iVar) {
        this(f, (i & 2) != 0 ? null : backgroundSource, (i & 4) != 0 ? null : placeholder);
    }
}
