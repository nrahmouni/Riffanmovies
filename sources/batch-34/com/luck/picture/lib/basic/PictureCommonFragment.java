package com.luck.picture.lib.basic;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.media.SoundPool;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import c8.a0;
import c8.b0;
import c8.d0;
import c8.e0;
import c8.w;
import com.inmobi.commons.core.configs.CrashConfig;
import com.inmobi.commons.core.configs.RootConfig;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.luck.picture.lib.R;
import com.luck.picture.lib.R$string;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.dialog.PhotoItemSelectedDialog;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.service.ForegroundService;
import com.luck.picture.lib.style.PictureWindowAnimationStyle;
import com.luck.picture.lib.thread.PictureThreadUtils;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import l8.p;
import l8.r;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class PictureCommonFragment extends Fragment {
    public static final String l = PictureCommonFragment.class.getSimpleName();
    public i8.c a;
    public com.luck.picture.lib.basic.a b;
    public int c = 1;
    public e8.a d;
    public PictureSelectionConfig e;
    public Dialog f;
    public SoundPool g;
    public int h;
    public long i;
    public Dialog j;
    public Context k;

    public class a implements c8.d<ArrayList<LocalMedia>> {
        public a() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(ArrayList<LocalMedia> arrayList) {
            PictureCommonFragment.this.o0(arrayList);
        }
    }

    public class b implements c8.l {
        public final /* synthetic */ ConcurrentHashMap a;
        public final /* synthetic */ ArrayList b;

        public b(ConcurrentHashMap concurrentHashMap, ArrayList arrayList) {
            this.a = concurrentHashMap;
            this.b = arrayList;
        }

        public void a(String str, String str2) {
            LocalMedia localMedia = (LocalMedia) this.a.get(str);
            if (localMedia != null) {
                localMedia.s0(str2);
                this.a.remove(str);
            }
            if (this.a.size() == 0) {
                PictureCommonFragment.this.Y(this.b);
            }
        }
    }

    public class c implements c8.l {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ ConcurrentHashMap b;

        public c(ArrayList arrayList, ConcurrentHashMap concurrentHashMap) {
            this.a = arrayList;
            this.b = concurrentHashMap;
        }

        public void a(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                PictureCommonFragment.this.J(this.a);
                return;
            }
            LocalMedia localMedia = (LocalMedia) this.b.get(str);
            if (localMedia != null) {
                localMedia.t0(str2);
                this.b.remove(str);
            }
            if (this.b.size() == 0) {
                PictureCommonFragment.this.J(this.a);
            }
        }
    }

    public class d extends PictureThreadUtils.d<ArrayList<LocalMedia>> {
        public final /* synthetic */ ConcurrentHashMap h;
        public final /* synthetic */ ArrayList i;

        public class a implements c8.l {
            public a() {
            }

            public void a(String str, String str2) {
                LocalMedia localMedia;
                if (!TextUtils.isEmpty(str) && (localMedia = (LocalMedia) d.this.h.get(str)) != null) {
                    if (TextUtils.isEmpty(localMedia.x())) {
                        localMedia.q0(str2);
                    }
                    if (PictureCommonFragment.this.e.S) {
                        localMedia.l0(str2);
                        localMedia.k0(!TextUtils.isEmpty(str2));
                    }
                    d.this.h.remove(str);
                }
            }
        }

        public d(ConcurrentHashMap concurrentHashMap, ArrayList arrayList) {
            this.h = concurrentHashMap;
            this.i = arrayList;
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public ArrayList<LocalMedia> g() {
            Iterator it = this.h.entrySet().iterator();
            while (it.hasNext()) {
                LocalMedia localMedia = (LocalMedia) ((Map.Entry) it.next()).getValue();
                if (PictureCommonFragment.this.e.S || TextUtils.isEmpty(localMedia.x())) {
                    PictureSelectionConfig.P0.a(PictureCommonFragment.this.K(), localMedia.u(), localMedia.q(), new a());
                }
            }
            return this.i;
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void o(ArrayList<LocalMedia> arrayList) {
            PictureThreadUtils.d(this);
            PictureCommonFragment.this.I(arrayList);
        }
    }

    public class e extends PictureThreadUtils.d<ArrayList<LocalMedia>> {
        public final /* synthetic */ ArrayList h;

        public class a implements c8.c<LocalMedia> {
            public a() {
            }
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public ArrayList<LocalMedia> g() {
            for (int i = 0; i < this.h.size(); i++) {
                int i2 = i;
                PictureSelectionConfig.O0.a(PictureCommonFragment.this.K(), PictureCommonFragment.this.e.S, i2, (LocalMedia) this.h.get(i), new a());
            }
            return this.h;
        }

        public e(ArrayList arrayList) {
            this.h = arrayList;
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void o(ArrayList<LocalMedia> arrayList) {
            PictureThreadUtils.d(this);
            PictureCommonFragment.this.I(arrayList);
        }
    }

    public class f implements c8.d<Boolean> {
        public f() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(Boolean bool) {
            if (bool.booleanValue()) {
                PictureCommonFragment.this.R(i8.b.a);
            }
        }
    }

    public class g implements View.OnKeyListener {
        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (i != 4 || keyEvent.getAction() != 1) {
                return false;
            }
            PictureCommonFragment.this.j0();
            return true;
        }

        public g() {
        }
    }

    public class h implements c8.k {
        public void a(View view, int i) {
            if (i == 0) {
                if (PictureSelectionConfig.T0 != null) {
                    PictureCommonFragment.this.i0(1);
                    return;
                } else {
                    PictureCommonFragment.this.t0();
                    return;
                }
            }
            if (i != 1) {
                return;
            }
            if (PictureSelectionConfig.T0 != null) {
                PictureCommonFragment.this.i0(2);
            } else {
                PictureCommonFragment.this.w0();
            }
        }

        public h() {
        }
    }

    public class i implements PhotoItemSelectedDialog.a {
        public i() {
        }

        public void a(boolean z, DialogInterface dialogInterface) {
            PictureCommonFragment pictureCommonFragment = PictureCommonFragment.this;
            if (pictureCommonFragment.e.b && z) {
                pictureCommonFragment.j0();
            }
        }
    }

    public class j implements i8.c {
        public j() {
        }

        @Override // i8.c
        public void a() {
            PictureCommonFragment.this.Q(i8.b.b);
        }

        @Override // i8.c
        public void onGranted() {
            PictureCommonFragment.this.K0();
        }
    }

    public class k implements i8.c {
        public k() {
        }

        @Override // i8.c
        public void a() {
            PictureCommonFragment.this.Q(i8.b.b);
        }

        @Override // i8.c
        public void onGranted() {
            PictureCommonFragment.this.L0();
        }
    }

    public class l implements a0 {
        public final /* synthetic */ int a;

        public l(int i) {
            this.a = i;
        }
    }

    public class m extends PictureThreadUtils.d<LocalMedia> {
        public final /* synthetic */ Intent h;

        public m(Intent intent) {
            this.h = intent;
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
        public LocalMedia g() {
            String strM = PictureCommonFragment.this.M(this.h);
            if (!TextUtils.isEmpty(strM)) {
                PictureCommonFragment.this.e.a0 = strM;
            }
            if (TextUtils.isEmpty(PictureCommonFragment.this.e.a0)) {
                return null;
            }
            if (PictureCommonFragment.this.e.a == x7.e.b()) {
                PictureCommonFragment.this.w();
            }
            PictureCommonFragment pictureCommonFragment = PictureCommonFragment.this;
            return pictureCommonFragment.i(pictureCommonFragment.e.a0);
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
        public void o(LocalMedia localMedia) {
            PictureThreadUtils.d(this);
            if (localMedia != null) {
                PictureCommonFragment.this.p0(localMedia);
                PictureCommonFragment.this.F(localMedia);
            }
        }
    }

    public class n implements c8.l {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ ConcurrentHashMap b;

        public n(ArrayList arrayList, ConcurrentHashMap concurrentHashMap) {
            this.a = arrayList;
            this.b = concurrentHashMap;
        }

        public void a(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                PictureCommonFragment.this.o0(this.a);
                return;
            }
            LocalMedia localMedia = (LocalMedia) this.b.get(str);
            if (localMedia != null) {
                if (l8.l.e()) {
                    if (!TextUtils.isEmpty(str2) && (str2.contains("Android/data/") || str2.contains("data/user/"))) {
                        localMedia.Q(str2);
                        localMedia.R(!TextUtils.isEmpty(str2));
                        localMedia.q0(localMedia.g());
                    }
                } else {
                    localMedia.Q(str2);
                    localMedia.R(!TextUtils.isEmpty(str2));
                }
                this.b.remove(str);
            }
            if (this.b.size() == 0) {
                PictureCommonFragment.this.o0(this.a);
            }
        }
    }

    public static void safedk_Fragment_startActivityForResult_6fd6bf7695baae8f1a141a4d4340bbe1(Fragment p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroidx/fragment/app/Fragment;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    public void F(LocalMedia localMedia) {
    }

    public void G0(View view) {
        view.setFocusableInTouchMode(true);
        view.requestFocus();
        view.setOnKeyListener(new g());
    }

    public String M(Intent intent) {
        if (intent == null) {
            return null;
        }
        Uri data = (Uri) intent.getParcelableExtra("output");
        if (this.e.a == x7.e.b() && data == null) {
            data = intent.getData();
        }
        if (data == null) {
            return null;
        }
        return x7.d.c(data.toString()) ? data.toString() : data.getPath();
    }

    public int N() {
        return 0;
    }

    public void R(String[] strArr) {
    }

    public void Z() {
    }

    public void c0(Intent intent) {
    }

    public void d0() {
    }

    public void e0() {
    }

    public void g0(LocalMedia localMedia) {
    }

    public void h0() {
    }

    public void l0(ArrayList<LocalMedia> arrayList) {
        LocalMedia localMedia;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            localMedia = arrayList.get(i2);
            if (x7.d.h(arrayList.get(i2).q())) {
                PictureSelectionConfig.M0.a(this, localMedia, arrayList, 69);
            }
        }
        localMedia = null;
        PictureSelectionConfig.M0.a(this, localMedia, arrayList, 69);
    }

    public void r0(boolean z, LocalMedia localMedia) {
    }

    @SuppressLint({"StringFormatInvalid", "StringFormatMatches"})
    public boolean t(LocalMedia localMedia, boolean z, String str, int i2, long j2, long j3) {
        PictureSelectionConfig pictureSelectionConfig = this.e;
        long j4 = pictureSelectionConfig.z;
        if (j4 > 0 && j2 > j4) {
            e0 e0Var = PictureSelectionConfig.U0;
            if (e0Var != null && e0Var.a(K(), localMedia, this.e, 1)) {
                return true;
            }
            J0(getString(R$string.ps_select_max_size, new Object[]{l8.k.f(this.e.z)}));
            return true;
        }
        long j5 = pictureSelectionConfig.A;
        if (j5 > 0 && j2 < j5) {
            e0 e0Var2 = PictureSelectionConfig.U0;
            if (e0Var2 != null && e0Var2.a(K(), localMedia, this.e, 2)) {
                return true;
            }
            J0(getString(R$string.ps_select_min_size, new Object[]{l8.k.f(this.e.A)}));
            return true;
        }
        if (x7.d.i(str)) {
            PictureSelectionConfig pictureSelectionConfig2 = this.e;
            if (pictureSelectionConfig2.j == 2) {
                if (pictureSelectionConfig2.m <= 0) {
                    e0 e0Var3 = PictureSelectionConfig.U0;
                    if (e0Var3 != null && e0Var3.a(K(), localMedia, this.e, 3)) {
                        return true;
                    }
                    J0(getString(R$string.ps_rule));
                    return true;
                }
                if (!z && g8.a.n().size() >= this.e.k) {
                    e0 e0Var4 = PictureSelectionConfig.U0;
                    if (e0Var4 != null && e0Var4.a(K(), localMedia, this.e, 4)) {
                        return true;
                    }
                    J0(getString(R$string.ps_message_max_num, new Object[]{Integer.valueOf(this.e.k)}));
                    return true;
                }
                if (!z && i2 >= this.e.m) {
                    e0 e0Var5 = PictureSelectionConfig.U0;
                    if (e0Var5 != null && e0Var5.a(K(), localMedia, this.e, 6)) {
                        return true;
                    }
                    J0(P(K(), str, this.e.m));
                    return true;
                }
            }
            if (!z && this.e.t > 0 && l8.d.i(j3) < this.e.t) {
                e0 e0Var6 = PictureSelectionConfig.U0;
                if (e0Var6 != null && e0Var6.a(K(), localMedia, this.e, 9)) {
                    return true;
                }
                J0(getString(R$string.ps_select_video_min_second, new Object[]{Integer.valueOf(this.e.t / 1000)}));
                return true;
            }
            if (!z && this.e.s > 0 && l8.d.i(j3) > this.e.s) {
                e0 e0Var7 = PictureSelectionConfig.U0;
                if (e0Var7 != null && e0Var7.a(K(), localMedia, this.e, 8)) {
                    return true;
                }
                J0(getString(R$string.ps_select_video_max_second, new Object[]{Integer.valueOf(this.e.s / 1000)}));
                return true;
            }
        } else if (this.e.j == 2 && !z && g8.a.n().size() >= this.e.k) {
            e0 e0Var8 = PictureSelectionConfig.U0;
            if (e0Var8 != null && e0Var8.a(K(), localMedia, this.e, 4)) {
                return true;
            }
            J0(getString(R$string.ps_message_max_num, new Object[]{Integer.valueOf(this.e.k)}));
            return true;
        }
        return false;
    }

    public void z0(boolean z) {
    }

    public static class o {
        public int a;
        public Intent b;

        public o(int i, Intent intent) {
            this.a = i;
            this.b = intent;
        }
    }

    public final void D() {
        z7.h hVarA;
        if (PictureSelectionConfig.R0 != null || (hVarA = v7.b.c().a()) == null) {
            return;
        }
        PictureSelectionConfig.R0 = hVarA.e();
    }

    public void D0(long j2) {
        this.i = j2;
    }

    public void E0(i8.c cVar) {
        this.a = cVar;
    }

    public final void G(Intent intent) {
        PictureThreadUtils.h(new m(intent));
    }

    public final void H0() {
        if (this.e.K) {
            b8.a.c(requireActivity(), PictureSelectionConfig.S0.c().S());
        }
    }

    public long L() {
        long j2 = this.i;
        if (j2 > 50) {
            j2 -= 50;
        }
        if (j2 >= 0) {
            return j2;
        }
        return 0L;
    }

    public final void N0(ArrayList<LocalMedia> arrayList) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            LocalMedia localMedia = arrayList.get(i2);
            String strD = localMedia.d();
            if (x7.d.i(localMedia.q()) || x7.d.o(strD)) {
                concurrentHashMap.put(strD, localMedia);
            }
        }
        if (concurrentHashMap.size() == 0) {
            Y(arrayList);
            return;
        }
        Iterator it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            PictureSelectionConfig.i1.a(K(), (String) ((Map.Entry) it.next()).getKey(), new b(concurrentHashMap, arrayList));
        }
    }

    public o O(int i2, ArrayList<LocalMedia> arrayList) {
        return new o(i2, arrayList != null ? w7.j.d(arrayList) : null);
    }

    public void Q(String[] strArr) {
        i8.b.a = strArr;
        if (strArr != null && strArr.length > 0) {
            p.c(K(), strArr[0], true);
        }
        if (PictureSelectionConfig.e1 == null) {
            i8.d.a(this, IronSourceConstants.RV_API_HAS_AVAILABILITY_FALSE);
        } else {
            m0(false, null);
            PictureSelectionConfig.e1.a(this, strArr, IronSourceConstants.RV_API_HAS_AVAILABILITY_FALSE, new f());
        }
    }

    public final void V(ArrayList<LocalMedia> arrayList) {
        if (this.e.S) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                LocalMedia localMedia = arrayList.get(i2);
                localMedia.k0(true);
                localMedia.l0(localMedia.u());
            }
        }
    }

    public void W(int i2, String[] strArr) {
        PictureSelectionConfig.Z0.b(this, strArr, new l(i2));
    }

    public void b0(ArrayList<LocalMedia> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Uri uriFromFile = null;
        Uri uriFromFile2 = null;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            LocalMedia localMedia = arrayList.get(i2);
            arrayList2.add(localMedia.d());
            if (uriFromFile == null && x7.d.h(localMedia.q())) {
                String strD = localMedia.d();
                uriFromFile = (x7.d.c(strD) || x7.d.g(strD)) ? Uri.parse(strD) : Uri.fromFile(new File(strD));
                uriFromFile2 = Uri.fromFile(new File(new File(l8.h.b(K(), 1)).getAbsolutePath(), l8.d.c("CROP_") + ".jpg"));
            }
        }
        PictureSelectionConfig.N0.a(this, uriFromFile, uriFromFile2, arrayList2, 69);
    }

    public final void h(ArrayList<LocalMedia> arrayList) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            LocalMedia localMedia = arrayList.get(i2);
            if (!x7.d.d(localMedia.q())) {
                concurrentHashMap.put(localMedia.d(), localMedia);
            }
        }
        if (concurrentHashMap.size() == 0) {
            J(arrayList);
            return;
        }
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            PictureSelectionConfig.h1.a(K(), (String) entry.getKey(), ((LocalMedia) entry.getValue()).q(), new c(arrayList, concurrentHashMap));
        }
    }

    public boolean j() {
        return PictureSelectionConfig.h1 != null;
    }

    public final boolean k() {
        PictureSelectionConfig pictureSelectionConfig = this.e;
        if (pictureSelectionConfig.j == 2 && !pictureSelectionConfig.b) {
            if (pictureSelectionConfig.P) {
                ArrayList arrayListN = g8.a.n();
                int i2 = 0;
                int i3 = 0;
                for (int i4 = 0; i4 < arrayListN.size(); i4++) {
                    if (x7.d.i(((LocalMedia) arrayListN.get(i4)).q())) {
                        i3++;
                    } else {
                        i2++;
                    }
                }
                PictureSelectionConfig pictureSelectionConfig2 = this.e;
                int i5 = pictureSelectionConfig2.l;
                if (i5 > 0 && i2 < i5) {
                    e0 e0Var = PictureSelectionConfig.U0;
                    if (e0Var != null && e0Var.a(K(), null, this.e, 5)) {
                        return true;
                    }
                    J0(getString(R$string.ps_min_img_num, new Object[]{String.valueOf(this.e.l)}));
                    return true;
                }
                int i6 = pictureSelectionConfig2.n;
                if (i6 > 0 && i3 < i6) {
                    e0 e0Var2 = PictureSelectionConfig.U0;
                    if (e0Var2 != null && e0Var2.a(K(), null, this.e, 7)) {
                        return true;
                    }
                    J0(getString(R$string.ps_min_video_num, new Object[]{String.valueOf(this.e.n)}));
                    return true;
                }
            } else {
                String strO = g8.a.o();
                if (x7.d.h(strO) && this.e.l > 0 && g8.a.l() < this.e.l) {
                    e0 e0Var3 = PictureSelectionConfig.U0;
                    if (e0Var3 != null && e0Var3.a(K(), null, this.e, 5)) {
                        return true;
                    }
                    J0(getString(R$string.ps_min_img_num, new Object[]{String.valueOf(this.e.l)}));
                    return true;
                }
                if (x7.d.i(strO) && this.e.n > 0 && g8.a.l() < this.e.n) {
                    e0 e0Var4 = PictureSelectionConfig.U0;
                    if (e0Var4 != null && e0Var4.a(K(), null, this.e, 7)) {
                        return true;
                    }
                    J0(getString(R$string.ps_min_video_num, new Object[]{String.valueOf(this.e.n)}));
                    return true;
                }
                if (x7.d.d(strO) && this.e.o > 0 && g8.a.l() < this.e.o) {
                    e0 e0Var5 = PictureSelectionConfig.U0;
                    if (e0Var5 != null && e0Var5.a(K(), null, this.e, 12)) {
                        return true;
                    }
                    J0(getString(R$string.ps_min_audio_num, new Object[]{String.valueOf(this.e.o)}));
                    return true;
                }
            }
        }
        return false;
    }

    public boolean l() {
        if (PictureSelectionConfig.L0 != null) {
            for (int i2 = 0; i2 < g8.a.l(); i2++) {
                if (x7.d.h(((LocalMedia) g8.a.n().get(i2)).q())) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean m() {
        if (PictureSelectionConfig.N0 == null) {
            return false;
        }
        HashSet hashSet = new HashSet();
        List list = this.e.R;
        if (list != null && list.size() > 0) {
            hashSet.addAll(list);
        }
        if (g8.a.l() == 1) {
            String strO = g8.a.o();
            boolean zH = x7.d.h(strO);
            if (zH && hashSet.contains(strO)) {
                return false;
            }
            return zH;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < g8.a.l(); i3++) {
            LocalMedia localMedia = (LocalMedia) g8.a.n().get(i3);
            if (x7.d.h(localMedia.q()) && hashSet.contains(localMedia.q())) {
                i2++;
            }
        }
        return i2 != g8.a.l();
    }

    public void m0(boolean z, String[] strArr) {
        c8.o oVar = PictureSelectionConfig.d1;
        if (oVar != null) {
            if (!z) {
                oVar.a(this);
            } else if (i8.a.h(K(), strArr)) {
                p.c(K(), strArr[0], false);
            } else {
                if (p.a(K(), strArr[0], false)) {
                    return;
                }
                PictureSelectionConfig.d1.b(this, strArr);
            }
        }
    }

    public boolean n() {
        if (PictureSelectionConfig.K0 != null) {
            for (int i2 = 0; i2 < g8.a.l(); i2++) {
                if (x7.d.h(((LocalMedia) g8.a.n().get(i2)).q())) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean o() {
        if (PictureSelectionConfig.M0 == null) {
            return false;
        }
        HashSet hashSet = new HashSet();
        List list = this.e.R;
        if (list != null && list.size() > 0) {
            hashSet.addAll(list);
        }
        if (g8.a.l() == 1) {
            String strO = g8.a.o();
            boolean zH = x7.d.h(strO);
            if (zH && hashSet.contains(strO)) {
                return false;
            }
            return zH;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < g8.a.l(); i3++) {
            LocalMedia localMedia = (LocalMedia) g8.a.n().get(i3);
            if (x7.d.h(localMedia.q()) && hashSet.contains(localMedia.q())) {
                i2++;
            }
        }
        return i2 != g8.a.l();
    }

    @Nullable
    public Animation onCreateAnimation(int i2, boolean z, int i3) {
        Animation animationLoadAnimation;
        PictureWindowAnimationStyle pictureWindowAnimationStyleE = PictureSelectionConfig.S0.e();
        if (z) {
            animationLoadAnimation = pictureWindowAnimationStyleE.a != 0 ? AnimationUtils.loadAnimation(K(), pictureWindowAnimationStyleE.a) : AnimationUtils.loadAnimation(K(), R.anim.ps_anim_alpha_enter);
            D0(animationLoadAnimation.getDuration());
            d0();
        } else {
            animationLoadAnimation = pictureWindowAnimationStyleE.b != 0 ? AnimationUtils.loadAnimation(K(), pictureWindowAnimationStyleE.b) : AnimationUtils.loadAnimation(K(), R.anim.ps_anim_alpha_exit);
            e0();
        }
        return animationLoadAnimation;
    }

    public void q0(int i2, ArrayList<LocalMedia> arrayList) {
        if (this.b != null) {
            this.b.a(O(i2, arrayList));
        }
    }

    public boolean s() {
        return PictureSelectionConfig.i1 != null;
    }

    public void t0() {
        String[] strArr = i8.b.b;
        m0(true, strArr);
        if (PictureSelectionConfig.Z0 != null) {
            W(x7.c.a, strArr);
        } else {
            i8.a.b().requestPermissions(this, strArr, new j());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int u(LocalMedia localMedia, boolean z) {
        d0 d0Var = PictureSelectionConfig.c1;
        int i2 = 0;
        if (d0Var != null && d0Var.a(localMedia)) {
            e0 e0Var = PictureSelectionConfig.U0;
            if (!(e0Var != null ? e0Var.a(K(), localMedia, this.e, 13) : false)) {
                r.c(K(), getString(R$string.ps_select_no_support));
            }
            return -1;
        }
        if (T(localMedia, z) != 200) {
            return -1;
        }
        ArrayList arrayListN = g8.a.n();
        if (z) {
            arrayListN.remove(localMedia);
            i2 = 1;
        } else {
            if (this.e.j == 1 && arrayListN.size() > 0) {
                A0((LocalMedia) arrayListN.get(0));
                arrayListN.clear();
            }
            arrayListN.add(localMedia);
            localMedia.j0(arrayListN.size());
            x0();
        }
        B0(i2 ^ 1, localMedia);
        return i2;
    }

    public void u0() {
        PictureSelectionConfig pictureSelectionConfig = this.e;
        int i2 = pictureSelectionConfig.a;
        if (i2 == 0) {
            if (pictureSelectionConfig.n0 == x7.e.c()) {
                t0();
                return;
            } else if (this.e.n0 == x7.e.d()) {
                w0();
                return;
            } else {
                s0();
                return;
            }
        }
        if (i2 == 1) {
            t0();
        } else if (i2 == 2) {
            w0();
        } else {
            if (i2 != 3) {
                return;
            }
            v0();
        }
    }

    public void v0() {
        if (PictureSelectionConfig.f1 != null) {
            ForegroundService.c(K());
            PictureSelectionConfig.f1.a(this, 909);
        } else {
            throw new NullPointerException(w.class.getSimpleName() + " interface needs to be implemented for recording");
        }
    }

    public final void w() {
        String str;
        try {
            if (TextUtils.isEmpty(this.e.X) || !x7.d.c(this.e.a0)) {
                return;
            }
            InputStream inputStreamA = w7.e.a(K(), Uri.parse(this.e.a0));
            if (TextUtils.isEmpty(this.e.V)) {
                str = RootConfig.DEFAULT_URL;
            } else {
                PictureSelectionConfig pictureSelectionConfig = this.e;
                if (pictureSelectionConfig.b) {
                    str = pictureSelectionConfig.V;
                } else {
                    str = System.currentTimeMillis() + "_" + this.e.V;
                }
            }
            Context contextK = K();
            PictureSelectionConfig pictureSelectionConfig2 = this.e;
            File fileB = l8.k.b(contextK, pictureSelectionConfig2.a, str, RootConfig.DEFAULT_URL, pictureSelectionConfig2.X);
            if (l8.k.q(inputStreamA, new FileOutputStream(fileB.getAbsolutePath()))) {
                l8.j.b(K(), this.e.a0);
                this.e.a0 = fileB.getAbsolutePath();
            }
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
        }
    }

    public void w0() {
        String[] strArr = i8.b.b;
        m0(true, strArr);
        if (PictureSelectionConfig.Z0 != null) {
            W(x7.c.b, strArr);
        } else {
            i8.a.b().requestPermissions(this, strArr, new k());
        }
    }

    public final void x0() {
        SoundPool soundPool = this.g;
        if (soundPool == null || !this.e.M) {
            return;
        }
        soundPool.play(this.h, 0.1f, 0.5f, 0, 1, 1.0f);
    }

    public final void y() {
        z7.h hVarA;
        if (PictureSelectionConfig.J0 != null || (hVarA = v7.b.c().a()) == null) {
            return;
        }
        PictureSelectionConfig.J0 = hVarA.i();
    }

    public final void y0() {
        try {
            SoundPool soundPool = this.g;
            if (soundPool != null) {
                soundPool.release();
                this.g = null;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @SuppressLint({"StringFormatInvalid"})
    public static String P(Context context, String str, int i2) {
        if (x7.d.i(str)) {
            return context.getString(R$string.ps_message_video_max_num, String.valueOf(i2));
        }
        if (x7.d.d(str)) {
            return context.getString(R$string.ps_message_audio_max_num, String.valueOf(i2));
        }
        return context.getString(R$string.ps_message_max_num, String.valueOf(i2));
    }

    public final void A() {
        z7.h hVarA;
        z7.h hVarA2;
        if (PictureSelectionConfig.c().u0 && PictureSelectionConfig.Q0 == null && (hVarA2 = v7.b.c().a()) != null) {
            PictureSelectionConfig.Q0 = hVarA2.b();
        }
        if (PictureSelectionConfig.c().v0 && PictureSelectionConfig.k1 == null && (hVarA = v7.b.c().a()) != null) {
            PictureSelectionConfig.k1 = hVarA.a();
        }
    }

    public void A0(LocalMedia localMedia) {
        if (!l8.a.c(getActivity())) {
            List fragments = getActivity().getSupportFragmentManager().getFragments();
            for (int i2 = 0; i2 < fragments.size(); i2++) {
                Fragment fragment = (Fragment) fragments.get(i2);
                if (fragment instanceof PictureCommonFragment) {
                    ((PictureCommonFragment) fragment).g0(localMedia);
                }
            }
        }
    }

    public final void B() {
        z7.h hVarA;
        if (PictureSelectionConfig.c().q0 && PictureSelectionConfig.V0 == null && (hVarA = v7.b.c().a()) != null) {
            PictureSelectionConfig.V0 = hVarA.h();
        }
    }

    public void B0(boolean z, LocalMedia localMedia) {
        if (!l8.a.c(getActivity())) {
            List fragments = getActivity().getSupportFragmentManager().getFragments();
            for (int i2 = 0; i2 < fragments.size(); i2++) {
                Fragment fragment = (Fragment) fragments.get(i2);
                if (fragment instanceof PictureCommonFragment) {
                    ((PictureCommonFragment) fragment).r0(z, localMedia);
                }
            }
        }
    }

    public final void C() {
        z7.h hVarA;
        z7.h hVarA2;
        if (PictureSelectionConfig.c().w0) {
            if (PictureSelectionConfig.P0 == null && (hVarA2 = v7.b.c().a()) != null) {
                PictureSelectionConfig.P0 = hVarA2.j();
            }
            if (PictureSelectionConfig.O0 == null && (hVarA = v7.b.c().a()) != null) {
                PictureSelectionConfig.O0 = hVarA.d();
            }
        }
    }

    public void C0() {
        if (!l8.a.c(getActivity())) {
            List fragments = getActivity().getSupportFragmentManager().getFragments();
            for (int i2 = 0; i2 < fragments.size(); i2++) {
                Fragment fragment = (Fragment) fragments.get(i2);
                if (fragment instanceof PictureCommonFragment) {
                    ((PictureCommonFragment) fragment).Z();
                }
            }
        }
    }

    public void E() {
        try {
            if (!l8.a.c(getActivity()) && this.f.isShowing()) {
                this.f.dismiss();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void F0() {
        if (l8.a.c(getActivity())) {
            return;
        }
        getActivity().setRequestedOrientation(this.e.h);
    }

    public void H() {
        if (k() || !isAdded()) {
            return;
        }
        ArrayList<LocalMedia> arrayList = new ArrayList<>(g8.a.n());
        if (m()) {
            b0(arrayList);
            return;
        }
        if (o()) {
            l0(arrayList);
            return;
        }
        if (l()) {
            a0(arrayList);
        } else if (n()) {
            k0(arrayList);
        } else {
            o0(arrayList);
        }
    }

    public final void I(ArrayList<LocalMedia> arrayList) {
        I0();
        if (j()) {
            h(arrayList);
        } else if (s()) {
            N0(arrayList);
        } else {
            Y(arrayList);
        }
    }

    public void I0() {
        try {
            if (!l8.a.c(getActivity()) && !this.f.isShowing()) {
                this.f.show();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void J(ArrayList<LocalMedia> arrayList) {
        if (s()) {
            N0(arrayList);
        } else {
            Y(arrayList);
        }
    }

    public final void J0(String str) {
        if (l8.a.c(getActivity())) {
            return;
        }
        try {
            Dialog dialog = this.j;
            if (dialog != null && dialog.isShowing()) {
                return;
            }
            y7.d dVarA = y7.d.a(K(), str);
            this.j = dVarA;
            dVarA.show();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public Context K() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        Context contextB = v7.b.c().b();
        if (contextB != null) {
            return contextB;
        }
        return this.k;
    }

    public void K0() {
        if (!l8.a.c(getActivity())) {
            m0(false, null);
            if (PictureSelectionConfig.T0 != null) {
                i0(1);
                return;
            }
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            if (intent.resolveActivity(getActivity().getPackageManager()) != null) {
                ForegroundService.c(K());
                Uri uriC = l8.i.c(K(), this.e);
                if (uriC != null) {
                    if (this.e.i) {
                        intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
                    }
                    intent.putExtra("output", uriC);
                    safedk_Fragment_startActivityForResult_6fd6bf7695baae8f1a141a4d4340bbe1(this, intent, 909);
                }
            }
        }
    }

    public void L0() {
        if (!l8.a.c(getActivity())) {
            m0(false, null);
            if (PictureSelectionConfig.T0 != null) {
                i0(2);
                return;
            }
            Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
            if (intent.resolveActivity(getActivity().getPackageManager()) != null) {
                ForegroundService.c(K());
                Uri uriD = l8.i.d(K(), this.e);
                if (uriD != null) {
                    intent.putExtra("output", uriD);
                    if (this.e.i) {
                        intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
                    }
                    intent.putExtra("android.intent.extra.quickCapture", this.e.j0);
                    intent.putExtra("android.intent.extra.durationLimit", this.e.u);
                    intent.putExtra("android.intent.extra.videoQuality", this.e.p);
                    safedk_Fragment_startActivityForResult_6fd6bf7695baae8f1a141a4d4340bbe1(this, intent, 909);
                }
            }
        }
    }

    public final void M0(ArrayList<LocalMedia> arrayList) {
        I0();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            LocalMedia localMedia = arrayList.get(i2);
            concurrentHashMap.put(localMedia.u(), localMedia);
        }
        if (concurrentHashMap.size() == 0) {
            I(arrayList);
        } else {
            PictureThreadUtils.h(new d(concurrentHashMap, arrayList));
        }
    }

    public void S() {
        PictureSelectionConfig pictureSelectionConfigC = PictureSelectionConfig.c();
        if (pictureSelectionConfigC.B != -2) {
            d8.b.d(getActivity(), pictureSelectionConfigC.B, pictureSelectionConfigC.C);
        }
    }

    public int T(LocalMedia localMedia, boolean z) {
        String strQ = localMedia.q();
        long jM = localMedia.m();
        long jY = localMedia.y();
        ArrayList arrayListN = g8.a.n();
        if (this.e.P) {
            int i2 = 0;
            for (int i3 = 0; i3 < arrayListN.size(); i3++) {
                if (x7.d.i(((LocalMedia) arrayListN.get(i3)).q())) {
                    i2++;
                }
            }
            if (t(localMedia, z, strQ, i2, jY, jM)) {
                return -1;
            }
            return CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        }
        if (q(localMedia, z, strQ, g8.a.o(), jY, jM)) {
            return -1;
        }
        return CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    }

    public boolean U() {
        if (!(getActivity() instanceof PictureSelectorSupporterActivity) && !(getActivity() instanceof PictureSelectorTransparentActivity)) {
            return false;
        }
        return true;
    }

    public void X() {
        if (!l8.a.c(getActivity()) && !isStateSaved()) {
            w7.c cVar = PictureSelectionConfig.j1;
            if (cVar != null) {
                cVar.b(this);
            }
            getActivity().getSupportFragmentManager().popBackStack();
        }
        List fragments = getActivity().getSupportFragmentManager().getFragments();
        for (int i2 = 0; i2 < fragments.size(); i2++) {
            Fragment fragment = (Fragment) fragments.get(i2);
            if (fragment instanceof PictureCommonFragment) {
                ((PictureCommonFragment) fragment).h0();
            }
        }
    }

    public final void Y(ArrayList<LocalMedia> arrayList) {
        if (!l8.a.c(getActivity())) {
            E();
            if (this.e.s0) {
                getActivity().setResult(-1, w7.j.d(arrayList));
                q0(-1, arrayList);
            } else {
                b0 b0Var = PictureSelectionConfig.V0;
                if (b0Var != null) {
                    b0Var.a(arrayList);
                }
            }
            f0();
        }
    }

    public void a0(ArrayList<LocalMedia> arrayList) {
        Uri uriFromFile;
        I0();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            LocalMedia localMedia = arrayList.get(i2);
            String strD = localMedia.d();
            if (!x7.d.g(strD)) {
                PictureSelectionConfig pictureSelectionConfig = this.e;
                if ((!pictureSelectionConfig.S || !pictureSelectionConfig.H0) && x7.d.h(localMedia.q())) {
                    if (x7.d.c(strD)) {
                        uriFromFile = Uri.parse(strD);
                    } else {
                        uriFromFile = Uri.fromFile(new File(strD));
                    }
                    arrayList2.add(uriFromFile);
                    concurrentHashMap.put(strD, localMedia);
                }
            }
        }
        if (concurrentHashMap.size() == 0) {
            o0(arrayList);
        } else {
            PictureSelectionConfig.L0.a(K(), arrayList2, new n(arrayList, concurrentHashMap));
        }
    }

    public void f0() {
        if (!l8.a.c(getActivity())) {
            if (U()) {
                w7.c cVar = PictureSelectionConfig.j1;
                if (cVar != null) {
                    cVar.b(this);
                }
                getActivity().finish();
            } else {
                List fragments = getActivity().getSupportFragmentManager().getFragments();
                for (int i2 = 0; i2 < fragments.size(); i2++) {
                    if (((Fragment) fragments.get(i2)) instanceof PictureCommonFragment) {
                        X();
                    }
                }
            }
        }
        PictureSelectionConfig.a();
    }

    public LocalMedia i(String str) {
        LocalMedia localMediaC = LocalMedia.c(K(), str);
        localMediaC.P(this.e.a);
        if (l8.l.e() && !x7.d.c(str)) {
            localMediaC.q0(str);
        } else {
            localMediaC.q0(null);
        }
        if (this.e.k0 && x7.d.h(localMediaC.q())) {
            l8.c.e(K(), str);
        }
        return localMediaC;
    }

    public void i0(int i2) {
        ForegroundService.c(K());
        PictureSelectionConfig.T0.a(this, i2, 909);
    }

    public void j0() {
        if (!l8.a.c(getActivity())) {
            if (this.e.s0) {
                getActivity().setResult(0);
                q0(0, null);
            } else {
                b0 b0Var = PictureSelectionConfig.V0;
                if (b0Var != null) {
                    b0Var.onCancel();
                }
            }
            f0();
        }
    }

    public void k0(ArrayList<LocalMedia> arrayList) {
        I0();
        PictureSelectionConfig pictureSelectionConfig = this.e;
        if (pictureSelectionConfig.S && pictureSelectionConfig.H0) {
            o0(arrayList);
        } else {
            PictureSelectionConfig.K0.a(K(), arrayList, new a());
        }
    }

    public void n0() {
        y();
        D();
        x();
        C();
        A();
        B();
        z();
    }

    public void o0(ArrayList<LocalMedia> arrayList) {
        if (r()) {
            M0(arrayList);
        } else if (p()) {
            v(arrayList);
        } else {
            V(arrayList);
            I(arrayList);
        }
    }

    public void onActivityResult(int i2, int i3, Intent intent) {
        Throwable th;
        boolean z;
        String path;
        super.onActivityResult(i2, i3, intent);
        ForegroundService.stopService(K());
        if (i3 == -1) {
            if (i2 == 909) {
                G(intent);
                return;
            }
            if (i2 == 696) {
                c0(intent);
                return;
            }
            if (i2 == 69) {
                ArrayList arrayListN = g8.a.n();
                try {
                    boolean z2 = false;
                    if (arrayListN.size() == 1) {
                        LocalMedia localMedia = (LocalMedia) arrayListN.get(0);
                        Uri uriB = x7.a.b(intent);
                        if (uriB != null) {
                            path = uriB.getPath();
                        } else {
                            path = RootConfig.DEFAULT_URL;
                        }
                        localMedia.Z(path);
                        if (!TextUtils.isEmpty(localMedia.k())) {
                            z2 = true;
                        }
                        localMedia.Y(z2);
                        localMedia.T(x7.a.h(intent));
                        localMedia.S(x7.a.e(intent));
                        localMedia.U(x7.a.f(intent));
                        localMedia.V(x7.a.g(intent));
                        localMedia.W(x7.a.c(intent));
                        localMedia.X(x7.a.d(intent));
                        localMedia.q0(localMedia.k());
                    } else {
                        String stringExtra = intent.getStringExtra("output");
                        if (TextUtils.isEmpty(stringExtra)) {
                            stringExtra = intent.getStringExtra("com.yalantis.ucrop.OutputUri");
                        }
                        JSONArray jSONArray = new JSONArray(stringExtra);
                        if (jSONArray.length() == arrayListN.size()) {
                            for (int i4 = 0; i4 < arrayListN.size(); i4++) {
                                LocalMedia localMedia2 = (LocalMedia) arrayListN.get(i4);
                                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i4);
                                localMedia2.Z(jSONObjectOptJSONObject.optString("outPutPath"));
                                if (!TextUtils.isEmpty(localMedia2.k())) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                localMedia2.Y(z);
                                localMedia2.T(jSONObjectOptJSONObject.optInt("imageWidth"));
                                localMedia2.S(jSONObjectOptJSONObject.optInt("imageHeight"));
                                localMedia2.U(jSONObjectOptJSONObject.optInt("offsetX"));
                                localMedia2.V(jSONObjectOptJSONObject.optInt("offsetY"));
                                localMedia2.W((float) jSONObjectOptJSONObject.optDouble("aspectRatio"));
                                localMedia2.X(jSONObjectOptJSONObject.optString("customExtraData"));
                                localMedia2.q0(localMedia2.k());
                            }
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    r.c(K(), e2.getMessage());
                }
                ArrayList<LocalMedia> arrayList = new ArrayList<>(arrayListN);
                if (l()) {
                    a0(arrayList);
                    return;
                } else if (n()) {
                    k0(arrayList);
                    return;
                } else {
                    o0(arrayList);
                    return;
                }
            }
            return;
        }
        if (i3 == 96) {
            if (intent != null) {
                th = x7.a.a(intent);
            } else {
                th = new Throwable("image crop error");
            }
            if (th != null) {
                r.c(K(), th.getMessage());
                return;
            }
            return;
        }
        if (i3 == 0) {
            if (i2 == 909) {
                l8.j.b(K(), this.e.a0);
            } else if (i2 == 1102) {
                R(i8.b.a);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NonNull Context context) {
        S();
        n0();
        super.onAttach(context);
        this.k = context;
        if (getParentFragment() instanceof com.luck.picture.lib.basic.a) {
            this.b = (com.luck.picture.lib.basic.a) getParentFragment();
        } else if (context instanceof com.luck.picture.lib.basic.a) {
            this.b = (com.luck.picture.lib.basic.a) context;
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        S();
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        if (N() != 0) {
            return layoutInflater.inflate(N(), viewGroup, false);
        }
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    public void onDestroy() {
        y0();
        super.onDestroy();
    }

    public void onRequestPermissionsResult(int i2, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i2, strArr, iArr);
        if (this.a != null) {
            i8.a.b().j(iArr, this.a);
            this.a = null;
        }
    }

    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        PictureSelectionConfig pictureSelectionConfig = this.e;
        if (pictureSelectionConfig != null) {
            bundle.putParcelable("com.luck.picture.lib.PictureSelectorConfig", pictureSelectionConfig);
        }
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (bundle != null) {
            this.e = (PictureSelectionConfig) bundle.getParcelable("com.luck.picture.lib.PictureSelectorConfig");
        }
        if (this.e == null) {
            this.e = PictureSelectionConfig.c();
        }
        w7.c cVar = PictureSelectionConfig.j1;
        if (cVar != null) {
            cVar.a(this, view, bundle);
        }
        c8.f fVar = PictureSelectionConfig.o1;
        if (fVar != null) {
            this.f = fVar.create(K());
        } else {
            this.f = new y7.c(K());
        }
        l8.h.c(requireContext());
        F0();
        H0();
        G0(requireView());
        PictureSelectionConfig pictureSelectionConfig = this.e;
        if (pictureSelectionConfig.M && !pictureSelectionConfig.b) {
            SoundPool soundPool = new SoundPool(1, 3, 0);
            this.g = soundPool;
            this.h = soundPool.load(K(), R.raw.ps_click_music, 1);
        }
    }

    public boolean p() {
        if (l8.l.e() && PictureSelectionConfig.O0 != null) {
            return true;
        }
        return false;
    }

    public final void p0(LocalMedia localMedia) {
        String strW;
        if (l8.a.c(getActivity())) {
            return;
        }
        if (l8.l.e()) {
            if (x7.d.i(localMedia.q()) && x7.d.c(this.e.a0)) {
                new w7.g(getActivity(), localMedia.w());
                return;
            }
            return;
        }
        if (x7.d.c(this.e.a0)) {
            strW = localMedia.w();
        } else {
            strW = this.e.a0;
        }
        new w7.g(getActivity(), strW);
        if (x7.d.h(localMedia.q())) {
            int iE = l8.j.e(K(), new File(strW).getParent());
            if (iE != -1) {
                l8.j.o(K(), iE);
            }
        }
    }

    @SuppressLint({"StringFormatInvalid"})
    public boolean q(LocalMedia localMedia, boolean z, String str, String str2, long j2, long j3) {
        if (x7.d.k(str2, str)) {
            PictureSelectionConfig pictureSelectionConfig = this.e;
            long j4 = pictureSelectionConfig.z;
            if (j4 > 0 && j2 > j4) {
                e0 e0Var = PictureSelectionConfig.U0;
                if (e0Var != null && e0Var.a(K(), localMedia, this.e, 1)) {
                    return true;
                }
                J0(getString(R$string.ps_select_max_size, new Object[]{l8.k.f(this.e.z)}));
                return true;
            }
            long j5 = pictureSelectionConfig.A;
            if (j5 > 0 && j2 < j5) {
                e0 e0Var2 = PictureSelectionConfig.U0;
                if (e0Var2 != null && e0Var2.a(K(), localMedia, this.e, 2)) {
                    return true;
                }
                J0(getString(R$string.ps_select_min_size, new Object[]{l8.k.f(this.e.A)}));
                return true;
            }
            if (x7.d.i(str)) {
                PictureSelectionConfig pictureSelectionConfig2 = this.e;
                if (pictureSelectionConfig2.j == 2) {
                    int i2 = pictureSelectionConfig2.m;
                    if (i2 <= 0) {
                        i2 = pictureSelectionConfig2.k;
                    }
                    pictureSelectionConfig2.m = i2;
                    if (!z && g8.a.l() >= this.e.m) {
                        e0 e0Var3 = PictureSelectionConfig.U0;
                        if (e0Var3 != null && e0Var3.a(K(), localMedia, this.e, 6)) {
                            return true;
                        }
                        J0(P(K(), str, this.e.m));
                        return true;
                    }
                }
                if (!z && this.e.t > 0 && l8.d.i(j3) < this.e.t) {
                    e0 e0Var4 = PictureSelectionConfig.U0;
                    if (e0Var4 != null && e0Var4.a(K(), localMedia, this.e, 9)) {
                        return true;
                    }
                    J0(getString(R$string.ps_select_video_min_second, new Object[]{Integer.valueOf(this.e.t / 1000)}));
                    return true;
                }
                if (!z && this.e.s > 0 && l8.d.i(j3) > this.e.s) {
                    e0 e0Var5 = PictureSelectionConfig.U0;
                    if (e0Var5 != null && e0Var5.a(K(), localMedia, this.e, 8)) {
                        return true;
                    }
                    J0(getString(R$string.ps_select_video_max_second, new Object[]{Integer.valueOf(this.e.s / 1000)}));
                    return true;
                }
            } else if (x7.d.d(str)) {
                if (this.e.j == 2 && !z && g8.a.n().size() >= this.e.k) {
                    e0 e0Var6 = PictureSelectionConfig.U0;
                    if (e0Var6 != null && e0Var6.a(K(), localMedia, this.e, 4)) {
                        return true;
                    }
                    J0(P(K(), str, this.e.k));
                    return true;
                }
                if (!z && this.e.t > 0 && l8.d.i(j3) < this.e.t) {
                    e0 e0Var7 = PictureSelectionConfig.U0;
                    if (e0Var7 != null && e0Var7.a(K(), localMedia, this.e, 11)) {
                        return true;
                    }
                    J0(getString(R$string.ps_select_audio_min_second, new Object[]{Integer.valueOf(this.e.t / 1000)}));
                    return true;
                }
                if (!z && this.e.s > 0 && l8.d.i(j3) > this.e.s) {
                    e0 e0Var8 = PictureSelectionConfig.U0;
                    if (e0Var8 != null && e0Var8.a(K(), localMedia, this.e, 10)) {
                        return true;
                    }
                    J0(getString(R$string.ps_select_audio_max_second, new Object[]{Integer.valueOf(this.e.s / 1000)}));
                    return true;
                }
            } else if (this.e.j == 2 && !z && g8.a.n().size() >= this.e.k) {
                e0 e0Var9 = PictureSelectionConfig.U0;
                if (e0Var9 != null && e0Var9.a(K(), localMedia, this.e, 4)) {
                    return true;
                }
                J0(P(K(), str, this.e.k));
                return true;
            }
            return false;
        }
        e0 e0Var10 = PictureSelectionConfig.U0;
        if (e0Var10 != null && e0Var10.a(K(), localMedia, this.e, 3)) {
            return true;
        }
        J0(getString(R$string.ps_rule));
        return true;
    }

    public boolean r() {
        if (l8.l.e() && PictureSelectionConfig.P0 != null) {
            return true;
        }
        return false;
    }

    public void s0() {
        PhotoItemSelectedDialog photoItemSelectedDialogD = PhotoItemSelectedDialog.d();
        photoItemSelectedDialogD.f(new h());
        photoItemSelectedDialogD.e(new i());
        photoItemSelectedDialogD.show(getChildFragmentManager(), "PhotoItemSelectedDialog");
    }

    @Deprecated
    public final void v(ArrayList<LocalMedia> arrayList) {
        I0();
        PictureThreadUtils.h(new e(arrayList));
    }

    public final void x() {
        z7.h hVarA;
        z7.h hVarA2;
        if (PictureSelectionConfig.c().t0) {
            if (PictureSelectionConfig.L0 == null && (hVarA2 = v7.b.c().a()) != null) {
                PictureSelectionConfig.L0 = hVarA2.f();
            }
            if (PictureSelectionConfig.K0 == null && (hVarA = v7.b.c().a()) != null) {
                PictureSelectionConfig.K0 = hVarA.g();
            }
        }
    }

    public final void z() {
        z7.h hVarA;
        if (PictureSelectionConfig.c().r0 && PictureSelectionConfig.a1 == null && (hVarA = v7.b.c().a()) != null) {
            PictureSelectionConfig.a1 = hVarA.c();
        }
    }
}
