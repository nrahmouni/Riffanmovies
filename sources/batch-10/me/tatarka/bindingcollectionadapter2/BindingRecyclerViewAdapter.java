package me.tatarka.bindingcollectionadapter2;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ObservableList;
import androidx.databinding.OnRebindCallback;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class BindingRecyclerViewAdapter<T> extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements bk.b<T> {
    public static final Object q = new Object();
    public bk.c<T> i;
    public e<T> j;
    public List<T> k;
    public LayoutInflater l;

    @Nullable
    public c<? super T> m;

    @Nullable
    public d n;

    @Nullable
    public RecyclerView o;

    @Nullable
    public LifecycleOwner p;

    public class a extends OnRebindCallback {
        public final /* synthetic */ RecyclerView.ViewHolder a;

        public a(RecyclerView.ViewHolder viewHolder) {
            this.a = viewHolder;
        }

        public void onCanceled(ViewDataBinding viewDataBinding) {
            int adapterPosition;
            if (BindingRecyclerViewAdapter.this.o == null || BindingRecyclerViewAdapter.this.o.isComputingLayout() || (adapterPosition = this.a.getAdapterPosition()) == -1) {
                return;
            }
            try {
                BindingRecyclerViewAdapter.this.notifyItemChanged(adapterPosition, BindingRecyclerViewAdapter.q);
            } catch (IllegalStateException unused) {
            }
        }

        public boolean onPreBind(ViewDataBinding viewDataBinding) {
            return BindingRecyclerViewAdapter.this.o != null && BindingRecyclerViewAdapter.this.o.isComputingLayout();
        }
    }

    public interface c<T> {
        long a(int i, T t);
    }

    public interface d {
        @NonNull
        RecyclerView.ViewHolder a(@NonNull ViewDataBinding viewDataBinding);
    }

    public static class e<T> extends ObservableList.OnListChangedCallback<ObservableList<T>> {
        public final WeakReference<BindingRecyclerViewAdapter<T>> a;

        public void onChanged(ObservableList observableList) {
            BindingRecyclerViewAdapter<T> bindingRecyclerViewAdapter = this.a.get();
            if (bindingRecyclerViewAdapter == null) {
                return;
            }
            bk.e.a();
            bindingRecyclerViewAdapter.notifyDataSetChanged();
        }

        public void onItemRangeChanged(ObservableList observableList, int i, int i2) {
            BindingRecyclerViewAdapter<T> bindingRecyclerViewAdapter = this.a.get();
            if (bindingRecyclerViewAdapter == null) {
                return;
            }
            bk.e.a();
            bindingRecyclerViewAdapter.notifyItemRangeChanged(i, i2);
        }

        public void onItemRangeInserted(ObservableList observableList, int i, int i2) {
            BindingRecyclerViewAdapter<T> bindingRecyclerViewAdapter = this.a.get();
            if (bindingRecyclerViewAdapter == null) {
                return;
            }
            bk.e.a();
            bindingRecyclerViewAdapter.notifyItemRangeInserted(i, i2);
        }

        public void onItemRangeMoved(ObservableList observableList, int i, int i2, int i3) {
            BindingRecyclerViewAdapter<T> bindingRecyclerViewAdapter = this.a.get();
            if (bindingRecyclerViewAdapter == null) {
                return;
            }
            bk.e.a();
            for (int i4 = 0; i4 < i3; i4++) {
                bindingRecyclerViewAdapter.notifyItemMoved(i + i4, i2 + i4);
            }
        }

        public void onItemRangeRemoved(ObservableList observableList, int i, int i2) {
            BindingRecyclerViewAdapter<T> bindingRecyclerViewAdapter = this.a.get();
            if (bindingRecyclerViewAdapter == null) {
                return;
            }
            bk.e.a();
            bindingRecyclerViewAdapter.notifyItemRangeRemoved(i, i2);
        }

        public e(BindingRecyclerViewAdapter<T> bindingRecyclerViewAdapter, ObservableList<T> observableList) {
            this.a = bk.a.a(bindingRecyclerViewAdapter, observableList, this);
        }
    }

    public final boolean e(List<Object> list) {
        if (list == null || list.size() == 0) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) != q) {
                return false;
            }
        }
        return true;
    }

    @NonNull
    public ViewDataBinding g(@NonNull LayoutInflater layoutInflater, @LayoutRes int i, @NonNull ViewGroup viewGroup) {
        return DataBindingUtil.inflate(layoutInflater, i, viewGroup, false);
    }

    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        onBindViewHolder(viewHolder, i, Collections.emptyList());
    }

    public static class b extends RecyclerView.ViewHolder {
        public b(ViewDataBinding viewDataBinding) {
            super(viewDataBinding.getRoot());
        }
    }

    public int getItemCount() {
        List<T> list = this.k;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i) {
        c<? super T> cVar = this.m;
        return cVar == null ? i : cVar.a(i, this.k.get(i));
    }

    public int getItemViewType(int i) {
        this.i.e(i, this.k.get(i));
        return this.i.b();
    }

    @NonNull
    public RecyclerView.ViewHolder h(@NonNull ViewDataBinding viewDataBinding) {
        d dVar = this.n;
        return dVar != null ? dVar.a(viewDataBinding) : new b(viewDataBinding);
    }

    public void i(@NonNull bk.c<T> cVar) {
        this.i = cVar;
    }

    public void j(@Nullable c<? super T> cVar) {
        if (this.m != cVar) {
            this.m = cVar;
            setHasStableIds(cVar != null);
        }
    }

    public void k(@Nullable List<T> list) {
        List<T> list2 = this.k;
        if (list2 == list) {
            return;
        }
        if (this.o != null) {
            if (list2 instanceof ObservableList) {
                ((ObservableList) list2).removeOnListChangedCallback(this.j);
                this.j = null;
            }
            if (list instanceof ObservableList) {
                ObservableList observableList = (ObservableList) list;
                e<T> eVar = new e<>(this, observableList);
                this.j = eVar;
                observableList.addOnListChangedCallback(eVar);
            }
        }
        this.k = list;
        notifyDataSetChanged();
    }

    public void l(@Nullable d dVar) {
        this.n = dVar;
    }

    public final void m() {
        LifecycleOwner lifecycleOwner = this.p;
        if (lifecycleOwner == null || lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            this.p = bk.e.b(this.o);
        }
    }

    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        if (this.o == null) {
            List<T> list = this.k;
            if (list instanceof ObservableList) {
                e<T> eVar = new e<>(this, (ObservableList) list);
                this.j = eVar;
                ((ObservableList) this.k).addOnListChangedCallback(eVar);
            }
        }
        this.o = recyclerView;
    }

    @CallSuper
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i, @NonNull List<Object> list) {
        ViewDataBinding binding = DataBindingUtil.getBinding(viewHolder.itemView);
        if (e(list)) {
            binding.executePendingBindings();
        } else {
            f(binding, this.i.g(), this.i.b(), i, this.k.get(i));
        }
    }

    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (this.l == null) {
            this.l = LayoutInflater.from(viewGroup.getContext());
        }
        ViewDataBinding viewDataBindingG = g(this.l, i, viewGroup);
        RecyclerView.ViewHolder viewHolderH = h(viewDataBindingG);
        viewDataBindingG.addOnRebindCallback(new a(viewHolderH));
        return viewHolderH;
    }

    public void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        if (this.o != null) {
            List<T> list = this.k;
            if (list instanceof ObservableList) {
                ((ObservableList) list).removeOnListChangedCallback(this.j);
                this.j = null;
            }
        }
        this.o = null;
    }

    public void f(@NonNull ViewDataBinding viewDataBinding, int i, @LayoutRes int i2, int i3, T t) {
        m();
        if (this.i.a(viewDataBinding, t)) {
            viewDataBinding.executePendingBindings();
            LifecycleOwner lifecycleOwner = this.p;
            if (lifecycleOwner != null) {
                viewDataBinding.setLifecycleOwner(lifecycleOwner);
            }
        }
    }
}
