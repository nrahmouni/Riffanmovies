package androidx.navigation;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.MainThread;
import wh.p;
import wh.s;

/* JADX INFO: compiled from: ActivityNavArgsLazy.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class ActivityNavArgsLazyKt {
    @MainThread
    public static final /* synthetic */ <Args extends NavArgs> NavArgsLazy<Args> navArgs(final Activity activity) {
        p.g(activity, "<this>");
        p.m(4, "Args");
        return new NavArgsLazy<>(s.b(NavArgs.class), new vh.a<Bundle>() { // from class: androidx.navigation.ActivityNavArgsLazyKt.navArgs.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
            public final Bundle m26invoke() {
                Bundle extras;
                Intent intent = activity.getIntent();
                if (intent != null) {
                    Activity activity2 = activity;
                    extras = intent.getExtras();
                    if (extras == null) {
                        throw new IllegalStateException("Activity " + activity2 + " has null extras in " + intent);
                    }
                } else {
                    extras = null;
                }
                if (extras != null) {
                    return extras;
                }
                throw new IllegalStateException("Activity " + activity + " has a null Intent");
            }
        });
    }
}
