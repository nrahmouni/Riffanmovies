package com.inmobi.media;

import android.view.MotionEvent;
import com.google.android.material.internal.StaticLayoutBuilderCompat;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class Z6 {
    public final Ya a;
    public final String b;
    public float c;
    public float d;
    public float e;
    public float f;
    public int g;
    public int h;
    public float i;
    public JSONArray j;
    public MotionEvent k;
    public int l;

    public final void a(MotionEvent motionEvent) {
        float y;
        float x;
        float f;
        wh.p.g(motionEvent, "event");
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            wh.p.f(this.b, "TAG");
            motionEvent.toString();
            this.g = motionEvent.getPointerId(motionEvent.getActionIndex());
            this.j = new JSONArray();
            JSONArray jSONArray = new JSONArray((Collection) jh.s.k(new Integer[]{Integer.valueOf(y2.c(motionEvent.getX())), Integer.valueOf(y2.c(motionEvent.getY()))}));
            JSONArray jSONArray2 = this.j;
            if (jSONArray2 != null) {
                jSONArray2.put(jSONArray);
                return;
            }
            return;
        }
        String str = " \n ";
        if (actionMasked == 1) {
            wh.p.f(this.b, "TAG");
            motionEvent.toString();
            this.g = -1;
            JSONArray jSONArray3 = this.j;
            if (jSONArray3 == null || jSONArray3.length() <= 5) {
                return;
            }
            Ya ya = this.a;
            wh.p.g(this, "movementGestureDetector");
            if (ya.getRenderingConfig().getSupportedGestures().contains(2)) {
                f5 f5Var = ya.i;
                if (f5Var != null) {
                    String str2 = Ya.P0;
                    StringBuilder sbA = j6.a(str2, "TAG", "onPanDetected\n ");
                    JSONArray jSONArray4 = this.j;
                    sbA.append(jSONArray4 != null ? Integer.valueOf(jSONArray4.length()) : null);
                    sbA.append(" \n ");
                    sbA.append(this.j);
                    ((g5) f5Var).a(str2, fi.r.j(sbA.toString()));
                }
                ya.b("window.imraidview.onGestureDetected('2', '" + this.j + "');");
            } else {
                f5 f5Var2 = ya.i;
                if (f5Var2 != null) {
                    String str3 = Ya.P0;
                    wh.p.f(str3, "TAG");
                    ((g5) f5Var2).c(str3, "Pan gesture is disabled from config");
                }
            }
            this.j = new JSONArray();
            return;
        }
        if (actionMasked == 2) {
            float y2 = StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD;
            JSONArray jSONArray5 = this.j;
            int i = this.g;
            if (i == -1 || this.h == -1) {
                if (i == -1 || jSONArray5 == null || jSONArray5.length() <= 0 || jSONArray5.length() >= 50) {
                    return;
                }
                try {
                    int iC = y2.c(motionEvent.getX());
                    int iC2 = y2.c(motionEvent.getY());
                    JSONArray jSONArray6 = jSONArray5.getJSONArray(jSONArray5.length() - 1);
                    JSONArray jSONArray7 = new JSONArray((Collection) jh.s.k(new Integer[]{Integer.valueOf(iC), Integer.valueOf(iC2)}));
                    float f2 = jSONArray6.getInt(0) - jSONArray7.getInt(0);
                    float f3 = jSONArray6.getInt(1) - jSONArray7.getInt(1);
                    if (((int) Math.sqrt((f3 * f3) + (f2 * f2))) > 100) {
                        jSONArray5.put(jSONArray7);
                        return;
                    }
                    return;
                } catch (JSONException unused) {
                    return;
                }
            }
            int iFindPointerIndex = motionEvent.findPointerIndex(i);
            int iFindPointerIndex2 = motionEvent.findPointerIndex(this.h);
            if (iFindPointerIndex >= 0) {
                x = motionEvent.getX(iFindPointerIndex);
                y = motionEvent.getY(iFindPointerIndex);
            } else {
                w5 w5Var = w5.a;
                d2 d2Var = new d2(new IllegalArgumentException("Index for mPtrID1=" + this.g + " is " + iFindPointerIndex + " | Pointer count=" + motionEvent.getPointerCount()));
                wh.p.g(d2Var, "event");
                w5.d.a(d2Var);
                y = 0.0f;
                x = 0.0f;
            }
            if (iFindPointerIndex2 >= 0) {
                float x2 = motionEvent.getX(iFindPointerIndex2);
                y2 = motionEvent.getY(iFindPointerIndex2);
                f = x2;
            } else {
                w5 w5Var2 = w5.a;
                d2 d2Var2 = new d2(new IllegalArgumentException("Index for mPtrID1=" + this.h + " is " + iFindPointerIndex2 + " | Pointer count=" + motionEvent.getPointerCount()));
                wh.p.g(d2Var2, "event");
                w5.d.a(d2Var2);
                f = 0.0f;
            }
            float degrees = ((float) Math.toDegrees(((float) Math.atan2(this.d - this.f, this.c - this.e)) - ((float) Math.atan2(y2 - y, f - x)))) % 360;
            if (degrees < -180.0f) {
                degrees += 360.0f;
            }
            if (degrees > 180.0f) {
                degrees -= 360.0f;
            }
            this.i = Math.abs(degrees);
            return;
        }
        if (actionMasked == 3) {
            wh.p.f(this.b, "TAG");
            motionEvent.toString();
            this.g = -1;
            this.h = -1;
            return;
        }
        if (actionMasked == 5) {
            wh.p.f(this.b, "TAG");
            motionEvent.toString();
            this.h = motionEvent.getPointerId(motionEvent.getActionIndex());
            this.k = MotionEvent.obtain(motionEvent);
            int iFindPointerIndex3 = motionEvent.findPointerIndex(this.g);
            int iFindPointerIndex4 = motionEvent.findPointerIndex(this.h);
            if (iFindPointerIndex3 >= 0) {
                this.e = motionEvent.getX(iFindPointerIndex3);
                this.f = motionEvent.getY(iFindPointerIndex3);
            } else {
                w5 w5Var3 = w5.a;
                d2 d2Var3 = new d2(new IllegalArgumentException("Index for mPtrID1=" + this.g + " is " + iFindPointerIndex3 + " | Pointer count=" + motionEvent.getPointerCount()));
                wh.p.g(d2Var3, "event");
                w5.d.a(d2Var3);
            }
            if (iFindPointerIndex4 >= 0) {
                this.c = motionEvent.getX(iFindPointerIndex4);
                this.d = motionEvent.getY(iFindPointerIndex4);
            } else {
                w5 w5Var4 = w5.a;
                d2 d2Var4 = new d2(new IllegalArgumentException("Index for mPtrID2=" + this.h + " is " + iFindPointerIndex4 + " | Pointer count=" + motionEvent.getPointerCount()));
                wh.p.g(d2Var4, "event");
                w5.d.a(d2Var4);
            }
            float f4 = this.e - this.c;
            float f5 = this.f - this.d;
            this.l = (int) Math.sqrt((f5 * f5) + (f4 * f4));
            return;
        }
        if (actionMasked != 6) {
            return;
        }
        wh.p.f(this.b, "TAG");
        motionEvent.toString();
        this.h = -1;
        if (this.i > 30.0f) {
            MotionEvent motionEvent2 = this.k;
            if (motionEvent2 != null) {
                Ya ya2 = this.a;
                wh.p.g(this, "movementGestureDetector");
                wh.p.g(motionEvent2, "initialEvent");
                wh.p.g(motionEvent, "endEvent");
                if (ya2.getRenderingConfig().getSupportedGestures().contains(3)) {
                    f5 f5Var3 = ya2.i;
                    if (f5Var3 != null) {
                        String str4 = Ya.P0;
                        StringBuilder sbA2 = j6.a(str4, "TAG", " Rotation detected ");
                        sbA2.append(this.i);
                        sbA2.append(" \n ");
                        sbA2.append(motionEvent2);
                        sbA2.append(" \n ");
                        sbA2.append(motionEvent);
                        ((g5) f5Var3).a(str4, fi.r.j(sbA2.toString()));
                    }
                    JSONArray jSONArray8 = new JSONArray();
                    jSONArray8.put(new JSONArray((Collection) jh.s.k(new Integer[]{Integer.valueOf(y2.c(motionEvent2.getX())), Integer.valueOf(y2.c(motionEvent2.getY()))})));
                    jSONArray8.put(new JSONArray((Collection) jh.s.k(new Integer[]{Integer.valueOf(y2.c(motionEvent2.getX(1))), Integer.valueOf(y2.c(motionEvent2.getY(1)))})));
                    jSONArray8.put(new JSONArray((Collection) jh.s.k(new Integer[]{Integer.valueOf(y2.c(motionEvent.getX())), Integer.valueOf(y2.c(motionEvent.getY()))})));
                    jSONArray8.put(new JSONArray((Collection) jh.s.k(new Integer[]{Integer.valueOf(y2.c(motionEvent.getX(1))), Integer.valueOf(y2.c(motionEvent.getY(1)))})));
                    ya2.b("window.imraidview.onGestureDetected('3', '" + jSONArray8 + "');");
                } else {
                    f5 f5Var4 = ya2.i;
                    if (f5Var4 != null) {
                        String str5 = Ya.P0;
                        wh.p.f(str5, "TAG");
                        ((g5) f5Var4).c(str5, "Rotation gesture is disabled from config");
                    }
                }
            }
            this.i = StaticLayoutBuilderCompat.DEFAULT_LINE_SPACING_ADD;
        } else {
            str = " \n ";
        }
        float x3 = motionEvent.getX() - motionEvent.getX(1);
        float y3 = motionEvent.getY() - motionEvent.getY(1);
        if (Math.abs(((int) Math.sqrt((y3 * y3) + (x3 * x3))) - this.l) > 500) {
            MotionEvent motionEvent3 = this.k;
            if (motionEvent3 != null) {
                Ya ya3 = this.a;
                wh.p.g(this, "movementGestureDetector");
                wh.p.g(motionEvent3, "initialEvent");
                wh.p.g(motionEvent, "endEvent");
                if (ya3.getRenderingConfig().getSupportedGestures().contains(4)) {
                    f5 f5Var5 = ya3.i;
                    if (f5Var5 != null) {
                        String str6 = Ya.P0;
                        wh.p.f(str6, "TAG");
                        ((g5) f5Var5).a(str6, fi.r.j(" onScaleDetected\n " + motionEvent3 + str + motionEvent));
                    }
                    JSONArray jSONArray9 = new JSONArray();
                    float f6 = 2;
                    jSONArray9.put(new JSONArray((Collection) jh.s.k(new Integer[]{Integer.valueOf(y2.c((motionEvent.getX(1) + motionEvent.getX()) / f6)), Integer.valueOf(y2.c((motionEvent.getY(1) + motionEvent.getY()) / f6))})));
                    ya3.b("window.imraidview.onGestureDetected('4', '" + jSONArray9 + "');");
                } else {
                    f5 f5Var6 = ya3.i;
                    if (f5Var6 != null) {
                        String str7 = Ya.P0;
                        wh.p.f(str7, "TAG");
                        ((g5) f5Var6).c(str7, "Pinch gesture is disabled from config");
                    }
                }
            }
            this.l = Integer.MAX_VALUE;
        }
    }

    public Z6(Ya ya) {
        wh.p.g(ya, "mListener");
        this.a = ya;
        this.b = Z6.class.getSimpleName();
        this.l = Integer.MAX_VALUE;
        this.g = -1;
        this.h = -1;
    }
}
