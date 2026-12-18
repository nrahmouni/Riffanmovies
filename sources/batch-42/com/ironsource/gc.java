package com.ironsource;

import android.util.Pair;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class gc implements Runnable {
    private static final String e = "Content-Type";
    private static final String f = "application/json";
    private wf a;
    public String b;
    public String c;
    public ArrayList<wb> d;

    public gc(wf wfVar, String str, String str2, ArrayList<wb> arrayList) {
        this.a = wfVar;
        this.b = str;
        this.c = str2;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        wf.a aVarA;
        wf.a aVar = new wf.a(this.d);
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Pair(e, f));
            jq jqVarB = vg.b(this.c, this.b, arrayList);
            aVarA = aVar.a(jqVarB.a()).a(jqVarB.a);
        } catch (Exception e2) {
            n9.d().a(e2);
            IronLog.INTERNAL.error("EventsSender failed to send events - " + e2.getLocalizedMessage());
            aVarA = aVar.a(e2 instanceof ko).a(e2);
        }
        wf wfVar = this.a;
        if (wfVar != null) {
            wfVar.a(aVarA);
        }
    }
}
