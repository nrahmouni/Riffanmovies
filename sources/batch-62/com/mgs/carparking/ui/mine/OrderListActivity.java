package com.mgs.carparking.ui.mine;

import ak.n;
import android.os.Bundle;
import com.mgs.carparking.app.BaseActivity;
import com.mgs.carparking.databinding.ActivityOrderListBinding;
import com.mgs.carparking.model.ORDERLISTVIEWMODEL;
import com.unity3d.ads.R;
import me.goldze.mvvmhabit.base.BaseApplication;
import u8.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class OrderListActivity extends BaseActivity<ActivityOrderListBinding, ORDERLISTVIEWMODEL> {
    public int initContentView(Bundle bundle) {
        return R.layout.activity_order_list;
    }

    public int initVariableId() {
        return 7;
    }

    /* JADX INFO: renamed from: initViewModel, reason: from bridge method before code generation */
    public ORDERLISTVIEWMODEL m4initViewModel() {
        return new ORDERLISTVIEWMODEL(BaseApplication.getInstance(), a.a());
    }

    public void initData() {
        super.initData();
        ((ORDERLISTVIEWMODEL) ((BaseActivity) this).b).r();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n.a(this);
    }
}
