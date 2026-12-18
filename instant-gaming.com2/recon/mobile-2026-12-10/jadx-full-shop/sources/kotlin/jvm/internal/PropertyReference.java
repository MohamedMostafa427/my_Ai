package kotlin.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PropertyReference extends CallableReference implements s8.f {
    private final boolean syntheticJavaProperty;

    public PropertyReference(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, (i10 & 1) == 1);
        this.syntheticJavaProperty = (i10 & 2) == 2;
    }

    @Override // kotlin.jvm.internal.CallableReference
    public s8.b compute() {
        return this.syntheticJavaProperty ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof PropertyReference) {
            PropertyReference propertyReference = (PropertyReference) obj;
            return getOwner().equals(propertyReference.getOwner()) && getName().equals(propertyReference.getName()) && getSignature().equals(propertyReference.getSignature()) && j.a(getBoundReceiver(), propertyReference.getBoundReceiver());
        }
        if (obj instanceof s8.f) {
            return obj.equals(compute());
        }
        return false;
    }

    public int hashCode() {
        return (((getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // s8.f
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // s8.f
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    public String toString() {
        s8.b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.CallableReference
    public s8.f getReflected() {
        if (this.syntheticJavaProperty) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        return (s8.f) super.getReflected();
    }
}
