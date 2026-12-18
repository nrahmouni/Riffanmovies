package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: ShareLinkContent.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class ShareLinkContent extends ShareContent<ShareLinkContent, Object> {
    public final String g;
    public static final b h = new b(null);
    public static final Parcelable.Creator<ShareLinkContent> CREATOR = new a();

    /* JADX INFO: compiled from: ShareLinkContent.kt */
    public static final class a implements Parcelable.Creator<ShareLinkContent> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public ShareLinkContent createFromParcel(Parcel parcel) {
            p.g(parcel, "source");
            return new ShareLinkContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public ShareLinkContent[] newArray(int i) {
            return new ShareLinkContent[i];
        }
    }

    /* JADX INFO: compiled from: ShareLinkContent.kt */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(i iVar) {
            this();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareLinkContent(Parcel parcel) {
        super(parcel);
        p.g(parcel, "source");
        this.g = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        p.g(parcel, "out");
        super.writeToParcel(parcel, i);
        parcel.writeString(this.g);
    }
}
