package com.facebook.share.model;

import android.os.Parcel;
import wh.p;

/* JADX INFO: compiled from: ShareMessengerActionButton.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class ShareMessengerActionButton implements ShareModel {
    public final String a;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ShareMessengerActionButton(Parcel parcel) {
        p.g(parcel, "parcel");
        this.a = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        p.g(parcel, "dest");
        parcel.writeString(this.a);
    }
}
