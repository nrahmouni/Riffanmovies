package gm;

import dm.k;
import dm.m;
import el.d;
import el.e;
import el.f;
import el.g;
import el.h;
import el.i;
import el.j;
import hm.c;
import java.beans.PropertyChangeSupport;
import org.fourthline.cling.model.types.b;
import org.fourthline.cling.support.model.Channel;
import org.fourthline.cling.support.model.PresetName;
import org.fourthline.cling.support.renderingcontrol.RenderingControlException;
import org.fourthline.cling.support.renderingcontrol.lastchange.RenderingControlVariable;

/* JADX INFO: compiled from: AbstractAudioRenderingControl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@g(serviceId = @h("RenderingControl"), serviceType = @i(value = "RenderingControl", version = 1), stringConvertibleTypes = {k.class})
@el.k({@j(datatype = "string", name = "PresetNameList", sendEvents = false), @j(datatype = "boolean", name = "Mute", sendEvents = false), @j(allowedValueMaximum = 100, allowedValueMinimum = 0, datatype = "ui2", name = "Volume", sendEvents = false), @j(allowedValueMaximum = 32767, allowedValueMinimum = -36864, datatype = "i2", name = "VolumeDB", sendEvents = false), @j(datatype = "boolean", name = "Loudness", sendEvents = false), @j(allowedValuesEnum = Channel.class, name = "A_ARG_TYPE_Channel", sendEvents = false), @j(allowedValuesEnum = PresetName.class, name = "A_ARG_TYPE_PresetName", sendEvents = false), @j(datatype = "ui4", name = "A_ARG_TYPE_InstanceID", sendEvents = false)})
public abstract class a implements m {
    public final PropertyChangeSupport b = new PropertyChangeSupport(this);

    @j(eventMaximumRateMilliseconds = 200)
    public final k a = new k(new hm.i());

    public abstract Channel[] c();

    @d(out = {@f(name = "CurrentLoudness", stateVariable = "Loudness")})
    public boolean d(@e(name = "InstanceID") b bVar, @e(name = "Channel") String str) throws RenderingControlException {
        return false;
    }

    @d(out = {@f(name = "CurrentMute", stateVariable = "Mute")})
    public abstract boolean e(@e(name = "InstanceID") b bVar, @e(name = "Channel") String str) throws RenderingControlException;

    @d(out = {@f(name = "CurrentVolume", stateVariable = "Volume")})
    public abstract org.fourthline.cling.model.types.d f(@e(name = "InstanceID") b bVar, @e(name = "Channel") String str) throws RenderingControlException;

    @d(out = {@f(name = "CurrentVolume", stateVariable = "VolumeDB")})
    public Integer g(@e(name = "InstanceID") b bVar, @e(name = "Channel") String str) throws RenderingControlException {
        return 0;
    }

    public void b(k kVar, b bVar) throws Exception {
        for (Channel channel : c()) {
            String strName = channel.name();
            kVar.a(bVar, new dm.b[]{new RenderingControlVariable.j(new hm.b(channel, Boolean.valueOf(e(bVar, strName)))), new RenderingControlVariable.i(new hm.a(channel, Boolean.valueOf(d(bVar, strName)))), new RenderingControlVariable.p(new c(channel, Integer.valueOf(f(bVar, strName).c().intValue()))), new RenderingControlVariable.q(new hm.d(channel, g(bVar, strName))), new RenderingControlVariable.k(PresetName.FactoryDefaults.name())});
        }
    }
}
