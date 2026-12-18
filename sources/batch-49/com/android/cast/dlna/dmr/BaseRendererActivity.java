package com.android.cast.dlna.dmr;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import androidx.appcompat.app.AppCompatActivity;
import fi.b0;
import wh.p;
import y.b;

/* JADX INFO: compiled from: BaseRendererActivity.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class BaseRendererActivity extends AppCompatActivity {
    public DLNARendererService a;
    public final ServiceConnection b = new a();

    /* JADX INFO: compiled from: BaseRendererActivity.kt */
    public static final class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            p.g(componentName, "name");
            p.g(iBinder, "service");
            BaseRendererActivity.this.a = ((b) iBinder).a();
            BaseRendererActivity.this.onServiceConnected();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            p.g(componentName, "name");
            BaseRendererActivity.this.a = null;
        }
    }

    public void onServiceConnected() {
    }

    @Override // android.app.Activity
    public void onDestroy() {
        unbindService(this.b);
        DLNARendererService dLNARendererService = this.a;
        if (dLNARendererService != null) {
            dLNARendererService.e(null);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        p.g(intent, "newIntent");
        super.onNewIntent(intent);
        setIntent(intent);
        CastAction castActionH = h();
        String strA = castActionH != null ? castActionH.a() : null;
        if (strA == null || b0.k0(strA)) {
            return;
        }
        finish();
    }

    public final CastAction h() {
        return (CastAction) getIntent().getParcelableExtra("extra.castAction");
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        String strA;
        boolean z;
        super.onCreate(bundle);
        CastAction castActionH = h();
        if (castActionH != null) {
            strA = castActionH.a();
        } else {
            strA = null;
        }
        if (strA != null && !b0.k0(strA)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            finish();
        } else {
            bindService(new Intent(this, (Class<?>) DLNARendererService.class), this.b, 1);
        }
    }
}
