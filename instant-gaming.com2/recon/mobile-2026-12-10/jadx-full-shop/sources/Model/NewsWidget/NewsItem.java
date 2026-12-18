package Model.NewsWidget;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.instantgaming.android.R;
import g7.c;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.collections.k;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class NewsItem implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR(null);

    @c("comment_count")
    private final Integer commentCount;

    @c("cover_filename")
    private final String coverFilename;

    @c("embed_video_count")
    private final Integer embedVideoCount;

    @c("id")
    private final Integer id;

    @c("image_count")
    private final Integer imageCount;

    @c("is_breaking_news")
    private final Boolean isBreakingNews;

    @c("is_highlighted_breaking_news")
    private final Boolean isHighlightedBreakingNews;

    @c("lang")
    private final String lang;

    @c(FirebaseAnalytics.Param.PRODUCT_ID)
    private final Integer productId;

    @c("published_at")
    private final Integer publishedAt;

    @c("reaction_count")
    private final Integer reactionCount;

    @c("seo_name")
    private final String seoName;

    @c("text_preview")
    private final String textPreview;

    @c("title")
    private final String title;

    @c("video_count")
    private final Integer videoCount;

    @c("video_filename")
    private final String videoFilename;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class CREATOR implements Parcelable.Creator<NewsItem> {
        public /* synthetic */ CREATOR(f fVar) {
            this();
        }

        public final String getCurrentPhoneLanguage(Context context) {
            j.f(context, "context");
            List listO = k.o("fr", "en", "de", "es", "it");
            String language = context.getResources().getConfiguration().getLocales().get(0).getLanguage();
            if (!listO.contains(language)) {
                return "en";
            }
            j.c(language);
            return language;
        }

        public final int getMaxNewsItemCountForWidgetSize(int i10) {
            if (i10 > 500) {
                return 6;
            }
            if (i10 > 400) {
                return 5;
            }
            return i10 > 300 ? 4 : 2;
        }

        private CREATOR() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NewsItem createFromParcel(Parcel parcel) {
            j.f(parcel, "parcel");
            return new NewsItem(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NewsItem[] newArray(int i10) {
            return new NewsItem[i10];
        }
    }

    public NewsItem(Integer num, Boolean bool, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, String str, String str2, Integer num7, String str3, Integer num8, String str4, String str5, String str6, Boolean bool2) {
        this.id = num;
        this.isHighlightedBreakingNews = bool;
        this.reactionCount = num2;
        this.imageCount = num3;
        this.videoCount = num4;
        this.embedVideoCount = num5;
        this.commentCount = num6;
        this.textPreview = str;
        this.videoFilename = str2;
        this.publishedAt = num7;
        this.lang = str3;
        this.productId = num8;
        this.seoName = str4;
        this.title = str5;
        this.coverFilename = str6;
        this.isBreakingNews = bool2;
    }

    private final String articlePathItem(Context context) {
        String str;
        String currentPhoneLanguage = CREATOR.getCurrentPhoneLanguage(context);
        int iHashCode = currentPhoneLanguage.hashCode();
        if (iHashCode == 3201) {
            return !currentPhoneLanguage.equals("de") ? "articles" : "artikel";
        }
        if (iHashCode == 3241) {
            str = "en";
        } else {
            if (iHashCode == 3246) {
                return !currentPhoneLanguage.equals("es") ? "articles" : "articulos";
            }
            if (iHashCode != 3276) {
                return (iHashCode == 3371 && currentPhoneLanguage.equals("it")) ? "articoli" : "articles";
            }
            str = "fr";
        }
        currentPhoneLanguage.equals(str);
        return "articles";
    }

    private final int daysBetween(Calendar calendar, Calendar calendar2) {
        return (int) ((calendar2.getTimeInMillis() - calendar.getTimeInMillis()) / ((long) 86400000));
    }

    private final int hoursBetween(Calendar calendar, Calendar calendar2) {
        return (int) ((calendar2.getTimeInMillis() - calendar.getTimeInMillis()) / ((long) 3600000));
    }

    private final int minutesBetween(Calendar calendar, Calendar calendar2) {
        return (int) ((calendar2.getTimeInMillis() - calendar.getTimeInMillis()) / ((long) 60000));
    }

    public final String articleLink(Context context) {
        Integer num;
        j.f(context, "context");
        String str = this.lang;
        if (str == null || (num = this.id) == null) {
            return "";
        }
        int iIntValue = num.intValue();
        String str2 = this.seoName;
        if (str2 == null) {
            return "";
        }
        return "https://news.instant-gaming.com/" + str + '/' + articlePathItem(context) + '/' + iIntValue + '-' + str2 + "?utm_source=ignewsapp&utm_medium=widget&utm_campaign=" + iIntValue;
    }

    public final Integer component1() {
        return this.id;
    }

    public final Integer component10() {
        return this.publishedAt;
    }

    public final String component11() {
        return this.lang;
    }

    public final Integer component12() {
        return this.productId;
    }

    public final String component13() {
        return this.seoName;
    }

    public final String component14() {
        return this.title;
    }

    public final String component15() {
        return this.coverFilename;
    }

    public final Boolean component16() {
        return this.isBreakingNews;
    }

    public final Boolean component2() {
        return this.isHighlightedBreakingNews;
    }

    public final Integer component3() {
        return this.reactionCount;
    }

    public final Integer component4() {
        return this.imageCount;
    }

    public final Integer component5() {
        return this.videoCount;
    }

    public final Integer component6() {
        return this.embedVideoCount;
    }

    public final Integer component7() {
        return this.commentCount;
    }

    public final String component8() {
        return this.textPreview;
    }

    public final String component9() {
        return this.videoFilename;
    }

    public final NewsItem copy(Integer num, Boolean bool, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, String str, String str2, Integer num7, String str3, Integer num8, String str4, String str5, String str6, Boolean bool2) {
        return new NewsItem(num, bool, num2, num3, num4, num5, num6, str, str2, num7, str3, num8, str4, str5, str6, bool2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NewsItem)) {
            return false;
        }
        NewsItem newsItem = (NewsItem) obj;
        return j.a(this.id, newsItem.id) && j.a(this.isHighlightedBreakingNews, newsItem.isHighlightedBreakingNews) && j.a(this.reactionCount, newsItem.reactionCount) && j.a(this.imageCount, newsItem.imageCount) && j.a(this.videoCount, newsItem.videoCount) && j.a(this.embedVideoCount, newsItem.embedVideoCount) && j.a(this.commentCount, newsItem.commentCount) && j.a(this.textPreview, newsItem.textPreview) && j.a(this.videoFilename, newsItem.videoFilename) && j.a(this.publishedAt, newsItem.publishedAt) && j.a(this.lang, newsItem.lang) && j.a(this.productId, newsItem.productId) && j.a(this.seoName, newsItem.seoName) && j.a(this.title, newsItem.title) && j.a(this.coverFilename, newsItem.coverFilename) && j.a(this.isBreakingNews, newsItem.isBreakingNews);
    }

    public final Integer getCommentCount() {
        return this.commentCount;
    }

    public final String getCoverFilename() {
        return this.coverFilename;
    }

    public final Integer getEmbedVideoCount() {
        return this.embedVideoCount;
    }

    public final Integer getId() {
        return this.id;
    }

    public final Integer getImageCount() {
        return this.imageCount;
    }

    public final String getLang() {
        return this.lang;
    }

    public final Integer getProductId() {
        return this.productId;
    }

    public final Integer getPublishedAt() {
        return this.publishedAt;
    }

    public final Integer getReactionCount() {
        return this.reactionCount;
    }

    public final String getSeoName() {
        return this.seoName;
    }

    public final String getTextPreview() {
        return this.textPreview;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getVideoCount() {
        return this.videoCount;
    }

    public final String getVideoFilename() {
        return this.videoFilename;
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.isHighlightedBreakingNews;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.reactionCount;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.imageCount;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.videoCount;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.embedVideoCount;
        int iHashCode6 = (iHashCode5 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.commentCount;
        int iHashCode7 = (iHashCode6 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str = this.textPreview;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.videoFilename;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num7 = this.publishedAt;
        int iHashCode10 = (iHashCode9 + (num7 == null ? 0 : num7.hashCode())) * 31;
        String str3 = this.lang;
        int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num8 = this.productId;
        int iHashCode12 = (iHashCode11 + (num8 == null ? 0 : num8.hashCode())) * 31;
        String str4 = this.seoName;
        int iHashCode13 = (iHashCode12 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.title;
        int iHashCode14 = (iHashCode13 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.coverFilename;
        int iHashCode15 = (iHashCode14 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool2 = this.isBreakingNews;
        return iHashCode15 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String imageURL() {
        return "https://gaming-cdn.com/images/news/articles/" + this.id + "/cover/470x282/" + this.seoName + '-' + this.coverFilename + ".jpg";
    }

    public final Boolean isBreakingNews() {
        return this.isBreakingNews;
    }

    public final Boolean isHighlightedBreakingNews() {
        return this.isHighlightedBreakingNews;
    }

    public final String timeAgoSince(Context context) {
        j.f(context, "context");
        return timeAgoSince(context, this.publishedAt);
    }

    public String toString() {
        return "NewsItem(id=" + this.id + ", isHighlightedBreakingNews=" + this.isHighlightedBreakingNews + ", reactionCount=" + this.reactionCount + ", imageCount=" + this.imageCount + ", videoCount=" + this.videoCount + ", embedVideoCount=" + this.embedVideoCount + ", commentCount=" + this.commentCount + ", textPreview=" + this.textPreview + ", videoFilename=" + this.videoFilename + ", publishedAt=" + this.publishedAt + ", lang=" + this.lang + ", productId=" + this.productId + ", seoName=" + this.seoName + ", title=" + this.title + ", coverFilename=" + this.coverFilename + ", isBreakingNews=" + this.isBreakingNews + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        j.f(parcel, "parcel");
        parcel.writeValue(this.id);
        parcel.writeValue(this.isHighlightedBreakingNews);
        parcel.writeValue(this.reactionCount);
        parcel.writeValue(this.imageCount);
        parcel.writeValue(this.videoCount);
        parcel.writeValue(this.embedVideoCount);
        parcel.writeValue(this.commentCount);
        parcel.writeString(this.textPreview);
        parcel.writeString(this.videoFilename);
        parcel.writeValue(this.publishedAt);
        parcel.writeString(this.lang);
        parcel.writeValue(this.productId);
        parcel.writeString(this.seoName);
        parcel.writeString(this.title);
        parcel.writeString(this.coverFilename);
        parcel.writeValue(this.isBreakingNews);
    }

    private final String timeAgoSince(Context context, Integer num) {
        if (num == null) {
            return "";
        }
        int iIntValue = num.intValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Date date = new Date(((long) iIntValue) * ((long) 1000));
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(jCurrentTimeMillis);
        j.c(calendar);
        j.c(calendar2);
        int iDaysBetween = daysBetween(calendar, calendar2);
        int iHoursBetween = hoursBetween(calendar, calendar2);
        int iMinutesBetween = minutesBetween(calendar, calendar2);
        Resources resources = context.getResources();
        if (iDaysBetween > 1) {
            String string = resources.getString(R.string.d_ago_plural, Integer.valueOf(iDaysBetween));
            j.e(string, "getString(...)");
            return string;
        }
        if (iDaysBetween == 1) {
            String string2 = resources.getString(R.string.d_ago_singular);
            j.e(string2, "getString(...)");
            return string2;
        }
        if (iHoursBetween >= 24) {
            String string3 = resources.getString(R.string.d_ago_plural, Integer.valueOf(iHoursBetween / 24));
            j.e(string3, "getString(...)");
            return string3;
        }
        if (iHoursBetween > 1) {
            String string4 = resources.getString(R.string.h_ago_plural, Integer.valueOf(iHoursBetween));
            j.e(string4, "getString(...)");
            return string4;
        }
        if (iHoursBetween == 1) {
            String string5 = resources.getString(R.string.h_ago_singular);
            j.e(string5, "getString(...)");
            return string5;
        }
        if (iMinutesBetween > 1) {
            String string6 = resources.getString(R.string.min_ago_plural, Integer.valueOf(iMinutesBetween));
            j.e(string6, "getString(...)");
            return string6;
        }
        if (iMinutesBetween == 1) {
            String string7 = resources.getString(R.string.min_ago_singular);
            j.e(string7, "getString(...)");
            return string7;
        }
        String string8 = resources.getString(R.string.just_now);
        j.e(string8, "getString(...)");
        return string8;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NewsItem(Parcel parcel) {
        j.f(parcel, "parcel");
        Class cls = Integer.TYPE;
        Object value = parcel.readValue(cls.getClassLoader());
        Integer num = value instanceof Integer ? (Integer) value : null;
        Class cls2 = Boolean.TYPE;
        Object value2 = parcel.readValue(cls2.getClassLoader());
        Boolean bool = value2 instanceof Boolean ? (Boolean) value2 : null;
        Object value3 = parcel.readValue(cls.getClassLoader());
        Integer num2 = value3 instanceof Integer ? (Integer) value3 : null;
        Object value4 = parcel.readValue(cls.getClassLoader());
        Integer num3 = value4 instanceof Integer ? (Integer) value4 : null;
        Object value5 = parcel.readValue(cls.getClassLoader());
        Integer num4 = value5 instanceof Integer ? (Integer) value5 : null;
        Object value6 = parcel.readValue(cls.getClassLoader());
        Integer num5 = value6 instanceof Integer ? (Integer) value6 : null;
        Object value7 = parcel.readValue(cls.getClassLoader());
        Integer num6 = value7 instanceof Integer ? (Integer) value7 : null;
        String string = parcel.readString();
        String string2 = parcel.readString();
        Object value8 = parcel.readValue(cls.getClassLoader());
        Integer num7 = value8 instanceof Integer ? (Integer) value8 : null;
        String string3 = parcel.readString();
        Object value9 = parcel.readValue(cls.getClassLoader());
        Integer num8 = value9 instanceof Integer ? (Integer) value9 : null;
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        Object value10 = parcel.readValue(cls2.getClassLoader());
        this(num, bool, num2, num3, num4, num5, num6, string, string2, num7, string3, num8, string4, string5, string6, value10 instanceof Boolean ? (Boolean) value10 : null);
    }
}
