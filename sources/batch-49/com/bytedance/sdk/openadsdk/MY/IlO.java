package com.bytedance.sdk.openadsdk.MY;

import com.bytedance.sdk.component.utils.Bc;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class IlO {
    public boolean IlO = false;
    private final ExecutorService MY = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.MY.IlO$IlO, reason: collision with other inner class name */
    public class CallableC0017IlO implements Callable<Void> {
        private final File MY;

        private CallableC0017IlO(File file) {
            this.MY = file;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            IlO.this.MY(this.MY);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY(File file) throws IOException {
        if (!this.IlO) {
            try {
                Bc.MY(file);
            } catch (Throwable unused) {
            }
            IlO(Bc.IlO(file.getParentFile()));
        } else {
            List<File> listIlO = Bc.IlO(file);
            listIlO.toString();
            IlO(listIlO);
        }
    }

    public abstract void IlO(List<File> list);

    public abstract boolean IlO(long j, int i);

    public abstract boolean IlO(File file, long j, int i);

    public void IlO(File file) throws IOException {
        this.MY.submit(new CallableC0017IlO(file));
    }

    public long MY(List<File> list) {
        Iterator<File> it = list.iterator();
        long length = 0;
        while (it.hasNext()) {
            length += it.next().length();
        }
        return length;
    }
}
