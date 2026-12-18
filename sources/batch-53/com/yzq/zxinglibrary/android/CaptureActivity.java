package com.yzq.zxinglibrary.android;

import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.FeatureInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.safedk.android.utils.Logger;
import com.yzq.zxinglibrary.R;
import com.yzq.zxinglibrary.bean.ZxingConfig;
import com.yzq.zxinglibrary.view.ViewfinderView;
import io.bidmachine.media3.extractor.ts.TsExtractor;
import java.io.IOException;
import tc.b;
import tc.c;
import vc.d;
import vc.e;
import vc.g;
import w5.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class CaptureActivity extends AppCompatActivity implements SurfaceHolder.Callback, View.OnClickListener {
    public static final String o = CaptureActivity.class.getSimpleName();
    public SurfaceView a;
    public ViewfinderView b;
    public AppCompatImageView c;
    public ZxingConfig config;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f54d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AppCompatImageView f55e;
    public LinearLayoutCompat f;
    public LinearLayoutCompat g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public LinearLayoutCompat f56h;
    public boolean i;
    public c j;
    public tc.a k;
    public uc.c l;
    public CaptureActivityHandler m;
    public SurfaceHolder n;

    public class a implements d {
        public a() {
        }

        public void a(i iVar) {
            CaptureActivity.this.handleDecode(iVar);
        }

        public void b() {
            Toast.makeText(CaptureActivity.this, R.string.scan_failed_tip, 0).show();
        }
    }

    public static boolean isSupportCameraLedFlash(PackageManager packageManager) {
        FeatureInfo[] systemAvailableFeatures;
        if (packageManager != null && (systemAvailableFeatures = packageManager.getSystemAvailableFeatures()) != null) {
            for (FeatureInfo featureInfo : systemAvailableFeatures) {
                if (featureInfo != null && "android.hardware.camera.flash".equals(featureInfo.name)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void safedk_ComponentActivity_startActivityForResult_400537aeb948a6492f65a13e4d0b0824(ComponentActivity p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.i = false;
    }

    static {
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
    }

    public void drawViewfinder() {
        this.b.g();
    }

    public uc.c getCameraManager() {
        return this.l;
    }

    public Handler getHandler() {
        return this.m;
    }

    public ViewfinderView getViewfinderView() {
        return this.b;
    }

    public final void h() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("扫一扫");
        builder.setMessage(getString(R.string.msg_camera_framework_bug));
        builder.setPositiveButton(R.string.button_ok, new b(this));
        builder.setOnCancelListener(new b(this));
        builder.show();
    }

    public void handleDecode(i iVar) {
        this.j.e();
        this.k.d();
        Intent intent = getIntent();
        intent.putExtra("codedContent", iVar.f());
        setResult(-1, intent);
        finish();
    }

    public final void i(SurfaceHolder surfaceHolder) {
        if (surfaceHolder == null) {
            throw new IllegalStateException("No SurfaceHolder provided");
        }
        if (this.l.e()) {
            return;
        }
        try {
            this.l.f(surfaceHolder);
            if (this.m == null) {
                this.m = new CaptureActivityHandler(this, this.l);
            }
        } catch (IOException e2) {
            Log.w(o, e2);
            h();
        } catch (RuntimeException e4) {
            Log.w(o, "Unexpected error initializing camera", e4);
            h();
        }
    }

    public final void j() {
        SurfaceView surfaceView = (SurfaceView) findViewById(R.id.preview_view);
        this.a = surfaceView;
        surfaceView.setOnClickListener(this);
        ViewfinderView viewfinderView = (ViewfinderView) findViewById(R.id.viewfinder_view);
        this.b = viewfinderView;
        viewfinderView.setZxingConfig(this.config);
        AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById(R.id.backIv);
        this.f55e = appCompatImageView;
        appCompatImageView.setOnClickListener(this);
        this.c = (AppCompatImageView) findViewById(R.id.flashLightIv);
        this.f54d = (TextView) findViewById(R.id.flashLightTv);
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) findViewById(R.id.flashLightLayout);
        this.f = linearLayoutCompat;
        linearLayoutCompat.setOnClickListener(this);
        LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) findViewById(R.id.albumLayout);
        this.g = linearLayoutCompat2;
        linearLayoutCompat2.setOnClickListener(this);
        LinearLayoutCompat linearLayoutCompat3 = (LinearLayoutCompat) findViewById(R.id.bottomLayout);
        this.f56h = linearLayoutCompat3;
        k(linearLayoutCompat3, this.config.isShowbottomLayout());
        k(this.f, this.config.isShowFlashLight());
        k(this.g, this.config.isShowAlbum());
        if (isSupportCameraLedFlash(getPackageManager())) {
            this.f.setVisibility(0);
        } else {
            this.f.setVisibility(8);
        }
    }

    public final void k(View view, boolean z) {
        if (z) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        this.j.h();
        this.b.j();
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onPause() {
        Log.i("CaptureActivity", "onPause");
        CaptureActivityHandler captureActivityHandler = this.m;
        if (captureActivityHandler != null) {
            captureActivityHandler.a();
            this.m = null;
        }
        this.j.f();
        this.k.close();
        this.l.b();
        if (!this.i) {
            this.n.removeCallback(this);
        }
        super.onPause();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        if (this.i) {
            return;
        }
        this.i = true;
        i(surfaceHolder);
    }

    public void switchFlashImg(int i) {
        if (i == 8) {
            this.c.setImageResource(R.drawable.ic_open);
            this.f54d.setText(R.string.close_flash);
        } else {
            this.c.setImageResource(R.drawable.ic_close);
            this.f54d.setText(R.string.open_flash);
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 10 && i2 == -1) {
            new e(g.b(this, intent.getData()), new a()).run();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.flashLightLayout) {
            this.l.k(this.m);
            return;
        }
        if (id == R.id.albumLayout) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.PICK");
            intent.setType("image/*");
            safedk_ComponentActivity_startActivityForResult_400537aeb948a6492f65a13e4d0b0824(this, intent, 10);
            return;
        }
        if (id == R.id.backIv) {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.addFlags(TsExtractor.TS_STREAM_TYPE_DC2_H262);
        window.setStatusBarColor(-16777216);
        try {
            this.config = (ZxingConfig) getIntent().getExtras().get("zxingConfig");
        } catch (Exception e2) {
            Log.i("config", e2.toString());
        }
        if (this.config == null) {
            this.config = new ZxingConfig();
        }
        setContentView(R.layout.activity_capture);
        j();
        this.i = false;
        this.j = new c(this);
        tc.a aVar = new tc.a(this);
        this.k = aVar;
        aVar.e(this.config.isPlayBeep());
        this.k.f(this.config.isShake());
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        uc.c cVar = new uc.c(getApplication(), this.config);
        this.l = cVar;
        this.b.setCameraManager(cVar);
        this.m = null;
        SurfaceHolder holder = this.a.getHolder();
        this.n = holder;
        if (this.i) {
            i(holder);
        } else {
            holder.addCallback(this);
        }
        this.k.h();
        this.j.g();
    }
}
