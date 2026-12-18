package com.google.android.datatransport.cct;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import x4.g;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f8903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f8904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f8905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Set f8906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f8907g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f8908h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8910b;

    static {
        String strA = e.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f8903c = strA;
        String strA2 = e.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        f8904d = strA2;
        String strA3 = e.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f8905e = strA3;
        f8906f = Collections.unmodifiableSet(new HashSet(Arrays.asList(v4.c.b("proto"), v4.c.b("json"))));
        f8907g = new a(strA, null);
        f8908h = new a(strA2, strA3);
    }

    public a(String str, String str2) {
        this.f8909a = str;
        this.f8910b = str2;
    }

    public static a c(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new a(str2, str3);
    }

    @Override // x4.g
    public Set a() {
        return f8906f;
    }

    public byte[] b() {
        String str = this.f8910b;
        if (str == null && this.f8909a == null) {
            return null;
        }
        String str2 = this.f8909a;
        if (str == null) {
            str = "";
        }
        return String.format("%s%s%s%s", "1$", str2, "\\", str).getBytes(Charset.forName("UTF-8"));
    }

    public String d() {
        return this.f8910b;
    }

    public String e() {
        return this.f8909a;
    }

    @Override // x4.f
    public byte[] getExtras() {
        return b();
    }

    @Override // x4.f
    public String getName() {
        return "cct";
    }
}
