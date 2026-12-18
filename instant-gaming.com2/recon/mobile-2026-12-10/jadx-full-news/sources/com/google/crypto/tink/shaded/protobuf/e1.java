package com.google.crypto.tink.shaded.protobuf;

import com.google.firebase.perf.util.Constants;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f11715a = D();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f11716b = com.google.crypto.tink.shaded.protobuf.d.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f11717c = o(Long.TYPE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f11718d = o(Integer.TYPE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final e f11719e = B();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f11720f = T();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f11721g = S();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final long f11722h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f11723i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f11724j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f11725k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f11726l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f11727m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f11728n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f11729o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f11730p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final long f11731q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f11732r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final long f11733s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f11734t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f11735u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f11736v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final boolean f11737w;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    class a implements PrivilegedExceptionAction {
        a() {
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unsafe run() throws IllegalAccessException {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class b extends e {
        b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public boolean c(Object obj, long j10) {
            return e1.f11737w ? e1.s(obj, j10) : e1.t(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public byte d(Object obj, long j10) {
            return e1.f11737w ? e1.v(obj, j10) : e1.w(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public double e(Object obj, long j10) {
            return Double.longBitsToDouble(h(obj, j10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public float f(Object obj, long j10) {
            return Float.intBitsToFloat(g(obj, j10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public void k(Object obj, long j10, boolean z10) {
            if (e1.f11737w) {
                e1.I(obj, j10, z10);
            } else {
                e1.J(obj, j10, z10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public void l(Object obj, long j10, byte b10) {
            if (e1.f11737w) {
                e1.L(obj, j10, b10);
            } else {
                e1.M(obj, j10, b10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public void m(Object obj, long j10, double d10) {
            p(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public void n(Object obj, long j10, float f10) {
            o(obj, j10, Float.floatToIntBits(f10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public boolean s() {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class c extends e {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public boolean c(Object obj, long j10) {
            return e1.f11737w ? e1.s(obj, j10) : e1.t(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public byte d(Object obj, long j10) {
            return e1.f11737w ? e1.v(obj, j10) : e1.w(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public double e(Object obj, long j10) {
            return Double.longBitsToDouble(h(obj, j10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public float f(Object obj, long j10) {
            return Float.intBitsToFloat(g(obj, j10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public void k(Object obj, long j10, boolean z10) {
            if (e1.f11737w) {
                e1.I(obj, j10, z10);
            } else {
                e1.J(obj, j10, z10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public void l(Object obj, long j10, byte b10) {
            if (e1.f11737w) {
                e1.L(obj, j10, b10);
            } else {
                e1.M(obj, j10, b10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public void m(Object obj, long j10, double d10) {
            p(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public void n(Object obj, long j10, float f10) {
            o(obj, j10, Float.floatToIntBits(f10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public boolean s() {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static final class d extends e {
        d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public boolean c(Object obj, long j10) {
            return this.f11738a.getBoolean(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public byte d(Object obj, long j10) {
            return this.f11738a.getByte(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public double e(Object obj, long j10) {
            return this.f11738a.getDouble(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public float f(Object obj, long j10) {
            return this.f11738a.getFloat(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public void k(Object obj, long j10, boolean z10) {
            this.f11738a.putBoolean(obj, j10, z10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public void l(Object obj, long j10, byte b10) {
            this.f11738a.putByte(obj, j10, b10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public void m(Object obj, long j10, double d10) {
            this.f11738a.putDouble(obj, j10, d10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public void n(Object obj, long j10, float f10) {
            this.f11738a.putFloat(obj, j10, f10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public boolean r() {
            if (!super.r()) {
                return false;
            }
            try {
                Class<?> cls = this.f11738a.getClass();
                Class cls2 = Long.TYPE;
                cls.getMethod("getByte", Object.class, cls2);
                cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                cls.getMethod("getBoolean", Object.class, cls2);
                cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                cls.getMethod("getFloat", Object.class, cls2);
                cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                cls.getMethod("getDouble", Object.class, cls2);
                cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                return true;
            } catch (Throwable th) {
                e1.G(th);
                return false;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e1.e
        public boolean s() {
            if (!super.s()) {
                return false;
            }
            try {
                Class<?> cls = this.f11738a.getClass();
                Class cls2 = Long.TYPE;
                cls.getMethod("getByte", cls2);
                cls.getMethod("putByte", cls2, Byte.TYPE);
                cls.getMethod("getInt", cls2);
                cls.getMethod("putInt", cls2, Integer.TYPE);
                cls.getMethod("getLong", cls2);
                cls.getMethod("putLong", cls2, cls2);
                cls.getMethod("copyMemory", cls2, cls2, cls2);
                cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                return true;
            } catch (Throwable th) {
                e1.G(th);
                return false;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Unsafe f11738a;

        e(Unsafe unsafe) {
            this.f11738a = unsafe;
        }

        public final int a(Class cls) {
            return this.f11738a.arrayBaseOffset(cls);
        }

        public final int b(Class cls) {
            return this.f11738a.arrayIndexScale(cls);
        }

        public abstract boolean c(Object obj, long j10);

        public abstract byte d(Object obj, long j10);

        public abstract double e(Object obj, long j10);

        public abstract float f(Object obj, long j10);

        public final int g(Object obj, long j10) {
            return this.f11738a.getInt(obj, j10);
        }

        public final long h(Object obj, long j10) {
            return this.f11738a.getLong(obj, j10);
        }

        public final Object i(Object obj, long j10) {
            return this.f11738a.getObject(obj, j10);
        }

        public final long j(Field field) {
            return this.f11738a.objectFieldOffset(field);
        }

        public abstract void k(Object obj, long j10, boolean z10);

        public abstract void l(Object obj, long j10, byte b10);

        public abstract void m(Object obj, long j10, double d10);

        public abstract void n(Object obj, long j10, float f10);

        public final void o(Object obj, long j10, int i10) {
            this.f11738a.putInt(obj, j10, i10);
        }

        public final void p(Object obj, long j10, long j11) {
            this.f11738a.putLong(obj, j10, j11);
        }

        public final void q(Object obj, long j10, Object obj2) {
            this.f11738a.putObject(obj, j10, obj2);
        }

        public boolean r() {
            Unsafe unsafe = this.f11738a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getInt", Object.class, cls2);
                cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
                cls.getMethod("getLong", Object.class, cls2);
                cls.getMethod("putLong", Object.class, cls2, cls2);
                cls.getMethod("getObject", Object.class, cls2);
                cls.getMethod("putObject", Object.class, cls2, Object.class);
                return true;
            } catch (Throwable th) {
                e1.G(th);
                return false;
            }
        }

        public boolean s() {
            Unsafe unsafe = this.f11738a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return e1.n() != null;
            } catch (Throwable th) {
                e1.G(th);
                return false;
            }
        }
    }

    static {
        long jL = l(byte[].class);
        f11722h = jL;
        f11723i = l(boolean[].class);
        f11724j = m(boolean[].class);
        f11725k = l(int[].class);
        f11726l = m(int[].class);
        f11727m = l(long[].class);
        f11728n = m(long[].class);
        f11729o = l(float[].class);
        f11730p = m(float[].class);
        f11731q = l(double[].class);
        f11732r = m(double[].class);
        f11733s = l(Object[].class);
        f11734t = m(Object[].class);
        f11735u = q(n());
        f11736v = (int) (jL & 7);
        f11737w = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    static long A(Object obj, long j10) {
        return f11719e.h(obj, j10);
    }

    private static e B() {
        Unsafe unsafe = f11715a;
        if (unsafe == null) {
            return null;
        }
        if (!com.google.crypto.tink.shaded.protobuf.d.c()) {
            return new d(unsafe);
        }
        if (f11717c) {
            return new c(unsafe);
        }
        if (f11718d) {
            return new b(unsafe);
        }
        return null;
    }

    static Object C(Object obj, long j10) {
        return f11719e.i(obj, j10);
    }

    static Unsafe D() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean E() {
        return f11721g;
    }

    static boolean F() {
        return f11720f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void G(Throwable th) {
        Logger.getLogger(e1.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    static void H(Object obj, long j10, boolean z10) {
        f11719e.k(obj, j10, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void I(Object obj, long j10, boolean z10) {
        L(obj, j10, z10 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void J(Object obj, long j10, boolean z10) {
        M(obj, j10, z10 ? (byte) 1 : (byte) 0);
    }

    static void K(byte[] bArr, long j10, byte b10) {
        f11719e.l(bArr, f11722h + j10, b10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void L(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int iZ = z(obj, j11);
        int i10 = ((~((int) j10)) & 3) << 3;
        P(obj, j11, ((255 & b10) << i10) | (iZ & (~(Constants.MAX_HOST_LENGTH << i10))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void M(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        P(obj, j11, ((255 & b10) << i10) | (z(obj, j11) & (~(Constants.MAX_HOST_LENGTH << i10))));
    }

    static void N(Object obj, long j10, double d10) {
        f11719e.m(obj, j10, d10);
    }

    static void O(Object obj, long j10, float f10) {
        f11719e.n(obj, j10, f10);
    }

    static void P(Object obj, long j10, int i10) {
        f11719e.o(obj, j10, i10);
    }

    static void Q(Object obj, long j10, long j11) {
        f11719e.p(obj, j10, j11);
    }

    static void R(Object obj, long j10, Object obj2) {
        f11719e.q(obj, j10, obj2);
    }

    private static boolean S() {
        e eVar = f11719e;
        if (eVar == null) {
            return false;
        }
        return eVar.r();
    }

    private static boolean T() {
        e eVar = f11719e;
        if (eVar == null) {
            return false;
        }
        return eVar.s();
    }

    static Object k(Class cls) {
        try {
            return f11715a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    private static int l(Class cls) {
        if (f11721g) {
            return f11719e.a(cls);
        }
        return -1;
    }

    private static int m(Class cls) {
        if (f11721g) {
            return f11719e.b(cls);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Field n() {
        Field fieldP;
        if (com.google.crypto.tink.shaded.protobuf.d.c() && (fieldP = p(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldP;
        }
        Field fieldP2 = p(Buffer.class, "address");
        if (fieldP2 == null || fieldP2.getType() != Long.TYPE) {
            return null;
        }
        return fieldP2;
    }

    static boolean o(Class cls) {
        if (!com.google.crypto.tink.shaded.protobuf.d.c()) {
            return false;
        }
        try {
            Class cls2 = f11716b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static Field p(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static long q(Field field) {
        e eVar;
        if (field == null || (eVar = f11719e) == null) {
            return -1L;
        }
        return eVar.j(field);
    }

    static boolean r(Object obj, long j10) {
        return f11719e.c(obj, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean s(Object obj, long j10) {
        return v(obj, j10) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean t(Object obj, long j10) {
        return w(obj, j10) != 0;
    }

    static byte u(byte[] bArr, long j10) {
        return f11719e.d(bArr, f11722h + j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte v(Object obj, long j10) {
        return (byte) ((z(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & Constants.MAX_HOST_LENGTH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte w(Object obj, long j10) {
        return (byte) ((z(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & Constants.MAX_HOST_LENGTH);
    }

    static double x(Object obj, long j10) {
        return f11719e.e(obj, j10);
    }

    static float y(Object obj, long j10) {
        return f11719e.f(obj, j10);
    }

    static int z(Object obj, long j10) {
        return f11719e.g(obj, j10);
    }
}
