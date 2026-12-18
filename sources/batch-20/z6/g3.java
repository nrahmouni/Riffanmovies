package z6;

import android.content.DialogInterface;
import android.webkit.JsResult;
import com.inmobi.media.Ua;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class g3 implements DialogInterface.OnClickListener {
    public final /* synthetic */ JsResult a;

    public /* synthetic */ g3(JsResult jsResult) {
        this.a = jsResult;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Ua.a(this.a, dialogInterface, i);
    }
}
