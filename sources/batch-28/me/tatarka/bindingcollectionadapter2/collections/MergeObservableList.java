package me.tatarka.bindingcollectionadapter2.collections;

import androidx.annotation.NonNull;
import androidx.databinding.ListChangeRegistry;
import androidx.databinding.ObservableList;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class MergeObservableList<T> extends AbstractList<T> implements ObservableList<T> {
    public final ArrayList<List<? extends T>> a = new ArrayList<>();
    public final MergeObservableList<T>.a b = new a();
    public final ListChangeRegistry c = new ListChangeRegistry();

    public class a extends ObservableList.OnListChangedCallback {
        public a() {
        }

        public void onChanged(ObservableList observableList) {
            ((AbstractList) MergeObservableList.this).modCount++;
            MergeObservableList.this.c.notifyChanged(MergeObservableList.this);
        }

        public void onItemRangeChanged(ObservableList observableList, int i, int i2) {
            int size = MergeObservableList.this.a.size();
            int size2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                List list = (List) MergeObservableList.this.a.get(i3);
                if (list == observableList) {
                    MergeObservableList.this.c.notifyChanged(MergeObservableList.this, size2 + i, i2);
                    return;
                }
                size2 += list.size();
            }
        }

        public void onItemRangeInserted(ObservableList observableList, int i, int i2) {
            ((AbstractList) MergeObservableList.this).modCount++;
            int size = MergeObservableList.this.a.size();
            int size2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                List list = (List) MergeObservableList.this.a.get(i3);
                if (list == observableList) {
                    MergeObservableList.this.c.notifyInserted(MergeObservableList.this, size2 + i, i2);
                    return;
                }
                size2 += list.size();
            }
        }

        public void onItemRangeMoved(ObservableList observableList, int i, int i2, int i3) {
            int size = MergeObservableList.this.a.size();
            int size2 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                List list = (List) MergeObservableList.this.a.get(i4);
                if (list == observableList) {
                    MergeObservableList.this.c.notifyMoved(MergeObservableList.this, i + size2, size2 + i2, i3);
                    return;
                }
                size2 += list.size();
            }
        }

        public void onItemRangeRemoved(ObservableList observableList, int i, int i2) {
            ((AbstractList) MergeObservableList.this).modCount++;
            int size = MergeObservableList.this.a.size();
            int size2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                List list = (List) MergeObservableList.this.a.get(i3);
                if (list == observableList) {
                    MergeObservableList.this.c.notifyRemoved(MergeObservableList.this, size2 + i, i2);
                    return;
                }
                size2 += list.size();
            }
        }
    }

    public void addOnListChangedCallback(@NonNull ObservableList.OnListChangedCallback<? extends ObservableList<T>> onListChangedCallback) {
        this.c.add(onListChangedCallback);
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int i) {
        if (i < 0) {
            throw new IndexOutOfBoundsException();
        }
        int size = this.a.size();
        int size2 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            List<? extends T> list = this.a.get(i2);
            int i3 = i - size2;
            if (i3 < list.size()) {
                return list.get(i3);
            }
            size2 += list.size();
        }
        throw new IndexOutOfBoundsException();
    }

    public void removeOnListChangedCallback(@NonNull ObservableList.OnListChangedCallback<? extends ObservableList<T>> onListChangedCallback) {
        this.c.remove(onListChangedCallback);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        int size = this.a.size();
        int size2 = 0;
        for (int i = 0; i < size; i++) {
            size2 += this.a.get(i).size();
        }
        return size2;
    }
}
