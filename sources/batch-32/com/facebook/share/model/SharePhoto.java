package com.facebook.share.model;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: SharePhoto.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class SharePhoto extends ShareMedia<SharePhoto, a> {
    public final Bitmap b;
    public final Uri c;
    public final boolean d;
    public final String e;
    public final ShareMedia.Type f;
    public static final c g = new c(null);
    public static final Parcelable.Creator<SharePhoto> CREATOR = new b();

    /* JADX INFO: compiled from: SharePhoto.kt */
    public static final class a extends ShareMedia.a<SharePhoto, a> {
        public static final C0017a g = new C0017a(null);
        public Bitmap c;
        public Uri d;
        public boolean e;
        public String f;

        /* JADX INFO: renamed from: com.facebook.share.model.SharePhoto$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SharePhoto.kt */
        public static final class C0017a {
            public C0017a() {
            }

            public /* synthetic */ C0017a(i iVar) {
                this();
            }

            public final List<SharePhoto> a(Parcel parcel) {
                p.g(parcel, "parcel");
                List listA = ShareMedia.a.b.a(parcel);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listA) {
                    if (obj instanceof SharePhoto) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }

            public final void b(Parcel parcel, int i, List<SharePhoto> list) {
                p.g(parcel, "out");
                p.g(list, "photos");
                Object[] array = list.toArray(new SharePhoto[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                parcel.writeParcelableArray((SharePhoto[]) array, i);
            }
        }

        public SharePhoto d() {
            return new SharePhoto(this, null);
        }

        public final Bitmap e() {
            return this.c;
        }

        public final String f() {
            return this.f;
        }

        public final Uri g() {
            return this.d;
        }

        public final boolean h() {
            return this.e;
        }

        public a i(SharePhoto sharePhoto) {
            return sharePhoto == null ? this : ((a) super.b(sharePhoto)).k(sharePhoto.b()).m(sharePhoto.d()).n(sharePhoto.e()).l(sharePhoto.c());
        }

        public final a j(Parcel parcel) {
            p.g(parcel, "parcel");
            return i((SharePhoto) parcel.readParcelable(SharePhoto.class.getClassLoader()));
        }

        public final a k(Bitmap bitmap) {
            this.c = bitmap;
            return this;
        }

        public final a l(String str) {
            this.f = str;
            return this;
        }

        public final a m(Uri uri) {
            this.d = uri;
            return this;
        }

        public final a n(boolean z) {
            this.e = z;
            return this;
        }
    }

    /* JADX INFO: compiled from: SharePhoto.kt */
    public static final class b implements Parcelable.Creator<SharePhoto> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public SharePhoto createFromParcel(Parcel parcel) {
            p.g(parcel, "source");
            return new SharePhoto(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public SharePhoto[] newArray(int i) {
            return new SharePhoto[i];
        }
    }

    /* JADX INFO: compiled from: SharePhoto.kt */
    public static final class c {
        public c() {
        }

        public /* synthetic */ c(i iVar) {
            this();
        }
    }

    public SharePhoto(a aVar) {
        super(aVar);
        this.f = ShareMedia.Type.PHOTO;
        this.b = aVar.e();
        this.c = aVar.g();
        this.d = aVar.h();
        this.e = aVar.f();
    }

    public /* synthetic */ SharePhoto(a aVar, i iVar) {
        this(aVar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Bitmap b() {
        return this.b;
    }

    public final String c() {
        return this.e;
    }

    public final Uri d() {
        return this.c;
    }

    public final boolean e() {
        return this.d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        p.g(parcel, "out");
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.b, 0);
        parcel.writeParcelable(this.c, 0);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeString(this.e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharePhoto(Parcel parcel) {
        super(parcel);
        p.g(parcel, "parcel");
        this.f = ShareMedia.Type.PHOTO;
        this.b = (Bitmap) parcel.readParcelable(Bitmap.class.getClassLoader());
        this.c = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.d = parcel.readByte() != 0;
        this.e = parcel.readString();
    }
}
