package com.android.cast.dlna.dmr;

import android.os.Parcel;
import android.os.Parcelable;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: RenderControl.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class CastAction implements Parcelable {
    public static final a CREATOR = new a(null);
    public String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f47b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f48c;
    public String d;
    public String e;

    /* JADX INFO: compiled from: RenderControl.kt */
    public static final class a implements Parcelable.Creator<CastAction> {
        public a() {
        }

        public /* synthetic */ a(i iVar) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public CastAction createFromParcel(Parcel parcel) {
            p.g(parcel, "parcel");
            return new CastAction(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public CastAction[] newArray(int i) {
            return new CastAction[i];
        }
    }

    public CastAction() {
        this(null, null, null, null, null, 31, null);
    }

    public CastAction(String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.f47b = str2;
        this.f48c = str3;
        this.d = str4;
        this.e = str5;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String a() {
        return this.e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        p.g(parcel, "parcel");
        parcel.writeString(this.a);
        parcel.writeString(this.f47b);
        parcel.writeString(this.f48c);
        parcel.writeString(this.d);
    }

    public /* synthetic */ CastAction(String str, String str2, String str3, String str4, String str5, int i, i iVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CastAction(Parcel parcel) {
        this(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), null, 16, null);
        p.g(parcel, "parcel");
    }
}
