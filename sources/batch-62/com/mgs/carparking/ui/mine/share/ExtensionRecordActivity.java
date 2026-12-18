package com.mgs.carparking.ui.mine.share;

import ak.n;
import android.os.Bundle;
import com.mgs.carparking.app.BaseActivity;
import com.mgs.carparking.databinding.ActivityExtensionRecordBinding;
import com.mgs.carparking.model.EXTENSIONRECORDVIEWMODEL;
import com.unity3d.ads.R;
import me.goldze.mvvmhabit.base.BaseApplication;
import u8.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ExtensionRecordActivity extends BaseActivity<ActivityExtensionRecordBinding, EXTENSIONRECORDVIEWMODEL> {
    public int initContentView(Bundle bundle) {
        return R.layout.activity_extension_record;
    }

    public int initVariableId() {
        return 7;
    }

    /* JADX INFO: renamed from: initViewModel, reason: from bridge method before code generation */
    public EXTENSIONRECORDVIEWMODEL m6initViewModel() {
        return new EXTENSIONRECORDVIEWMODEL(BaseApplication.getInstance(), a.a());
    }

    public void initData() {
        super.initData();
        ((EXTENSIONRECORDVIEWMODEL) ((BaseActivity) this).b).r();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n.a(this);
    }
}
