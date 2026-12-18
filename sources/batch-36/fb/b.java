package fb;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;

/* JADX INFO: compiled from: RCheckHelper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class b extends c {
    @Override // fb.c
    public boolean F() {
        View view = ((a) this).F0;
        if (view != null) {
            return ((CompoundButton) view).isChecked();
        }
        return false;
    }

    public b(Context context, CompoundButton compoundButton, AttributeSet attributeSet) {
        super(context, compoundButton, attributeSet);
    }
}
