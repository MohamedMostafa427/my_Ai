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

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f17936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f17937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class f17938c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f17939a;

        /* JADX INFO: renamed from: w6.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class C0265a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Object f17940a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public KeyTemplate.OutputPrefixType f17941b;

            public C0265a(Object obj, KeyTemplate.OutputPrefixType outputPrefixType) {
                this.f17940a = obj;
                this.f17941b = outputPrefixType;
            }
        }

        public a(Class cls) {
            this.f17939a = cls;
        }

        public abstract h0 a(h0 h0Var);

        public final Class b() {
            return this.f17939a;
        }

        public Map c() {
            return Collections.EMPTY_MAP;
        }

        public abstract h0 d(ByteString byteString);

        public abstract void e(h0 h0Var);
    }

    protected d(Class cls, m... mVarArr) {
        this.f17936a = cls;
        HashMap map = new HashMap();
        for (m mVar : mVarArr) {
            if (map.containsKey(mVar.b())) {
                throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + mVar.b().getCanonicalName());
            }
            map.put(mVar.b(), mVar);
        }
        if (mVarArr.length > 0) {
            this.f17938c = mVarArr[0].b();
        } else {
            this.f17938c = Void.class;
        }
        this.f17937b = Collections.unmodifiableMap(map);
    }

    public TinkFipsUtil.AlgorithmFipsCompatibility a() {
        return TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
    }

    public final Class b() {
        return this.f17938c;
    }

    public final Class c() {
        return this.f17936a;
    }

    public abstract String d();

    public final Object e(h0 h0Var, Class cls) {
        m mVar = (m) this.f17937b.get(cls);
        if (mVar != null) {
            return mVar.a(h0Var);
        }
        throw new IllegalArgumentException("Requested primitive class " + cls.getCanonicalName() + " not supported.");
    }

    public abstract a f();

    public abstract KeyData.KeyMaterialType g();

    public abstract h0 h(ByteString byteString);

    public final Set i() {
        return this.f17937b.keySet();
    }

    public abstract void j(h0 h0Var);
}
