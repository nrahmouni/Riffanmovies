package gl;

import java.util.Locale;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.fourthline.cling.binding.xml.DescriptorBindingException;
import org.fourthline.cling.model.ValidationException;
import org.seamless.xml.ParserException;
import org.xml.sax.SAXParseException;

/* JADX INFO: compiled from: RecoveringUDA10DeviceDescriptorBinderImpl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class b extends d {
    public static Logger b = Logger.getLogger(b.class.getName());

    /* JADX WARN: Code duplicated, block: B:21:0x0081 */
    /* JADX WARN: Code duplicated, block: B:40:0x00ed */
    /* JADX WARN: Code duplicated, block: B:49:0x005d */
    /*  JADX ERROR: hn6rpj in pass: RegionMakerVisitor
        ny4cht.hn6rpj: Not found exit edge by exit block: B:23:0x0085
        	at b88de4.kjvsq2.tfmhk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:3)
        	at r4kx2u.kjvsq2.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:99)
        	at r4kx2u.kjvsq2.rkbyg9(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:181)
        	at r4kx2u.kjvsq2.s7mg8m(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:73)
        	at r4kx2u.hn6rpj.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:45)
        	at r4kx2u.hn6rpj.hn6rpj(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:64)
        	at r4kx2u.mye8t4.v3uzmn(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:157)
        	at r4kx2u.hn6rpj.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:148)
        	at r4kx2u.hn6rpj.hn6rpj(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:64)
        	at r4kx2u.w888ba.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:124)
        	at r4kx2u.w888ba.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:221)
        	at r4kx2u.w888ba.vk34n7(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:10)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:41)
        */
    @Override // gl.d, gl.a
    public <D extends ql.a> D b(D r8, java.lang.String r9) throws org.fourthline.cling.binding.xml.DescriptorBindingException, org.fourthline.cling.model.ValidationException {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gl.b.b(ql.a, java.lang.String):ql.a");
    }

    public final String s(String str) {
        int iIndexOf = str.indexOf("<?xml");
        return iIndexOf == -1 ? str : str.substring(iIndexOf);
    }

    public String t(String str, DescriptorBindingException descriptorBindingException) {
        int iIndexOf = str.indexOf("</root>");
        if (iIndexOf == -1) {
            b.warning("No closing </root> element in descriptor");
            return null;
        }
        if (str.length() == iIndexOf + 7) {
            return null;
        }
        b.warning("Detected garbage characters after <root> node, removing");
        return str.substring(0, iIndexOf) + "</root>";
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0044 */
    /* JADX WARN: Instruction removed from duplicated block: B:19:0x0044, please report this as an issue */
    public String u(String str, DescriptorBindingException descriptorBindingException) {
        String message;
        Matcher matcher;
        Throwable cause = descriptorBindingException.getCause();
        if ((!(cause instanceof SAXParseException) && !(cause instanceof ParserException)) || (message = cause.getMessage()) == null) {
            return null;
        }
        Matcher matcher2 = Pattern.compile("The prefix \"(.*)\" for element").matcher(message);
        if (!matcher2.find() || matcher2.groupCount() != 1) {
            matcher2 = Pattern.compile("undefined prefix: ([^ ]*)").matcher(message);
            if (matcher2.find() && matcher2.groupCount() == 1) {
                String strGroup = matcher2.group(1);
                b.warning("Fixing missing namespace declaration for: " + strGroup);
                matcher = Pattern.compile("<root([^>]*)").matcher(str);
                if (!matcher.find() && matcher.groupCount() == 1) {
                    String strGroup2 = matcher.group(1);
                    b.fine("Preserving existing <root> element attributes/namespace declarations: " + matcher.group(0));
                    Matcher matcher3 = Pattern.compile("<root[^>]*>(.*)</root>", 32).matcher(str);
                    if (matcher3.find() && matcher3.groupCount() == 1) {
                        return "<?xml version=\"1.0\" encoding=\"UTF-8\" ?><root " + String.format(Locale.ROOT, "xmlns:%s=\"urn:schemas-dlna-org:device-1-0\"", strGroup) + strGroup2 + ">" + matcher3.group(1) + "</root>";
                    }
                    b.fine("Could not extract body of <root> element");
                    return null;
                }
                b.fine("Could not find <root> element attributes");
            }
        } else {
            String strGroup3 = matcher2.group(1);
            b.warning("Fixing missing namespace declaration for: " + strGroup3);
            matcher = Pattern.compile("<root([^>]*)").matcher(str);
            if (!matcher.find()) {
            }
            b.fine("Could not find <root> element attributes");
        }
        return null;
    }

    public void v(String str, DescriptorBindingException descriptorBindingException) throws DescriptorBindingException {
        throw descriptorBindingException;
    }

    public <D extends ql.a> D w(String str, D d2, ValidationException validationException) throws ValidationException {
        throw validationException;
    }
}
