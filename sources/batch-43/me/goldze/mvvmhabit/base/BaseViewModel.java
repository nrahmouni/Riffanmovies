package me.goldze.mvvmhabit.base;

import ak.r;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.trello.rxlifecycle2.LifecycleProvider;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import jg.b;
import lg.g;
import me.goldze.mvvmhabit.R;
import me.goldze.mvvmhabit.base.bus.event.SingleLiveEvent;
import sj.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class BaseViewModel<M extends sj.a> extends AndroidViewModel implements IBaseViewModel, g<b> {
    public M a;
    public BaseViewModel<M>.UIChangeLiveData b;
    public WeakReference<LifecycleProvider> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public jg.a f221d;

    public final class UIChangeLiveData extends SingleLiveEvent {
        public SingleLiveEvent<String> b;
        public SingleLiveEvent<Void> c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public SingleLiveEvent<Map<String, Object>> f222d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public SingleLiveEvent<Map<String, Object>> f223e;
        public SingleLiveEvent<Void> f;
        public SingleLiveEvent<Void> g;

        public UIChangeLiveData() {
        }

        public final SingleLiveEvent g(SingleLiveEvent singleLiveEvent) {
            return singleLiveEvent == null ? new SingleLiveEvent() : singleLiveEvent;
        }

        public SingleLiveEvent<Void> h() {
            SingleLiveEvent<Void> singleLiveEventG = g(this.c);
            this.c = singleLiveEventG;
            return singleLiveEventG;
        }

        public SingleLiveEvent<Void> i() {
            SingleLiveEvent<Void> singleLiveEventG = g(this.f);
            this.f = singleLiveEventG;
            return singleLiveEventG;
        }

        public SingleLiveEvent<Void> j() {
            SingleLiveEvent<Void> singleLiveEventG = g(this.g);
            this.g = singleLiveEventG;
            return singleLiveEventG;
        }

        public SingleLiveEvent<String> k() {
            SingleLiveEvent<String> singleLiveEventG = g(this.b);
            this.b = singleLiveEventG;
            return singleLiveEventG;
        }

        public SingleLiveEvent<Map<String, Object>> l() {
            SingleLiveEvent<Map<String, Object>> singleLiveEventG = g(this.f222d);
            this.f222d = singleLiveEventG;
            return singleLiveEventG;
        }

        public SingleLiveEvent<Map<String, Object>> m() {
            SingleLiveEvent<Map<String, Object>> singleLiveEventG = g(this.f223e);
            this.f223e = singleLiveEventG;
            return singleLiveEventG;
        }

        public void observe(LifecycleOwner lifecycleOwner, Observer observer) {
            super.observe(lifecycleOwner, observer);
        }
    }

    public static final class a {
        public static String a = "CLASS";
        public static String b = "CANONICAL_NAME";
        public static String c = "BUNDLE";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static String f224d = "FROM_CLASS";
    }

    public BaseViewModel(@NonNull Application application) {
        this(application, null);
    }

    public void h() {
    }

    public void i() {
    }

    public void onAny(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    public void startActivity(Class<?> cls) {
        startActivity(cls, new Bundle());
    }

    public BaseViewModel(@NonNull Application application, M m) {
        super(application);
        this.a = m;
        this.f221d = new jg.a();
    }

    public void b(b bVar) {
        if (this.f221d == null) {
            this.f221d = new jg.a();
        }
        this.f221d.b(bVar);
    }

    public void c() {
        this.b.c.call();
    }

    public void d() {
        this.b.f.call();
    }

    public BaseViewModel<M>.UIChangeLiveData e() {
        if (this.b == null) {
            this.b = new UIChangeLiveData();
        }
        return this.b;
    }

    public void f(LifecycleProvider lifecycleProvider) {
        this.c = new WeakReference<>(lifecycleProvider);
    }

    public void g() {
        this.b.g.call();
    }

    public void k(String str) {
        this.b.b.postValue(str);
    }

    public void onCreate() {
        ak.g.a("onCreate");
    }

    public void onDestroy() {
        ak.g.a("onDestroy:" + getClass().getName());
        onCleared();
    }

    public void startActivity(Class<?> cls, Bundle bundle) {
        HashMap map = new HashMap();
        map.put(a.a, cls);
        if (bundle != null) {
            bundle.putString(a.f224d, getClass().getName());
            map.put(a.c, bundle);
        }
        this.b.f222d.postValue(map);
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public void accept(b bVar) throws Exception {
        b(bVar);
    }

    public void j() {
        k(r.a().getResources().getString(R.string.str_wait));
    }

    public void onCleared() {
        super.onCleared();
        ak.g.a("onCleared");
        M m = this.a;
        if (m != null) {
            m.X();
        }
        jg.a aVar = this.f221d;
        if (aVar != null) {
            aVar.c();
        }
    }
}
