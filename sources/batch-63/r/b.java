package r;

import android.view.View;
import chuangyuan.ycj.videolibrary.offline.TrackSelectionDialog;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class b implements View.OnClickListener {
    public final /* synthetic */ TrackSelectionDialog a;

    public /* synthetic */ b(TrackSelectionDialog trackSelectionDialog) {
        this.a = trackSelectionDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        TrackSelectionDialog.d(this.a, view);
    }
}
