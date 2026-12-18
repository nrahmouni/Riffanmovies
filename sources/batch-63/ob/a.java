package ob;

import android.graphics.PointF;
import android.view.View;
import nb.i;

/* JADX INFO: compiled from: SimpleBoundaryDecider.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class a implements i {
    public PointF a;
    public i b;
    public boolean c = true;

    public boolean a(View view) {
        i iVar = this.b;
        return iVar != null ? iVar.a(view) : pb.b.a(view, this.a, this.c);
    }

    public boolean b(View view) {
        i iVar = this.b;
        return iVar != null ? iVar.b(view) : pb.b.b(view, this.a);
    }
}
