package com.mgs.carparking.download;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;
import com.mgs.carparking.netbean.DownloadListener;
import d9.a;
import tj.b;
import tj.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
@f(name = "download_history")
public class DownloadEntity extends BaseObservable implements DownloadListener {

    @b(name = "url")
    public String a;

    @b(name = "file_name")
    public String b;

    @b(name = "origin_file_name")
    public String c;

    @b(name = "length")
    public long d;

    @b(name = "progress")
    public int e;

    @b(name = "curr_position")
    public long f;

    @b(name = "status")
    public int g;

    @b(name = "file_type")
    public int h;

    @b(name = "create_time")
    public long i;

    @b(name = "local_path")
    public String j;

    public void onCanceled() {
        h(5);
    }

    public void onFailed() {
        h(2);
    }

    public void onPaused() {
        h(4);
    }

    public void onSuccess() {
        h(1);
    }

    public long a() {
        return this.i;
    }

    @Bindable
    public long b() {
        return this.f;
    }

    @Bindable
    public String c() {
        return this.b;
    }

    public int d() {
        return this.h;
    }

    public String e() {
        return this.c;
    }

    @Bindable
    public int f() {
        return this.g;
    }

    public void g(long j) {
        this.f = j;
        notifyPropertyChanged(1);
    }

    public long getLength() {
        return this.d;
    }

    public String getLocalPath() {
        return this.j;
    }

    public String getUrl() {
        return this.a;
    }

    public void h(int i) {
        this.g = i;
        notifyPropertyChanged(5);
        a.a().b(this.a, this.b, i, this.f, this.d);
    }

    public void setLength(long j) {
        this.d = j;
    }

    public void setProgress(int i) {
        this.e = i;
        notifyPropertyChanged(4);
        g((((long) i) * this.d) / 100);
    }

    public String toString() {
        return "DownloadEntity{fileName='" + this.b + "'}";
    }
}
