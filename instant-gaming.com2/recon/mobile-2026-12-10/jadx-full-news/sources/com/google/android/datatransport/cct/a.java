package com.google.android.datatransport.cct;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import x4.g;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f8889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f8890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f8891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Set f8892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f8893g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f8894h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8896b;

    static {
        String strA = e.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f8889c = strA;
        String strA2 = e.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        f8890d = strA2;
        String strA3 = e.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f8891e = strA3;
        f8892f = Collections.unmodifiableSet(new HashSet(Arrays.asList(v4.c.b("proto"), v4.c.b("json"))));
        f8893g = new a(strA, null);
        f8894h = new a(strA2, strA3);
    }

    public a(String str, String str2) {
        this.f8895a = str;
        this.f8896b = str2;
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
        return f8892f;
    }

    public byte[] b() {
        String str = this.f8896b;
        if (str == null && this.f8895a == null) {
            return null;
        }
        String str2 = this.f8895a;
        if (str == null) {
            str = "";
        }
        return String.format("%s%s%s%s", "1$", str2, "\\", str).getBytes(Charset.forName("UTF-8"));
    }

    public String d() {
        return this.f8896b;
    }

    public String e() {
        return this.f8895a;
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
