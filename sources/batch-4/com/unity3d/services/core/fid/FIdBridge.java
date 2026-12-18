package com.unity3d.services.core.fid;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.unity3d.services.core.reflection.GenericBridge;
import jh.k0;
import kotlin.Pair;
import wh.p;

/* JADX INFO: compiled from: FIdBridge.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class FIdBridge extends GenericBridge {
    private final Object instance;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FIdBridge(Object obj) {
        super(k0.f(new Pair("getAppInstanceId", new Class[0])), false);
        p.g(obj, "instance");
        this.instance = obj;
    }

    public final Task<String> getAppInstanceId() {
        Task<String> task = (Task) callNonVoidMethod("getAppInstanceId", this.instance, new Object[0]);
        if (task != null) {
            return task;
        }
        Task<String> taskForResult = Tasks.forResult(null);
        p.f(taskForResult, "forResult(null)");
        return taskForResult;
    }

    public String getClassName() {
        return Constants.Companion.getClassName();
    }
}
