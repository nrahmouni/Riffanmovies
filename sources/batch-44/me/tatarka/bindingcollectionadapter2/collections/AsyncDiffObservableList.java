package me.tatarka.bindingcollectionadapter2.collections;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ListChangeRegistry;
import androidx.databinding.ObservableList;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.ListUpdateCallback;
import java.util.AbstractList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class AsyncDiffObservableList<T> extends AbstractList<T> implements ObservableList<T> {
    public final AsyncListDiffer<T> a;
    public final ListChangeRegistry b = new ListChangeRegistry();

    public class a implements ListUpdateCallback {
        public a() {
        }

        public void onChanged(int i, int i2, Object obj) {
            AsyncDiffObservableList.this.b.notifyChanged(AsyncDiffObservableList.this, i, i2);
        }

        public void onInserted(int i, int i2) {
            AsyncDiffObservableList.this.b.notifyInserted(AsyncDiffObservableList.this, i, i2);
        }

        public void onMoved(int i, int i2) {
            AsyncDiffObservableList.this.b.notifyMoved(AsyncDiffObservableList.this, i, i2, 1);
        }

        public void onRemoved(int i, int i2) {
            AsyncDiffObservableList.this.b.notifyRemoved(AsyncDiffObservableList.this, i, i2);
        }
    }

    public void addOnListChangedCallback(@NonNull ObservableList.OnListChangedCallback<? extends ObservableList<T>> onListChangedCallback) {
        this.b.add(onListChangedCallback);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(@Nullable Object obj) {
        if (obj instanceof AsyncDiffObservableList) {
            return this.a.getCurrentList().equals(((AsyncDiffObservableList) obj).a.getCurrentList());
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int i) {
        return (T) this.a.getCurrentList().get(i);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        return this.a.getCurrentList().hashCode();
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        return this.a.getCurrentList().indexOf(obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        return this.a.getCurrentList().lastIndexOf(obj);
    }

    @Override // java.util.AbstractList, java.util.List
    @NonNull
    public ListIterator<T> listIterator(int i) {
        return this.a.getCurrentList().listIterator(i);
    }

    public void removeOnListChangedCallback(@NonNull ObservableList.OnListChangedCallback<? extends ObservableList<T>> onListChangedCallback) {
        this.b.remove(onListChangedCallback);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.a.getCurrentList().size();
    }

    @Override // java.util.AbstractList, java.util.List
    @NonNull
    public List<T> subList(int i, int i2) {
        return this.a.getCurrentList().subList(i, i2);
    }

    public void update(@Nullable List<T> list) {
        this.a.submitList(list);
    }

    public AsyncDiffObservableList(@NonNull AsyncDifferConfig<T> asyncDifferConfig) {
        this.a = new AsyncListDiffer<>(new a(), asyncDifferConfig);
    }
}
