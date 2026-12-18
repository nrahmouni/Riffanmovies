package com.ruffian.library.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatEditText;
import fb.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class REditText extends AppCompatEditText {
    public c a;

    public c getHelper() {
        return this.a;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        c cVar = this.a;
        if (cVar != null) {
            cVar.H(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView, android.view.View
    public void setSelected(boolean z) {
        c cVar = this.a;
        if (cVar != null) {
            cVar.S(z);
        }
        super.setSelected(z);
    }

    public REditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new c(context, this, attributeSet);
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        c cVar = this.a;
        if (cVar != null) {
            cVar.K(z);
        }
    }
}
