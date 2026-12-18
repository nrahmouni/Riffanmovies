package tc;

import android.app.Activity;
import android.content.DialogInterface;

/* JADX INFO: compiled from: FinishListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class b implements DialogInterface.OnClickListener, DialogInterface.OnCancelListener {
    public final Activity a;

    public final void a() {
        this.a.finish();
    }

    public b(Activity activity) {
        this.a = activity;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        a();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        a();
    }
}
