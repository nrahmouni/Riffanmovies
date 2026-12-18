package sg.bigo.ads.api;

import sg.bigo.ads.api.b;
import sg.bigo.ads.api.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class c<ARB extends c, AR extends b> {
    private long mActivatedTime;
    private int mAge;
    private int mGender;
    public String mServerBidPayload;
    public String mSlotId;

    public AR build() {
        AR ar = (AR) createAdRequest();
        if (ar != null) {
            int i = this.mAge;
            int i2 = this.mGender;
            long j4 = this.mActivatedTime;
            ar.d = i;
            ar.e = i2;
            ar.f = j4;
        }
        return ar;
    }

    public abstract AR createAdRequest();

    public ARB withActivatedTime(long j4) {
        this.mActivatedTime = j4;
        return this;
    }

    public ARB withAge(int i) {
        this.mAge = i;
        return this;
    }

    public final ARB withBid(String str) {
        this.mServerBidPayload = str;
        return this;
    }

    public ARB withGender(int i) {
        this.mGender = i;
        return this;
    }

    public final ARB withSlotId(String str) {
        this.mSlotId = str;
        return this;
    }
}
