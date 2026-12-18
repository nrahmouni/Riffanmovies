package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import jh.b0;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: SharePhotoContent.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class SharePhotoContent extends ShareContent<SharePhotoContent, Object> {
    public final List<SharePhoto> g;
    public static final b h = new b(null);
    public static final Parcelable.Creator<SharePhotoContent> CREATOR = new a();

    /* JADX INFO: compiled from: SharePhotoContent.kt */
    public static final class a implements Parcelable.Creator<SharePhotoContent> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public SharePhotoContent createFromParcel(Parcel parcel) {
            p.g(parcel, "parcel");
            return new SharePhotoContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public SharePhotoContent[] newArray(int i) {
            return new SharePhotoContent[i];
        }
    }

    /* JADX INFO: compiled from: SharePhotoContent.kt */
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
    public SharePhotoContent(Parcel parcel) {
        super(parcel);
        p.g(parcel, "parcel");
        this.g = b0.B0(SharePhoto.a.g.a(parcel));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        p.g(parcel, "out");
        super.writeToParcel(parcel, i);
        SharePhoto.a.g.b(parcel, i, this.g);
    }
}
