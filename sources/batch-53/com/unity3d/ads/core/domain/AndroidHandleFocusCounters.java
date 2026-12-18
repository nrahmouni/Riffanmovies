package com.unity3d.ads.core.domain;

import android.app.Activity;
import androidx.annotation.VisibleForTesting;
import com.unity3d.ads.core.data.repository.FocusRepository;
import com.unity3d.ads.core.data.repository.FocusState;
import com.unity3d.ads.core.data.repository.SessionRepository;
import gi.b;
import gi.j;
import gi.k;
import hi.j0;
import ih.s;
import java.util.concurrent.ConcurrentHashMap;
import ki.h;
import ki.r;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;
import mh.c;
import oh.d;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: AndroidHandleFocusCounters.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class AndroidHandleFocusCounters {
    private final CoroutineDispatcher defaultDispatcher;
    private final FocusRepository focusRepository;
    private final ConcurrentHashMap<String, gi.a> focusTimesPerActivity;
    private final AndroidGetIsAdActivity isAdActivity;
    private volatile String latestKnownActivityResumed;
    private final h<FocusState> previousFocusState;
    private final SessionRepository sessionRepository;
    private final k timeSource;

    public AndroidHandleFocusCounters(SessionRepository sessionRepository, FocusRepository focusRepository, AndroidGetIsAdActivity androidGetIsAdActivity, CoroutineDispatcher coroutineDispatcher, k kVar) {
        p.g(sessionRepository, "sessionRepository");
        p.g(focusRepository, "focusRepository");
        p.g(androidGetIsAdActivity, "isAdActivity");
        p.g(coroutineDispatcher, "defaultDispatcher");
        p.g(kVar, "timeSource");
        this.sessionRepository = sessionRepository;
        this.focusRepository = focusRepository;
        this.isAdActivity = androidGetIsAdActivity;
        this.defaultDispatcher = coroutineDispatcher;
        this.timeSource = kVar;
        this.focusTimesPerActivity = new ConcurrentHashMap<>();
        this.previousFocusState = r.a(null);
    }

    @VisibleForTesting
    public static /* synthetic */ void getLatestKnownActivityResumed$annotations() {
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleFocusCounters$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidHandleFocusCounters.kt */
    @d(c = "com.unity3d.ads.core.domain.AndroidHandleFocusCounters$invoke$1", f = "AndroidHandleFocusCounters.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements vh.p<FocusState, c<? super s>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass1(c<? super AnonymousClass1> cVar) {
            super(2, cVar);
        }

        public final c<s> create(Object obj, c<?> cVar) {
            AnonymousClass1 anonymousClass1 = AndroidHandleFocusCounters.this.new AnonymousClass1(cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(FocusState focusState, c<? super s> cVar) {
            return ((AnonymousClass1) create(focusState, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            String strB;
            nh.a.f();
            if (this.label == 0) {
                kotlin.c.b(obj);
                FocusState focusState = (FocusState) this.L$0;
                AndroidHandleFocusCounters.this.onFocusStateChange(focusState);
                Activity activity = (Activity) focusState.getActivity().get();
                if (activity == null || (strB = wh.s.b(activity.getClass()).b()) == null) {
                    strB = "unknown_activity_name";
                }
                if (!AndroidHandleFocusCounters.this.isAdActivity.invoke(strB)) {
                    return s.a;
                }
                AndroidHandleFocusCounters.this.sessionRepository.incrementGlobalAdsFocusChangeCount();
                if (focusState instanceof FocusState.Focused) {
                    AndroidHandleFocusCounters.this.onResume(strB);
                } else if (focusState instanceof FocusState.Unfocused) {
                    AndroidHandleFocusCounters.this.onPause(strB);
                }
                return s.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFocusStateChange(FocusState focusState) {
        Object value;
        FocusState focusState2;
        h<FocusState> hVar = this.previousFocusState;
        do {
            value = hVar.getValue();
            focusState2 = (FocusState) value;
        } while (!hVar.a(value, focusState));
        if (focusState2 == null || focusState.getClass() == focusState2.getClass()) {
            return;
        }
        this.sessionRepository.incrementFocusChangeCount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPause(String str) {
        String str2 = this.latestKnownActivityResumed;
        if (str2 == null || p.b(str2, str)) {
            gi.a aVarRemove = this.focusTimesPerActivity.remove(str);
            if (aVarRemove == null) {
                aVarRemove = this.timeSource.a();
            }
            p.f(aVarRemove, "focusTimesPerActivity.re…) ?: timeSource.markNow()");
            this.sessionRepository.addTimeToGlobalAdsFocusTime((int) b.q(aVarRemove.a()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onResume(String str) {
        this.latestKnownActivityResumed = str;
        this.focusTimesPerActivity.put(str, this.timeSource.a());
    }

    public final String getLatestKnownActivityResumed() {
        return this.latestKnownActivityResumed;
    }

    public final void invoke() {
        ki.d.w(ki.d.z(this.focusRepository.getFocusState(), new AnonymousClass1(null)), j0.a(this.defaultDispatcher));
    }

    public final void setLatestKnownActivityResumed(String str) {
        this.latestKnownActivityResumed = str;
    }

    public /* synthetic */ AndroidHandleFocusCounters(SessionRepository sessionRepository, FocusRepository focusRepository, AndroidGetIsAdActivity androidGetIsAdActivity, CoroutineDispatcher coroutineDispatcher, k kVar, int i, i iVar) {
        this(sessionRepository, focusRepository, androidGetIsAdActivity, coroutineDispatcher, (i & 16) != 0 ? j.a : kVar);
    }
}
