package com.luck.picture.lib.basic;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import c8.i;
import com.luck.picture.lib.PictureOnlyCameraFragment;
import com.luck.picture.lib.PictureSelectorPreviewFragment;
import com.luck.picture.lib.PictureSelectorSystemFragment;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.style.SelectMainStyle;
import java.util.ArrayList;
import l8.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class PictureSelectorTransparentActivity extends AppCompatActivity {
    public final void h() {
        if (PictureSelectionConfig.S0 == null) {
            PictureSelectionConfig.c();
        }
        SelectMainStyle selectMainStyleC = PictureSelectionConfig.S0.c();
        int iP = selectMainStyleC.P();
        int iZ = selectMainStyleC.z();
        boolean zS = selectMainStyleC.S();
        if (!q.c(iP)) {
            iP = ContextCompat.getColor(this, R.color.ps_color_grey);
        }
        if (!q.c(iZ)) {
            iZ = ContextCompat.getColor(this, R.color.ps_color_grey);
        }
        b8.a.a(this, iP, iZ, zS);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        PictureSelectionConfig pictureSelectionConfigC = PictureSelectionConfig.c();
        if (getIntent().getIntExtra("com.luck.picture.lib.mode_type_source", 0) == 2 && !pictureSelectionConfigC.L) {
            overridePendingTransition(0, PictureSelectionConfig.S0.e().b);
        } else {
            overridePendingTransition(0, R.anim.ps_anim_fade_out);
        }
    }

    public final boolean i() {
        if (getIntent().getIntExtra("com.luck.picture.lib.mode_type_source", 0) != 2) {
            return false;
        }
        return true;
    }

    @SuppressLint({"RtlHardcoded"})
    public final void j() {
        Window window = getWindow();
        window.setGravity(51);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.x = 0;
        attributes.y = 0;
        attributes.height = 1;
        attributes.width = 1;
        window.setAttributes(attributes);
    }

    public final void k() {
        String strA1;
        PictureSelectorPreviewFragment pictureSelectorPreviewFragmentA;
        PictureSelectorPreviewFragment pictureSelectorPreviewFragmentP1;
        Fragment fragmentO0;
        int intExtra = getIntent().getIntExtra("com.luck.picture.lib.mode_type_source", 0);
        if (intExtra == 1) {
            strA1 = PictureSelectorSystemFragment.q;
            fragmentO0 = PictureSelectorSystemFragment.d1();
        } else if (intExtra == 2) {
            i iVar = PictureSelectionConfig.X0;
            if (iVar != null) {
                pictureSelectorPreviewFragmentA = iVar.a();
            } else {
                pictureSelectorPreviewFragmentA = null;
            }
            if (pictureSelectorPreviewFragmentA != null) {
                pictureSelectorPreviewFragmentP1 = pictureSelectorPreviewFragmentA;
                strA1 = pictureSelectorPreviewFragmentA.A1();
            } else {
                strA1 = PictureSelectorPreviewFragment.P;
                pictureSelectorPreviewFragmentP1 = PictureSelectorPreviewFragment.P1();
            }
            int intExtra2 = getIntent().getIntExtra("com.luck.picture.lib.current_preview_position", 0);
            ArrayList arrayList = new ArrayList(g8.a.m());
            pictureSelectorPreviewFragmentP1.d2(intExtra2, arrayList.size(), arrayList, getIntent().getBooleanExtra("com.luck.picture.lib.external_preview_display_delete", false));
            fragmentO0 = pictureSelectorPreviewFragmentP1;
        } else {
            strA1 = PictureOnlyCameraFragment.m;
            fragmentO0 = PictureOnlyCameraFragment.O0();
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(strA1);
        if (fragmentFindFragmentByTag != null) {
            supportFragmentManager.beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        w7.a.b(supportFragmentManager, strA1, fragmentO0);
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        h();
        setContentView(R.layout.ps_empty);
        if (!i()) {
            j();
        }
        k();
    }
}
