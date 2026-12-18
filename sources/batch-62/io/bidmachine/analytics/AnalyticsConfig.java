package io.bidmachine.analytics;

import com.explorestack.protobuf.Struct;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class AnalyticsConfig {
    private final String a;
    private final List<MonitorConfig> b;
    private final List<ReaderConfig> c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Struct f82e;

    public AnalyticsConfig(String str, List<MonitorConfig> list, List<ReaderConfig> list2, String str2, Struct struct) {
        this.a = str;
        this.b = list;
        this.c = list2;
        this.d = str2;
        this.f82e = struct;
    }

    public final String getBpk() {
        return this.d;
    }

    public final Struct getExtras() {
        return this.f82e;
    }

    public final List<MonitorConfig> getMonitorConfigList() {
        return this.b;
    }

    public final List<ReaderConfig> getReaderConfigList() {
        return this.c;
    }

    public final String getSessionId() {
        return this.a;
    }
}
