package com.mgs.carparking.netbean;

import wh.p;

/* JADX INFO: compiled from: SetLanguageEntry.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class SetLanguageEntry {
    private String detailname;
    private int id;
    private boolean isSelector;
    private String name;

    public SetLanguageEntry(int i2, String str, String str2, boolean z) {
        p.g(str, "name");
        p.g(str2, "detailname");
        this.id = i2;
        this.name = str;
        this.detailname = str2;
        this.isSelector = z;
    }

    public final String getDetailname() {
        return this.detailname;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean isSelector() {
        return this.isSelector;
    }

    public final void setDetailname(String str) {
        p.g(str, "<set-?>");
        this.detailname = str;
    }

    public final void setId(int i2) {
        this.id = i2;
    }

    public final void setName(String str) {
        p.g(str, "<set-?>");
        this.name = str;
    }

    public final void setSelector(boolean z) {
        this.isSelector = z;
    }
}
