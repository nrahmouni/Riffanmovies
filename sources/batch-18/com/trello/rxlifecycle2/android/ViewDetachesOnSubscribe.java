package com.trello.rxlifecycle2.android;

import android.view.View;
import fg.m;
import fg.n;
import gg.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
final class ViewDetachesOnSubscribe implements n<Object> {
    public static final Object SIGNAL = new Object();
    public final View view;

    public class EmitterListener extends a implements View.OnAttachStateChangeListener {
        public final m<Object> emitter;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        public EmitterListener(m<Object> mVar) {
            this.emitter = mVar;
        }

        public void onDispose() {
            ViewDetachesOnSubscribe.this.view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.emitter.onNext(ViewDetachesOnSubscribe.SIGNAL);
        }
    }

    public ViewDetachesOnSubscribe(View view) {
        this.view = view;
    }

    public void subscribe(m<Object> mVar) throws Exception {
        a.verifyMainThread();
        EmitterListener emitterListener = new EmitterListener(mVar);
        mVar.setDisposable(emitterListener);
        this.view.addOnAttachStateChangeListener(emitterListener);
    }
}
