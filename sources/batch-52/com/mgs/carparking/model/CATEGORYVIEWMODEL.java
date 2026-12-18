package com.mgs.carparking.model;

import android.app.Application;
import androidx.annotation.NonNull;
import com.mgs.carparking.ui.homecontent.videosearch.SearchContentVideoActivity;
import me.goldze.mvvmhabit.base.BaseViewModel;
import oj.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class CATEGORYVIEWMODEL extends BaseViewModel<z8.a> {
    public b e;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() {
        startActivity(SearchContentVideoActivity.class);
    }

    public CATEGORYVIEWMODEL(@NonNull Application application, z8.a aVar) {
        super(application, aVar);
        this.e = new b(new i9.a(this));
    }
}
