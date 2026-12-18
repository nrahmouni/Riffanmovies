package com.unity3d.ironsourceads;

import java.util.List;
import jh.s;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class InitRequest {
    private final String a;
    private final List<IronSourceAds.AdFormat> b;
    private final LogLevel c;

    public static final class Builder {
        private final String a;
        private List<? extends IronSourceAds.AdFormat> b;
        private LogLevel c;

        public Builder(String str) {
            p.g(str, "appKey");
            this.a = str;
        }

        public final InitRequest build() {
            String str = this.a;
            List<? extends IronSourceAds.AdFormat> listH = this.b;
            if (listH == null) {
                listH = s.h();
            }
            LogLevel logLevel = this.c;
            if (logLevel == null) {
                logLevel = LogLevel.NONE;
            }
            return new InitRequest(str, listH, logLevel, null);
        }

        public final String getAppKey() {
            return this.a;
        }

        public final Builder withLegacyAdFormats(List<? extends IronSourceAds.AdFormat> list) {
            p.g(list, "legacyAdFormats");
            this.b = list;
            return this;
        }

        public final Builder withLogLevel(LogLevel logLevel) {
            p.g(logLevel, "logLevel");
            this.c = logLevel;
            return this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private InitRequest(String str, List<? extends IronSourceAds.AdFormat> list, LogLevel logLevel) {
        this.a = str;
        this.b = list;
        this.c = logLevel;
    }

    public /* synthetic */ InitRequest(String str, List list, LogLevel logLevel, i iVar) {
        this(str, list, logLevel);
    }

    public final String getAppKey() {
        return this.a;
    }

    public final List<IronSourceAds.AdFormat> getLegacyAdFormats() {
        return this.b;
    }

    public final LogLevel getLogLevel() {
        return this.c;
    }
}
