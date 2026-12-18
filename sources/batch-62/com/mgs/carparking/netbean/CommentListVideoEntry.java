package com.mgs.carparking.netbean;

import java.util.List;

/* JADX INFO: compiled from: CommentListVideoEntry.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class CommentListVideoEntry {
    private String content;
    private String create_at;
    private int discuss_count;
    private List<DiscussListEntry> discuss_list;
    private int id;
    private int is_up;
    private int pid;
    private int user_id;
    private UserInfoEntry user_info;
    private int vod_id;

    public final String getContent() {
        return this.content;
    }

    public final String getCreate_at() {
        return this.create_at;
    }

    public final int getDiscuss_count() {
        return this.discuss_count;
    }

    public final List<DiscussListEntry> getDiscuss_list() {
        return this.discuss_list;
    }

    public final int getId() {
        return this.id;
    }

    public final int getPid() {
        return this.pid;
    }

    public final int getUser_id() {
        return this.user_id;
    }

    public final UserInfoEntry getUser_info() {
        return this.user_info;
    }

    public final int getVod_id() {
        return this.vod_id;
    }

    public final int is_up() {
        return this.is_up;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setCreate_at(String str) {
        this.create_at = str;
    }

    public final void setDiscuss_count(int i2) {
        this.discuss_count = i2;
    }

    public final void setDiscuss_list(List<DiscussListEntry> list) {
        this.discuss_list = list;
    }

    public final void setId(int i2) {
        this.id = i2;
    }

    public final void setPid(int i2) {
        this.pid = i2;
    }

    public final void setUser_id(int i2) {
        this.user_id = i2;
    }

    public final void setUser_info(UserInfoEntry userInfoEntry) {
        this.user_info = userInfoEntry;
    }

    public final void setVod_id(int i2) {
        this.vod_id = i2;
    }

    public final void set_up(int i2) {
        this.is_up = i2;
    }
}
