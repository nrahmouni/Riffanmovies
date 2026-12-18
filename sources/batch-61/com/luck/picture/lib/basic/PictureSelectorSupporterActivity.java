package com.luck.picture.lib.basic;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.luck.picture.lib.PictureSelectorFragment;
import com.luck.picture.lib.R;
import com.luck.picture.lib.R$color;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.style.SelectMainStyle;
import d8.b;
import l8.q;
import w7.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class PictureSelectorSupporterActivity extends AppCompatActivity {
    public final void h() {
        SelectMainStyle selectMainStyleC = PictureSelectionConfig.S0.c();
        int iP = selectMainStyleC.P();
        int iZ = selectMainStyleC.z();
        boolean zS = selectMainStyleC.S();
        if (!q.c(iP)) {
            iP = ContextCompat.getColor(this, R$color.ps_color_grey);
        }
        if (!q.c(iZ)) {
            iZ = ContextCompat.getColor(this, R$color.ps_color_grey);
        }
        b8.a.a(this, iP, iZ, zS);
    }

    public final void i() {
        w7.a.a(this, PictureSelectorFragment.B, PictureSelectorFragment.d2());
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(f.a(context, PictureSelectionConfig.c().B, PictureSelectionConfig.c().C));
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, PictureSelectionConfig.S0.e().b);
    }

    public void initAppLanguage() {
        PictureSelectionConfig pictureSelectionConfigC = PictureSelectionConfig.c();
        int i = pictureSelectionConfigC.B;
        if (i != -2 && !pictureSelectionConfigC.b) {
            b.d(this, i, pictureSelectionConfigC.C);
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        initAppLanguage();
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        h();
        setContentView(R.layout.ps_activity_container);
        i();
    }
}
