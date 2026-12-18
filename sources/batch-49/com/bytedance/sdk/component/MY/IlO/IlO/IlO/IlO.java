package com.bytedance.sdk.component.MY.IlO.IlO.IlO;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class IlO extends com.bytedance.sdk.component.MY.IlO.tV {
    public static volatile NV IlO;
    private ExecutorService tV;
    private List<com.bytedance.sdk.component.MY.IlO.MY> MY = new CopyOnWriteArrayList();
    private List<com.bytedance.sdk.component.MY.IlO.MY> EO = new CopyOnWriteArrayList();

    @Override // com.bytedance.sdk.component.MY.IlO.tV
    public int IlO() {
        return 0;
    }

    @Override // com.bytedance.sdk.component.MY.IlO.tV
    public void IlO(int i) {
    }

    public static void IlO(NV nv) {
        IlO = nv;
    }

    public boolean Cc() {
        return (IlO == null || IlO.IlO() == null) ? false : true;
    }

    @Override // com.bytedance.sdk.component.MY.IlO.tV
    public List<com.bytedance.sdk.component.MY.IlO.MY> EO() {
        return this.MY;
    }

    @Override // com.bytedance.sdk.component.MY.IlO.tV
    public ExecutorService MY() {
        ExecutorService executorServiceIlO = IlO != null ? IlO.IlO() : null;
        return executorServiceIlO != null ? executorServiceIlO : this.tV;
    }

    @Override // com.bytedance.sdk.component.MY.IlO.tV
    public List<com.bytedance.sdk.component.MY.IlO.MY> tV() {
        return this.EO;
    }

    public IlO(ExecutorService executorService) {
        this.tV = executorService;
    }
}
