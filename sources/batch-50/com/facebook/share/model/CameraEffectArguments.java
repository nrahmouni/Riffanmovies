package com.facebook.share.model;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: CameraEffectArguments.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class CameraEffectArguments implements ShareModel {
    public final Bundle a;
    public static final c b = new c(null);
    public static final Parcelable.Creator<CameraEffectArguments> CREATOR = new b();

    /* JADX INFO: compiled from: CameraEffectArguments.kt */
    public static final class a {
        public final Bundle a = new Bundle();

        public CameraEffectArguments a() {
            return new CameraEffectArguments(this, null);
        }

        public final Bundle b() {
            return this.a;
        }

        public final a c(Parcel parcel) {
            p.g(parcel, "parcel");
            return d((CameraEffectArguments) parcel.readParcelable(CameraEffectArguments.class.getClassLoader()));
        }

        public a d(CameraEffectArguments cameraEffectArguments) {
            if (cameraEffectArguments != null) {
                this.a.putAll(cameraEffectArguments.a);
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: CameraEffectArguments.kt */
    public static final class b implements Parcelable.Creator<CameraEffectArguments> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public CameraEffectArguments createFromParcel(Parcel parcel) {
            p.g(parcel, "parcel");
            return new CameraEffectArguments(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public CameraEffectArguments[] newArray(int i) {
            return new CameraEffectArguments[i];
        }
    }

    /* JADX INFO: compiled from: CameraEffectArguments.kt */
    public static final class c {
        public c() {
        }

        public /* synthetic */ c(i iVar) {
            this();
        }
    }

    public CameraEffectArguments(a aVar) {
        this.a = aVar.b();
    }

    public /* synthetic */ CameraEffectArguments(a aVar, i iVar) {
        this(aVar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        p.g(parcel, "out");
        parcel.writeBundle(this.a);
    }

    public CameraEffectArguments(Parcel parcel) {
        p.g(parcel, "parcel");
        this.a = parcel.readBundle(CameraEffectArguments.class.getClassLoader());
    }
}
