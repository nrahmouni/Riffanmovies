package me.goldze.mvvmhabit.base;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class ViewModelFactory extends ViewModelProvider.NewInstanceFactory {
    public final Application a;

    public <T extends ViewModel> T create(Class<T> cls) {
        return new BaseViewModel(this.a);
    }
}
