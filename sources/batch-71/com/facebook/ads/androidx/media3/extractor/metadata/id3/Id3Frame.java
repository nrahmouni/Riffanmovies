package com.facebook.ads.androidx.media3.extractor.metadata.id3;

import com.facebook.ads.androidx.media3.common.Metadata;
import com.facebook.ads.redexgen.X.2c;
import com.facebook.ads.redexgen.X.or;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class Id3Frame implements Metadata.Entry {
    public final String A00;

    public final /* synthetic */ byte[] A9S() {
        return 2c.A01(this);
    }

    public final /* synthetic */ or A9T() {
        return 2c.A00(this);
    }

    public Id3Frame(String str) {
        this.A00 = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.A00;
    }
}
