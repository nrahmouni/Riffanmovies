package androidx.work;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class OneTimeWorkRequest extends WorkRequest {

    public static final class Builder extends WorkRequest.Builder<Builder, OneTimeWorkRequest> {
        @NonNull
        /* JADX INFO: renamed from: getThis, reason: from bridge method before code generation */
        public Builder m23getThis() {
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: buildInternal, reason: from bridge method before code generation */
        public OneTimeWorkRequest m22buildInternal() {
            if (((WorkRequest.Builder) this).mBackoffCriteriaSet && ((WorkRequest.Builder) this).mWorkSpec.constraints.requiresDeviceIdle()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            return new OneTimeWorkRequest(this);
        }

        @NonNull
        public Builder setInputMerger(@NonNull Class<? extends InputMerger> cls) {
            ((WorkRequest.Builder) this).mWorkSpec.inputMergerClassName = cls.getName();
            return this;
        }

        public Builder(@NonNull Class<? extends ListenableWorker> cls) {
            super(cls);
            ((WorkRequest.Builder) this).mWorkSpec.inputMergerClassName = OverwritingInputMerger.class.getName();
        }
    }

    @NonNull
    public static OneTimeWorkRequest from(@NonNull Class<? extends ListenableWorker> cls) {
        return (OneTimeWorkRequest) new Builder(cls).build();
    }

    public OneTimeWorkRequest(Builder builder) {
        super(((WorkRequest.Builder) builder).mId, ((WorkRequest.Builder) builder).mWorkSpec, ((WorkRequest.Builder) builder).mTags);
    }

    @NonNull
    public static List<OneTimeWorkRequest> from(@NonNull List<Class<? extends ListenableWorker>> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<Class<? extends ListenableWorker>> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((OneTimeWorkRequest) new Builder(it.next()).build());
        }
        return arrayList;
    }
}
