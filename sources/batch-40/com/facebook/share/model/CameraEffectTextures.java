package com.facebook.share.model;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: CameraEffectTextures.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class CameraEffectTextures implements ShareModel {
    public final Bundle a;
    public static final c b = new c(null);
    public static final Parcelable.Creator<CameraEffectTextures> CREATOR = new b();

    /* JADX INFO: compiled from: CameraEffectTextures.kt */
    public static final class a {
        public final Bundle a = new Bundle();

        public CameraEffectTextures a() {
            return new CameraEffectTextures(this, null);
        }

        public final Bundle b() {
            return this.a;
        }

        public final a c(Parcel parcel) {
            p.g(parcel, "parcel");
            return d((CameraEffectTextures) parcel.readParcelable(CameraEffectTextures.class.getClassLoader()));
        }

        public a d(CameraEffectTextures cameraEffectTextures) {
            if (cameraEffectTextures != null) {
                this.a.putAll(cameraEffectTextures.a);
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: CameraEffectTextures.kt */
    public static final class b implements Parcelable.Creator<CameraEffectTextures> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public CameraEffectTextures createFromParcel(Parcel parcel) {
            p.g(parcel, "parcel");
            return new CameraEffectTextures(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public CameraEffectTextures[] newArray(int i) {
            return new CameraEffectTextures[i];
        }
    }

    /* JADX INFO: compiled from: CameraEffectTextures.kt */
    public static final class c {
        public c() {
        }

        public /* synthetic */ c(i iVar) {
            this();
        }
    }

    public CameraEffectTextures(a aVar) {
        this.a = aVar.b();
    }

    public /* synthetic */ CameraEffectTextures(a aVar, i iVar) {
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

    public CameraEffectTextures(Parcel parcel) {
        p.g(parcel, "parcel");
        this.a = parcel.readBundle(CameraEffectTextures.class.getClassLoader());
    }
}
