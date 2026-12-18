package com.kc.openset.ad.base;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.NativeViewConfig;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class ViewHolderManager {
    public static volatile ViewHolderManager viewHolderManager;

    @com.qihoo.SdkProtected.OSETSDK.a
    @Deprecated
    public static class ViewHolder {
        public static final int NO_ERROR = -1;
        private Button btnAct;
        private View containerView;
        private int errorCode = -1;
        private String errorMessage;
        private ImageView ivAdImg;
        private ImageView ivAdSourceImg;
        private ImageView ivClose;
        private ImageView ivIcon;
        private TextView tvAdSource;
        private TextView tvAppAuthorName;
        private TextView tvAppFunction;
        private TextView tvAppName;
        private TextView tvAppPrivacy;
        private TextView tvAppVersion;
        private TextView tvContent;
        private TextView tvPermission;
        private TextView tvTitle;
        private ViewGroup vgVideo;

        static {
            OSETSDKProtected.interface11(71);
        }

        public native void destroy();

        public native Button getAct();

        public native ImageView getAdImgView();

        public native TextView getAppFunction();

        public native TextView getAppPrivacy();

        public native List<View> getClickViews();

        public native ImageView getCloseView();

        public native View getContainerView();

        public native int getErrorCode();

        public native String getErrorMessage();

        public native ImageView getIconView();

        public native TextView getPermission();

        public native ViewGroup getVideoView();

        public native void hideAdImg();

        public native void hideAdSource();

        public native void hideSourceImg();

        public native void setAct(String str);

        public native void setAppAuthorName(String str);

        public native void setAppInfoVisibility(boolean z);

        public native void setAppName(String str);

        public native void setAppVersion(String str);

        public native void setClickListener(View view, View.OnClickListener onClickListener);

        public native void setContent(String str);

        public native void setContentView(View view);

        public native void setErrorCode(int i);

        public native void setErrorMessage(String str);

        public native void setIcon(Context context, String str);

        public native void setSource(String str);

        public native void setSourceImg(Context context, String str);

        public native void setTitle(String str);
    }

    static {
        OSETSDKProtected.interface11(72);
    }

    private ViewHolderManager() {
    }

    public static native ViewHolderManager getInstance();

    @Deprecated
    public native ViewHolder getViewHolder(Activity activity, NativeViewConfig nativeViewConfig);
}
