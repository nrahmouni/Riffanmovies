package z9;

import androidx.lifecycle.Observer;
import com.mgs.carparking.netbean.ExtensionShareEntry;
import com.mgs.carparking.ui.mine.share.ExtensionShareActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class b implements Observer {
    public final /* synthetic */ ExtensionShareActivity a;

    public /* synthetic */ b(ExtensionShareActivity extensionShareActivity) {
        this.a = extensionShareActivity;
    }

    public final void onChanged(Object obj) {
        ExtensionShareActivity.l(this.a, (ExtensionShareEntry) obj);
    }
}
