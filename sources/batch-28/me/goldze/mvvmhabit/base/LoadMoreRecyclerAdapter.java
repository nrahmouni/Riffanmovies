package me.goldze.mvvmhabit.base;

import androidx.databinding.ViewDataBinding;
import me.tatarka.bindingcollectionadapter2.BindingRecyclerViewAdapter;
import mj.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class LoadMoreRecyclerAdapter<T extends e> extends BindingRecyclerViewAdapter<T> {
    public a r;

    public interface a {
        void a();
    }

    /* JADX INFO: renamed from: n, reason: from bridge method before code generation */
    public void f(ViewDataBinding viewDataBinding, int i, int i2, int i3, T t) {
        a aVar;
        super.f(viewDataBinding, i, i2, i3, t);
        if ("loadMore".equals(String.valueOf(t.a())) && (aVar = this.r) != null) {
            aVar.a();
        }
    }
}
