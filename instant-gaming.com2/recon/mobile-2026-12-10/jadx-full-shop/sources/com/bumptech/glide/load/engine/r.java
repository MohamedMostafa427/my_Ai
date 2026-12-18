package com.bumptech.glide.load.engine;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class r implements u2.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final p3.h f6950j = new p3.h(50);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x2.b f6951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u2.b f6952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final u2.b f6953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f6954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f6955f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Class f6956g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final u2.d f6957h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final u2.g f6958i;

    r(x2.b bVar, u2.b bVar2, u2.b bVar3, int i10, int i11, u2.g gVar, Class cls, u2.d dVar) {
        this.f6951b = bVar;
        this.f6952c = bVar2;
        this.f6953d = bVar3;
        this.f6954e = i10;
        this.f6955f = i11;
        this.f6958i = gVar;
        this.f6956g = cls;
        this.f6957h = dVar;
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
        p3.h hVar = f6950j;
        byte[] bArr = (byte[]) hVar.g(this.f6956g);
        if (bArr != null) {
            return bArr;
        }
        byte[] bytes = this.f6956g.getName().getBytes(u2.b.f17606a);
        hVar.k(this.f6956g, bytes);
        return bytes;
    }

    @Override // u2.b
    public void a(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f6951b.c(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f6954e).putInt(this.f6955f).array();
        this.f6953d.a(messageDigest);
        this.f6952c.a(messageDigest);
        messageDigest.update(bArr);
        u2.g gVar = this.f6958i;
        if (gVar != null) {
            gVar.a(messageDigest);
        }
        this.f6957h.a(messageDigest);
        messageDigest.update(c());
        this.f6951b.put(bArr);
    }

    @Override // u2.b
    public boolean equals(Object obj) {
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.f6955f == rVar.f6955f && this.f6954e == rVar.f6954e && p3.l.e(this.f6958i, rVar.f6958i) && this.f6956g.equals(rVar.f6956g) && this.f6952c.equals(rVar.f6952c) && this.f6953d.equals(rVar.f6953d) && this.f6957h.equals(rVar.f6957h)) {
                return true;
            }
        }
        return false;
    }

    @Override // u2.b
    public int hashCode() {
        int iHashCode = (((((this.f6952c.hashCode() * 31) + this.f6953d.hashCode()) * 31) + this.f6954e) * 31) + this.f6955f;
        u2.g gVar = this.f6958i;
        if (gVar != null) {
            iHashCode = (iHashCode * 31) + gVar.hashCode();
        }
        return (((iHashCode * 31) + this.f6956g.hashCode()) * 31) + this.f6957h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f6952c + ", signature=" + this.f6953d + ", width=" + this.f6954e + ", height=" + this.f6955f + ", decodedResourceClass=" + this.f6956g + ", transformation='" + this.f6958i + "', options=" + this.f6957h + '}';
    }
}
