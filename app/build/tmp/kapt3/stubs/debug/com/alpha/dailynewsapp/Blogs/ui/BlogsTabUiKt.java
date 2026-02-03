package com.alpha.dailynewsapp.Blogs.ui;

@kotlin.Metadata(mv = {2, 2, 0}, k = 2, xi = 48, d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007\u001a\u001e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007\u001a\b\u0010\t\u001a\u00020\u0001H\u0007\u001a\b\u0010\n\u001a\u00020\u0001H\u0007\u001a\u001e\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007\u001a\u0010\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\rH\u0007\u001a\u001e\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007\u00a8\u0006\u0015"}, d2 = {"BlogsScreen", "", "viewModel", "Lcom/alpha/dailynewsapp/Blogs/di/BlogApiViewModel;", "BlogPremiumCard", "blog", "Lcom/alpha/dailynewsapp/Home/domain/model/NewsItem;", "onClick", "Lkotlin/Function0;", "NetworkStatusBanner", "PremiumLoadingState", "EmptyState", "message", "", "onRetry", "NoSearchResultsState", "searchQuery", "PremiumPaginationLoader", "isLoadingMore", "", "onLoadMore", "app_debug"})
public final class BlogsTabUiKt {
    
    @androidx.compose.runtime.Composable()
    public static final void BlogsScreen(@org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Blogs.di.BlogApiViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void BlogPremiumCard(@org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Home.domain.model.NewsItem blog, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onClick) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void NetworkStatusBanner() {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void PremiumLoadingState() {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void EmptyState(@org.jetbrains.annotations.NotNull()
    java.lang.String message, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onRetry) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void NoSearchResultsState(@org.jetbrains.annotations.NotNull()
    java.lang.String searchQuery) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void PremiumPaginationLoader(boolean isLoadingMore, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onLoadMore) {
    }
}