package com.facebook.share.model;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import com.facebook.share.model.ShareMedia;
import com.facebook.share.model.ShareMedia.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import jh.s;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: ShareMedia.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class ShareMedia<M extends ShareMedia<M, B>, B extends a<M, B>> implements ShareModel {
    public final Bundle a;

    /* JADX INFO: compiled from: ShareMedia.kt */
    public enum Type {
        PHOTO,
        VIDEO;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static Type[] valuesCustom() {
            Type[] typeArrValuesCustom = values();
            return (Type[]) Arrays.copyOf(typeArrValuesCustom, typeArrValuesCustom.length);
        }
    }

    /* JADX INFO: compiled from: ShareMedia.kt */
    public static abstract class a<M extends ShareMedia<M, B>, B extends a<M, B>> {
        public static final C0001a b = new C0001a(null);
        public Bundle a = new Bundle();

        /* JADX INFO: renamed from: com.facebook.share.model.ShareMedia$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ShareMedia.kt */
        public static final class C0001a {
            public C0001a() {
            }

            public /* synthetic */ C0001a(i iVar) {
                this();
            }

            public final List<ShareMedia<?, ?>> a(Parcel parcel) {
                p.g(parcel, "parcel");
                Parcelable[] parcelableArray = parcel.readParcelableArray(ShareMedia.class.getClassLoader());
                if (parcelableArray == null) {
                    return s.h();
                }
                ArrayList arrayList = new ArrayList();
                for (Parcelable parcelable : parcelableArray) {
                    if (parcelable instanceof ShareMedia) {
                        arrayList.add(parcelable);
                    }
                }
                return arrayList;
            }
        }

        public final Bundle a() {
            return this.a;
        }

        public B b(M m) {
            return m == null ? this : (B) c(m.a);
        }

        public final B c(Bundle bundle) {
            p.g(bundle, "parameters");
            this.a.putAll(bundle);
            return this;
        }
    }

    public ShareMedia(a<M, B> aVar) {
        p.g(aVar, "builder");
        this.a = new Bundle(aVar.a());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        p.g(parcel, "dest");
        parcel.writeBundle(this.a);
    }

    public ShareMedia(Parcel parcel) {
        p.g(parcel, "parcel");
        Bundle bundle = parcel.readBundle(getClass().getClassLoader());
        this.a = bundle == null ? new Bundle() : bundle;
    }
}
