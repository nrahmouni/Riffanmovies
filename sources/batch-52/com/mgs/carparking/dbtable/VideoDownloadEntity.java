package com.mgs.carparking.dbtable;

import java.io.Serializable;
import tj.b;
import tj.f;
import wh.i;

/* JADX INFO: compiled from: VideoDownloadEntity.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@f(name = VideoDownloadEntity.TABLE_NAME)
public final class VideoDownloadEntity implements Serializable {
    public static final String AUDIO_TYPE = "audio_type";
    public static final String COLLECTION = "collection";
    public static final String COMPLETE = "complete";
    public static final String COMPLETE_NAME = "complete_name";
    public static final String COVER_URL = "coverUrl";
    public static final Companion Companion = new Companion(null);
    public static final String DOWN_URL = "down_url";
    public static final String ID = "id";
    public static final String LAST_NAME = "last_name";
    public static final String NAME = "name";
    public static final String ORGINAL_URL = "orginal_url";
    public static final String SIZE = "size";
    public static final String STATUS = "status";
    public static final String STREAMID = "streamid";
    public static final String TABLE_NAME = "video_download";
    public static final String UPDATE_TIME = "updateTime";
    public static final String URL = "url";
    public static final String VIDEO_POSITION = "video_position";
    public static final String VIDEO_TYPE = "videoType";

    @b(name = AUDIO_TYPE)
    private int audio_type;

    @b(name = COLLECTION)
    private int collection;

    @b(name = "complete")
    private int complete;

    @b(name = COMPLETE_NAME)
    private String complete_name;

    @b(name = COVER_URL)
    private String coverUrl;

    @b(name = DOWN_URL)
    private String down_url;

    @b(name = "id")
    private int id;
    private boolean isCheck;

    @b(name = LAST_NAME)
    private String lastName;

    @b(name = "name")
    private String name;

    @b(name = ORGINAL_URL)
    private String orginal_url;

    @b(name = SIZE)
    private long size;

    @b(name = STATUS)
    private int status;

    @b(name = STREAMID)
    private String streamid;

    @b(name = UPDATE_TIME)
    private long updateTime;

    @b(name = "url")
    private String url;

    @b(name = VIDEO_TYPE)
    private int videoType;

    @b(name = VIDEO_POSITION)
    private int video_position;

    /* JADX INFO: compiled from: VideoDownloadEntity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    public final int getAudio_type() {
        return this.audio_type;
    }

    public final int getCollection() {
        return this.collection;
    }

    public final int getComplete() {
        return this.complete;
    }

    public final String getComplete_name() {
        return this.complete_name;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getDown_url() {
        return this.down_url;
    }

    public final int getId() {
        return this.id;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getName() {
        return this.name;
    }

    public final String getOrginal_url() {
        return this.orginal_url;
    }

    public final long getSize() {
        return this.size;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getStreamid() {
        return this.streamid;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final String getUrl() {
        return this.url;
    }

    public final int getVideoType() {
        return this.videoType;
    }

    public final int getVideo_position() {
        return this.video_position;
    }

    public final boolean isCheck() {
        return this.isCheck;
    }

    public final void setAudio_type(int i) {
        this.audio_type = i;
    }

    public final void setCheck(boolean z) {
        this.isCheck = z;
    }

    public final void setCollection(int i) {
        this.collection = i;
    }

    public final void setComplete(int i) {
        this.complete = i;
    }

    public final void setComplete_name(String str) {
        this.complete_name = str;
    }

    public final void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public final void setDown_url(String str) {
        this.down_url = str;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setLastName(String str) {
        this.lastName = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setOrginal_url(String str) {
        this.orginal_url = str;
    }

    public final void setSize(long j) {
        this.size = j;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setStreamid(String str) {
        this.streamid = str;
    }

    public final void setUpdateTime(long j) {
        this.updateTime = j;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setVideoType(int i) {
        this.videoType = i;
    }

    public final void setVideo_position(int i) {
        this.video_position = i;
    }

    public String toString() {
        return "VideoDownloadEntity{id=" + this.id + ", name='" + this.name + "', lastName='" + this.lastName + "', coverUrl='" + this.coverUrl + "', videoType=" + this.videoType + ", updateTime=" + this.updateTime + ", url='" + this.url + "', complete=" + this.complete + ", size=" + this.size + ", complete_name='" + this.complete_name + "', streamid='" + this.streamid + "', status=" + this.status + ", orginal_url='" + this.orginal_url + "', collection=" + this.collection + ", down_url='" + this.down_url + "', video_position=" + this.video_position + '}';
    }
}
