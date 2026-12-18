package com.mgs.carparking.ui.mine.feedback;

import ak.n;
import android.os.Bundle;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.app.BaseActivity;
import com.mgs.carparking.databinding.ActivityFeedbackRecordBinding;
import com.mgs.carparking.model.FEEDBACKRECORDVIEWMODEL;
import me.goldze.mvvmhabit.base.BaseApplication;
import u8.a;
import x9.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class FeedbackRecordActivity extends BaseActivity<ActivityFeedbackRecordBinding, FEEDBACKRECORDVIEWMODEL> {
    public int initContentView(Bundle bundle) {
        return R.layout.activity_feedback_record;
    }

    public int initVariableId() {
        return 7;
    }

    /* JADX INFO: renamed from: initViewModel, reason: from bridge method before code generation */
    public FEEDBACKRECORDVIEWMODEL m4initViewModel() {
        return new FEEDBACKRECORDVIEWMODEL(BaseApplication.getInstance(), a.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(String str) {
        da.a.a(this, str);
    }

    public void initData() {
        super.initData();
        ((FEEDBACKRECORDVIEWMODEL) ((BaseActivity) this).b).t();
    }

    public void initViewObservable() {
        super.initViewObservable();
        ((FEEDBACKRECORDVIEWMODEL) ((BaseActivity) this).b).q.observe(this, new e(this));
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n.a(this);
    }
}
