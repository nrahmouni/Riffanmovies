package sg.bigo.ads.common.form.render;

import sg.bigo.ads.R;
import sg.bigo.ads.api.AdTag;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a {
    public static boolean a;

    public static int a() {
        return a ? -12957095 : -2234903;
    }

    public static int a(int i) {
        switch (i) {
            case 1:
                return a ? R.layout.bigo_ad_form_content_dark : R.layout.bigo_ad_form_content;
            case 2:
                return a ? R.layout.bigo_ad_form_fill_question_dark : R.layout.bigo_ad_form_fill_question;
            case 3:
                return a ? R.layout.bigo_ad_form_layout_dark : R.layout.bigo_ad_form_layout;
            case 4:
                return a ? R.layout.bigo_ad_form_notice_privacy_dark : R.layout.bigo_ad_form_notice_privacy;
            case AdTag.MEDIA_VIEW /* 5 */:
                return a ? R.layout.bigo_ad_form_question_dark : R.layout.bigo_ad_form_question;
            case AdTag.DESCRIPTION /* 6 */:
                return a ? R.layout.bigo_ad_form_select_question_dark : R.layout.bigo_ad_form_select_question;
            case AdTag.CALL_TO_ACTION /* 7 */:
                return a ? R.layout.bigo_ad_success_submit_dark : R.layout.bigo_ad_success_submit;
            default:
                return -1;
        }
    }

    public static int b() {
        return a ? -2431246 : -14275021;
    }
}
