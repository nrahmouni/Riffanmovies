package gl;

import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.logging.Logger;
import org.fourthline.cling.binding.xml.Descriptor;
import org.fourthline.cling.binding.xml.DescriptorBindingException;
import org.fourthline.cling.model.ValidationException;
import org.fourthline.cling.model.meta.ActionArgument;
import org.fourthline.cling.model.types.Datatype;
import org.seamless.xml.SAXParser;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import ql.l;
import ql.o;

/* JADX INFO: compiled from: UDA10ServiceDescriptorBinderSAXImpl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class f extends gl.e {
    public static Logger b = Logger.getLogger(gl.c.class.getName());

    /* JADX INFO: compiled from: UDA10ServiceDescriptorBinderSAXImpl.java */
    public static class b extends i<fl.b> {
        public static final Descriptor.Service.ELEMENT f = Descriptor.Service.ELEMENT.argument;

        @Override // gl.f.i
        public void f(Descriptor.Service.ELEMENT element) throws SAXException {
            int i = a.a[element.ordinal()];
            if (i == 1) {
                b().a = a();
                return;
            }
            if (i != 2) {
                if (i == 3) {
                    b().b = a();
                    return;
                } else {
                    if (i != 4) {
                        return;
                    }
                    b().f110d = true;
                    return;
                }
            }
            String strA = a();
            try {
                b().c = ActionArgument.Direction.valueOf(strA.toUpperCase(Locale.ROOT));
            } catch (IllegalArgumentException unused) {
                f.b.warning("UPnP specification violation: Invalid action argument direction, assuming 'IN': " + strA);
                b().c = ActionArgument.Direction.IN;
            }
        }

        @Override // gl.f.i
        public boolean g(Descriptor.Service.ELEMENT element) {
            return element.equals(f);
        }

        public b(fl.b bVar, i iVar) {
            super(bVar, iVar);
        }
    }

    /* JADX INFO: compiled from: UDA10ServiceDescriptorBinderSAXImpl.java */
    public static class c extends i<List<fl.b>> {
        public static final Descriptor.Service.ELEMENT f = Descriptor.Service.ELEMENT.argumentList;

        @Override // gl.f.i
        public boolean g(Descriptor.Service.ELEMENT element) {
            return element.equals(f);
        }

        @Override // gl.f.i
        public void h(Descriptor.Service.ELEMENT element, Attributes attributes) throws SAXException {
            if (element.equals(b.f)) {
                fl.b bVar = new fl.b();
                b().add(bVar);
                new b(bVar, this);
            }
        }

        public c(List<fl.b> list, i iVar) {
            super(list, iVar);
        }
    }

    /* JADX INFO: compiled from: UDA10ServiceDescriptorBinderSAXImpl.java */
    public static class d extends i<fl.a> {
        public static final Descriptor.Service.ELEMENT f = Descriptor.Service.ELEMENT.action;

        @Override // gl.f.i
        public void f(Descriptor.Service.ELEMENT element) throws SAXException {
            if (a.a[element.ordinal()] != 1) {
                return;
            }
            b().a = a();
        }

        @Override // gl.f.i
        public boolean g(Descriptor.Service.ELEMENT element) {
            return element.equals(f);
        }

        @Override // gl.f.i
        public void h(Descriptor.Service.ELEMENT element, Attributes attributes) throws SAXException {
            if (element.equals(c.f)) {
                ArrayList arrayList = new ArrayList();
                b().b = arrayList;
                new c(arrayList, this);
            }
        }

        public d(fl.a aVar, i iVar) {
            super(aVar, iVar);
        }
    }

    /* JADX INFO: compiled from: UDA10ServiceDescriptorBinderSAXImpl.java */
    public static class e extends i<List<fl.a>> {
        public static final Descriptor.Service.ELEMENT f = Descriptor.Service.ELEMENT.actionList;

        @Override // gl.f.i
        public boolean g(Descriptor.Service.ELEMENT element) {
            return element.equals(f);
        }

        @Override // gl.f.i
        public void h(Descriptor.Service.ELEMENT element, Attributes attributes) throws SAXException {
            if (element.equals(d.f)) {
                fl.a aVar = new fl.a();
                b().add(aVar);
                new d(aVar, this);
            }
        }

        public e(List<fl.a> list, i iVar) {
            super(list, iVar);
        }
    }

    /* JADX INFO: renamed from: gl.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: UDA10ServiceDescriptorBinderSAXImpl.java */
    public static class C0007f extends i<List<String>> {
        public static final Descriptor.Service.ELEMENT f = Descriptor.Service.ELEMENT.allowedValueList;

        @Override // gl.f.i
        public void f(Descriptor.Service.ELEMENT element) throws SAXException {
            if (a.a[element.ordinal()] != 7) {
                return;
            }
            b().add(a());
        }

        @Override // gl.f.i
        public boolean g(Descriptor.Service.ELEMENT element) {
            return element.equals(f);
        }

        public C0007f(List<String> list, i iVar) {
            super(list, iVar);
        }
    }

    /* JADX INFO: compiled from: UDA10ServiceDescriptorBinderSAXImpl.java */
    public static class g extends i<fl.c> {
        public static final Descriptor.Service.ELEMENT f = Descriptor.Service.ELEMENT.allowedValueRange;

        @Override // gl.f.i
        public void f(Descriptor.Service.ELEMENT element) throws SAXException {
            try {
                switch (a.a[element.ordinal()]) {
                    case 8:
                        b().a = Long.valueOf(a());
                        break;
                    case 9:
                        b().b = Long.valueOf(a());
                        break;
                    case 10:
                        b().c = Long.valueOf(a());
                        break;
                }
            } catch (Exception unused) {
            }
        }

        @Override // gl.f.i
        public boolean g(Descriptor.Service.ELEMENT element) {
            return element.equals(f);
        }

        public g(fl.c cVar, i iVar) {
            super(cVar, iVar);
        }
    }

    /* JADX INFO: compiled from: UDA10ServiceDescriptorBinderSAXImpl.java */
    public static class h extends i<fl.f> {
        @Override // gl.f.i
        public void h(Descriptor.Service.ELEMENT element, Attributes attributes) throws SAXException {
            if (element.equals(e.f)) {
                ArrayList arrayList = new ArrayList();
                b().f = arrayList;
                new e(arrayList, this);
            }
            if (element.equals(k.f)) {
                ArrayList arrayList2 = new ArrayList();
                b().g = arrayList2;
                new k(arrayList2, this);
            }
        }

        public h(fl.f fVar, SAXParser sAXParser) {
            super(fVar, sAXParser);
        }
    }

    /* JADX INFO: compiled from: UDA10ServiceDescriptorBinderSAXImpl.java */
    public static class i<I> extends SAXParser.a<I> {
        public i(I i, SAXParser sAXParser) {
            super(i, sAXParser);
        }

        public void f(Descriptor.Service.ELEMENT element) throws SAXException {
        }

        public boolean g(Descriptor.Service.ELEMENT element) {
            return false;
        }

        public void h(Descriptor.Service.ELEMENT element, Attributes attributes) throws SAXException {
        }

        public i(I i, i iVar) {
            super(i, iVar);
        }

        @Override // org.seamless.xml.SAXParser.a
        public boolean d(String str, String str2, String str3) {
            Descriptor.Service.ELEMENT elementValueOrNullOf = Descriptor.Service.ELEMENT.valueOrNullOf(str2);
            if (elementValueOrNullOf != null && g(elementValueOrNullOf)) {
                return true;
            }
            return false;
        }

        @Override // org.seamless.xml.SAXParser.a, org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endElement(String str, String str2, String str3) throws SAXException {
            super.endElement(str, str2, str3);
            Descriptor.Service.ELEMENT elementValueOrNullOf = Descriptor.Service.ELEMENT.valueOrNullOf(str2);
            if (elementValueOrNullOf == null) {
                return;
            }
            f(elementValueOrNullOf);
        }

        @Override // org.seamless.xml.SAXParser.a, org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
            super.startElement(str, str2, str3, attributes);
            Descriptor.Service.ELEMENT elementValueOrNullOf = Descriptor.Service.ELEMENT.valueOrNullOf(str2);
            if (elementValueOrNullOf == null) {
                return;
            }
            h(elementValueOrNullOf, attributes);
        }
    }

    /* JADX INFO: compiled from: UDA10ServiceDescriptorBinderSAXImpl.java */
    public static class j extends i<fl.g> {
        public static final Descriptor.Service.ELEMENT f = Descriptor.Service.ELEMENT.stateVariable;

        @Override // gl.f.i
        public void f(Descriptor.Service.ELEMENT element) throws SAXException {
            int i = a.a[element.ordinal()];
            if (i == 1) {
                b().a = a();
                return;
            }
            if (i != 5) {
                if (i != 6) {
                    return;
                }
                b().c = a();
            } else {
                String strA = a();
                Datatype.Builtin byDescriptorName = Datatype.Builtin.getByDescriptorName(strA);
                b().b = byDescriptorName != null ? byDescriptorName.getDatatype() : new ul.f(strA);
            }
        }

        @Override // gl.f.i
        public boolean g(Descriptor.Service.ELEMENT element) {
            return element.equals(f);
        }

        @Override // gl.f.i
        public void h(Descriptor.Service.ELEMENT element, Attributes attributes) throws SAXException {
            if (element.equals(C0007f.f)) {
                ArrayList arrayList = new ArrayList();
                b().f118d = arrayList;
                new C0007f(arrayList, this);
            }
            if (element.equals(g.f)) {
                fl.c cVar = new fl.c();
                b().f119e = cVar;
                new g(cVar, this);
            }
        }

        public j(fl.g gVar, i iVar) {
            super(gVar, iVar);
        }
    }

    /* JADX INFO: compiled from: UDA10ServiceDescriptorBinderSAXImpl.java */
    public static class k extends i<List<fl.g>> {
        public static final Descriptor.Service.ELEMENT f = Descriptor.Service.ELEMENT.serviceStateTable;

        @Override // gl.f.i
        public boolean g(Descriptor.Service.ELEMENT element) {
            return element.equals(f);
        }

        @Override // gl.f.i
        public void h(Descriptor.Service.ELEMENT element, Attributes attributes) throws SAXException {
            if (element.equals(j.f)) {
                fl.g gVar = new fl.g();
                String value = attributes.getValue(Descriptor.Service.ATTRIBUTE.sendEvents.toString());
                gVar.f = new o(value != null && value.toUpperCase(Locale.ROOT).equals("YES"));
                b().add(gVar);
                new j(gVar, this);
            }
        }

        public k(List<fl.g> list, i iVar) {
            super(list, iVar);
        }
    }

    /* JADX INFO: compiled from: UDA10ServiceDescriptorBinderSAXImpl.java */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Descriptor.Service.ELEMENT.values().length];
            a = iArr;
            try {
                iArr[Descriptor.Service.ELEMENT.name.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Descriptor.Service.ELEMENT.direction.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Descriptor.Service.ELEMENT.relatedStateVariable.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Descriptor.Service.ELEMENT.retval.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[Descriptor.Service.ELEMENT.dataType.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[Descriptor.Service.ELEMENT.defaultValue.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[Descriptor.Service.ELEMENT.allowedValue.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[Descriptor.Service.ELEMENT.minimum.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[Descriptor.Service.ELEMENT.maximum.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[Descriptor.Service.ELEMENT.step.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    @Override // gl.e, gl.c
    public <S extends l> S a(S s, String str) throws ValidationException, DescriptorBindingException {
        if (str == null || str.length() == 0) {
            throw new DescriptorBindingException("Null or empty descriptor");
        }
        try {
            b.fine("Reading service from XML descriptor");
            SAXParser sAXParser = new SAXParser();
            fl.f fVar = new fl.f();
            p(fVar, s);
            new h(fVar, sAXParser);
            sAXParser.f(new InputSource(new StringReader(str.trim())));
            return (S) fVar.a(s.d());
        } catch (ValidationException e2) {
            throw e2;
        } catch (Exception e4) {
            throw new DescriptorBindingException("Could not parse service descriptor: " + e4.toString(), e4);
        }
    }
}
