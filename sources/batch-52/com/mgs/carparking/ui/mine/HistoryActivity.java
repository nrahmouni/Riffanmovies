package com.mgs.carparking.ui.mine;

import ak.n;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.app.BaseActivity;
import com.mgs.carparking.databinding.ActivityHistoryBinding;
import com.mgs.carparking.dbtable.VideoLookHistoryEntry;
import com.mgs.carparking.model.HISTORYVIEWMODEL;
import com.mgs.carparking.ui.homecontent.videodetail.VideoPlayDetailActivity;
import me.goldze.mvvmhabit.base.BaseApplication;
import u8.a;
import v9.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class HistoryActivity extends BaseActivity<ActivityHistoryBinding, HISTORYVIEWMODEL> {
    public int initContentView(Bundle bundle) {
        return R.layout.activity_history;
    }

    public int initVariableId() {
        return 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(VideoLookHistoryEntry videoLookHistoryEntry) {
        Bundle bundle = new Bundle();
        bundle.putInt("id", videoLookHistoryEntry.getId());
        bundle.putInt("language_type", videoLookHistoryEntry.getVideoType());
        startActivityForResult(VideoPlayDetailActivity.class, bundle);
    }

    /* JADX INFO: renamed from: initViewModel, reason: from bridge method before code generation */
    public HISTORYVIEWMODEL m8initViewModel() {
        return new HISTORYVIEWMODEL(BaseApplication.getInstance(), a.a());
    }

    public void initData() {
        super.initData();
        ((HISTORYVIEWMODEL) ((BaseActivity) this).b).s();
    }

    public void initViewObservable() {
        super.initViewObservable();
        ((HISTORYVIEWMODEL) ((BaseActivity) this).b).p.observe(this, new p(this));
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            ((HISTORYVIEWMODEL) ((BaseActivity) this).b).s();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n.a(this);
    }
}
