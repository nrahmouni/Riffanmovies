package com.mgs.carparking.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import chuangyuan.ycj.videolibrary.widget.VideoPlayerView;
import com.mgs.carparking.model.DOWNLOADVIDEOPLAYVIEWMODEL;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class ActivityDownloadVideoPlayBinding extends ViewDataBinding {

    @NonNull
    public final VideoPlayerView a;

    @Bindable
    public DOWNLOADVIDEOPLAYVIEWMODEL b;

    public ActivityDownloadVideoPlayBinding(Object obj, View view, int i, VideoPlayerView videoPlayerView) {
        super(obj, view, i);
        this.a = videoPlayerView;
    }
}
