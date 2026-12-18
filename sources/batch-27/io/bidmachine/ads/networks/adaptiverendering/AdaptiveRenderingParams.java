package io.bidmachine.ads.networks.adaptiverendering;

import androidx.annotation.VisibleForTesting;
import com.explorestack.protobuf.ProtocolStringList;
import io.bidmachine.ads.networks.adaptiverendering.measurer.AdMeasurerFactory;
import io.bidmachine.core.Logger;
import io.bidmachine.protobuf.rendering.Rendering;
import io.bidmachine.protobuf.rendering.RenderingFeature;
import io.bidmachine.rendering.measurer.MeasurerFactory;
import io.bidmachine.rendering.model.AdElementParams;
import io.bidmachine.rendering.model.AdElementType;
import io.bidmachine.rendering.model.AdParams;
import io.bidmachine.rendering.model.AdPhaseParams;
import io.bidmachine.rendering.model.AnimationDirectionType;
import io.bidmachine.rendering.model.AnimationEventType;
import io.bidmachine.rendering.model.AnimationFunctionType;
import io.bidmachine.rendering.model.AnimationParams;
import io.bidmachine.rendering.model.AnimationStyleType;
import io.bidmachine.rendering.model.AppearanceParams;
import io.bidmachine.rendering.model.Background;
import io.bidmachine.rendering.model.BackgroundSource;
import io.bidmachine.rendering.model.Base64ResourceSource;
import io.bidmachine.rendering.model.BrokenCreativeAlgorithmParams;
import io.bidmachine.rendering.model.BrokenCreativeAlgorithmType;
import io.bidmachine.rendering.model.BrokenCreativeDetectorParams;
import io.bidmachine.rendering.model.CacheType;
import io.bidmachine.rendering.model.Color;
import io.bidmachine.rendering.model.ColorBackgroundSource;
import io.bidmachine.rendering.model.ColorPlaceholderSource;
import io.bidmachine.rendering.model.ColorSource;
import io.bidmachine.rendering.model.ElementLayoutParams;
import io.bidmachine.rendering.model.EventParams;
import io.bidmachine.rendering.model.EventTaskParams;
import io.bidmachine.rendering.model.EventTaskType;
import io.bidmachine.rendering.model.EventType;
import io.bidmachine.rendering.model.FontStyleType;
import io.bidmachine.rendering.model.Gradient;
import io.bidmachine.rendering.model.GradientColorSource;
import io.bidmachine.rendering.model.GradientDirection;
import io.bidmachine.rendering.model.GradientType;
import io.bidmachine.rendering.model.HorizontalGravity;
import io.bidmachine.rendering.model.HtmlResourceSource;
import io.bidmachine.rendering.model.Image;
import io.bidmachine.rendering.model.ImageBackgroundSource;
import io.bidmachine.rendering.model.ImagePlaceholderSource;
import io.bidmachine.rendering.model.MeasurerParams;
import io.bidmachine.rendering.model.MethodParams;
import io.bidmachine.rendering.model.NamePlaceholderSource;
import io.bidmachine.rendering.model.OneColorSource;
import io.bidmachine.rendering.model.Padding;
import io.bidmachine.rendering.model.Placeholder;
import io.bidmachine.rendering.model.PlaceholderSource;
import io.bidmachine.rendering.model.Resource;
import io.bidmachine.rendering.model.ResourceSource;
import io.bidmachine.rendering.model.ScaleType;
import io.bidmachine.rendering.model.SideBindParams;
import io.bidmachine.rendering.model.SideType;
import io.bidmachine.rendering.model.StopDetectorAfter;
import io.bidmachine.rendering.model.UrlResourceSource;
import io.bidmachine.rendering.model.VisibilityParams;
import io.bidmachine.rendering.model.XmlResourceSource;
import io.bidmachine.unified.UnifiedAdCallback;
import io.bidmachine.unified.UnifiedMediationParams;
import io.bidmachine.unified.UnifiedParams;
import io.bidmachine.util.Utils;
import io.bidmachine.utils.BMError;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jh.b0;
import jh.t;
import jh.w;
import wh.p;
import zc.a;
import zc.b;
import zc.c;
import zc.d;
import zc.e;
import zc.f;
import zc.g;
import zc.h;
import zc.i;
import zc.j;
import zc.k;
import zc.l;
import zc.m;
import zc.n;
import zc.o;

/* JADX INFO: compiled from: AdaptiveRenderingParams.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class AdaptiveRenderingParams extends UnifiedParams {
    private final AdParams adParams;

    /* JADX INFO: compiled from: AdaptiveRenderingParams.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Rendering.Phase.ViewComponent.Layout.Constraint.Anchor.values().length];
            try {
                iArr[Rendering.Phase.ViewComponent.Layout.Constraint.Anchor.ANCHOR_WIDTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Rendering.Phase.ViewComponent.Layout.Constraint.Anchor.ANCHOR_HEIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Rendering.Phase.ViewComponent.Layout.Constraint.Anchor.ANCHOR_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Rendering.Phase.ViewComponent.Layout.Constraint.Anchor.ANCHOR_TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Rendering.Phase.ViewComponent.Layout.Constraint.Anchor.ANCHOR_RIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Rendering.Phase.ViewComponent.Layout.Constraint.Anchor.ANCHOR_BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Rendering.Phase.ViewComponent.Layout.Constraint.Anchor.ANCHOR_CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Rendering.Phase.ViewComponent.Layout.Constraint.Anchor.ANCHOR_CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final Background createBackground(Rendering.Background background) {
        BackgroundSource imageBackgroundSource = null;
        if (background == null || background == Rendering.Background.getDefaultInstance()) {
            return null;
        }
        if (background.hasColor()) {
            Color colorCreateColor = createColor(background.getColor());
            if (colorCreateColor != null) {
                imageBackgroundSource = new ColorBackgroundSource(colorCreateColor);
            } else {
                Logger.e(new e());
            }
        } else if (background.hasImage()) {
            Image imageCreateImage = createImage(background.getImage());
            if (imageCreateImage != null) {
                imageBackgroundSource = new ImageBackgroundSource(imageCreateImage);
            } else {
                Logger.e(new f());
            }
        } else {
            Logger.e(new g());
        }
        return new Background((float) background.getOpacity(), imageBackgroundSource, createPlaceholder(background.getPlaceholder()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String createBackground$lambda$18() {
        return "BackgroundSource don't found. Can't create Color";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String createBackground$lambda$19() {
        return "BackgroundSource don't found. Can't create Image";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String createBackground$lambda$20() {
        return "BackgroundSource don't found. Set one of: color, gradient";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String createBrokenCreativeDetectorParams$lambda$36() {
        return "BrokenCreativeDetector algorithms is empty";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String createBrokenCreativeDetectorParams$lambda$37() {
        return "Not all BrokenCreativeDetector algorithms were applied, check if the algorithms are specified correctly";
    }

    private final Color createColor(Rendering.Color color) {
        ColorSource gradientColorSource;
        if (color == null || color == Rendering.Color.getDefaultInstance()) {
            return null;
        }
        if (color.hasColor()) {
            Integer colorSafely = Utils.parseColorSafely(color.getColor());
            if (colorSafely == null) {
                Logger.e(new h());
                return null;
            }
            gradientColorSource = new OneColorSource(colorSafely.intValue());
        } else if (color.hasGradient()) {
            Gradient gradientCreateGradient = createGradient(color.getGradient());
            if (gradientCreateGradient == null) {
                Logger.e(new i());
                return null;
            }
            gradientColorSource = new GradientColorSource(gradientCreateGradient);
        } else {
            Logger.e(new j());
            gradientColorSource = null;
        }
        if (gradientColorSource == null) {
            return null;
        }
        return new Color(gradientColorSource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String createColor$lambda$21() {
        return "ColorSource don't found. Can't parse color";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String createColor$lambda$22() {
        return "ColorSource don't found. Can't create Gradient";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String createColor$lambda$23() {
        return "ColorSource don't found. Set one of: color, gradient";
    }

    private final Gradient createGradient(Rendering.Color.Gradient gradient) {
        if (gradient == null || gradient == Rendering.Color.Gradient.getDefaultInstance()) {
            return null;
        }
        String type = gradient.getType();
        p.f(type, "gradient.type");
        GradientType gradientType = GradientType.Companion.get(type);
        if (gradientType == null) {
            Logger.e(new m(type));
            return null;
        }
        String direction = gradient.getDirection();
        p.f(direction, "gradient.direction");
        GradientDirection gradientDirection = GradientDirection.Companion.get(direction);
        if (gradientDirection == null) {
            Logger.e(new n(direction));
            return null;
        }
        ProtocolStringList colorsList = gradient.getColorsList();
        p.f(colorsList, "gradient.colorsList");
        ArrayList arrayList = new ArrayList();
        Iterator it = colorsList.iterator();
        while (it.hasNext()) {
            Integer colorSafely = Utils.parseColorSafely((String) it.next());
            if (colorSafely != null) {
                arrayList.add(colorSafely);
            }
        }
        if (arrayList.isEmpty()) {
            Logger.e(new o());
            return null;
        }
        if (arrayList.size() != colorsList.size()) {
            Logger.e(new zc.p());
        }
        return new Gradient(gradientType, gradientDirection, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String createGradient$lambda$27() {
        return "Failed to parse all colors. Check if colors are specified correctly.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String createGradient$lambda$28() {
        return "Not all colors were parsed, check if the colors are specified correctly";
    }

    private final Image createImage(Rendering.Image image) {
        Resource resourceCreateResource;
        if (image == null || image == Rendering.Image.getDefaultInstance() || (resourceCreateResource = createResource(image.getResource())) == null) {
            return null;
        }
        ScaleType scaleType = AdaptiveRenderingParamsKt.toScaleType(image.getScale());
        if (scaleType == null) {
            scaleType = ScaleType.None;
        }
        return new Image(scaleType, resourceCreateResource);
    }

    private final Placeholder createPlaceholder(Rendering.Placeholder placeholder) {
        PlaceholderSource imagePlaceholderSource;
        if (placeholder == null || placeholder == Rendering.Placeholder.getDefaultInstance()) {
            return null;
        }
        if (placeholder.hasName()) {
            String name = placeholder.getName();
            p.f(name, "placeholder.name");
            imagePlaceholderSource = new NamePlaceholderSource(name);
        } else if (placeholder.hasColor()) {
            Color colorCreateColor = createColor(placeholder.getColor());
            if (colorCreateColor == null) {
                return null;
            }
            imagePlaceholderSource = new ColorPlaceholderSource(colorCreateColor);
        } else if (placeholder.hasImage()) {
            Image imageCreateImage = createImage(placeholder.getImage());
            if (imageCreateImage == null) {
                return null;
            }
            imagePlaceholderSource = new ImagePlaceholderSource(imageCreateImage);
        } else {
            Logger.e(new a());
            imagePlaceholderSource = null;
        }
        if (imagePlaceholderSource == null) {
            return null;
        }
        return new Placeholder(imagePlaceholderSource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String createPlaceholder$lambda$31() {
        return "PlaceholderSource don't found. Set one of: name, color, gradient";
    }

    private final Resource createResource(Rendering.Resource resource) {
        ResourceSource xmlResourceSource;
        if (resource == null || resource == Rendering.Resource.getDefaultInstance()) {
            return null;
        }
        if (resource.hasBase64()) {
            String base64 = resource.getBase64();
            p.f(base64, "resource.base64");
            xmlResourceSource = new Base64ResourceSource(base64);
        } else if (resource.hasUrl()) {
            String url = resource.getUrl();
            p.f(url, "resource.url");
            xmlResourceSource = new UrlResourceSource(url);
        } else {
            if (resource.hasPayload()) {
                Rendering.Resource.Payload payload = resource.getPayload();
                p.f(payload, "resource.payload");
                if (payload.hasHtml()) {
                    String html = payload.getHtml();
                    p.f(html, "payload.html");
                    xmlResourceSource = new HtmlResourceSource(html);
                } else if (payload.hasXml()) {
                    String xml = payload.getXml();
                    p.f(xml, "payload.xml");
                    xmlResourceSource = new XmlResourceSource(xml);
                } else {
                    Logger.e(new b());
                }
            } else {
                Logger.e(new c());
            }
            xmlResourceSource = null;
        }
        if (xmlResourceSource == null) {
            return null;
        }
        return new Resource(xmlResourceSource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String createResource$lambda$29() {
        return "ResourceSource don't found. Set one of: html, xml";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String createResource$lambda$30() {
        return "ResourceSource don't found. Set one of: base64, url, payload";
    }

    @VisibleForTesting
    public final EventParams createEventParams(Rendering.Phase.Event event) {
        EventType eventType;
        if (event == null || event == Rendering.Phase.Event.getDefaultInstance() || (eventType = AdaptiveRenderingParamsKt.toEventType(event.getName())) == null) {
            return null;
        }
        List tasksList = event.getTasksList();
        p.f(tasksList, "event.tasksList");
        ArrayList arrayList = new ArrayList();
        Iterator it = tasksList.iterator();
        while (it.hasNext()) {
            EventTaskParams eventTaskParamsCreateEventTaskParams = createEventTaskParams((Rendering.Phase.Event.Task) it.next());
            if (eventTaskParamsCreateEventTaskParams != null) {
                arrayList.add(eventTaskParamsCreateEventTaskParams);
            }
        }
        String source = event.getSource();
        p.f(source, "event.source");
        return new EventParams(eventType, source, arrayList);
    }

    @VisibleForTesting
    public final EventTaskParams createEventTaskParams(Rendering.Phase.Event.Task task) {
        EventTaskType eventTaskType;
        if (task == null || task == Rendering.Phase.Event.Task.getDefaultInstance() || (eventTaskType = AdaptiveRenderingParamsKt.toEventTaskType(task.getName())) == null) {
            return null;
        }
        String target = task.getTarget();
        p.f(target, "task.target");
        String value = task.getValue();
        ProtocolStringList stateGroupsList = task.getStateGroupsList();
        p.f(stateGroupsList, "task.stateGroupsList");
        return new EventTaskParams(eventTaskType, target, value, b0.B0(stateGroupsList));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptiveRenderingParams(UnifiedMediationParams unifiedMediationParams) {
        super(unifiedMediationParams);
        p.g(unifiedMediationParams, "unifiedMediationParams");
        Object objectOrNull = unifiedMediationParams.getObjectOrNull("rendering_configuration");
        if (!(objectOrNull instanceof Rendering)) {
            this.adParams = null;
            return;
        }
        VisibilityParams.Builder builder = new VisibilityParams.Builder();
        Float floatOrNull = unifiedMediationParams.getFloatOrNull("viewability_pixel_threshold");
        if (floatOrNull != null) {
            builder.setVisibilityPercent(floatOrNull.floatValue());
        }
        Boolean booleanOrNull = unifiedMediationParams.getBooleanOrNull("viewability_ignore_window_focus");
        if (booleanOrNull != null) {
            builder.setIgnoreWindowFocus(booleanOrNull.booleanValue());
        }
        Boolean booleanOrNull2 = unifiedMediationParams.getBooleanOrNull("viewability_ignore_overlap");
        if (booleanOrNull2 != null) {
            builder.setIgnoreOverlap(booleanOrNull2.booleanValue());
        }
        this.adParams = createAdParams((Rendering) objectOrNull, builder.build());
    }

    private final Map<AnimationEventType, AnimationParams> createAnimationMap(List<Rendering.AdaptiveAnimation> list) {
        AnimationParams animationParams;
        HashMap map = new HashMap();
        for (Rendering.AdaptiveAnimation adaptiveAnimation : list) {
            AnimationEventType animationEventType = AnimationEventType.Companion.get(adaptiveAnimation.getEvent());
            if (animationEventType != null) {
                Rendering.AdaptiveAnimation.Style style = adaptiveAnimation.getStyle();
                p.f(style, "it.style");
                if (style.hasFade()) {
                    Rendering.AdaptiveAnimation.FadeAnimationOption fade = style.getFade();
                    p.f(fade, "style.fade");
                    Rendering.AdaptiveAnimation.Timing timing = fade.getTiming();
                    p.f(timing, "fadeAnimationOption.timing");
                    animationParams = new AnimationParams(animationEventType, AnimationStyleType.Fade, AnimationFunctionType.Companion.get(timing.getFunction()), AdaptiveRenderingParamsKt.getDurationMs(timing), null);
                } else if (style.hasSlide()) {
                    Rendering.AdaptiveAnimation.SlideAnimationOption slide = style.getSlide();
                    p.f(slide, "style.slide");
                    Rendering.AdaptiveAnimation.Timing timing2 = slide.getTiming();
                    p.f(timing2, "slideAnimationOption.timing");
                    animationParams = new AnimationParams(animationEventType, AnimationStyleType.Slide, AnimationFunctionType.Companion.get(timing2.getFunction()), AdaptiveRenderingParamsKt.getDurationMs(timing2), AnimationDirectionType.Companion.get(slide.getDirection()));
                }
                map.put(animationEventType, animationParams);
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String createElementLayoutParams$lambda$17$lambda$16(Rendering.Phase.ViewComponent.Layout.Constraint.Anchor anchor) {
        return "Unsupported SourceAnchor - " + anchor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String createGradient$lambda$24(String str) {
        p.g(str, "$type");
        return "Incorrect gradient type parameter - " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String createGradient$lambda$25(String str) {
        p.g(str, "$direction");
        return "Incorrect gradient direction parameter - " + str;
    }

    @VisibleForTesting
    public final AdElementParams createAdElementParams(Rendering.Phase.ViewComponent viewComponent, MeasurerFactory measurerFactory) {
        AdElementType adElementType;
        if (viewComponent == null || viewComponent == Rendering.Phase.ViewComponent.getDefaultInstance() || (adElementType = AdaptiveRenderingParamsKt.toAdElementType(viewComponent.getType())) == null) {
            return null;
        }
        String text = viewComponent.getText();
        p.f(text, "it");
        String str = text.length() > 0 ? text : null;
        String name = viewComponent.getName();
        p.f(name, "viewComponent.name");
        Resource resourceCreateResource = createResource(viewComponent.getResource());
        String source = viewComponent.getSource();
        String placeholder = viewComponent.getPlaceholder();
        ElementLayoutParams elementLayoutParamsCreateElementLayoutParams = createElementLayoutParams(viewComponent.getLayout());
        AppearanceParams appearanceParamsCreateAppearanceParams = createAppearanceParams(viewComponent.getAppearance());
        Map customParamsMap = viewComponent.getCustomParamsMap();
        p.f(customParamsMap, "viewComponent.customParamsMap");
        List animationsList = viewComponent.getAppearance().getAnimationsList();
        p.f(animationsList, "viewComponent.appearance.animationsList");
        Map<AnimationEventType, AnimationParams> mapCreateAnimationMap = createAnimationMap(animationsList);
        List<MeasurerParams> listCreateMeasurerParamsList = createMeasurerParamsList(viewComponent.getMeasurersList());
        List featuresList = viewComponent.getFeaturesList();
        p.f(featuresList, "viewComponent.featuresList");
        return new AdElementParams(adElementType, name, resourceCreateResource, source, placeholder, str, elementLayoutParamsCreateElementLayoutParams, appearanceParamsCreateAppearanceParams, customParamsMap, mapCreateAnimationMap, measurerFactory, listCreateMeasurerParamsList, createBrokenCreativeDetectorParams(featuresList));
    }

    @VisibleForTesting
    public final AdParams createAdParams(Rendering rendering, VisibilityParams visibilityParams) {
        p.g(rendering, "rendering");
        p.g(visibilityParams, "visibilityParams");
        AdMeasurerFactory adMeasurerFactory = new AdMeasurerFactory();
        AdParams.Builder customParams = new AdParams.Builder().setOrientation(AdaptiveRenderingParamsKt.toOrientation(rendering.getOrientation())).setBackground(createBackground(rendering.getBackground())).setVisibilityParams(visibilityParams).setCustomParams(rendering.getCustomParamsMap());
        CacheType cacheType = AdaptiveRenderingParamsKt.toCacheType(rendering.getCacheType());
        if (cacheType != null) {
            customParams.setCacheType(cacheType);
        }
        List phasesList = rendering.getPhasesList();
        p.f(phasesList, "rendering.phasesList");
        List<Rendering.Phase> listD0 = b0.D0(phasesList);
        if (listD0.size() > 1) {
            w.v(listD0, new Comparator() { // from class: io.bidmachine.ads.networks.adaptiverendering.AdaptiveRenderingParams$createAdParams$lambda$5$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return lh.a.a(Integer.valueOf(((Rendering.Phase) t).getSequence()), Integer.valueOf(((Rendering.Phase) t2).getSequence()));
                }
            });
        }
        for (Rendering.Phase phase : listD0) {
            AdPhaseParams adPhaseParamsCreateAdPhaseParams = createAdPhaseParams(phase, adMeasurerFactory);
            if (adPhaseParamsCreateAdPhaseParams != null) {
                if (phase.getSequence() == -1) {
                    customParams.setPlaceholderParams(adPhaseParamsCreateAdPhaseParams);
                } else {
                    customParams.addAdPhaseParams(adPhaseParamsCreateAdPhaseParams);
                }
            }
        }
        return customParams.build();
    }

    @VisibleForTesting
    public final AdPhaseParams createAdPhaseParams(Rendering.Phase phase, MeasurerFactory measurerFactory) {
        if (phase == null || phase == Rendering.Phase.getDefaultInstance()) {
            return null;
        }
        AdPhaseParams.Builder background = new AdPhaseParams.Builder(phase.getSequence()).setBackground(createBackground(phase.getBackground()));
        List animationsList = phase.getAnimationsList();
        p.f(animationsList, "phase.animationsList");
        AdPhaseParams.Builder animationParams = background.setAnimationParams(kotlin.collections.a.z(createAnimationMap(animationsList)));
        ProtocolStringList stateGroupsList = phase.getStateGroupsList();
        p.f(stateGroupsList, "phase.stateGroupsList");
        AdPhaseParams.Builder customParams = animationParams.setStateGroups(b0.D0(stateGroupsList)).setCustomParams(phase.getCustomParamsMap());
        Integer colorSafely = Utils.parseColorSafely(phase.getBackgroundColor());
        if (colorSafely != null) {
            customParams.setBackgroundColor(colorSafely.intValue());
        }
        List adsList = phase.getAdsList();
        p.f(adsList, "phase.adsList");
        Iterator it = adsList.iterator();
        while (it.hasNext()) {
            AdElementParams adElementParamsCreateAdElementParams = createAdElementParams((Rendering.Phase.ViewComponent) it.next(), measurerFactory);
            if (adElementParamsCreateAdElementParams != null) {
                customParams.addAdsElementParams(adElementParamsCreateAdElementParams);
            }
        }
        List controlsList = phase.getControlsList();
        p.f(controlsList, "phase.controlsList");
        Iterator it2 = controlsList.iterator();
        while (it2.hasNext()) {
            AdElementParams adElementParamsCreateAdElementParams2 = createAdElementParams((Rendering.Phase.ViewComponent) it2.next(), measurerFactory);
            if (adElementParamsCreateAdElementParams2 != null) {
                customParams.addControlsElementParams(adElementParamsCreateAdElementParams2);
            }
        }
        List eventsList = phase.getEventsList();
        p.f(eventsList, "phase.eventsList");
        Iterator it3 = eventsList.iterator();
        while (it3.hasNext()) {
            EventParams eventParamsCreateEventParams = createEventParams((Rendering.Phase.Event) it3.next());
            if (eventParamsCreateEventParams != null) {
                customParams.addEventParams(eventParamsCreateEventParams);
            }
        }
        List methodsList = phase.getMethodsList();
        p.f(methodsList, "phase.methodsList");
        Iterator it4 = methodsList.iterator();
        while (it4.hasNext()) {
            String name = ((Rendering.Phase.MethodComponent) it4.next()).getName();
            p.f(name, "methodComponent.name");
            customParams.addMethodParams(new MethodParams(name));
        }
        return customParams.build();
    }

    @VisibleForTesting
    public final AppearanceParams createAppearanceParams(Rendering.Phase.ViewComponent.Appearance appearance) {
        if (appearance == null || appearance == Rendering.Phase.ViewComponent.Appearance.getDefaultInstance()) {
            return new AppearanceParams(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
        }
        Background backgroundCreateBackground = createBackground(appearance.getBackground());
        Integer colorSafely = Utils.parseColorSafely(appearance.getBackgroundColor());
        Boolean boolValueOf = Boolean.valueOf(appearance.getVisible());
        Boolean boolValueOf2 = Boolean.valueOf(appearance.getClickable());
        Float fValueOf = Float.valueOf((float) appearance.getOpacity());
        Float fValueOf2 = Float.valueOf((float) appearance.getFontSize());
        FontStyleType fontStyleType = FontStyleType.Companion.get(appearance.getFontStyle());
        Boolean boolValueOf3 = Boolean.valueOf(appearance.getOutlined());
        Float fValueOf3 = Float.valueOf((float) appearance.getStrokeWidth());
        Integer colorSafely2 = Utils.parseColorSafely(appearance.getStrokeColor());
        Integer colorSafely3 = Utils.parseColorSafely(appearance.getFillColor());
        Integer colorSafely4 = Utils.parseColorSafely(appearance.getShadowColor());
        Padding padding = Padding.Companion.parse(appearance.getPadding());
        Float fValueOf4 = Float.valueOf((float) appearance.getCornerRadius());
        Integer numValueOf = Integer.valueOf(appearance.getTextNumberOfLines());
        Float fValueOf5 = Float.valueOf((float) appearance.getTextLineSpacing());
        HorizontalGravity horizontalGravity = HorizontalGravity.Companion.get(appearance.getTextAlignment());
        if (horizontalGravity == null) {
            horizontalGravity = HorizontalGravity.Center;
        }
        return new AppearanceParams(backgroundCreateBackground, colorSafely, boolValueOf, boolValueOf2, fValueOf, fValueOf2, fontStyleType, boolValueOf3, fValueOf3, colorSafely2, colorSafely3, colorSafely4, padding, fValueOf4, numValueOf, fValueOf5, horizontalGravity);
    }

    @VisibleForTesting
    public final ElementLayoutParams createElementLayoutParams(Rendering.Phase.ViewComponent.Layout layout) {
        ElementLayoutParams.Builder builder = new ElementLayoutParams.Builder();
        if (layout == null) {
            return builder.build();
        }
        List<Rendering.Phase.ViewComponent.Layout.Constraint> constraintsList = layout.getConstraintsList();
        p.f(constraintsList, "layout.constraintsList");
        for (Rendering.Phase.ViewComponent.Layout.Constraint constraint : constraintsList) {
            Rendering.Phase.ViewComponent.Layout.Constraint.Anchor sourceAnchor = constraint.getSourceAnchor();
            Rendering.Phase.ViewComponent.Layout.Constraint.Anchor targetAnchor = constraint.getTargetAnchor();
            String target = constraint.getTarget();
            p.f(target, "constraint.target");
            float value = (float) constraint.getValue();
            switch (sourceAnchor == null ? -1 : WhenMappings.$EnumSwitchMapping$0[sourceAnchor.ordinal()]) {
                case 1:
                    builder.setWidth(value);
                    builder.setWidthPercent((float) constraint.getMultiplier());
                    break;
                case 2:
                    builder.setHeight(value);
                    builder.setHeightPercent((float) constraint.getMultiplier());
                    break;
                case 3:
                    SideType sideType = AdaptiveRenderingParamsKt.toSideType(targetAnchor);
                    if (sideType != null) {
                        builder.setLeftSideBindParams(new SideBindParams(sideType, target));
                    }
                    builder.setMarginLeft(value);
                    break;
                case 4:
                    SideType sideType2 = AdaptiveRenderingParamsKt.toSideType(targetAnchor);
                    if (sideType2 != null) {
                        builder.setTopSideBindParams(new SideBindParams(sideType2, target));
                    }
                    builder.setMarginTop(value);
                    break;
                case 5:
                    SideType sideType3 = AdaptiveRenderingParamsKt.toSideType(targetAnchor);
                    if (sideType3 != null) {
                        builder.setRightSideBindParams(new SideBindParams(sideType3, target));
                    }
                    builder.setMarginRight(value);
                    break;
                case 6:
                    SideType sideType4 = AdaptiveRenderingParamsKt.toSideType(targetAnchor);
                    if (sideType4 != null) {
                        builder.setBottomSideBindParams(new SideBindParams(sideType4, target));
                    }
                    builder.setMarginBottom(value);
                    break;
                case 7:
                    builder.setTranslationX(value);
                    break;
                case 8:
                    builder.setTranslationY(value);
                    break;
                default:
                    Logger.e(new d(sourceAnchor));
                    break;
            }
        }
        return builder.build();
    }

    @VisibleForTesting
    public final List<MeasurerParams> createMeasurerParamsList(List<Rendering.Phase.ViewComponent.Measurer> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(t.r(list, 10));
        for (Rendering.Phase.ViewComponent.Measurer measurer : list) {
            String name = measurer.getName();
            p.f(name, "it.name");
            arrayList.add(new MeasurerParams(name, measurer.getParametersMap()));
        }
        return arrayList;
    }

    public final AdParams getAdParams() {
        return this.adParams;
    }

    public boolean isValid(UnifiedAdCallback unifiedAdCallback) {
        p.g(unifiedAdCallback, "callback");
        if (this.adParams != null) {
            return true;
        }
        unifiedAdCallback.onAdLoadFailed(BMError.notFound("rendering_configuration"));
        return false;
    }

    private final BrokenCreativeDetectorParams createBrokenCreativeDetectorParams(List<RenderingFeature> list) {
        Object next;
        RenderingFeature.BrokenCreativeDetector.Configuration configuration;
        BrokenCreativeAlgorithmParams brokenCreativeAlgorithmParams;
        RenderingFeature.BrokenCreativeDetector brokenCreativeDetector;
        boolean z;
        if (list.isEmpty()) {
            return null;
        }
        Iterator<T> it = list.iterator();
        do {
            if (it.hasNext()) {
                next = it.next();
                RenderingFeature renderingFeature = (RenderingFeature) next;
                if (renderingFeature.hasBrokenCreativeDetector() && renderingFeature.getBrokenCreativeDetector().hasConfiguration()) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                next = null;
                break;
            }
        } while (!z);
        RenderingFeature renderingFeature2 = (RenderingFeature) next;
        if (renderingFeature2 != null && (brokenCreativeDetector = renderingFeature2.getBrokenCreativeDetector()) != null) {
            configuration = brokenCreativeDetector.getConfiguration();
        } else {
            configuration = null;
        }
        if (configuration == null) {
            return null;
        }
        List<RenderingFeature.BrokenCreativeDetector.Algorithm> algorithmsList = configuration.getAlgorithmsList();
        p.f(algorithmsList, "brokenCreativeDetectorConfiguration.algorithmsList");
        ArrayList arrayList = new ArrayList();
        for (RenderingFeature.BrokenCreativeDetector.Algorithm algorithm : algorithmsList) {
            BrokenCreativeAlgorithmType brokenCreativeAlgorithmType = BrokenCreativeAlgorithmType.Companion.get(algorithm.getName());
            if (brokenCreativeAlgorithmType == null) {
                brokenCreativeAlgorithmParams = null;
            } else {
                brokenCreativeAlgorithmParams = new BrokenCreativeAlgorithmParams(brokenCreativeAlgorithmType, (float) algorithm.getThreshold(), (float) algorithm.getWeight());
            }
            if (brokenCreativeAlgorithmParams != null) {
                arrayList.add(brokenCreativeAlgorithmParams);
            }
        }
        if (arrayList.isEmpty()) {
            Logger.e(new k());
            return null;
        }
        if (arrayList.size() != algorithmsList.size()) {
            Logger.e(new l());
        }
        long timeout = (long) configuration.getTimeout();
        double downscaleFactor = configuration.getDownscaleFactor();
        boolean errorOnly = configuration.getErrorOnly();
        boolean allowDuplicate = configuration.getAllowDuplicate();
        StopDetectorAfter stopDetectorAfter = StopDetectorAfter.Companion.get(configuration.getStopAfter());
        if (stopDetectorAfter == null) {
            stopDetectorAfter = StopDetectorAfter.AnyCreative;
        }
        return new BrokenCreativeDetectorParams(timeout, downscaleFactor, errorOnly, allowDuplicate, stopDetectorAfter, configuration.getWeightThreshold(), arrayList);
    }
}
