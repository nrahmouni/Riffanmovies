package x;

import java.util.Arrays;

/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class n {
    public static final n a = new n();

    public final String a(String str, String str2) {
        fm.b bVar = new fm.b(str2, "-1", str2, null, new em.e[0]);
        StringBuilder sb = new StringBuilder();
        sb.append("<item id=\"" + str2 + "\" parentID=\"-1\" restricted=\"1\">");
        sb.append("<dc:title>" + str2 + "</dc:title>");
        sb.append("<upnp:class>" + bVar.a().a() + "</upnp:class>");
        sb.append("<res protocolInfo=\"http-get:*:video/mp4:*;DLNA.ORG_OP=01;\">" + str + "</res>");
        sb.append("</item>");
        String string = sb.toString();
        wh.p.f(string, "toString(...)");
        return string;
    }

    public final String b(String str, String str2) {
        wh.p.g(str, "url");
        wh.p.g(str2, "title");
        String str3 = String.format("<?xml version=\"1.0\"?><DIDL-Lite xmlns=\"urn:schemas-upnp-org:metadata-1-0/DIDL-Lite/\" xmlns:dc=\"http://purl.org/dc/elements/1.1/\" xmlns:upnp=\"urn:schemas-upnp-org:metadata-1-0/upnp/\">%s</DIDL-Lite>", Arrays.copyOf(new Object[]{a(str, str2)}, 1));
        wh.p.f(str3, "java.lang.String.format(this, *args)");
        return str3;
    }
}
