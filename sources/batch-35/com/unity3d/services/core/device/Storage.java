package com.unity3d.services.core.device;

import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.JsonStorage;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.WebViewEventCategory;
import fi.c;
import ih.s;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Iterator;
import java.util.List;
import jh.b0;
import ki.h;
import ki.r;
import org.json.JSONObject;
import vh.l;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: Storage.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class Storage extends JsonStorage {
    public static final Companion Companion = new Companion(null);
    private static final h<List<l<StorageEventInfo, s>>> onStorageEventCallbacks = r.a(jh.s.h());
    private final String _targetFileName;
    private final StorageManager.StorageType type;

    /* JADX INFO: compiled from: Storage.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final void addStorageEventCallback(l<? super StorageEventInfo, s> lVar) {
            Object value;
            p.g(lVar, "callback");
            h hVar = Storage.onStorageEventCallbacks;
            do {
                value = hVar.getValue();
            } while (!hVar.a(value, b0.o0((List) value, lVar)));
        }

        public final void removeStorageEventCallback(l<? super StorageEventInfo, s> lVar) {
            Object value;
            p.g(lVar, "callback");
            h hVar = Storage.onStorageEventCallbacks;
            do {
                value = hVar.getValue();
            } while (!hVar.a(value, b0.l0((List) value, lVar)));
        }
    }

    public synchronized boolean clearStorage() {
        clearData();
        return new File(this._targetFileName).delete();
    }

    public final synchronized boolean initStorage() {
        readStorage();
        super.initData();
        return true;
    }

    public synchronized boolean readStorage() {
        boolean z = true;
        try {
            try {
                byte[] fileBytes = Utilities.readFileBytes(new File(this._targetFileName));
                if (fileBytes == null) {
                    return false;
                }
                setData(new JSONObject(new String(fileBytes, c.b)));
            } catch (FileNotFoundException e) {
                DeviceLog.debug("Storage JSON file not found in local cache:", new Object[]{e});
                z = false;
            }
        } catch (Exception e2) {
            DeviceLog.debug("Failed to read storage JSON file:", new Object[]{e2});
            z = false;
        }
        return z;
    }

    public final synchronized void sendEvent(StorageEvent storageEvent, Object obj) {
        List list = (List) onStorageEventCallbacks.getValue();
        if (!(!list.isEmpty())) {
            if (!(WebViewApp.getCurrentApp() != null ? WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.STORAGE, storageEvent, new Object[]{this.type.name(), obj}) : false)) {
                DeviceLog.debug("Couldn't send storage event to WebApp");
            }
            return;
        }
        p.d(storageEvent);
        StorageEventInfo storageEventInfo = new StorageEventInfo(storageEvent, this.type, obj);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((l) it.next()).invoke(storageEventInfo);
        }
    }

    public final synchronized boolean storageFileExists() {
        return new File(this._targetFileName).exists();
    }

    public synchronized boolean writeStorage() {
        File file = new File(this._targetFileName);
        if (getData() == null) {
            return false;
        }
        return Utilities.writeFile(file, getData().toString());
    }

    public Storage(String str, StorageManager.StorageType storageType) {
        p.g(str, "_targetFileName");
        p.g(storageType, "type");
        this._targetFileName = str;
        this.type = storageType;
    }

    public final StorageManager.StorageType getType() {
        return this.type;
    }
}
