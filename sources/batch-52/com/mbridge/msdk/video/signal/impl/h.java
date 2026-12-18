package com.mbridge.msdk.video.signal.impl;

import com.mbridge.msdk.foundation.tools.o0;

/* JADX INFO: compiled from: DefaultJSVideoModule.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class h implements com.mbridge.msdk.video.signal.j {
    public int getBorderViewHeight() {
        return 0;
    }

    public int getBorderViewLeft() {
        return 0;
    }

    public int getBorderViewRadius() {
        return 0;
    }

    public int getBorderViewTop() {
        return 0;
    }

    public int getBorderViewWidth() {
        return 0;
    }

    public boolean isH5Canvas() {
        return false;
    }

    public void soundOperate(int i, int i2) {
        o0.a("DefaultJSVideoModule", "soundOperate:mute=" + i + ",soundViewVisible=" + i2);
    }

    public void alertWebViewShowed() {
        o0.a("DefaultJSVideoModule", "alertWebViewShowed:");
    }

    public void closeVideoOperate(int i, int i2) {
        o0.a("DefaultJSVideoModule", "closeOperte:close=" + i + "closeViewVisible=" + i2);
    }

    public void dismissAllAlert() {
        o0.a("DefaultJSVideoModule", "dismissAllAlert");
    }

    public String getCurrentProgress() {
        o0.a("DefaultJSVideoModule", "getCurrentProgress");
        return "{}";
    }

    public void hideAlertView(int i) {
        o0.a("DefaultJSVideoModule", "hideAlertView:");
    }

    public void notifyCloseBtn(int i) {
        o0.a("DefaultJSVideoModule", "notifyCloseBtn:" + i);
    }

    public void progressBarOperate(int i) {
        o0.a("DefaultJSVideoModule", "progressBarOperate:progressViewVisible=" + i);
    }

    public void progressOperate(int i, int i2) {
        o0.a("DefaultJSVideoModule", "progressOperate:progress=" + i + "progressViewVisible=" + i2);
    }

    public void setCover(boolean z) {
        o0.a("DefaultJSVideoModule", "setCover:" + z);
    }

    public void setMiniEndCardState(boolean z) {
        o0.a("DefaultJSVideoModule", "setMiniEndCardState");
    }

    public void setScaleFitXY(int i) {
        o0.a("DefaultJSVideoModule", "setScaleFitXY:" + i);
    }

    public void setVisible(int i) {
        o0.a("DefaultJSVideoModule", "setVisible:" + i);
    }

    public void showAlertView() {
        o0.a("DefaultJSVideoModule", "showAlertView:");
    }

    public void showIVRewardAlertView(String str) {
        o0.a("DefaultJSVideoModule", "showAlertView:");
    }

    public void showVideoLocation(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        o0.a("DefaultJSVideoModule", "showVideoLocation:marginTop=" + i + ",marginLeft=" + i2 + ",width=" + i3 + ",height=" + i4 + ",radius=" + i5 + ",borderTop=" + i6 + ",borderTop=" + i6 + ",borderLeft=" + i7 + ",borderWidth=" + i8 + ",borderHeight=" + i9);
    }

    public void soundOperate(int i, int i2, String str) {
        o0.a("DefaultJSVideoModule", "soundOperate:mute=" + i + ",soundViewVisible=" + i2 + ",pt=" + str);
    }

    public void videoOperate(int i) {
        o0.a("DefaultJSVideoModule", "videoOperate:" + i);
    }
}
