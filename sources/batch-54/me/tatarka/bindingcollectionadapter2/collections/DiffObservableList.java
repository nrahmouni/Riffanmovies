package me.tatarka.bindingcollectionadapter2.collections;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ListChangeRegistry;
import androidx.databinding.ObservableList;
import androidx.recyclerview.widget.DiffUtil;
import java.util.AbstractList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class DiffObservableList<T> extends AbstractList<T> implements ObservableList<T> {
    public final Object a;
    public List<T> b;
    public final DiffUtil.ItemCallback<T> c;
    public final boolean d;
    public final ListChangeRegistry e;

    public class a extends DiffUtil.Callback {
        public final /* synthetic */ List a;
        public final /* synthetic */ List b;

        public a(List list, List list2) {
            this.a = list;
            this.b = list2;
        }

        public boolean areContentsTheSame(int i, int i2) {
            Object obj = this.a.get(i);
            Object obj2 = this.b.get(i2);
            if (obj == null || obj2 == null) {
                return true;
            }
            return DiffObservableList.this.c.areContentsTheSame(obj, obj2);
        }

        public boolean areItemsTheSame(int i, int i2) {
            Object obj = this.a.get(i);
            Object obj2 = this.b.get(i2);
            if (obj == null || obj2 == null) {
                return obj == null && obj2 == null;
            }
            return DiffObservableList.this.c.areItemsTheSame(obj, obj2);
        }

        @Nullable
        public Object getChangePayload(int i, int i2) {
            return DiffObservableList.this.c.getChangePayload(this.a.get(i), this.b.get(i2));
        }

        public int getNewListSize() {
            List list = this.b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public int getOldListSize() {
            return this.a.size();
        }
    }

    @MainThread
    public void update(@NonNull List<T> list, @NonNull DiffUtil.DiffResult diffResult) {
        synchronized (this.a) {
            this.b = list;
        }
        diffResult.dispatchUpdatesTo(null);
    }

    public void addOnListChangedCallback(@NonNull ObservableList.OnListChangedCallback<? extends ObservableList<T>> onListChangedCallback) {
        this.e.add(onListChangedCallback);
    }

    public final DiffUtil.DiffResult e(List<T> list, List<T> list2) {
        return DiffUtil.calculateDiff(new a(list, list2), this.d);
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int i) {
        return this.b.get(i);
    }

    public void removeOnListChangedCallback(@NonNull ObservableList.OnListChangedCallback<? extends ObservableList<T>> onListChangedCallback) {
        this.e.remove(onListChangedCallback);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.b.size();
    }

    @MainThread
    public void update(@NonNull List<T> list) {
        DiffUtil.DiffResult diffResultE = e(this.b, list);
        this.b = list;
        diffResultE.dispatchUpdatesTo(null);
    }
}
