package com.google.android.datatransport.cct.internal;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import com.google.firebase.remoteconfig.RemoteConfigConstants;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Configurator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Configurator f8983a = new b();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f8984a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f8985b = FieldDescriptor.of(RemoteConfigConstants.RequestFieldKey.SDK_VERSION);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f8986c = FieldDescriptor.of("model");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f8987d = FieldDescriptor.of("hardware");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f8988e = FieldDescriptor.of("device");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f8989f = FieldDescriptor.of("product");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final FieldDescriptor f8990g = FieldDescriptor.of("osBuild");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final FieldDescriptor f8991h = FieldDescriptor.of("manufacturer");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final FieldDescriptor f8992i = FieldDescriptor.of("fingerprint");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final FieldDescriptor f8993j = FieldDescriptor.of("locale");

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final FieldDescriptor f8994k = FieldDescriptor.of("country");

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final FieldDescriptor f8995l = FieldDescriptor.of("mccMnc");

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final FieldDescriptor f8996m = FieldDescriptor.of("applicationBuild");

        private a() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(com.google.android.datatransport.cct.internal.a aVar, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f8985b, aVar.m());
            objectEncoderContext.add(f8986c, aVar.j());
            objectEncoderContext.add(f8987d, aVar.f());
            objectEncoderContext.add(f8988e, aVar.d());
            objectEncoderContext.add(f8989f, aVar.l());
            objectEncoderContext.add(f8990g, aVar.k());
            objectEncoderContext.add(f8991h, aVar.h());
            objectEncoderContext.add(f8992i, aVar.e());
            objectEncoderContext.add(f8993j, aVar.g());
            objectEncoderContext.add(f8994k, aVar.c());
            objectEncoderContext.add(f8995l, aVar.i());
            objectEncoderContext.add(f8996m, aVar.b());
        }
    }

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class C0124b implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0124b f8997a = new C0124b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f8998b = FieldDescriptor.of("logRequest");

        private C0124b() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(m mVar, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f8998b, mVar.c());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class c implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f8999a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f9000b = FieldDescriptor.of("clientType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f9001c = FieldDescriptor.of("androidClientInfo");

        private c() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(ClientInfo clientInfo, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f9000b, clientInfo.c());
            objectEncoderContext.add(f9001c, clientInfo.b());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class d implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f9002a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f9003b = FieldDescriptor.of("privacyContext");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f9004c = FieldDescriptor.of("productIdOrigin");

        private d() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(ComplianceData complianceData, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f9003b, complianceData.b());
            objectEncoderContext.add(f9004c, complianceData.c());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class e implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f9005a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f9006b = FieldDescriptor.of("clearBlob");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f9007c = FieldDescriptor.of("encryptedBlob");

        private e() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(n nVar, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f9006b, nVar.b());
            objectEncoderContext.add(f9007c, nVar.c());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class f implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f9008a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f9009b = FieldDescriptor.of("originAssociatedProductId");

        private f() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(o oVar, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f9009b, oVar.b());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class g implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final g f9010a = new g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f9011b = FieldDescriptor.of("prequest");

        private g() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(p pVar, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f9011b, pVar.b());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class h implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final h f9012a = new h();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f9013b = FieldDescriptor.of("eventTimeMs");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f9014c = FieldDescriptor.of("eventCode");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f9015d = FieldDescriptor.of("complianceData");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f9016e = FieldDescriptor.of("eventUptimeMs");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f9017f = FieldDescriptor.of("sourceExtension");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final FieldDescriptor f9018g = FieldDescriptor.of("sourceExtensionJsonProto3");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final FieldDescriptor f9019h = FieldDescriptor.of("timezoneOffsetSeconds");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final FieldDescriptor f9020i = FieldDescriptor.of("networkConnectionInfo");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final FieldDescriptor f9021j = FieldDescriptor.of("experimentIds");

        private h() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(q qVar, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f9013b, qVar.d());
            objectEncoderContext.add(f9014c, qVar.c());
            objectEncoderContext.add(f9015d, qVar.b());
            objectEncoderContext.add(f9016e, qVar.e());
            objectEncoderContext.add(f9017f, qVar.h());
            objectEncoderContext.add(f9018g, qVar.i());
            objectEncoderContext.add(f9019h, qVar.j());
            objectEncoderContext.add(f9020i, qVar.g());
            objectEncoderContext.add(f9021j, qVar.f());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class i implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final i f9022a = new i();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f9023b = FieldDescriptor.of("requestTimeMs");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f9024c = FieldDescriptor.of("requestUptimeMs");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f9025d = FieldDescriptor.of("clientInfo");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f9026e = FieldDescriptor.of("logSource");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f9027f = FieldDescriptor.of("logSourceName");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final FieldDescriptor f9028g = FieldDescriptor.of("logEvent");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final FieldDescriptor f9029h = FieldDescriptor.of("qosTier");

        private i() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(r rVar, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f9023b, rVar.g());
            objectEncoderContext.add(f9024c, rVar.h());
            objectEncoderContext.add(f9025d, rVar.b());
            objectEncoderContext.add(f9026e, rVar.d());
            objectEncoderContext.add(f9027f, rVar.e());
            objectEncoderContext.add(f9028g, rVar.c());
            objectEncoderContext.add(f9029h, rVar.f());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class j implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j f9030a = new j();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f9031b = FieldDescriptor.of("networkType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f9032c = FieldDescriptor.of("mobileSubtype");

        private j() {
        }

        @Override // com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(NetworkConnectionInfo networkConnectionInfo, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f9031b, networkConnectionInfo.c());
            objectEncoderContext.add(f9032c, networkConnectionInfo.b());
        }
    }

    private b() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig encoderConfig) {
        C0124b c0124b = C0124b.f8997a;
        encoderConfig.registerEncoder(m.class, c0124b);
        encoderConfig.registerEncoder(com.google.android.datatransport.cct.internal.d.class, c0124b);
        i iVar = i.f9022a;
        encoderConfig.registerEncoder(r.class, iVar);
        encoderConfig.registerEncoder(k.class, iVar);
        c cVar = c.f8999a;
        encoderConfig.registerEncoder(ClientInfo.class, cVar);
        encoderConfig.registerEncoder(com.google.android.datatransport.cct.internal.e.class, cVar);
        a aVar = a.f8984a;
        encoderConfig.registerEncoder(com.google.android.datatransport.cct.internal.a.class, aVar);
        encoderConfig.registerEncoder(com.google.android.datatransport.cct.internal.c.class, aVar);
        h hVar = h.f9012a;
        encoderConfig.registerEncoder(q.class, hVar);
        encoderConfig.registerEncoder(com.google.android.datatransport.cct.internal.j.class, hVar);
        d dVar = d.f9002a;
        encoderConfig.registerEncoder(ComplianceData.class, dVar);
        encoderConfig.registerEncoder(com.google.android.datatransport.cct.internal.f.class, dVar);
        g gVar = g.f9010a;
        encoderConfig.registerEncoder(p.class, gVar);
        encoderConfig.registerEncoder(com.google.android.datatransport.cct.internal.i.class, gVar);
        f fVar = f.f9008a;
        encoderConfig.registerEncoder(o.class, fVar);
        encoderConfig.registerEncoder(com.google.android.datatransport.cct.internal.h.class, fVar);
        j jVar = j.f9030a;
        encoderConfig.registerEncoder(NetworkConnectionInfo.class, jVar);
        encoderConfig.registerEncoder(l.class, jVar);
        e eVar = e.f9005a;
        encoderConfig.registerEncoder(n.class, eVar);
        encoderConfig.registerEncoder(com.google.android.datatransport.cct.internal.g.class, eVar);
    }
}
