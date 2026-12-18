package retrofit2.adapter.rxjava2;

import fg.k;
import fg.s;
import io.reactivex.BackpressureStrategy;
import java.lang.reflect.Type;
import retrofit2.Call;
import retrofit2.CallAdapter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class RxJava2CallAdapter<R> implements CallAdapter<R, Object> {
    private final boolean isAsync;
    private final boolean isBody;
    private final boolean isCompletable;
    private final boolean isFlowable;
    private final boolean isMaybe;
    private final boolean isResult;
    private final boolean isSingle;
    private final Type responseType;
    private final s scheduler;

    /* JADX WARN: Code duplicated, block: B:15:0x0028 */
    /* JADX WARN: Code duplicated, block: B:18:0x0030 */
    /* JADX WARN: Code duplicated, block: B:20:0x0037 */
    /* JADX WARN: Code duplicated, block: B:22:0x003b */
    /* JADX WARN: Code duplicated, block: B:24:0x0040 */
    /* JADX WARN: Code duplicated, block: B:26:0x0044 */
    /* JADX WARN: Code duplicated, block: B:28:0x0049 */
    /* JADX WARN: Code duplicated, block: B:30:0x004d */
    /* JADX WARN: Code duplicated, block: B:32:0x0052 */
    public Object adapt(Call<R> call) {
        k bodyObservable;
        s sVar;
        k callEnqueueObservable = this.isAsync ? new CallEnqueueObservable(call) : new CallExecuteObservable(call);
        if (!this.isResult) {
            if (this.isBody) {
                bodyObservable = new BodyObservable(callEnqueueObservable);
            }
            sVar = this.scheduler;
            if (sVar != null) {
                callEnqueueObservable = callEnqueueObservable.subscribeOn(sVar);
            }
            if (this.isFlowable) {
                return callEnqueueObservable.toFlowable(BackpressureStrategy.LATEST);
            }
            if (this.isSingle) {
                return callEnqueueObservable.singleOrError();
            }
            if (this.isMaybe) {
                return callEnqueueObservable.singleElement();
            }
            if (this.isCompletable) {
                return callEnqueueObservable.ignoreElements();
            }
            return callEnqueueObservable;
        }
        bodyObservable = new ResultObservable(callEnqueueObservable);
        callEnqueueObservable = bodyObservable;
        sVar = this.scheduler;
        if (sVar != null) {
            callEnqueueObservable = callEnqueueObservable.subscribeOn(sVar);
        }
        if (this.isFlowable) {
            return callEnqueueObservable.toFlowable(BackpressureStrategy.LATEST);
        }
        if (this.isSingle) {
            return callEnqueueObservable.singleOrError();
        }
        if (this.isMaybe) {
            return callEnqueueObservable.singleElement();
        }
        if (this.isCompletable) {
            return callEnqueueObservable.ignoreElements();
        }
        return callEnqueueObservable;
    }

    public Type responseType() {
        return this.responseType;
    }

    public RxJava2CallAdapter(Type type, s sVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.responseType = type;
        this.scheduler = sVar;
        this.isAsync = z;
        this.isResult = z2;
        this.isBody = z3;
        this.isFlowable = z4;
        this.isSingle = z5;
        this.isMaybe = z6;
        this.isCompletable = z7;
    }
}
