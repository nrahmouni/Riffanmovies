package com.mgs.carparking.basecommon.ui;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class BaseActivity extends AppCompatActivity {
    public boolean a = false;

    @Override // android.app.Activity
    public void onDestroy() {
        this.a = true;
        super.onDestroy();
    }

    @TargetApi(17)
    public final boolean h() {
        return super.isDestroyed();
    }

    public boolean isDestroyedCompatible() {
        return h();
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
    }
}
