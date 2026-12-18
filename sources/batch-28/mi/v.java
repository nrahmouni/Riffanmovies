package mi;

import hi.w0;
import hi.x1;
import kotlin.KotlinNothingValueException;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: MainDispatchers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class v extends x1 implements kotlinx.coroutines.d {
    public final Throwable a;
    public final String b;

    public x1 r() {
        return this;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("Dispatchers.Main[missing");
        if (this.a != null) {
            str = ", cause=" + this.a;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(']');
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0025 */
    public final Void x() {
        String str;
        if (this.a == null) {
            u.d();
            throw new KotlinNothingValueException();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Module with the Main dispatcher had failed to initialize");
        String str2 = this.b;
        if (str2 != null) {
            str = ". " + str2;
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        sb.append(str);
        throw new IllegalStateException(sb.toString(), this.a);
    }

    public v(Throwable th, String str) {
        this.a = th;
        this.b = str;
    }

    public boolean isDispatchNeeded(kotlin.coroutines.d dVar) {
        x();
        throw new KotlinNothingValueException();
    }

    public CoroutineDispatcher limitedParallelism(int i) {
        x();
        throw new KotlinNothingValueException();
    }

    public w0 o(long j, Runnable runnable, kotlin.coroutines.d dVar) {
        x();
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public Void dispatch(kotlin.coroutines.d dVar, Runnable runnable) {
        x();
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Void p(long j, hi.n<? super ih.s> nVar) {
        x();
        throw new KotlinNothingValueException();
    }
}
