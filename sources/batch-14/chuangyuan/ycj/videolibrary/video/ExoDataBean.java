package chuangyuan.ycj.videolibrary.video;

import android.os.Parcelable;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class ExoDataBean extends View.BaseSavedState {
    public boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f43c;
    public ArrayList<String> d;

    public ArrayList<String> a() {
        return this.d;
    }

    public int b() {
        return this.f42b;
    }

    public int c() {
        return this.f43c;
    }

    public boolean d() {
        return this.a;
    }

    public void e(boolean z) {
        this.a = z;
    }

    public void f(ArrayList<String> arrayList) {
        this.d = arrayList;
    }

    public void g(int i) {
        this.f42b = i;
    }

    public void h(int i) {
        this.f43c = i;
    }

    public ExoDataBean(Parcelable parcelable) {
        super(parcelable);
    }
}
