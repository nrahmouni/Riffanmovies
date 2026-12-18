package gl;

import il.g;
import org.fourthline.cling.binding.xml.DescriptorBindingException;
import org.fourthline.cling.model.ValidationException;

/* JADX INFO: compiled from: DeviceDescriptorBinder.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface a {
    String a(ql.a aVar, rl.c cVar, g gVar) throws DescriptorBindingException;

    <T extends ql.a> T b(T t, String str) throws ValidationException, DescriptorBindingException;
}
