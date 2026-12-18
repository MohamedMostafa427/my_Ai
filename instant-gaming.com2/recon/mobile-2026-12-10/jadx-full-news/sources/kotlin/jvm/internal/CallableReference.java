package kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.reflect.KVisibility;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CallableReference implements s8.b, Serializable {
    public static final Object NO_RECEIVER = NoReceiver.f15001a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient s8.b reflected;
    private final String signature;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class NoReceiver implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final NoReceiver f15001a = new NoReceiver();

        private NoReceiver() {
        }

        private Object readResolve() {
            return f15001a;
        }
    }

    protected CallableReference(Object obj, Class cls, String str, String str2, boolean z10) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z10;
    }

    @Override // s8.b
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // s8.b
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public s8.b compute() {
        s8.b bVar = this.reflected;
        if (bVar != null) {
            return bVar;
        }
        s8.b bVarComputeReflected = computeReflected();
        this.reflected = bVarComputeReflected;
        return bVarComputeReflected;
    }

    protected abstract s8.b computeReflected();

    @Override // s8.a
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public s8.d getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? m.c(cls) : m.b(cls);
    }

    @Override // s8.b
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    protected s8.b getReflected() {
        s8.b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute;
        }
        throw new KotlinReflectionNotSupportedError();
    }

    @Override // s8.b
    public s8.j getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // s8.b
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // s8.b
    public KVisibility getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // s8.b
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // s8.b
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // s8.b
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // s8.b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }
}
