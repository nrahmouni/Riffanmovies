package com.ironsource;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class tc {
    private final Context a;
    private final db b;
    private final sc c;
    private final tm d;
    private final rf e = qm.S().f();

    public class a implements to {
        public final /* synthetic */ to a;

        /* JADX INFO: renamed from: com.ironsource.tc$a$a, reason: collision with other inner class name */
        public class C0014a extends JSONObject {
            public C0014a() throws JSONException {
                put("lastReferencedTime", System.currentTimeMillis());
            }
        }

        public a(to toVar) {
            this.a = toVar;
        }

        public void a(rh rhVar) {
            this.a.a(rhVar);
            try {
                tc.this.d.a(rhVar.getName(), SafeIronSourceIronsourceBridge.com_ironsource_tc$a$a_jsonObjectInit(this));
            } catch (Exception e) {
                n9.d().a(e);
                IronLog.INTERNAL.error(e.toString());
            }
        }

        public void a(rh rhVar, jh jhVar) {
            this.a.a(rhVar, jhVar);
        }
    }

    public tc(Context context, db dbVar, sc scVar, tm tmVar) {
        this.a = context;
        this.b = dbVar;
        this.c = scVar;
        this.d = tmVar;
    }

    public void a(rh rhVar) throws Exception {
        if (rhVar.exists()) {
            if (!rhVar.delete()) {
                throw new Exception("Failed to delete file");
            }
            this.d.a(rhVar.getName());
        }
    }

    public void a(rh rhVar, String str, int i, int i2, to toVar) throws Exception {
        if (TextUtils.isEmpty(str)) {
            throw new Exception("Missing params for file");
        }
        if (this.e.a(this.b.a()) <= 0) {
            throw new Exception("no_disk_space");
        }
        if (!w8.h(this.a)) {
            throw new Exception("no_network_connection");
        }
        this.c.a(rhVar.getPath(), new a(toVar));
        if (!rhVar.exists()) {
            this.b.a(rhVar, str, i, i2, this.c);
            return;
        }
        Message message = new Message();
        message.obj = rhVar;
        message.what = 1015;
        this.c.sendMessage(message);
    }

    public void a(rh rhVar, JSONObject jSONObject) throws Exception {
        if (jSONObject == null) {
            throw new Exception("Missing attributes to update");
        }
        if (!rhVar.exists()) {
            throw new Exception("File does not exist");
        }
        if (!this.d.b(rhVar.getName(), jSONObject)) {
            throw new Exception("Failed to update attribute");
        }
    }

    public void b(rh rhVar) throws Exception {
        if (rhVar.exists()) {
            ArrayList filesInFolderRecursive = IronSourceStorageUtils.getFilesInFolderRecursive(rhVar);
            if (!(IronSourceStorageUtils.deleteFolderContentRecursive(rhVar) && rhVar.delete())) {
                throw new Exception("Failed to delete folder");
            }
            this.d.a(filesInFolderRecursive);
        }
    }

    public JSONObject c(rh rhVar) throws Exception {
        if (rhVar.exists()) {
            return IronSourceStorageUtils.buildFilesMapOfDirectory(rhVar, this.d.b());
        }
        throw new Exception("Folder does not exist");
    }

    public long d(rh rhVar) throws Exception {
        if (rhVar.exists()) {
            return IronSourceStorageUtils.getTotalSizeOfDir(rhVar);
        }
        throw new Exception("Folder does not exist");
    }
}
