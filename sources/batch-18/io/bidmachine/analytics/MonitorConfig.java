package io.bidmachine.analytics;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class MonitorConfig {
    private final String a;
    private final String b;
    private final int c;
    private final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f38e;

    public MonitorConfig(String str, String str2, int i, long j, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.f38e = z;
    }

    public final int getBatchSize() {
        return this.c;
    }

    public final long getInterval() {
        return this.d;
    }

    public final String getName() {
        return this.a;
    }

    public final String getUrl() {
        return this.b;
    }

    public final boolean isReportEnabled() {
        return this.f38e;
    }
}
