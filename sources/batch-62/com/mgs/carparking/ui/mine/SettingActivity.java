package com.mgs.carparking.ui.mine;

import ak.n;
import ak.p;
import ak.r;
import android.app.Dialog;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import com.mgs.carparking.app.BaseActivity;
import com.mgs.carparking.databinding.ActivitySettingBinding;
import com.mgs.carparking.databinding.DialogSearchCacheClearBinding;
import com.mgs.carparking.databinding.DialogSettingLogoutBinding;
import com.mgs.carparking.model.SETTINGVIEWMODEL;
import com.unity3d.ads.R;
import da.e;
import da.l0;
import j9.d0;
import me.goldze.mvvmhabit.base.BaseApplication;
import sa.h;
import sj.b;
import u8.a;
import v9.b0;
import v9.c0;
import v9.e0;
import v9.f0;
import v9.g0;
import v9.h0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class SettingActivity extends BaseActivity<ActivitySettingBinding, SETTINGVIEWMODEL> implements View.OnClickListener {
    public DialogSearchCacheClearBinding f;
    public DialogSettingLogoutBinding g;
    public Dialog h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Dialog f15i;
    public String j = "";
    public boolean k = false;
    public long l = 0L;
    public long[] m = new long[4];

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(Void r1) {
        toggleClearHistoryDialog(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(Void r1) {
        toggleLogoutDialog(true);
    }

    public int initContentView(Bundle bundle) {
        return R.layout.activity_setting;
    }

    public int initVariableId() {
        return 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(Void r3) {
        if (e.r(1000L)) {
            new h0().H(this, this, true);
        }
    }

    /* JADX INFO: renamed from: initViewModel, reason: from bridge method before code generation */
    public SETTINGVIEWMODEL m5initViewModel() {
        return new SETTINGVIEWMODEL(BaseApplication.getInstance(), a.a());
    }

    public final void q() {
        long[] jArr = this.m;
        System.arraycopy(jArr, 1, jArr, 0, jArr.length - 1);
        long[] jArr2 = this.m;
        jArr2[jArr2.length - 1] = SystemClock.uptimeMillis();
        if (this.m[0] >= SystemClock.uptimeMillis() - 3000) {
            this.m = new long[4];
            p.b("channel：" + this.j);
        }
    }

    public void toggleClearHistoryDialog(boolean z) {
        if (z) {
            if (this.h == null) {
                this.h = h.a(this, this.f.getRoot(), true);
            }
            this.h.show();
        } else {
            Dialog dialog = this.h;
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }

    public void toggleLogoutDialog(boolean z) {
        if (z) {
            if (this.f15i == null) {
                this.f15i = h.a(this, this.g.getRoot(), true);
            }
            this.f15i.show();
        } else {
            Dialog dialog = this.f15i;
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(Boolean bool) {
        if (bool.booleanValue()) {
            try {
                da.h.a(this);
                ((SETTINGVIEWMODEL) ((BaseActivity) this).b).q.set(da.h.e(this) + "");
                p.b(r.a().getResources().getString(R.string.str_success));
            } catch (Exception unused) {
            }
        }
        Dialog dialog = this.h;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(Boolean bool) {
        if (bool.booleanValue()) {
            if (b.a(this)) {
                ((SETTINGVIEWMODEL) ((BaseActivity) this).b).t.set(Boolean.FALSE);
                l0.F0(0);
                l0.X0(0);
                l0.b1(0L);
                l0.Y0(0);
                l0.Z0("");
                l0.U0("");
                nj.a.a().b(new d0());
                Dialog dialog = this.f15i;
                if (dialog != null) {
                    dialog.dismiss();
                    return;
                }
                return;
            }
            p.b(r.a().getResources().getString(R.string.text_toast_nonet));
            return;
        }
        Dialog dialog2 = this.f15i;
        if (dialog2 != null) {
            dialog2.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(Void r1) {
        q();
    }

    public void initData() {
        super.initData();
        this.j = e.f(BaseApplication.getInstance());
        if (l0.U() > 0) {
            this.l = l0.U() / 1000;
        }
        DialogSearchCacheClearBinding dialogSearchCacheClearBinding = (DialogSearchCacheClearBinding) DataBindingUtil.inflate(LayoutInflater.from(this), R.layout.dialog_search_cache_clear, null, false);
        this.f = dialogSearchCacheClearBinding;
        dialogSearchCacheClearBinding.a((SETTINGVIEWMODEL) ((BaseActivity) this).b);
        DialogSettingLogoutBinding dialogSettingLogoutBinding = (DialogSettingLogoutBinding) DataBindingUtil.inflate(LayoutInflater.from(this), R.layout.dialog_setting_logout, null, false);
        this.g = dialogSettingLogoutBinding;
        dialogSettingLogoutBinding.a((SETTINGVIEWMODEL) ((BaseActivity) this).b);
        try {
            ((SETTINGVIEWMODEL) ((BaseActivity) this).b).q.set(da.h.e(this) + "");
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public void initViewObservable() {
        super.initViewObservable();
        ((SETTINGVIEWMODEL) ((BaseActivity) this).b).o.observe(this, new b0(this));
        ((SETTINGVIEWMODEL) ((BaseActivity) this).b).A.observe(this, new c0(this));
        ((SETTINGVIEWMODEL) ((BaseActivity) this).b).p.observe(this, new v9.d0(this));
        ((SETTINGVIEWMODEL) ((BaseActivity) this).b).B.observe(this, new e0(this));
        ((SETTINGVIEWMODEL) ((BaseActivity) this).b).r.observe(this, new f0(this));
        ((SETTINGVIEWMODEL) ((BaseActivity) this).b).s.observe(this, new g0(this));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n.a(this);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.h != null) {
            this.h = null;
        }
        if (this.f15i != null) {
            this.f15i = null;
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
    }
}
