package em;

import org.fourthline.cling.support.model.RecordQualityMode;
import org.fourthline.cling.support.model.StorageMedium;

/* JADX INFO: compiled from: DeviceCapabilities.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class b {
    public StorageMedium[] a;
    public StorageMedium[] b = {StorageMedium.NOT_IMPLEMENTED};
    public RecordQualityMode[] c = {RecordQualityMode.NOT_IMPLEMENTED};

    public StorageMedium[] a() {
        return this.a;
    }

    public StorageMedium[] b() {
        return this.b;
    }

    public RecordQualityMode[] c() {
        return this.c;
    }

    public b(StorageMedium[] storageMediumArr) {
        this.a = storageMediumArr;
    }
}
