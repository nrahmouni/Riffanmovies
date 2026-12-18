package pk;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import javax.servlet.ServletException;
import nk.n;
import org.eclipse.jetty.http.HttpStatus;

/* JADX INFO: compiled from: ErrorHandler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class e extends pk.a {
    public static final vk.c r = vk.b.a(e.class);
    public boolean o = true;
    public boolean p = true;
    public String q = "must-revalidate,no-cache,no-store";

    /* JADX INFO: compiled from: ErrorHandler.java */
    public interface a {
        String a(hh.a aVar);
    }

    public void B0(hh.a aVar, Writer writer, int i, String str) throws IOException {
        writer.write("<meta http-equiv=\"Content-Type\" content=\"text/html; charset=ISO-8859-1\"/>\n");
        writer.write("<title>Error ");
        writer.write(Integer.toString(i));
        if (this.p) {
            writer.write(32);
            y0(writer, str);
        }
        writer.write("</title>\n");
    }

    public void C0(hh.a aVar, Writer writer, int i, String str, String str2) throws IOException {
        writer.write("<h2>HTTP ERROR ");
        writer.write(Integer.toString(i));
        writer.write("</h2>\n<p>Problem accessing ");
        y0(writer, str2);
        writer.write(". Reason:\n<pre>    ");
        y0(writer, str);
        writer.write("</pre></p>");
    }

    public void D0(hh.a aVar, Writer writer) throws IOException {
        for (Throwable cause = (Throwable) aVar.getAttribute("javax.servlet.error.exception"); cause != null; cause = cause.getCause()) {
            writer.write("<h3>Caused by:</h3><pre>");
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            cause.printStackTrace(printWriter);
            printWriter.flush();
            y0(writer, stringWriter.getBuffer().toString());
            writer.write("</pre>\n");
        }
    }

    public void x0(hh.a aVar, Writer writer, int i, String str) throws IOException {
        z0(aVar, writer, i, str, this.o);
    }

    public void y0(Writer writer, String str) throws IOException {
        if (str == null) {
            return;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '&') {
                writer.write("&amp;");
            } else if (cCharAt == '<') {
                writer.write("&lt;");
            } else if (cCharAt == '>') {
                writer.write("&gt;");
            } else if (!Character.isISOControl(cCharAt) || Character.isWhitespace(cCharAt)) {
                writer.write(cCharAt);
            } else {
                writer.write(63);
            }
        }
    }

    public void z0(hh.a aVar, Writer writer, int i, String str, boolean z) throws IOException {
        if (str == null) {
            str = HttpStatus.b(i);
        }
        String str2 = str;
        writer.write("<html>\n<head>\n");
        B0(aVar, writer, i, str2);
        writer.write("</head>\n<body>");
        A0(aVar, writer, i, str2, z);
        writer.write("\n</body>\n</html>\n");
    }

    public void A0(hh.a aVar, Writer writer, int i, String str, boolean z) throws IOException {
        C0(aVar, writer, i, str, aVar.v());
        if (z) {
            D0(aVar, writer);
        }
        writer.write("<hr /><i><small>Powered by Jetty://</small></i>");
        for (int i2 = 0; i2 < 20; i2++) {
            writer.write("<br/>                                                \n");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void L(String str, n nVar, hh.a aVar, hh.c cVar) throws IOException {
        String strA;
        String str2;
        nk.b bVarO = nk.b.o();
        String method = aVar.getMethod();
        if (!method.equals("GET") && !method.equals("POST") && !method.equals("HEAD")) {
            bVarO.w().m0(true);
            return;
        }
        if ((this instanceof a) && (strA = ((a) this).a(aVar)) != null && aVar.getServletContext() != null && ((str2 = (String) aVar.getAttribute("org.eclipse.jetty.server.error_page")) == null || !str2.equals(strA))) {
            aVar.a("org.eclipse.jetty.server.error_page", strA);
            nk.h hVar = (nk.h) aVar.getServletContext().d(strA);
            try {
                if (hVar != null) {
                    hVar.d(aVar, cVar);
                    return;
                }
                r.g("No error page " + strA, new Object[0]);
            } catch (ServletException e) {
                r.c("EXCEPTION ", e);
                return;
            }
        }
        bVarO.w().m0(true);
        cVar.l("text/html;charset=ISO-8859-1");
        String str3 = this.q;
        if (str3 != null) {
            cVar.j("Cache-Control", str3);
        }
        tk.f fVar = new tk.f(4096);
        x0(aVar, fVar, bVarO.B().w(), bVarO.B().u());
        fVar.flush();
        cVar.p(fVar.h());
        fVar.k(cVar.e());
        fVar.d();
    }
}
