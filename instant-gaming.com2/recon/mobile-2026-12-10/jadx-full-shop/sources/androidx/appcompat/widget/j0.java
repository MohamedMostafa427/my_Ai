package androidx.appcompat.widget;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cursoradapter.widget.ResourceCursorAdapter;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
class j0 extends ResourceCursorAdapter implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SearchView f1209a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SearchableInfo f1210c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f1211e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final WeakHashMap f1212h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f1213i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f1214j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1215k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ColorStateList f1216l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f1217m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f1218n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f1219o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f1220p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1221q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f1222r;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f1223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TextView f1224b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ImageView f1225c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ImageView f1226d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ImageView f1227e;

        public a(View view) {
            this.f1223a = (TextView) view.findViewById(R.id.text1);
            this.f1224b = (TextView) view.findViewById(R.id.text2);
            this.f1225c = (ImageView) view.findViewById(R.id.icon1);
            this.f1226d = (ImageView) view.findViewById(R.id.icon2);
            this.f1227e = (ImageView) view.findViewById(j.f.f13922s);
        }
    }

    public j0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), (Cursor) null, true);
        this.f1214j = false;
        this.f1215k = 1;
        this.f1217m = -1;
        this.f1218n = -1;
        this.f1219o = -1;
        this.f1220p = -1;
        this.f1221q = -1;
        this.f1222r = -1;
        this.f1209a = searchView;
        this.f1210c = searchableInfo;
        this.f1213i = searchView.getSuggestionCommitIconResId();
        this.f1211e = context;
        this.f1212h = weakHashMap;
    }

    private Drawable a(String str) {
        Drawable.ConstantState constantState = (Drawable.ConstantState) this.f1212h.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    private CharSequence b(CharSequence charSequence) {
        if (this.f1216l == null) {
            TypedValue typedValue = new TypedValue();
            this.f1211e.getTheme().resolveAttribute(j.a.P, typedValue, true);
            this.f1216l = this.f1211e.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f1216l, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    private Drawable c(ComponentName componentName) {
        PackageManager packageManager = this.f1211e.getPackageManager();
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, 128);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable != null) {
                return drawable;
            }
            componentName.flattenToShortString();
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.toString();
            return null;
        }
    }

    private Drawable d(ComponentName componentName) {
        String strFlattenToShortString = componentName.flattenToShortString();
        if (!this.f1212h.containsKey(strFlattenToShortString)) {
            Drawable drawableC = c(componentName);
            this.f1212h.put(strFlattenToShortString, drawableC != null ? drawableC.getConstantState() : null);
            return drawableC;
        }
        Drawable.ConstantState constantState = (Drawable.ConstantState) this.f1212h.get(strFlattenToShortString);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable(this.f1211e.getResources());
    }

    public static String e(Cursor cursor, String str) {
        return m(cursor, cursor.getColumnIndex(str));
    }

    private Drawable f() {
        Drawable drawableD = d(this.f1210c.getSearchActivity());
        return drawableD != null ? drawableD : this.f1211e.getPackageManager().getDefaultActivityIcon();
    }

    private Drawable g(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return h(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            InputStream inputStreamOpenInputStream = this.f1211e.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                throw new FileNotFoundException("Failed to open " + uri);
            }
            try {
                Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                try {
                    inputStreamOpenInputStream.close();
                    return drawableCreateFromStream;
                } catch (IOException unused2) {
                    uri.toString();
                    return drawableCreateFromStream;
                }
            } catch (Throwable th) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException unused3) {
                    uri.toString();
                }
                throw th;
            }
        } catch (FileNotFoundException e10) {
            Objects.toString(uri);
            e10.getMessage();
            return null;
        }
        Objects.toString(uri);
        e10.getMessage();
        return null;
    }

    private Drawable i(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int i10 = Integer.parseInt(str);
            String str2 = "android.resource://" + this.f1211e.getPackageName() + "/" + i10;
            Drawable drawableA = a(str2);
            if (drawableA != null) {
                return drawableA;
            }
            Drawable drawableF = d0.a.f(this.f1211e, i10);
            q(str2, drawableF);
            return drawableF;
        } catch (Resources.NotFoundException unused) {
            return null;
        } catch (NumberFormatException unused2) {
            Drawable drawableA2 = a(str);
            if (drawableA2 != null) {
                return drawableA2;
            }
            Drawable drawableG = g(Uri.parse(str));
            q(str, drawableG);
            return drawableG;
        }
    }

    private Drawable j(Cursor cursor) {
        int i10 = this.f1220p;
        if (i10 == -1) {
            return null;
        }
        Drawable drawableI = i(cursor.getString(i10));
        return drawableI != null ? drawableI : f();
    }

    private Drawable k(Cursor cursor) {
        int i10 = this.f1221q;
        if (i10 == -1) {
            return null;
        }
        return i(cursor.getString(i10));
    }

    private static String m(Cursor cursor, int i10) {
        if (i10 == -1) {
            return null;
        }
        try {
            return cursor.getString(i10);
        } catch (Exception unused) {
            return null;
        }
    }

    private void o(ImageView imageView, Drawable drawable, int i10) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i10);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    private void p(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    private void q(String str, Drawable drawable) {
        if (drawable != null) {
            this.f1212h.put(str, drawable.getConstantState());
        }
    }

    private void r(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    public void bindView(View view, Context context, Cursor cursor) {
        a aVar = (a) view.getTag();
        int i10 = this.f1222r;
        int i11 = i10 != -1 ? cursor.getInt(i10) : 0;
        if (aVar.f1223a != null) {
            p(aVar.f1223a, m(cursor, this.f1217m));
        }
        if (aVar.f1224b != null) {
            String strM = m(cursor, this.f1219o);
            CharSequence charSequenceB = strM != null ? b(strM) : m(cursor, this.f1218n);
            if (TextUtils.isEmpty(charSequenceB)) {
                TextView textView = aVar.f1223a;
                if (textView != null) {
                    textView.setSingleLine(false);
                    aVar.f1223a.setMaxLines(2);
                }
            } else {
                TextView textView2 = aVar.f1223a;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    aVar.f1223a.setMaxLines(1);
                }
            }
            p(aVar.f1224b, charSequenceB);
        }
        ImageView imageView = aVar.f1225c;
        if (imageView != null) {
            o(imageView, j(cursor), 4);
        }
        ImageView imageView2 = aVar.f1226d;
        if (imageView2 != null) {
            o(imageView2, k(cursor), 8);
        }
        int i12 = this.f1215k;
        if (i12 != 2 && (i12 != 1 || (i11 & 1) == 0)) {
            aVar.f1227e.setVisibility(8);
            return;
        }
        aVar.f1227e.setVisibility(0);
        aVar.f1227e.setTag(aVar.f1223a.getText());
        aVar.f1227e.setOnClickListener(this);
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.a.InterfaceC0035a
    public void changeCursor(Cursor cursor) {
        if (this.f1214j) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.changeCursor(cursor);
            if (cursor != null) {
                this.f1217m = cursor.getColumnIndex("suggest_text_1");
                this.f1218n = cursor.getColumnIndex("suggest_text_2");
                this.f1219o = cursor.getColumnIndex("suggest_text_2_url");
                this.f1220p = cursor.getColumnIndex("suggest_icon_1");
                this.f1221q = cursor.getColumnIndex("suggest_icon_2");
                this.f1222r = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception unused) {
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.a.InterfaceC0035a
    public CharSequence convertToString(Cursor cursor) {
        String strE;
        String strE2;
        if (cursor == null) {
            return null;
        }
        String strE3 = e(cursor, "suggest_intent_query");
        if (strE3 != null) {
            return strE3;
        }
        if (this.f1210c.shouldRewriteQueryFromData() && (strE2 = e(cursor, "suggest_intent_data")) != null) {
            return strE2;
        }
        if (!this.f1210c.shouldRewriteQueryFromText() || (strE = e(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return strE;
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            View viewNewDropDownView = newDropDownView(this.f1211e, getCursor(), viewGroup);
            if (viewNewDropDownView != null) {
                ((a) viewNewDropDownView.getTag()).f1223a.setText(e10.toString());
            }
            return viewNewDropDownView;
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            View viewNewView = newView(this.f1211e, getCursor(), viewGroup);
            if (viewNewView != null) {
                ((a) viewNewView.getTag()).f1223a.setText(e10.toString());
            }
            return viewNewView;
        }
    }

    Drawable h(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f1211e.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    Cursor l(SearchableInfo searchableInfo, String str, int i10) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme(FirebaseAnalytics.Param.CONTENT).authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i10 > 0) {
            builderFragment.appendQueryParameter("limit", String.valueOf(i10));
        }
        return this.f1211e.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    public void n(int i10) {
        this.f1215k = i10;
    }

    @Override // androidx.cursoradapter.widget.ResourceCursorAdapter, androidx.cursoradapter.widget.CursorAdapter
    public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewNewView = super.newView(context, cursor, viewGroup);
        viewNewView.setTag(new a(viewNewView));
        ((ImageView) viewNewView.findViewById(j.f.f13922s)).setImageResource(this.f1213i);
        return viewNewView;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        r(getCursor());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        r(getCursor());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f1209a.onQueryRefine((CharSequence) tag);
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.a.InterfaceC0035a
    public Cursor runQueryOnBackgroundThread(CharSequence charSequence) {
        String string = charSequence == null ? "" : charSequence.toString();
        if (this.f1209a.getVisibility() == 0 && this.f1209a.getWindowVisibility() == 0) {
            try {
                Cursor cursorL = l(this.f1210c, string, 50);
                if (cursorL != null) {
                    cursorL.getCount();
                    return cursorL;
                }
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }
}
