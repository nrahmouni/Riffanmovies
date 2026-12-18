package com.mgs.carparking.dbtable;

import androidx.databinding.BaseObservable;
import tj.b;
import tj.f;
import wh.i;

/* JADX INFO: compiled from: SpecialCollectionEntry.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@f(name = SpecialCollectionEntry.TABLE_NAME)
public final class SpecialCollectionEntry extends BaseObservable {
    public static final String CONTENT = "content";
    public static final Companion Companion = new Companion(null);
    public static final String ICON = "icon";
    public static final String ID = "id";
    public static final String NAME = "name";
    public static final String TABLE_NAME = "special_collection";
    public static final String USER_NUM = "user_num";

    @b(name = CONTENT)
    private String content;

    @b(name = ICON)
    private String icon;

    @b(name = "id")
    private int id;

    @b(name = "name")
    private String name;

    @b(name = USER_NUM)
    private int user_num;

    /* JADX INFO: compiled from: SpecialCollectionEntry.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    public final String getContent() {
        return this.content;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getUser_num() {
        return this.user_num;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setUser_num(int i) {
        this.user_num = i;
    }

    public String toString() {
        return "SpecialCollectionEntry{id=" + this.id + ", name='" + this.name + "', icon='" + this.icon + "', user_num=" + this.user_num + ", content='" + this.content + "'}";
    }
}
