package com.facebook.login;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.FacebookActivity;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import com.facebook.HttpMethod;
import com.facebook.common.R;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.SmartLoginOption;
import com.facebook.internal.j0;
import com.facebook.internal.k0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import o1.t;
import o1.x;
import o1.z;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wh.v;

/* JADX INFO: compiled from: DeviceAuthDialog.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class DeviceAuthDialog extends DialogFragment {
    public static final a l = new a(null);
    public static final String m = "device/login";
    public static final String n = "device/login_status";
    public static final int o = 1349174;
    public View a;
    public TextView b;
    public TextView c;
    public DeviceAuthMethodHandler d;
    public final AtomicBoolean e = new AtomicBoolean();
    public volatile x f;
    public volatile ScheduledFuture<?> g;
    public volatile RequestState h;
    public boolean i;
    public boolean j;
    public LoginClient.Request k;

    /* JADX INFO: compiled from: DeviceAuthDialog.kt */
    public static final class RequestState implements Parcelable {
        public String a;
        public String b;
        public String c;
        public long d;
        public long e;
        public static final b f = new b(null);
        public static final Parcelable.Creator<RequestState> CREATOR = new a();

        /* JADX INFO: compiled from: DeviceAuthDialog.kt */
        public static final class a implements Parcelable.Creator<RequestState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public RequestState createFromParcel(Parcel parcel) {
                wh.p.g(parcel, "parcel");
                return new RequestState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public RequestState[] newArray(int i) {
                return new RequestState[i];
            }
        }

        /* JADX INFO: compiled from: DeviceAuthDialog.kt */
        public static final class b {
            public b() {
            }

            public /* synthetic */ b(wh.i iVar) {
                this();
            }
        }

        public RequestState() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public RequestState(Parcel parcel) {
            wh.p.g(parcel, "parcel");
            this.a = parcel.readString();
            this.b = parcel.readString();
            this.c = parcel.readString();
            this.d = parcel.readLong();
            this.e = parcel.readLong();
        }

        public final String a() {
            return this.a;
        }

        public final long b() {
            return this.d;
        }

        public final String c() {
            return this.c;
        }

        public final String d() {
            return this.b;
        }

        public final void e(long j) {
            this.d = j;
        }

        public final void f(long j) {
            this.e = j;
        }

        public final void g(String str) {
            this.c = str;
        }

        public final void h(String str) {
            this.b = str;
            v vVar = v.a;
            String str2 = String.format(Locale.ENGLISH, "https://facebook.com/device?user_code=%1$s&qr=1", Arrays.copyOf(new Object[]{str}, 1));
            wh.p.f(str2, "java.lang.String.format(locale, format, *args)");
            this.a = str2;
        }

        public final boolean i() {
            return this.e != 0 && (new Date().getTime() - this.e) - (this.d * 1000) < 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            wh.p.g(parcel, "dest");
            parcel.writeString(this.a);
            parcel.writeString(this.b);
            parcel.writeString(this.c);
            parcel.writeLong(this.d);
            parcel.writeLong(this.e);
        }
    }

    /* JADX INFO: compiled from: DeviceAuthDialog.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final b b(JSONObject jSONObject) throws JSONException {
            String strOptString;
            JSONArray jSONArray = jSONObject.getJSONObject("permissions").getJSONArray("data");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int length = jSONArray.length();
            if (length > 0) {
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    String strOptString2 = jSONObjectOptJSONObject.optString("permission");
                    wh.p.f(strOptString2, "permission");
                    if (!(strOptString2.length() == 0) && !wh.p.b(strOptString2, "installed") && (strOptString = jSONObjectOptJSONObject.optString("status")) != null) {
                        int iHashCode = strOptString.hashCode();
                        if (iHashCode != -1309235419) {
                            if (iHashCode != 280295099) {
                                if (iHashCode == 568196142 && strOptString.equals("declined")) {
                                    arrayList2.add(strOptString2);
                                }
                            } else if (strOptString.equals("granted")) {
                                arrayList.add(strOptString2);
                            }
                        } else if (strOptString.equals("expired")) {
                            arrayList3.add(strOptString2);
                        }
                    }
                    if (i2 >= length) {
                        break;
                    }
                    i = i2;
                }
            }
            return new b(arrayList, arrayList2, arrayList3);
        }
    }

    /* JADX INFO: compiled from: DeviceAuthDialog.kt */
    public static final class b {
        public List<String> a;
        public List<String> b;
        public List<String> c;

        public b(List<String> list, List<String> list2, List<String> list3) {
            wh.p.g(list, "grantedPermissions");
            wh.p.g(list2, "declinedPermissions");
            wh.p.g(list3, "expiredPermissions");
            this.a = list;
            this.b = list2;
            this.c = list3;
        }

        public final List<String> a() {
            return this.b;
        }

        public final List<String> b() {
            return this.c;
        }

        public final List<String> c() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: DeviceAuthDialog.kt */
    public static final class c extends Dialog {
        public c(FragmentActivity fragmentActivity, int i) {
            super(fragmentActivity, i);
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
            if (DeviceAuthDialog.this.r()) {
                super.onBackPressed();
            }
        }
    }

    public Map<String, String> k() {
        return null;
    }

    public final void l(String str, b bVar, String str2, Date date, Date date2) {
        DeviceAuthMethodHandler deviceAuthMethodHandler = this.d;
        if (deviceAuthMethodHandler != null) {
            deviceAuthMethodHandler.u(str2, t.m(), str, bVar.c(), bVar.a(), bVar.b(), AccessTokenSource.DEVICE_AUTH, date, null, date2);
        }
        Dialog dialog = getDialog();
        if (dialog == null) {
            return;
        }
        dialog.dismiss();
    }

    public void onDestroyView() {
        this.i = true;
        this.e.set(true);
        super.onDestroyView();
        x xVar = this.f;
        if (xVar != null) {
            xVar.cancel(true);
        }
        ScheduledFuture<?> scheduledFuture = this.g;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(true);
    }

    public boolean r() {
        return true;
    }

    public static final void B(DeviceAuthDialog deviceAuthDialog) {
        wh.p.g(deviceAuthDialog, "this$0");
        deviceAuthDialog.w();
    }

    public static final void E(DeviceAuthDialog deviceAuthDialog, z zVar) {
        wh.p.g(deviceAuthDialog, "this$0");
        wh.p.g(zVar, "response");
        if (deviceAuthDialog.i) {
            return;
        }
        if (zVar.b() != null) {
            FacebookRequestError facebookRequestErrorB = zVar.b();
            FacebookException facebookExceptionE = facebookRequestErrorB == null ? null : facebookRequestErrorB.e();
            if (facebookExceptionE == null) {
                facebookExceptionE = new FacebookException();
            }
            deviceAuthDialog.t(facebookExceptionE);
            return;
        }
        JSONObject jSONObjectC = zVar.c();
        if (jSONObjectC == null) {
            jSONObjectC = new JSONObject();
        }
        RequestState requestState = new RequestState();
        try {
            requestState.h(jSONObjectC.getString("user_code"));
            requestState.g(jSONObjectC.getString("code"));
            requestState.e(jSONObjectC.getLong("interval"));
            deviceAuthDialog.C(requestState);
        } catch (JSONException e) {
            deviceAuthDialog.t(new FacebookException(e));
        }
    }

    public static final void j(DeviceAuthDialog deviceAuthDialog, z zVar) {
        wh.p.g(deviceAuthDialog, "this$0");
        wh.p.g(zVar, "response");
        if (deviceAuthDialog.e.get()) {
            return;
        }
        FacebookRequestError facebookRequestErrorB = zVar.b();
        if (facebookRequestErrorB == null) {
            try {
                JSONObject jSONObjectC = zVar.c();
                if (jSONObjectC == null) {
                    jSONObjectC = new JSONObject();
                }
                String string = jSONObjectC.getString("access_token");
                wh.p.f(string, "resultObject.getString(\"access_token\")");
                deviceAuthDialog.u(string, jSONObjectC.getLong("expires_in"), Long.valueOf(jSONObjectC.optLong("data_access_expiration_time")));
                return;
            } catch (JSONException e) {
                deviceAuthDialog.t(new FacebookException(e));
                return;
            }
        }
        int iG = facebookRequestErrorB.g();
        boolean z = true;
        if (iG != o && iG != 1349172) {
            z = false;
        }
        if (z) {
            deviceAuthDialog.A();
            return;
        }
        if (iG != 1349152) {
            if (iG == 1349173) {
                deviceAuthDialog.s();
                return;
            }
            FacebookRequestError facebookRequestErrorB2 = zVar.b();
            FacebookException facebookExceptionE = facebookRequestErrorB2 == null ? null : facebookRequestErrorB2.e();
            if (facebookExceptionE == null) {
                facebookExceptionE = new FacebookException();
            }
            deviceAuthDialog.t(facebookExceptionE);
            return;
        }
        RequestState requestState = deviceAuthDialog.h;
        if (requestState != null) {
            b2.a aVar = b2.a.a;
            b2.a.a(requestState.d());
        }
        LoginClient.Request request = deviceAuthDialog.k;
        if (request != null) {
            deviceAuthDialog.D(request);
        } else {
            deviceAuthDialog.s();
        }
    }

    public static final void q(DeviceAuthDialog deviceAuthDialog, View view) {
        wh.p.g(deviceAuthDialog, "this$0");
        deviceAuthDialog.s();
    }

    public static final void v(DeviceAuthDialog deviceAuthDialog, String str, Date date, Date date2, z zVar) {
        EnumSet enumSetJ;
        wh.p.g(deviceAuthDialog, "this$0");
        wh.p.g(str, "$accessToken");
        wh.p.g(zVar, "response");
        if (deviceAuthDialog.e.get()) {
            return;
        }
        FacebookRequestError facebookRequestErrorB = zVar.b();
        if (facebookRequestErrorB != null) {
            FacebookException facebookExceptionE = facebookRequestErrorB.e();
            if (facebookExceptionE == null) {
                facebookExceptionE = new FacebookException();
            }
            deviceAuthDialog.t(facebookExceptionE);
            return;
        }
        try {
            JSONObject jSONObjectC = zVar.c();
            if (jSONObjectC == null) {
                jSONObjectC = new JSONObject();
            }
            String string = jSONObjectC.getString("id");
            wh.p.f(string, "jsonObject.getString(\"id\")");
            b bVarB = l.b(jSONObjectC);
            String string2 = jSONObjectC.getString("name");
            wh.p.f(string2, "jsonObject.getString(\"name\")");
            RequestState requestState = deviceAuthDialog.h;
            if (requestState != null) {
                b2.a aVar = b2.a.a;
                b2.a.a(requestState.d());
            }
            FetchedAppSettingsManager fetchedAppSettingsManager = FetchedAppSettingsManager.a;
            com.facebook.internal.q qVarF = FetchedAppSettingsManager.f(t.m());
            Boolean boolValueOf = null;
            if (qVarF != null && (enumSetJ = qVarF.j()) != null) {
                boolValueOf = Boolean.valueOf(enumSetJ.contains(SmartLoginOption.RequireConfirm));
            }
            if (!wh.p.b(boolValueOf, Boolean.TRUE) || deviceAuthDialog.j) {
                deviceAuthDialog.l(string, bVarB, str, date, date2);
            } else {
                deviceAuthDialog.j = true;
                deviceAuthDialog.x(string, bVarB, str, string2, date, date2);
            }
        } catch (JSONException e) {
            deviceAuthDialog.t(new FacebookException(e));
        }
    }

    public static final void y(DeviceAuthDialog deviceAuthDialog, String str, b bVar, String str2, Date date, Date date2, DialogInterface dialogInterface, int i) {
        wh.p.g(deviceAuthDialog, "this$0");
        wh.p.g(str, "$userId");
        wh.p.g(bVar, "$permissions");
        wh.p.g(str2, "$accessToken");
        deviceAuthDialog.l(str, bVar, str2, date, date2);
    }

    public static final void z(DeviceAuthDialog deviceAuthDialog, DialogInterface dialogInterface, int i) {
        wh.p.g(deviceAuthDialog, "this$0");
        View viewP = deviceAuthDialog.p(false);
        Dialog dialog = deviceAuthDialog.getDialog();
        if (dialog != null) {
            dialog.setContentView(viewP);
        }
        LoginClient.Request request = deviceAuthDialog.k;
        if (request == null) {
            return;
        }
        deviceAuthDialog.D(request);
    }

    public final void A() {
        RequestState requestState = this.h;
        Long lValueOf = requestState == null ? null : Long.valueOf(requestState.b());
        if (lValueOf != null) {
            this.g = DeviceAuthMethodHandler.e.a().schedule(new com.facebook.login.b(this), lValueOf.longValue(), TimeUnit.SECONDS);
        }
    }

    public final void C(RequestState requestState) {
        this.h = requestState;
        TextView textView = this.b;
        if (textView == null) {
            wh.p.y("confirmationCode");
            throw null;
        }
        textView.setText(requestState.d());
        b2.a aVar = b2.a.a;
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), b2.a.c(requestState.a()));
        TextView textView2 = this.c;
        if (textView2 == null) {
            wh.p.y("instructions");
            throw null;
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, bitmapDrawable, (Drawable) null, (Drawable) null);
        TextView textView3 = this.b;
        if (textView3 == null) {
            wh.p.y("confirmationCode");
            throw null;
        }
        textView3.setVisibility(0);
        View view = this.a;
        if (view == null) {
            wh.p.y("progressBar");
            throw null;
        }
        view.setVisibility(8);
        if (!this.j && b2.a.f(requestState.d())) {
            new com.facebook.appevents.x(getContext()).f("fb_smart_login_service");
        }
        if (requestState.i()) {
            A();
        } else {
            w();
        }
    }

    public void D(LoginClient.Request request) {
        wh.p.g(request, "request");
        this.k = request;
        Bundle bundle = new Bundle();
        bundle.putString("scope", TextUtils.join(",", request.n()));
        j0 j0Var = j0.a;
        j0.l0(bundle, "redirect_uri", request.i());
        j0.l0(bundle, "target_user_id", request.h());
        bundle.putString("access_token", m());
        b2.a aVar = b2.a.a;
        Map<String, String> mapK = k();
        bundle.putString("device_info", b2.a.d(mapK == null ? null : kotlin.collections.a.z(mapK)));
        GraphRequest.n.B(null, m, bundle, new d(this)).l();
    }

    public String m() {
        return k0.b() + '|' + k0.c();
    }

    @LayoutRes
    public int n(boolean z) {
        return z ? R.layout.com_facebook_smart_device_dialog_fragment : R.layout.com_facebook_device_auth_dialog_fragment;
    }

    public final GraphRequest o() {
        Bundle bundle = new Bundle();
        RequestState requestState = this.h;
        bundle.putString("code", requestState == null ? null : requestState.c());
        bundle.putString("access_token", m());
        return GraphRequest.n.B(null, n, bundle, new com.facebook.login.c(this));
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RequestState requestState;
        LoginClient loginClientJ;
        wh.p.g(layoutInflater, "inflater");
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        LoginFragment loginFragment = (LoginFragment) ((FacebookActivity) requireActivity()).getCurrentFragment();
        LoginMethodHandler loginMethodHandlerI = null;
        if (loginFragment != null && (loginClientJ = loginFragment.j()) != null) {
            loginMethodHandlerI = loginClientJ.i();
        }
        this.d = (DeviceAuthMethodHandler) loginMethodHandlerI;
        if (bundle != null && (requestState = (RequestState) bundle.getParcelable("request_state")) != null) {
            C(requestState);
        }
        return viewOnCreateView;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        wh.p.g(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        if (this.i) {
            return;
        }
        s();
    }

    public void onSaveInstanceState(Bundle bundle) {
        wh.p.g(bundle, "outState");
        super.onSaveInstanceState(bundle);
        if (this.h != null) {
            bundle.putParcelable("request_state", this.h);
        }
    }

    public void s() {
        if (this.e.compareAndSet(false, true)) {
            RequestState requestState = this.h;
            if (requestState != null) {
                b2.a aVar = b2.a.a;
                b2.a.a(requestState.d());
            }
            DeviceAuthMethodHandler deviceAuthMethodHandler = this.d;
            if (deviceAuthMethodHandler != null) {
                deviceAuthMethodHandler.s();
            }
            Dialog dialog = getDialog();
            if (dialog == null) {
                return;
            }
            dialog.dismiss();
        }
    }

    public void t(FacebookException facebookException) {
        wh.p.g(facebookException, "ex");
        if (this.e.compareAndSet(false, true)) {
            RequestState requestState = this.h;
            if (requestState != null) {
                b2.a aVar = b2.a.a;
                b2.a.a(requestState.d());
            }
            DeviceAuthMethodHandler deviceAuthMethodHandler = this.d;
            if (deviceAuthMethodHandler != null) {
                deviceAuthMethodHandler.t(facebookException);
            }
            Dialog dialog = getDialog();
            if (dialog == null) {
                return;
            }
            dialog.dismiss();
        }
    }

    public final void u(String str, long j, Long l2) {
        Bundle bundle = new Bundle();
        bundle.putString("fields", "id,permissions,name");
        Date date = null;
        Date date2 = j != 0 ? new Date(new Date().getTime() + (j * 1000)) : null;
        if ((l2 == null || l2.longValue() != 0) && l2 != null) {
            date = new Date(l2.longValue() * 1000);
        }
        GraphRequest graphRequestX = GraphRequest.n.x(new AccessToken(str, t.m(), "0", null, null, null, null, date2, null, date, null, 1024, null), "me", new f(this, str, date2, date));
        graphRequestX.F(HttpMethod.GET);
        graphRequestX.G(bundle);
        graphRequestX.l();
    }

    public final void w() {
        RequestState requestState = this.h;
        if (requestState != null) {
            requestState.f(new Date().getTime());
        }
        this.f = o().l();
    }

    public Dialog onCreateDialog(Bundle bundle) {
        boolean z;
        c cVar = new c(requireActivity(), R.style.com_facebook_auth_dialog);
        if (b2.a.e() && !this.j) {
            z = true;
        } else {
            z = false;
        }
        cVar.setContentView(p(z));
        return cVar;
    }

    public View p(boolean z) {
        LayoutInflater layoutInflater = requireActivity().getLayoutInflater();
        wh.p.f(layoutInflater, "requireActivity().layoutInflater");
        View viewInflate = layoutInflater.inflate(n(z), (ViewGroup) null);
        wh.p.f(viewInflate, "inflater.inflate(getLayoutResId(isSmartLogin), null)");
        View viewFindViewById = viewInflate.findViewById(R.id.progress_bar);
        wh.p.f(viewFindViewById, "view.findViewById(R.id.progress_bar)");
        this.a = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.confirmation_code);
        if (viewFindViewById2 != null) {
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = viewInflate.findViewById(R.id.cancel_button);
            if (viewFindViewById3 != null) {
                ((Button) viewFindViewById3).setOnClickListener(new e(this));
                View viewFindViewById4 = viewInflate.findViewById(R.id.com_facebook_device_auth_instructions);
                if (viewFindViewById4 != null) {
                    TextView textView = (TextView) viewFindViewById4;
                    this.c = textView;
                    textView.setText(Html.fromHtml(getString(R.string.com_facebook_device_auth_instructions)));
                    return viewInflate;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.Button");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
    }

    public final void x(String str, b bVar, String str2, String str3, Date date, Date date2) {
        String string = getResources().getString(R.string.com_facebook_smart_login_confirmation_title);
        wh.p.f(string, "resources.getString(R.string.com_facebook_smart_login_confirmation_title)");
        String string2 = getResources().getString(R.string.com_facebook_smart_login_confirmation_continue_as);
        wh.p.f(string2, "resources.getString(R.string.com_facebook_smart_login_confirmation_continue_as)");
        String string3 = getResources().getString(R.string.com_facebook_smart_login_confirmation_cancel);
        wh.p.f(string3, "resources.getString(R.string.com_facebook_smart_login_confirmation_cancel)");
        v vVar = v.a;
        String str4 = String.format(string2, Arrays.copyOf(new Object[]{str3}, 1));
        wh.p.f(str4, "java.lang.String.format(format, *args)");
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setMessage(string).setCancelable(true).setNegativeButton(str4, new g(this, str, bVar, str2, date, date2)).setPositiveButton(string3, new h(this));
        builder.create().show();
    }
}
