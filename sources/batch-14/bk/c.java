package bk;

import android.util.SparseArray;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: compiled from: ItemBinding.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class c<T> {

    @Nullable
    public final d<T> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @LayoutRes
    public int f25c;
    public SparseArray<Object> d;

    @NonNull
    public static <T> c<T> c(int i, @LayoutRes int i2) {
        return new c(null).f(i, i2);
    }

    @NonNull
    public static <T> c<T> d(@NonNull d<T> dVar) {
        if (dVar != null) {
            return new c<>(dVar);
        }
        throw new NullPointerException("onItemBind == null");
    }

    public boolean a(@NonNull ViewDataBinding viewDataBinding, T t) {
        int i = this.f24b;
        if (i == 0) {
            return false;
        }
        if (!viewDataBinding.setVariable(i, t)) {
            e.c(viewDataBinding, this.f24b, this.f25c);
        }
        SparseArray<Object> sparseArray = this.d;
        if (sparseArray == null) {
            return true;
        }
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            int iKeyAt = this.d.keyAt(i2);
            Object objValueAt = this.d.valueAt(i2);
            if (iKeyAt != 0) {
                viewDataBinding.setVariable(iKeyAt, objValueAt);
            }
        }
        return true;
    }

    @LayoutRes
    public final int b() {
        return this.f25c;
    }

    public void e(int i, T t) {
        d<T> dVar = this.a;
        if (dVar != null) {
            this.f24b = -1;
            this.f25c = 0;
            dVar.a(this, i, t);
            if (this.f24b == -1) {
                throw new IllegalStateException("variableId not set in onItemBind()");
            }
            if (this.f25c == 0) {
                throw new IllegalStateException("layoutRes not set in onItemBind()");
            }
        }
    }

    @NonNull
    public final c<T> f(int i, @LayoutRes int i2) {
        this.f24b = i;
        this.f25c = i2;
        return this;
    }

    public final int g() {
        return this.f24b;
    }

    public c(@Nullable d<T> dVar) {
        this.a = dVar;
    }
}
