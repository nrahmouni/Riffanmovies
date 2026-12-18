package io.bidmachine.analytics;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ReaderConfig {
    private final String a;
    private final String b;
    private final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<Rule> f187e;

    public static final class Rule {
        private final String a;
        private final String b;

        public Rule(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public final String getPath() {
            return this.b;
        }

        public final String getTag() {
            return this.a;
        }
    }

    public ReaderConfig(String str, String str2, long j, boolean z, List<Rule> list) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.f186d = z;
        this.f187e = list;
    }

    public final long getInterval() {
        return this.c;
    }

    public final String getName() {
        return this.a;
    }

    public final List<Rule> getRules() {
        return this.f187e;
    }

    public final boolean getUniqueOnly() {
        return this.f186d;
    }

    public final String getUrl() {
        return this.b;
    }
}
