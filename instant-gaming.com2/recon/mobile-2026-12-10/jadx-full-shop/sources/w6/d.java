package w6;

import com.google.crypto.tink.KeyTemplate;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.h0;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f17951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f17952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class f17953c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f17954a;

        /* JADX INFO: renamed from: w6.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class C0266a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Object f17955a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public KeyTemplate.OutputPrefixType f17956b;

            public C0266a(Object obj, KeyTemplate.OutputPrefixType outputPrefixType) {
                this.f17955a = obj;
                this.f17956b = outputPrefixType;
            }
        }

        public a(Class cls) {
            this.f17954a = cls;
        }

        public abstract h0 a(h0 h0Var);

        public final Class b() {
            return this.f17954a;
        }

        public Map c() {
            return Collections.EMPTY_MAP;
        }

        public abstract h0 d(ByteString byteString);

        public abstract void e(h0 h0Var);
    }

    protected d(Class cls, m... mVarArr) {
        this.f17951a = cls;
        HashMap map = new HashMap();
        for (m mVar : mVarArr) {
            if (map.containsKey(mVar.b())) {
                throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + mVar.b().getCanonicalName());
            }
            map.put(mVar.b(), mVar);
        }
        if (mVarArr.length > 0) {
            this.f17953c = mVarArr[0].b();
        } else {
            this.f17953c = Void.class;
        }
        this.f17952b = Collections.unmodifiableMap(map);
    }

    public TinkFipsUtil.AlgorithmFipsCompatibility a() {
        return TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
    }

    public final Class b() {
        return this.f17953c;
    }

    public final Class c() {
        return this.f17951a;
    }

    public abstract String d();

    public final Object e(h0 h0Var, Class cls) {
        m mVar = (m) this.f17952b.get(cls);
        if (mVar != null) {
            return mVar.a(h0Var);
        }
        throw new IllegalArgumentException("Requested primitive class " + cls.getCanonicalName() + " not supported.");
    }

    public abstract a f();

    public abstract KeyData.KeyMaterialType g();

    public abstract h0 h(ByteString byteString);

    public final Set i() {
        return this.f17952b.keySet();
    }

    public abstract void j(h0 h0Var);
}
