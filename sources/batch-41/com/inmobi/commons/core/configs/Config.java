package com.inmobi.commons.core.configs;

import androidx.annotation.Keep;
import androidx.annotation.VisibleForTesting;
import com.inmobi.media.A5;
import com.inmobi.media.C2;
import com.inmobi.media.H4;
import fi.y;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@Keep
public abstract class Config {
    public static final C2 Companion = new C2();

    @H4
    private String accountId;
    private A5 includeIds = new A5(false, 1, null);

    @H4
    private long lastUpdateTimeStamp;

    public static final Config fromJSON(String str, JSONObject jSONObject, String str2, long j) {
        Companion.getClass();
        return C2.a(str, jSONObject, str2, j);
    }

    public static final Config newInstance(String str, String str2) {
        Companion.getClass();
        return C2.a(str, str2);
    }

    public abstract String getType();

    public abstract boolean isValid();

    public abstract JSONObject toJson();

    public boolean equals(Object obj) {
        if (!(obj instanceof Config)) {
            return false;
        }
        Config config = (Config) obj;
        if (!p.b(config.getType(), getType())) {
            return false;
        }
        String str = this.accountId;
        return (str == null && config.accountId == null) || (str != null && y.C(str, config.accountId, false, 2, null));
    }

    @VisibleForTesting
    public final String getAccountId() {
        return this.accountId;
    }

    public final String getAccountId$media_release() {
        return this.accountId;
    }

    public final A5 getIncludeIdParams() {
        return this.includeIds;
    }

    public final long getLastUpdateTimeStamp() {
        return this.lastUpdateTimeStamp;
    }

    public final void setAccountId$media_release(String str) {
        this.accountId = str;
    }

    public final void setLastUpdateTimeStamp(long j) {
        this.lastUpdateTimeStamp = j;
    }

    public Config(String str) {
        this.accountId = str;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2 = getType().hashCode();
        String str = this.accountId;
        if (str == null) {
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        return iHashCode2 + iHashCode;
    }
}
