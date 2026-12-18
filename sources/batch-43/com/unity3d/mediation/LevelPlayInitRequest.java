package com.unity3d.mediation;

import java.util.List;
import jh.s;
import wh.i;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class LevelPlayInitRequest {
    private final String a;
    private final String b;
    private final List<LevelPlay.AdFormat> c;

    public static final class Builder {
        private final String a;
        private String b;
        private List<? extends LevelPlay.AdFormat> c;

        public Builder(String str) {
            p.g(str, "appKey");
            this.a = str;
        }

        public final LevelPlayInitRequest build() {
            String str = this.a;
            String str2 = this.b;
            List<? extends LevelPlay.AdFormat> listH = this.c;
            if (listH == null) {
                listH = s.h();
            }
            return new LevelPlayInitRequest(str, str2, listH, null);
        }

        public final String getAppKey() {
            return this.a;
        }

        public final Builder withLegacyAdFormats(List<? extends LevelPlay.AdFormat> list) {
            p.g(list, "legacyAdFormats");
            this.c = list;
            return this;
        }

        public final Builder withUserId(String str) {
            p.g(str, "userId");
            this.b = str;
            return this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private LevelPlayInitRequest(String str, String str2, List<? extends LevelPlay.AdFormat> list) {
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public /* synthetic */ LevelPlayInitRequest(String str, String str2, List list, i iVar) {
        this(str, str2, list);
    }

    public final String getAppKey() {
        return this.a;
    }

    public final List<LevelPlay.AdFormat> getLegacyAdFormats() {
        return this.c;
    }

    public final String getUserId() {
        return this.b;
    }
}
