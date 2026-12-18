package com.bumptech.glide;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public enum MemoryCategory {
    LOW(0.5f),
    NORMAL(1.0f),
    HIGH(1.5f);

    private final float multiplier;

    public float getMultiplier() {
        return this.multiplier;
    }

    MemoryCategory(float f) {
        this.multiplier = f;
    }
}
