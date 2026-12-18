package com.mgs.carparking.ui.mine;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.databinding.FragmentDownloadCompleteBinding;
import com.mgs.carparking.model.DOWNLOADCOMPLETEVIEWMODEL;
import j9.j;
import j9.x;
import me.goldze.mvvmhabit.base.BaseApplication;
import me.goldze.mvvmhabit.base.BaseFragment;
import u8.a;
import v9.c;
import v9.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class DownloadCompleteFragment extends BaseFragment<FragmentDownloadCompleteBinding, DOWNLOADCOMPLETEVIEWMODEL> {
    public int initContentView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return R.layout.fragment_download_complete;
    }

    public int initVariableId() {
        return 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$0(j jVar) throws Exception {
        ((DOWNLOADCOMPLETEVIEWMODEL) ((BaseFragment) this).viewModel).n(jVar.a());
    }

    public static DownloadCompleteFragment newInstance(int i) {
        DownloadCompleteFragment downloadCompleteFragment = new DownloadCompleteFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("resourceType", i);
        downloadCompleteFragment.setArguments(bundle);
        return downloadCompleteFragment;
    }

    /* JADX INFO: renamed from: initViewModel, reason: from bridge method before code generation */
    public DOWNLOADCOMPLETEVIEWMODEL m7initViewModel() {
        return new DOWNLOADCOMPLETEVIEWMODEL(BaseApplication.getInstance(), a.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewObservable$1(x xVar) throws Exception {
        if (xVar.a() == 1) {
            ((DOWNLOADCOMPLETEVIEWMODEL) ((BaseFragment) this).viewModel).g.set(xVar.b().get());
        }
    }

    public void initData() {
        super.initData();
    }

    public void initViewObservable() {
        super.initViewObservable();
        addSubscribe(nj.a.a().d(j.class).subscribe(new c(this)));
        addSubscribe(nj.a.a().d(x.class).subscribe(new d(this)));
    }
}
