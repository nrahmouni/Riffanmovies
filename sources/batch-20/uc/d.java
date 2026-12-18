package uc;

import android.annotation.SuppressLint;
import android.hardware.Camera;
import android.util.Log;

/* JADX INFO: compiled from: OpenCameraInterface.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class d {
    public static final String a = "uc.d";

    public static Camera a() {
        return b(-1);
    }

    @SuppressLint({"NewApi"})
    public static Camera b(int i) {
        boolean z;
        int numberOfCameras = Camera.getNumberOfCameras();
        if (numberOfCameras == 0) {
            Log.w(a, "No cameras!");
            return null;
        }
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            i = 0;
            while (i < numberOfCameras) {
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(i, cameraInfo);
                if (cameraInfo.facing == 0) {
                    break;
                }
                i++;
            }
        }
        if (i < numberOfCameras) {
            Log.i(a, "Opening camera #" + i);
            return Camera.open(i);
        }
        if (z) {
            Log.w(a, "Requested camera does not exist: " + i);
            return null;
        }
        Log.i(a, "No camera facing back; returning camera #0");
        return Camera.open(0);
    }
}
