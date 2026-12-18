package com.applovin.impl.mediation;

import androidx.annotation.NonNull;
import com.applovin.mediation.MaxReward;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class MaxRewardImpl implements MaxReward {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f46a;
    private final int b;

    public static MaxReward createDefault() {
        return create(0, "");
    }

    public static MaxReward create(int i, String str) {
        return new MaxRewardImpl(i, str);
    }

    public final int getAmount() {
        return this.b;
    }

    public final String getLabel() {
        return this.f46a;
    }

    @NonNull
    public String toString() {
        return "MaxReward{amount=" + this.b + ", label=" + this.f46a + "}";
    }

    private MaxRewardImpl(int i, String str) {
        if (i >= 0) {
            this.f46a = str;
            this.b = i;
            return;
        }
        throw new IllegalArgumentException("Reward amount must be greater than or equal to 0");
    }
}
