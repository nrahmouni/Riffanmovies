package com.yk.e.util;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import com.yk.e.object.LifeListener;
import com.yk.e.pl.BaseAdPlayer;
import com.yk.e.pl.OktVideoView;
import com.yk.e.pl.PreloadManager;
import com.yk.e.pl.PreloadTask;
import xyz.doikki.videocontroller.StandardVideoController;
import xyz.doikki.videoplayer.player.BaseVideoView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class AdPlayer extends BaseAdPlayer {
    private AdVideoController controller;
    private OktVideoView videoView;
    private boolean isPlayingCallback = false;
    private boolean isPreLoadSuccess = false;
    private boolean isStatReadyCallback = false;
    private boolean isPlayFailedCallback = false;
    private boolean isPrepareCallback = false;
    private boolean isPause = false;
    private boolean isPlayed = false;
    public long MAX_PRELOAD_TIME = 15000L;
    private boolean isVoice = true;

    public static class AdVideoController extends StandardVideoController {
        private View.OnClickListener clickListener;

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            View.OnClickListener onClickListener = this.clickListener;
            if (onClickListener == null) {
                return true;
            }
            onClickListener.onClick(null);
            return true;
        }

        public void setViewOnClickListener(View.OnClickListener onClickListener) {
            this.clickListener = onClickListener;
        }

        public AdVideoController(@NonNull Context context) {
            super(context);
        }
    }

    private void resetStat() {
        this.isPreLoadSuccess = false;
        this.isPlayingCallback = false;
        this.isStatReadyCallback = false;
        this.isPause = false;
        this.isPlayFailedCallback = false;
        this.isPrepareCallback = false;
        this.isPlayed = false;
    }

    public void play(Context context, String str) {
        play(context, str, false);
    }

    public void resetIsPlayingCallback() {
        this.isPlayingCallback = false;
    }

    public void addFragmentLife(Activity activity) {
        Constant.addFragmentListener(activity, new LifeListener() { // from class: com.yk.e.util.AdPlayer.2
            @Override // com.yk.e.object.LifeListener
            public void onCreate(Bundle bundle) {
            }

            @Override // com.yk.e.object.LifeListener
            public void onStart() {
            }

            @Override // com.yk.e.object.LifeListener
            public void onDestroy() {
                AdPlayer.this.release();
            }

            @Override // com.yk.e.object.LifeListener
            public void onPause() {
                if (AdPlayer.this.isPlayed) {
                    AdPlayer.this.pause();
                    AdPlayer.this.isPause = true;
                }
            }

            @Override // com.yk.e.object.LifeListener
            public void onResume() {
                if (AdPlayer.this.isPlayed && AdPlayer.this.isPause) {
                    AdPlayer.this.isPause = false;
                    AdPlayer.this.isPlayFailedCallback = false;
                    AdPlayer.this.restore();
                }
            }

            @Override // com.yk.e.object.LifeListener
            public void onStop() {
                if (AdPlayer.this.isPlayed) {
                    AdPlayer.this.isPause = true;
                }
            }
        });
    }

    public int getDuration() {
        OktVideoView oktVideoView = this.videoView;
        if (oktVideoView != null) {
            return (int) (oktVideoView.getDuration() / 1000);
        }
        return 0;
    }

    public int getRestTime() {
        try {
            OktVideoView oktVideoView = this.videoView;
            if (oktVideoView == null) {
                return 0;
            }
            return ((int) (oktVideoView.getDuration() / 1000)) - ((int) (this.videoView.getCurrentPosition() / 1000));
        } catch (Exception e2) {
            printErrMsg("getRestTime", e2);
            return 0;
        }
    }

    public void hasVoice() {
        printMsg("hasVoice");
        OktVideoView oktVideoView = this.videoView;
        if (oktVideoView != null) {
            this.isVoice = true;
            oktVideoView.setVolume(1.0f, 1.0f);
        }
    }

    public void init(Context context, View view, String str) {
        printMsg("init");
        AdVideoController adVideoController = new AdVideoController(context);
        this.controller = adVideoController;
        adVideoController.setDoubleTapTogglePlayEnabled(false);
        this.controller.setGestureEnabled(false);
        this.controller.setCanChangePosition(false);
        resetStat();
        OktVideoView oktVideoView = (OktVideoView) view;
        this.videoView = oktVideoView;
        oktVideoView.setVideoController(this.controller);
        this.videoView.addOnStateChangeListener(new BaseVideoView.a() { // from class: com.yk.e.util.AdPlayer.1
            public void onPlayStateChanged(int i) {
                if (i == -1) {
                    if (AdPlayer.this.isPlayFailedCallback) {
                        return;
                    }
                    AdPlayer.this.isPlayFailedCallback = true;
                    AdPlayer.this.onPlayFailed("视频播放出错");
                    return;
                }
                if (i == 5) {
                    AdPlayer.this.onPlayComplete();
                    return;
                }
                if (i == 2) {
                    if (AdPlayer.this.isPrepareCallback) {
                        return;
                    }
                    AdPlayer.this.isPrepareCallback = true;
                    AdPlayer.this.onPrepared();
                    return;
                }
                if (i == 3 && !AdPlayer.this.isPlayingCallback) {
                    AdPlayer.this.isPlayingCallback = true;
                    AdPlayer.this.isPlayed = true;
                    AdPlayer.this.onStartPlay();
                }
            }

            public void onPlayerStateChanged(int i) {
            }
        });
    }

    public boolean isVoice() {
        return this.isVoice;
    }

    public void noVoice() {
        printMsg("noVoice");
        OktVideoView oktVideoView = this.videoView;
        if (oktVideoView != null) {
            this.isVoice = false;
            oktVideoView.setVolume(0.0f, 0.0f);
        }
    }

    public void pause() {
        printMsg("pause");
        OktVideoView oktVideoView = this.videoView;
        if (oktVideoView != null) {
            oktVideoView.pause();
        }
    }

    public void play(Context context, String str, boolean z) {
        try {
            printMsg("play url = " + CoreUtils.getFilenameFromURL(str) + ", isCycle = " + z);
            OktVideoView oktVideoView = this.videoView;
            if (oktVideoView != null) {
                oktVideoView.setLooping(z);
                String playUrl = PreloadManager.getInstance(context).getPlayUrl(str);
                printMsg("realUrl = " + playUrl);
                this.videoView.setUrl(playUrl);
                this.videoView.start();
            }
        } catch (Exception e2) {
            printErrMsg("play", e2);
            onPlayError(e2.getMessage());
        }
    }

    public void play4PreLoad() {
        printMsg("play4PreLoad");
        OktVideoView oktVideoView = this.videoView;
        if (oktVideoView != null) {
            oktVideoView.play4PreLoad();
        }
    }

    public void preLoad(final Activity activity, String str) {
        printMsg("preload, url = " + CoreUtils.getFilenameFromURL(str));
        resetStat();
        try {
            PreloadManager.getInstance(activity.getApplicationContext()).addPreloadTask(str, (int) (System.currentTimeMillis() / 1000), new PreloadTask.IPreloadCallback() { // from class: com.yk.e.util.AdPlayer.3
                public void onCancel(int i) {
                }

                public void onFailed(int i, final String str2) {
                    activity.runOnUiThread(new Runnable() { // from class: com.yk.e.util.AdPlayer.3.2
                        @Override // java.lang.Runnable
                        public void run() {
                            AdPlayer.this.onPreLoadFailed(str2);
                        }
                    });
                }

                public void onSuccess(int i) {
                    AdPlayer.this.isPreLoadSuccess = true;
                    activity.runOnUiThread(new Runnable() { // from class: com.yk.e.util.AdPlayer.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (AdPlayer.this.isStatReadyCallback) {
                                return;
                            }
                            AdPlayer.this.isStatReadyCallback = true;
                            AdPlayer.this.isPreLoadSuccess = true;
                            AdPlayer.this.onReady();
                        }
                    });
                }
            });
            new Handler().postDelayed(new Runnable() { // from class: com.yk.e.util.AdPlayer.4
                @Override // java.lang.Runnable
                public void run() {
                    if (AdPlayer.this.isPreLoadSuccess) {
                        return;
                    }
                    AdPlayer.this.isStatReadyCallback = true;
                    AdPlayer.this.onPreLoadFailed("preLoad timeout");
                }
            }, this.MAX_PRELOAD_TIME);
        } catch (Exception e2) {
            printErrMsg("preLoad", e2);
            onPreLoadFailed("preLoad failed, " + e2.getMessage());
        }
    }

    public void release() {
        printMsg("release");
        try {
            OktVideoView oktVideoView = this.videoView;
            if (oktVideoView != null) {
                oktVideoView.release();
                this.videoView = null;
            }
        } catch (Exception e2) {
            printErrMsg("release", e2);
        }
    }

    public void restore() {
        printMsg("restore");
        OktVideoView oktVideoView = this.videoView;
        if (oktVideoView != null) {
            oktVideoView.resume();
        }
    }

    public void seekTo(long j) {
        OktVideoView oktVideoView = this.videoView;
        if (oktVideoView != null) {
            oktVideoView.seekTo(j);
        }
    }

    public void setViewOnClickListener(View.OnClickListener onClickListener) {
        AdVideoController adVideoController = this.controller;
        if (adVideoController != null) {
            adVideoController.setViewOnClickListener(onClickListener);
        }
    }

    public void stop() {
        printMsg("stop");
        OktVideoView oktVideoView = this.videoView;
        if (oktVideoView != null) {
            oktVideoView.pause();
        }
    }
}
