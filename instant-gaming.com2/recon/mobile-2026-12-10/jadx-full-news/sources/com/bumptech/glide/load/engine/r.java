package com.bumptech.glide.load.engine;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class r implements u2.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final p3.h f6937j = new p3.h(50);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x2.b f6938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u2.b f6939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final u2.b f6940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f6941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f6942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Class f6943g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final u2.d f6944h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final u2.g f6945i;

    r(x2.b bVar, u2.b bVar2, u2.b bVar3, int i10, int i11, u2.g gVar, Class cls, u2.d dVar) {
        this.f6938b = bVar;
        this.f6939c = bVar2;
        this.f6940d = bVar3;
        this.f6941e = i10;
        this.f6942f = i11;
        this.f6945i = gVar;
        this.f6943g = cls;
        this.f6944h = dVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private byte[] c() {
        p3.h hVar = f6937j;
        byte[] bArr = (byte[]) hVar.g(this.f6943g);
        if (bArr != null) {
            return bArr;
        }
        byte[] bytes = this.f6943g.getName().getBytes(u2.b.f17591a);
        hVar.k(this.f6943g, bytes);
        return bytes;
    }

    @Override // u2.b
    public void a(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f6938b.c(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f6941e).putInt(this.f6942f).array();
        this.f6940d.a(messageDigest);
        this.f6939c.a(messageDigest);
        messageDigest.update(bArr);
        u2.g gVar = this.f6945i;
        if (gVar != null) {
            gVar.a(messageDigest);
        }
        this.f6944h.a(messageDigest);
        messageDigest.update(c());
        this.f6938b.put(bArr);
    }

    @Override // u2.b
    public boolean equals(Object obj) {
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.f6942f == rVar.f6942f && this.f6941e == rVar.f6941e && p3.l.e(this.f6945i, rVar.f6945i) && this.f6943g.equals(rVar.f6943g) && this.f6939c.equals(rVar.f6939c) && this.f6940d.equals(rVar.f6940d) && this.f6944h.equals(rVar.f6944h)) {
                return true;
            }
        }
        return false;
    }

    @Override // u2.b
    public int hashCode() {
        int iHashCode = (((((this.f6939c.hashCode() * 31) + this.f6940d.hashCode()) * 31) + this.f6941e) * 31) + this.f6942f;
        u2.g gVar = this.f6945i;
        if (gVar != null) {
            iHashCode = (iHashCode * 31) + gVar.hashCode();
        }
        return (((iHashCode * 31) + this.f6943g.hashCode()) * 31) + this.f6944h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f6939c + ", signature=" + this.f6940d + ", width=" + this.f6941e + ", height=" + this.f6942f + ", decodedResourceClass=" + this.f6943g + ", transformation='" + this.f6945i + "', options=" + this.f6944h + '}';
    }
}
