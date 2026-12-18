package com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3;

import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class o implements Parcelable {
    public final String a;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public o(String str) {
        str.getClass();
        this.a = str;
    }
}
