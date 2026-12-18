package em;

import org.fourthline.cling.support.model.RecordMediumWriteStatus;
import org.fourthline.cling.support.model.StorageMedium;

/* JADX INFO: compiled from: MediaInfo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class c {
    public String a;
    public String b;
    public String c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public org.fourthline.cling.model.types.b f50e;
    public String f;
    public StorageMedium g;
    public StorageMedium h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RecordMediumWriteStatus f51i;

    public c() {
        this.a = "";
        this.b = "";
        this.c = "NOT_IMPLEMENTED";
        this.d = "NOT_IMPLEMENTED";
        this.f50e = new org.fourthline.cling.model.types.b(0L);
        this.f = "00:00:00";
        this.g = StorageMedium.NONE;
        this.h = StorageMedium.NOT_IMPLEMENTED;
        this.f51i = RecordMediumWriteStatus.NOT_IMPLEMENTED;
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.f;
    }

    public String d() {
        return this.c;
    }

    public String e() {
        return this.d;
    }

    public org.fourthline.cling.model.types.b f() {
        return this.f50e;
    }

    public StorageMedium g() {
        return this.h;
    }

    public RecordMediumWriteStatus h() {
        return this.f51i;
    }

    public c(String str, String str2) {
        this.a = "";
        this.b = "";
        this.c = "NOT_IMPLEMENTED";
        this.d = "NOT_IMPLEMENTED";
        this.f50e = new org.fourthline.cling.model.types.b(0L);
        this.f = "00:00:00";
        this.g = StorageMedium.NONE;
        this.h = StorageMedium.NOT_IMPLEMENTED;
        this.f51i = RecordMediumWriteStatus.NOT_IMPLEMENTED;
        this.a = str;
        this.b = str2;
    }
}
