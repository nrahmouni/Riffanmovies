package com.mgs.carparking.dbtable;

import androidx.databinding.BaseObservable;
import tj.b;
import tj.f;
import wh.i;

/* JADX INFO: compiled from: VideoStayTimeEntry.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@f(name = VideoStayTimeEntry.TABLE_NAME)
public final class VideoStayTimeEntry extends BaseObservable {
    public static final Companion Companion = new Companion(null);
    public static final String DURATION = "duration";
    public static final String ID = "id";
    public static final String NAME = "name";
    public static final String TABLE_NAME = "video_stay";

    @b(name = DURATION)
    private long duration;

    @b(name = "id")
    private int id;

    @b(name = NAME)
    private String name;

    /* JADX INFO: compiled from: VideoStayTimeEntry.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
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

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public String toString() {
        return "VideoStayTimeEntry{id=" + this.id + ", name='" + this.name + "', duration=" + this.duration + '}';
    }
}
