package androidx.datastore.migrations;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.datastore.core.DataMigration;
import ih.h;
import ih.s;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jh.b0;
import kotlin.b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import oh.d;
import vh.a;
import vh.p;
import vh.q;
import wh.i;

/* JADX INFO: compiled from: SharedPreferencesMigration.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class SharedPreferencesMigration<T> implements DataMigration<T> {
    private final Context context;
    private final Set<String> keySet;
    private final q<SharedPreferencesView, T, c<? super T>, Object> migrate;
    private final String name;
    private final h sharedPrefs$delegate;
    private final p<T, c<? super Boolean>, Object> shouldRunMigration;

    /* JADX INFO: compiled from: SharedPreferencesMigration.kt */
    @RequiresApi(24)
    public static final class Api24Impl {
        public static final Api24Impl INSTANCE = new Api24Impl();

        private Api24Impl() {
        }

        @DoNotInline
        public static final boolean deleteSharedPreferences(Context context, String str) {
            wh.p.g(context, "context");
            wh.p.g(str, "name");
            return context.deleteSharedPreferences(str);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.migrations.SharedPreferencesMigration$shouldMigrate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SharedPreferencesMigration.kt */
    @d(c = "androidx.datastore.migrations.SharedPreferencesMigration", f = "SharedPreferencesMigration.kt", l = {147}, m = "shouldMigrate")
    public static final class C00111 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;
        public final /* synthetic */ SharedPreferencesMigration<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00111(SharedPreferencesMigration<T> sharedPreferencesMigration, c<? super C00111> cVar) {
            super(cVar);
            this.this$0 = sharedPreferencesMigration;
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.shouldMigrate(null, this);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SharedPreferencesMigration(Context context, String str, Set<String> set, q<? super SharedPreferencesView, ? super T, ? super c<? super T>, ? extends Object> qVar) {
        this(context, str, set, null, qVar, 8, null);
        wh.p.g(context, "context");
        wh.p.g(str, "sharedPreferencesName");
        wh.p.g(set, "keysToMigrate");
        wh.p.g(qVar, "migrate");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SharedPreferencesMigration(Context context, String str, q<? super SharedPreferencesView, ? super T, ? super c<? super T>, ? extends Object> qVar) {
        this(context, str, null, null, qVar, 12, null);
        wh.p.g(context, "context");
        wh.p.g(str, "sharedPreferencesName");
        wh.p.g(qVar, "migrate");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private SharedPreferencesMigration(a<? extends SharedPreferences> aVar, Set<String> set, p<? super T, ? super c<? super Boolean>, ? extends Object> pVar, q<? super SharedPreferencesView, ? super T, ? super c<? super T>, ? extends Object> qVar, Context context, String str) {
        this.shouldRunMigration = pVar;
        this.migrate = qVar;
        this.context = context;
        this.name = str;
        this.sharedPrefs$delegate = b.b(aVar);
        this.keySet = set == SharedPreferencesMigrationKt.getMIGRATE_ALL_KEYS() ? null : b0.E0(set);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SharedPreferencesMigration(a<? extends SharedPreferences> aVar, Set<String> set, q<? super SharedPreferencesView, ? super T, ? super c<? super T>, ? extends Object> qVar) {
        this(aVar, set, (p) null, qVar, 4, (i) null);
        wh.p.g(aVar, "produceSharedPreferences");
        wh.p.g(set, "keysToMigrate");
        wh.p.g(qVar, "migrate");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SharedPreferencesMigration(a<? extends SharedPreferences> aVar, q<? super SharedPreferencesView, ? super T, ? super c<? super T>, ? extends Object> qVar) {
        this(aVar, (Set) null, (p) null, qVar, 6, (i) null);
        wh.p.g(aVar, "produceSharedPreferences");
        wh.p.g(qVar, "migrate");
    }

    /* JADX INFO: renamed from: androidx.datastore.migrations.SharedPreferencesMigration$1, reason: invalid class name */
    /* JADX INFO: compiled from: SharedPreferencesMigration.kt */
    @d(c = "androidx.datastore.migrations.SharedPreferencesMigration$1", f = "SharedPreferencesMigration.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p<T, c<? super Boolean>, Object> {
        public int label;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(2, cVar);
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return new AnonymousClass1(cVar);
        }

        public final Object invoke(T t, c<? super Boolean> cVar) {
            return ((AnonymousClass1) create(t, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                return oh.a.a(true);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.migrations.SharedPreferencesMigration$2, reason: invalid class name */
    /* JADX INFO: compiled from: SharedPreferencesMigration.kt */
    @d(c = "androidx.datastore.migrations.SharedPreferencesMigration$2", f = "SharedPreferencesMigration.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p<T, c<? super Boolean>, Object> {
        public int label;

        public AnonymousClass2(c<? super AnonymousClass2> cVar) {
            super(2, cVar);
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return new AnonymousClass2(cVar);
        }

        public final Object invoke(T t, c<? super Boolean> cVar) {
            return ((AnonymousClass2) create(t, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                return oh.a.a(true);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.migrations.SharedPreferencesMigration$3, reason: invalid class name */
    /* JADX INFO: compiled from: SharedPreferencesMigration.kt */
    @d(c = "androidx.datastore.migrations.SharedPreferencesMigration$3", f = "SharedPreferencesMigration.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends SuspendLambda implements p<T, c<? super Boolean>, Object> {
        public int label;

        public AnonymousClass3(c<? super AnonymousClass3> cVar) {
            super(2, cVar);
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return new AnonymousClass3(cVar);
        }

        public final Object invoke(T t, c<? super Boolean> cVar) {
            return ((AnonymousClass3) create(t, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                return oh.a.a(true);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final SharedPreferences getSharedPrefs() {
        return (SharedPreferences) this.sharedPrefs$delegate.getValue();
    }

    private final File getSharedPrefsBackup(File file) {
        return new File(wh.p.p(file.getPath(), ".bak"));
    }

    private final File getSharedPrefsFile(Context context, String str) {
        return new File(new File(context.getApplicationInfo().dataDir, "shared_prefs"), wh.p.p(str, ".xml"));
    }

    public Object migrate(T t, c<? super T> cVar) {
        return this.migrate.invoke(new SharedPreferencesView(getSharedPrefs(), this.keySet), t, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006c */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object shouldMigrate(T t, c<? super Boolean> cVar) {
        C00111 c00111;
        SharedPreferencesMigration<T> sharedPreferencesMigration;
        if (cVar instanceof C00111) {
            c00111 = (C00111) cVar;
            int i = c00111.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00111.label = i - Integer.MIN_VALUE;
            } else {
                c00111 = new C00111(this, cVar);
            }
        } else {
            c00111 = new C00111(this, cVar);
        }
        Object objInvoke = c00111.result;
        Object objF = nh.a.f();
        int i2 = c00111.label;
        boolean z = true;
        if (i2 == 0) {
            kotlin.c.b(objInvoke);
            p<T, c<? super Boolean>, Object> pVar = this.shouldRunMigration;
            c00111.L$0 = this;
            c00111.label = 1;
            objInvoke = pVar.invoke(t, c00111);
            if (objInvoke == objF) {
                return objF;
            }
            sharedPreferencesMigration = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sharedPreferencesMigration = (SharedPreferencesMigration) c00111.L$0;
            kotlin.c.b(objInvoke);
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            return oh.a.a(false);
        }
        Set<String> set = sharedPreferencesMigration.keySet;
        if (set == null) {
            Map<String, ?> all = sharedPreferencesMigration.getSharedPrefs().getAll();
            wh.p.f(all, "sharedPrefs.all");
            if (all.isEmpty()) {
                z = false;
            }
        } else {
            SharedPreferences sharedPrefs = sharedPreferencesMigration.getSharedPrefs();
            if ((set instanceof Collection) && set.isEmpty()) {
                z = false;
            } else {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    if (oh.a.a(sharedPrefs.contains((String) it.next())).booleanValue()) {
                    }
                }
                z = false;
            }
        }
        return oh.a.a(z);
    }

    private final void deleteSharedPreferences(Context context, String str) throws IOException {
        if (Api24Impl.deleteSharedPreferences(context, str)) {
        } else {
            throw new IOException(wh.p.p("Unable to delete SharedPreferences: ", str));
        }
    }

    public Object cleanUp(c<? super s> cVar) throws IOException {
        s sVar;
        Context context;
        String str;
        SharedPreferences.Editor editorEdit = getSharedPrefs().edit();
        Set<String> set = this.keySet;
        if (set == null) {
            editorEdit.clear();
        } else {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                editorEdit.remove((String) it.next());
            }
        }
        if (editorEdit.commit()) {
            if (getSharedPrefs().getAll().isEmpty() && (context = this.context) != null && (str = this.name) != null) {
                deleteSharedPreferences(context, str);
            }
            Set<String> set2 = this.keySet;
            if (set2 == null) {
                sVar = null;
            } else {
                set2.clear();
                sVar = s.a;
            }
            if (sVar == nh.a.f()) {
                return sVar;
            }
            return s.a;
        }
        throw new IOException("Unable to delete migrated keys from SharedPreferences.");
    }

    public /* synthetic */ SharedPreferencesMigration(a aVar, Set set, p pVar, q qVar, Context context, String str, int i, i iVar) {
        this((a<? extends SharedPreferences>) aVar, (Set<String>) set, (i & 4) != 0 ? new AnonymousClass1(null) : pVar, qVar, context, str);
    }

    public /* synthetic */ SharedPreferencesMigration(a aVar, Set set, p pVar, q qVar, int i, i iVar) {
        this((a<? extends SharedPreferences>) aVar, (Set<String>) ((i & 2) != 0 ? SharedPreferencesMigrationKt.getMIGRATE_ALL_KEYS() : set), (i & 4) != 0 ? new AnonymousClass2(null) : pVar, qVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SharedPreferencesMigration(a<? extends SharedPreferences> aVar, Set<String> set, p<? super T, ? super c<? super Boolean>, ? extends Object> pVar, q<? super SharedPreferencesView, ? super T, ? super c<? super T>, ? extends Object> qVar) {
        this(aVar, set, pVar, qVar, (Context) null, (String) null);
        wh.p.g(aVar, "produceSharedPreferences");
        wh.p.g(set, "keysToMigrate");
        wh.p.g(pVar, "shouldRunMigration");
        wh.p.g(qVar, "migrate");
    }

    public /* synthetic */ SharedPreferencesMigration(Context context, String str, Set set, p pVar, q qVar, int i, i iVar) {
        this(context, str, (i & 4) != 0 ? SharedPreferencesMigrationKt.getMIGRATE_ALL_KEYS() : set, (i & 8) != 0 ? new AnonymousClass3(null) : pVar, qVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SharedPreferencesMigration(final Context context, final String str, Set<String> set, p<? super T, ? super c<? super Boolean>, ? extends Object> pVar, q<? super SharedPreferencesView, ? super T, ? super c<? super T>, ? extends Object> qVar) {
        this(new a<SharedPreferences>() { // from class: androidx.datastore.migrations.SharedPreferencesMigration.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final SharedPreferences m4invoke() {
                SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
                wh.p.f(sharedPreferences, "context.getSharedPreferences(sharedPreferencesName, Context.MODE_PRIVATE)");
                return sharedPreferences;
            }
        }, set, pVar, qVar, context, str);
        wh.p.g(context, "context");
        wh.p.g(str, "sharedPreferencesName");
        wh.p.g(set, "keysToMigrate");
        wh.p.g(pVar, "shouldRunMigration");
        wh.p.g(qVar, "migrate");
    }
}
