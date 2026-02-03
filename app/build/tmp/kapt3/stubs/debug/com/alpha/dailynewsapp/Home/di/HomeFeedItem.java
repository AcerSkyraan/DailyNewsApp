package com.alpha.dailynewsapp.Home.di;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004\u00a2\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\t\n\u000b\u00a8\u0006\f"}, d2 = {"Lcom/alpha/dailynewsapp/Home/di/HomeFeedItem;", "", "<init>", "()V", "ArticleItem", "BlogItem", "ReportItem", "Details", "Type", "Lcom/alpha/dailynewsapp/Home/di/HomeFeedItem$ArticleItem;", "Lcom/alpha/dailynewsapp/Home/di/HomeFeedItem$BlogItem;", "Lcom/alpha/dailynewsapp/Home/di/HomeFeedItem$ReportItem;", "app_debug"})
public abstract class HomeFeedItem {
    
    private HomeFeedItem() {
        super();
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0012"}, d2 = {"Lcom/alpha/dailynewsapp/Home/di/HomeFeedItem$ArticleItem;", "Lcom/alpha/dailynewsapp/Home/di/HomeFeedItem;", "article", "Lcom/alpha/dailynewsapp/Articles/domain/model/Article;", "<init>", "(Lcom/alpha/dailynewsapp/Articles/domain/model/Article;)V", "getArticle", "()Lcom/alpha/dailynewsapp/Articles/domain/model/Article;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
    public static final class ArticleItem extends com.alpha.dailynewsapp.Home.di.HomeFeedItem {
        @org.jetbrains.annotations.NotNull()
        private final com.alpha.dailynewsapp.Articles.domain.model.Article article = null;
        
        public ArticleItem(@org.jetbrains.annotations.NotNull()
        com.alpha.dailynewsapp.Articles.domain.model.Article article) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.alpha.dailynewsapp.Articles.domain.model.Article getArticle() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.alpha.dailynewsapp.Articles.domain.model.Article component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.alpha.dailynewsapp.Home.di.HomeFeedItem.ArticleItem copy(@org.jetbrains.annotations.NotNull()
        com.alpha.dailynewsapp.Articles.domain.model.Article article) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0012"}, d2 = {"Lcom/alpha/dailynewsapp/Home/di/HomeFeedItem$BlogItem;", "Lcom/alpha/dailynewsapp/Home/di/HomeFeedItem;", "blog", "Lcom/alpha/dailynewsapp/Home/domain/model/NewsItem;", "<init>", "(Lcom/alpha/dailynewsapp/Home/domain/model/NewsItem;)V", "getBlog", "()Lcom/alpha/dailynewsapp/Home/domain/model/NewsItem;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
    public static final class BlogItem extends com.alpha.dailynewsapp.Home.di.HomeFeedItem {
        @org.jetbrains.annotations.NotNull()
        private final com.alpha.dailynewsapp.Home.domain.model.NewsItem blog = null;
        
        public BlogItem(@org.jetbrains.annotations.NotNull()
        com.alpha.dailynewsapp.Home.domain.model.NewsItem blog) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.alpha.dailynewsapp.Home.domain.model.NewsItem getBlog() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.alpha.dailynewsapp.Home.domain.model.NewsItem component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.alpha.dailynewsapp.Home.di.HomeFeedItem.BlogItem copy(@org.jetbrains.annotations.NotNull()
        com.alpha.dailynewsapp.Home.domain.model.NewsItem blog) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J?\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b\u00a8\u0006\u001c"}, d2 = {"Lcom/alpha/dailynewsapp/Home/di/HomeFeedItem$Details;", "", "id", "", "title", "summary", "imageUrl", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTitle", "getSummary", "getImageUrl", "getUrl", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
    public static final class Details {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String id = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String title = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String summary = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.String imageUrl = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String url = null;
        
        public Details(@org.jetbrains.annotations.NotNull()
        java.lang.String id, @org.jetbrains.annotations.NotNull()
        java.lang.String title, @org.jetbrains.annotations.Nullable()
        java.lang.String summary, @org.jetbrains.annotations.Nullable()
        java.lang.String imageUrl, @org.jetbrains.annotations.NotNull()
        java.lang.String url) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getId() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getTitle() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getSummary() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getImageUrl() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getUrl() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component3() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String component4() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component5() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.alpha.dailynewsapp.Home.di.HomeFeedItem.Details copy(@org.jetbrains.annotations.NotNull()
        java.lang.String id, @org.jetbrains.annotations.NotNull()
        java.lang.String title, @org.jetbrains.annotations.Nullable()
        java.lang.String summary, @org.jetbrains.annotations.Nullable()
        java.lang.String imageUrl, @org.jetbrains.annotations.NotNull()
        java.lang.String url) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0012"}, d2 = {"Lcom/alpha/dailynewsapp/Home/di/HomeFeedItem$ReportItem;", "Lcom/alpha/dailynewsapp/Home/di/HomeFeedItem;", "report", "Lcom/alpha/dailynewsapp/Home/domain/model/NewsItem;", "<init>", "(Lcom/alpha/dailynewsapp/Home/domain/model/NewsItem;)V", "getReport", "()Lcom/alpha/dailynewsapp/Home/domain/model/NewsItem;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
    public static final class ReportItem extends com.alpha.dailynewsapp.Home.di.HomeFeedItem {
        @org.jetbrains.annotations.NotNull()
        private final com.alpha.dailynewsapp.Home.domain.model.NewsItem report = null;
        
        public ReportItem(@org.jetbrains.annotations.NotNull()
        com.alpha.dailynewsapp.Home.domain.model.NewsItem report) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.alpha.dailynewsapp.Home.domain.model.NewsItem getReport() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.alpha.dailynewsapp.Home.domain.model.NewsItem component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.alpha.dailynewsapp.Home.di.HomeFeedItem.ReportItem copy(@org.jetbrains.annotations.NotNull()
        com.alpha.dailynewsapp.Home.domain.model.NewsItem report) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/alpha/dailynewsapp/Home/di/HomeFeedItem$Type;", "", "<init>", "(Ljava/lang/String;I)V", "ARTICLE", "BLOG", "REPORT", "app_debug"})
    public static enum Type {
        /*public static final*/ ARTICLE /* = new ARTICLE() */,
        /*public static final*/ BLOG /* = new BLOG() */,
        /*public static final*/ REPORT /* = new REPORT() */;
        
        Type() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public static kotlin.enums.EnumEntries<com.alpha.dailynewsapp.Home.di.HomeFeedItem.Type> getEntries() {
            return null;
        }
    }
}