package com.mgs.carparking.netbean;

import java.io.Serializable;

/* JADX INFO: compiled from: AdInfoDetailEntry.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class AdInfoDetailEntry implements Serializable {
    private int ad_id;
    private String ad_placement_id;
    private int ad_source_id;
    private int ad_type;
    private String btn_content;
    private String content;
    private String error_codes;
    private int is_allow_close;
    private int jump_type;
    private String jump_url;
    private int new_user_has_ad;
    private int num;
    private String pic_url;
    private String sdk_ad_id;
    private String title;

    public final int getAd_id() {
        return this.ad_id;
    }

    public final String getAd_placement_id() {
        return this.ad_placement_id;
    }

    public final int getAd_source_id() {
        return this.ad_source_id;
    }

    public final int getAd_type() {
        return this.ad_type;
    }

    public final String getBtn_content() {
        return this.btn_content;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getError_codes() {
        return this.error_codes;
    }

    public final int getJump_type() {
        return this.jump_type;
    }

    public final String getJump_url() {
        return this.jump_url;
    }

    public final int getNew_user_has_ad() {
        return this.new_user_has_ad;
    }

    public final int getNum() {
        return this.num;
    }

    public final String getPic_url() {
        return this.pic_url;
    }

    public final String getSdk_ad_id() {
        return this.sdk_ad_id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int is_allow_close() {
        return this.is_allow_close;
    }

    public final void setAd_id(int i) {
        this.ad_id = i;
    }

    public final void setAd_placement_id(String str) {
        this.ad_placement_id = str;
    }

    public final void setAd_source_id(int i) {
        this.ad_source_id = i;
    }

    public final void setAd_type(int i) {
        this.ad_type = i;
    }

    public final void setBtn_content(String str) {
        this.btn_content = str;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setError_codes(String str) {
        this.error_codes = str;
    }

    public final void setJump_type(int i) {
        this.jump_type = i;
    }

    public final void setJump_url(String str) {
        this.jump_url = str;
    }

    public final void setNew_user_has_ad(int i) {
        this.new_user_has_ad = i;
    }

    public final void setNum(int i) {
        this.num = i;
    }

    public final void setPic_url(String str) {
        this.pic_url = str;
    }

    public final void setSdk_ad_id(String str) {
        this.sdk_ad_id = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void set_allow_close(int i) {
        this.is_allow_close = i;
    }
}
