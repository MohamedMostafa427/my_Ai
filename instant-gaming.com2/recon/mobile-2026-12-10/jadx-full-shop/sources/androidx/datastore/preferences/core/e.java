package androidx.datastore.preferences.core;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.t;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.k;
import kotlin.jvm.internal.j;
import z7.m;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f3063a = new e();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3064a;

        static {
            int[] iArr = new int[PreferencesProto$Value.ValueCase.values().length];
            try {
                iArr[PreferencesProto$Value.ValueCase.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.INTEGER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.STRING_SET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.BYTES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.VALUE_NOT_SET.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f3064a = iArr;
        }
    }

    private e() {
    }

    private final void a(String str, PreferencesProto$Value preferencesProto$Value, MutablePreferences mutablePreferences) throws CorruptionException {
        PreferencesProto$Value.ValueCase valueCaseC0 = preferencesProto$Value.c0();
        switch (valueCaseC0 == null ? -1 : a.f3064a[valueCaseC0.ordinal()]) {
            case -1:
                throw new CorruptionException("Value case is null.", null, 2, null);
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                mutablePreferences.j(f.a(str), Boolean.valueOf(preferencesProto$Value.T()));
                return;
            case 2:
                mutablePreferences.j(f.d(str), Float.valueOf(preferencesProto$Value.X()));
                return;
            case 3:
                mutablePreferences.j(f.c(str), Double.valueOf(preferencesProto$Value.W()));
                return;
            case 4:
                mutablePreferences.j(f.e(str), Integer.valueOf(preferencesProto$Value.Y()));
                return;
            case 5:
                mutablePreferences.j(f.f(str), Long.valueOf(preferencesProto$Value.Z()));
                return;
            case 6:
                c.a aVarG = f.g(str);
                String strA0 = preferencesProto$Value.a0();
                j.e(strA0, "value.string");
                mutablePreferences.j(aVarG, strA0);
                return;
            case 7:
                c.a aVarH = f.h(str);
                List listP = preferencesProto$Value.b0().P();
                j.e(listP, "value.stringSet.stringsList");
                mutablePreferences.j(aVarH, k.o0(listP));
                return;
            case 8:
                c.a aVarB = f.b(str);
                byte[] bArrT = preferencesProto$Value.U().t();
                j.e(bArrT, "value.bytes.toByteArray()");
                mutablePreferences.j(aVarB, bArrT);
                return;
            case 9:
                throw new CorruptionException("Value not set.", null, 2, null);
        }
    }

    private final PreferencesProto$Value c(Object obj) {
        if (obj instanceof Boolean) {
            GeneratedMessageLite generatedMessageLiteH = PreferencesProto$Value.d0().p(((Boolean) obj).booleanValue()).h();
            j.e(generatedMessageLiteH, "newBuilder().setBoolean(value).build()");
            return (PreferencesProto$Value) generatedMessageLiteH;
        }
        if (obj instanceof Float) {
            GeneratedMessageLite generatedMessageLiteH2 = PreferencesProto$Value.d0().s(((Number) obj).floatValue()).h();
            j.e(generatedMessageLiteH2, "newBuilder().setFloat(value).build()");
            return (PreferencesProto$Value) generatedMessageLiteH2;
        }
        if (obj instanceof Double) {
            GeneratedMessageLite generatedMessageLiteH3 = PreferencesProto$Value.d0().r(((Number) obj).doubleValue()).h();
            j.e(generatedMessageLiteH3, "newBuilder().setDouble(value).build()");
            return (PreferencesProto$Value) generatedMessageLiteH3;
        }
        if (obj instanceof Integer) {
            GeneratedMessageLite generatedMessageLiteH4 = PreferencesProto$Value.d0().t(((Number) obj).intValue()).h();
            j.e(generatedMessageLiteH4, "newBuilder().setInteger(value).build()");
            return (PreferencesProto$Value) generatedMessageLiteH4;
        }
        if (obj instanceof Long) {
            GeneratedMessageLite generatedMessageLiteH5 = PreferencesProto$Value.d0().u(((Number) obj).longValue()).h();
            j.e(generatedMessageLiteH5, "newBuilder().setLong(value).build()");
            return (PreferencesProto$Value) generatedMessageLiteH5;
        }
        if (obj instanceof String) {
            GeneratedMessageLite generatedMessageLiteH6 = PreferencesProto$Value.d0().v((String) obj).h();
            j.e(generatedMessageLiteH6, "newBuilder().setString(value).build()");
            return (PreferencesProto$Value) generatedMessageLiteH6;
        }
        if (obj instanceof Set) {
            PreferencesProto$Value.a aVarD0 = PreferencesProto$Value.d0();
            androidx.datastore.preferences.e.a aVarQ = androidx.datastore.preferences.e.Q();
            j.d(obj, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
            GeneratedMessageLite generatedMessageLiteH7 = aVarD0.w(aVarQ.p((Set) obj)).h();
            j.e(generatedMessageLiteH7, "newBuilder()\n           …                 .build()");
            return (PreferencesProto$Value) generatedMessageLiteH7;
        }
        if (obj instanceof byte[]) {
            GeneratedMessageLite generatedMessageLiteH8 = PreferencesProto$Value.d0().q(ByteString.h((byte[]) obj)).h();
            j.e(generatedMessageLiteH8, "newBuilder().setBytes(By….copyFrom(value)).build()");
            return (PreferencesProto$Value) generatedMessageLiteH8;
        }
        throw new IllegalStateException("PreferencesSerializer does not support type: " + obj.getClass().getName());
    }

    @Override // androidx.datastore.core.t
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c getDefaultValue() {
        return d.a();
    }

    @Override // androidx.datastore.core.t
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Object writeTo(c cVar, OutputStream outputStream, e8.c cVar2) {
        Map mapA = cVar.a();
        androidx.datastore.preferences.d.a aVarQ = androidx.datastore.preferences.d.Q();
        for (Map.Entry entry : mapA.entrySet()) {
            aVarQ.p(((c.a) entry.getKey()).a(), c(entry.getValue()));
        }
        ((androidx.datastore.preferences.d) aVarQ.h()).e(outputStream);
        return m.f18844a;
    }

    @Override // androidx.datastore.core.t
    public Object readFrom(InputStream inputStream, e8.c cVar) throws CorruptionException {
        androidx.datastore.preferences.d dVarA = androidx.datastore.preferences.b.f3054a.a(inputStream);
        MutablePreferences mutablePreferencesB = d.b(new c.b[0]);
        Map mapN = dVarA.N();
        j.e(mapN, "preferencesProto.preferencesMap");
        for (Map.Entry entry : mapN.entrySet()) {
            String name = (String) entry.getKey();
            PreferencesProto$Value value = (PreferencesProto$Value) entry.getValue();
            e eVar = f3063a;
            j.e(name, "name");
            j.e(value, "value");
            eVar.a(name, value, mutablePreferencesB);
        }
        return mutablePreferencesB.e();
    }
}
