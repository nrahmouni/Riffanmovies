package com.mgs.carparking.netbean;

import com.ironsource.s;
import java.io.Serializable;
import wh.p;

/* JADX INFO: compiled from: TopicPidList.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class TopicPidList implements Serializable {
    private boolean isSelector;
    public String name;
    private int pid;

    public final String getName() {
        String str = this.name;
        if (str != null) {
            return str;
        }
        p.y(s.k);
        return null;
    }

    public final int getPid() {
        return this.pid;
    }

    public final boolean isSelector() {
        return this.isSelector;
    }

    public final void setName(String str) {
        p.g(str, "<set-?>");
        this.name = str;
    }

    public final void setPid(int i) {
        this.pid = i;
    }

    public final void setSelector(boolean z) {
        this.isSelector = z;
    }
}
