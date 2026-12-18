package com.mgs.carparking.dbtable;

import androidx.databinding.BaseObservable;
import com.opensource.svgaplayer.proto.ShapeEntity;
import tj.b;
import tj.f;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: VideoLookHistoryEntry.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@f(name = VideoLookHistoryEntry.TABLE_NAME)
public final class VideoLookHistoryEntry extends BaseObservable {
    public static final String AUDIOTYPE = "audiotype";
    public static final String COLLECTION = "collection";
    public static final String CONTENNT_POSITION = "contentPosition";
    public static final String COVER_URL = "coverUrl";
    public static final String CURRNET = "current";
    public static final Companion Companion = new Companion(null);
    public static final String DURATION = "duration";
    public static final String ID = "id";
    public static final String ISNOTSHARE = "is_not_share";
    public static final String NAME = "name";
    public static final String SUBTITLETYPE = "subtitletype";
    public static final String TABLE_NAME = "video_history";
    public static final String UPDATE_TIME = "updateTime";
    public static final String URL = "url";
    public static final String VIDEO_DESC = "videoDesc";
    public static final String VIDEO_TYPE = "videoType";

    @b(name = COLLECTION)
    private int collection;

    @b(name = CONTENNT_POSITION)
    private long contentPosition;

    @b(name = COVER_URL)
    private String coverUrl;

    @b(name = CURRNET)
    private int current;

    @b(name = DURATION)
    private long duration;

    @b(name = "id")
    private int id;

    @b(name = ISNOTSHARE)
    private int is_not_share;

    @b(name = NAME)
    private String name;

    @b(name = UPDATE_TIME)
    private long updateTime;

    @b(name = URL)
    private String url;

    @b(name = VIDEO_DESC)
    private String videoDesc;

    @b(name = VIDEO_TYPE)
    private int videoType;

    @b(name = AUDIOTYPE)
    private String audiotype = ShapeEntity.ShapeArgs.DEFAULT_D;

    @b(name = SUBTITLETYPE)
    private String subtitletype = ShapeEntity.ShapeArgs.DEFAULT_D;

    /* JADX INFO: compiled from: VideoLookHistoryEntry.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    public final String getAudiotype() {
        return this.audiotype;
    }

    public final int getCollection() {
        return this.collection;
    }

    public final long getContentPosition() {
        return this.contentPosition;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final int getCurrent() {
        return this.current;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSubtitletype() {
        return this.subtitletype;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getVideoDesc() {
        return this.videoDesc;
    }

    public final int getVideoType() {
        return this.videoType;
    }

    public final int is_not_share() {
        return this.is_not_share;
    }

    public final void setAudiotype(String str) {
        p.g(str, "<set-?>");
        this.audiotype = str;
    }

    public final void setCollection(int i) {
        this.collection = i;
    }

    public final void setContentPosition(long j) {
        this.contentPosition = j;
    }

    public final void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public final void setCurrent(int i) {
        this.current = i;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setSubtitletype(String str) {
        p.g(str, "<set-?>");
        this.subtitletype = str;
    }

    public final void setUpdateTime(long j) {
        this.updateTime = j;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setVideoDesc(String str) {
        this.videoDesc = str;
    }

    public final void setVideoType(int i) {
        this.videoType = i;
    }

    public final void set_not_share(int i) {
        this.is_not_share = i;
    }

    public String toString() {
        return "VideoLookHistoryEntry{id=" + this.id + ", name='" + this.name + "', coverUrl='" + this.coverUrl + "', videoType=" + this.videoType + ", videoDesc='" + this.videoDesc + "', updateTime=" + this.updateTime + ", url='" + this.url + "', current=" + this.current + ", contentPosition=" + this.contentPosition + ", duration=" + this.duration + ", is_not_share=" + this.is_not_share + ", collection=" + this.collection + '}';
    }
}
