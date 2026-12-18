package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: ShareHashtag.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ShareHashtag implements ShareModel {
    public final String a;
    public static final c b = new c(null);
    public static final Parcelable.Creator<ShareHashtag> CREATOR = new b();

    /* JADX INFO: compiled from: ShareHashtag.kt */
    public static final class a {
        public String a;

        public ShareHashtag a() {
            return new ShareHashtag(this, null);
        }

        public final String b() {
            return this.a;
        }

        public a c(ShareHashtag shareHashtag) {
            return shareHashtag == null ? this : e(shareHashtag.a());
        }

        public final a d(Parcel parcel) {
            p.g(parcel, "parcel");
            return c((ShareHashtag) parcel.readParcelable(ShareHashtag.class.getClassLoader()));
        }

        public final a e(String str) {
            this.a = str;
            return this;
        }
    }

    /* JADX INFO: compiled from: ShareHashtag.kt */
    public static final class b implements Parcelable.Creator<ShareHashtag> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public ShareHashtag createFromParcel(Parcel parcel) {
            p.g(parcel, "source");
            return new ShareHashtag(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public ShareHashtag[] newArray(int i) {
            return new ShareHashtag[i];
        }
    }

    /* JADX INFO: compiled from: ShareHashtag.kt */
    public static final class c {
        public c() {
        }

        public /* synthetic */ c(i iVar) {
            this();
        }
    }

    public ShareHashtag(a aVar) {
        this.a = aVar.b();
    }

    public /* synthetic */ ShareHashtag(a aVar, i iVar) {
        this(aVar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        p.g(parcel, "dest");
        parcel.writeString(this.a);
    }

    public ShareHashtag(Parcel parcel) {
        p.g(parcel, "parcel");
        this.a = parcel.readString();
    }
}
