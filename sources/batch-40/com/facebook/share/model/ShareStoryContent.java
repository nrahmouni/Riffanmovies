package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import jh.b0;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: ShareStoryContent.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ShareStoryContent extends ShareContent<ShareStoryContent, Object> {
    public final ShareMedia<?, ?> g;
    public final SharePhoto h;
    public final List<String> i;
    public final String j;
    public static final b k = new b(null);
    public static final Parcelable.Creator<ShareStoryContent> CREATOR = new a();

    /* JADX INFO: compiled from: ShareStoryContent.kt */
    public static final class a implements Parcelable.Creator<ShareStoryContent> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public ShareStoryContent createFromParcel(Parcel parcel) {
            p.g(parcel, "parcel");
            return new ShareStoryContent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public ShareStoryContent[] newArray(int i) {
            return new ShareStoryContent[i];
        }
    }

    /* JADX INFO: compiled from: ShareStoryContent.kt */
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
    public ShareStoryContent(Parcel parcel) {
        super(parcel);
        p.g(parcel, "parcel");
        this.g = (ShareMedia) parcel.readParcelable(ShareMedia.class.getClassLoader());
        this.h = (SharePhoto) parcel.readParcelable(SharePhoto.class.getClassLoader());
        this.i = a(parcel);
        this.j = parcel.readString();
    }

    private final List<String> a(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        if (arrayList.isEmpty()) {
            return null;
        }
        return b0.B0(arrayList);
    }

    public final List<String> b() {
        List<String> list = this.i;
        if (list == null) {
            return null;
        }
        return b0.B0(list);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        p.g(parcel, "out");
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.g, 0);
        parcel.writeParcelable(this.h, 0);
        parcel.writeStringList(b());
        parcel.writeString(this.j);
    }
}
