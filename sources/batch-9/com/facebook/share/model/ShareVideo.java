package com.facebook.share.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: ShareVideo.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ShareVideo extends ShareMedia<ShareVideo, a> {
    public final Uri b;
    public final ShareMedia.Type c;
    public static final c d = new c(null);
    public static final Parcelable.Creator<ShareVideo> CREATOR = new b();

    /* JADX INFO: compiled from: ShareVideo.kt */
    public static final class a extends ShareMedia.a<ShareVideo, a> {
        public Uri c;

        public ShareVideo d() {
            return new ShareVideo(this, null);
        }

        public final Uri e() {
            return this.c;
        }

        public a f(ShareVideo shareVideo) {
            return shareVideo == null ? this : h(shareVideo.b());
        }

        public final a g(Parcel parcel) {
            p.g(parcel, "parcel");
            return f((ShareVideo) parcel.readParcelable(ShareVideo.class.getClassLoader()));
        }

        public final a h(Uri uri) {
            this.c = uri;
            return this;
        }
    }

    /* JADX INFO: compiled from: ShareVideo.kt */
    public static final class b implements Parcelable.Creator<ShareVideo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public ShareVideo createFromParcel(Parcel parcel) {
            p.g(parcel, "source");
            return new ShareVideo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public ShareVideo[] newArray(int i) {
            return new ShareVideo[i];
        }
    }

    /* JADX INFO: compiled from: ShareVideo.kt */
    public static final class c {
        public c() {
        }

        public /* synthetic */ c(i iVar) {
            this();
        }
    }

    public ShareVideo(a aVar) {
        super(aVar);
        this.c = ShareMedia.Type.VIDEO;
        this.b = aVar.e();
    }

    public /* synthetic */ ShareVideo(a aVar, i iVar) {
        this(aVar);
    }

    @Override // com.facebook.share.model.ShareMedia, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Uri b() {
        return this.b;
    }

    @Override // com.facebook.share.model.ShareMedia, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        p.g(parcel, "out");
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.b, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareVideo(Parcel parcel) {
        super(parcel);
        p.g(parcel, "parcel");
        this.c = ShareMedia.Type.VIDEO;
        this.b = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
    }
}
