package com.mgs.carparking.dbtable;

import androidx.databinding.BaseObservable;
import tj.b;
import tj.f;
import wh.i;

/* JADX INFO: compiled from: VideoSkipEntry.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@f(name = VideoSkipEntry.TABLE_NAME)
public final class VideoSkipEntry extends BaseObservable {
    public static final Companion Companion = new Companion(null);
    public static final String ID = "id";
    public static final String PROGRESS_END = "progress_end";
    public static final String PROGRESS_HEAD = "progress_head";
    public static final String TABLE_NAME = "video_skip";

    @b(name = "id")
    private int id;

    @b(name = PROGRESS_END)
    private int progress_end;

    @b(name = PROGRESS_HEAD)
    private int progress_head;

    /* JADX INFO: compiled from: VideoSkipEntry.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    public final int getId() {
        return this.id;
    }

    public final int getProgress_end() {
        return this.progress_end;
    }

    public final int getProgress_head() {
        return this.progress_head;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setProgress_end(int i) {
        this.progress_end = i;
    }

    public final void setProgress_head(int i) {
        this.progress_head = i;
    }
}
