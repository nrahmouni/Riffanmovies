package com.luck.picture.lib.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.style.BottomNavBarStyle;
import l8.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class PreviewBottomNavBar extends BottomNavBar {
    public PreviewBottomNavBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PreviewBottomNavBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void c() {
        ((BottomNavBar) this).a.setVisibility(8);
        ((BottomNavBar) this).b.setOnClickListener(this);
        ((BottomNavBar) this).b.setVisibility(PictureSelectionConfig.Y0 != null ? 0 : 8);
    }

    public TextView getEditor() {
        return ((BottomNavBar) this).b;
    }

    public void i(boolean z) {
        ((BottomNavBar) this).b.setVisibility((PictureSelectionConfig.Y0 == null || z) ? 8 : 0);
    }

    public void f() {
        super.f();
        BottomNavBarStyle bottomNavBarStyleB = PictureSelectionConfig.S0.b();
        if (q.c(bottomNavBarStyleB.j())) {
            setBackgroundColor(bottomNavBarStyleB.j());
        } else if (q.b(bottomNavBarStyleB.d())) {
            setBackgroundColor(bottomNavBarStyleB.d());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        BottomNavBar.b bVar;
        super.onClick(view);
        if (view.getId() == R$id.ps_tv_editor && (bVar = ((BottomNavBar) this).e) != null) {
            bVar.b();
        }
    }
}
