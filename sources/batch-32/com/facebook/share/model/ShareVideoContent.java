package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: ShareVideoContent.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class ShareVideoContent extends ShareContent<ShareVideoContent, Object> {
    public final String g;
    public final String h;
    public final SharePhoto i;
    public final ShareVideo j;
    public static final b k = new b(null);
    public static final Parcelable.Creator<ShareVideoContent> CREATOR = new a();

    /* JADX INFO: compiled from: ShareVideoContent.kt */
    public static final class a implements Parcelable.Creator<ShareVideoContent> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public ShareVideoContent createFromParcel(Parcel parcel) {
            p.g(parcel, "parcel");
            return new ShareVideoContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public ShareVideoContent[] newArray(int i) {
            return new ShareVideoContent[i];
        }
    }

    /* JADX INFO: compiled from: ShareVideoContent.kt */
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
    public ShareVideoContent(Parcel parcel) {
        super(parcel);
        p.g(parcel, "parcel");
        this.g = parcel.readString();
        this.h = parcel.readString();
        SharePhoto.a aVarJ = new SharePhoto.a().j(parcel);
        this.i = (aVarJ.g() == null && aVarJ.e() == null) ? null : aVarJ.d();
        this.j = new ShareVideo.a().g(parcel).d();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        p.g(parcel, "out");
        super.writeToParcel(parcel, i);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeParcelable(this.i, 0);
        parcel.writeParcelable(this.j, 0);
    }
}
