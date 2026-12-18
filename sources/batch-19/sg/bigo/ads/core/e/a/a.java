package sg.bigo.ads.core.e.a;

import android.content.Context;
import java.util.Arrays;
import java.util.Map;
import sg.bigo.ads.api.core.r;
import sg.bigo.ads.common.utils.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class a extends b {

    /* JADX INFO: renamed from: sg.bigo.ads.core.e.a.a$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ boolean b;

        public AnonymousClass1(Context context, boolean z) {
            this.a = context;
            this.b = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.this.b(this.a, this.b);
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.core.e.a.a$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ boolean b = false;

        public AnonymousClass2(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.this.a(this.a, this.b);
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.core.e.a.a$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ boolean b = false;

        public AnonymousClass3(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.this.c(this.a, this.b);
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.core.e.a.a$4, reason: invalid class name */
    public class AnonymousClass4 implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ boolean b = false;

        public AnonymousClass4(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.this.d(this.a, this.b);
        }
    }

    public a(r rVar, d[] dVarArr, d[] dVarArr2, d[] dVarArr3, d[] dVarArr4, Map<String, String> map) {
        super(rVar);
        ((b) this).a.addAll(Arrays.asList(dVarArr));
        ((b) this).b.addAll(Arrays.asList(dVarArr2));
        ((b) this).c.addAll(Arrays.asList(dVarArr3));
        ((b) this).d.addAll(Arrays.asList(dVarArr4));
        for (Map.Entry<String, String> entry : map.entrySet()) {
            a(entry.getKey(), entry.getValue());
        }
    }

    public final void a(Map<String, String> map) {
        if (k.a(map)) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            a(entry.getKey(), entry.getValue());
        }
    }
}
