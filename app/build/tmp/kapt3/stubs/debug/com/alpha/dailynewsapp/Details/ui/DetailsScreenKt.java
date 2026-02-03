package com.alpha.dailynewsapp.Details.ui;

@kotlin.Metadata(mv = {2, 2, 0}, k = 2, xi = 48, d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aH\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007\u001a\u0010\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0010H\u0007\u001a\u0016\u0010\u0011\u001a\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u0013H\u0007\u001a\b\u0010\u0014\u001a\u00020\u0001H\u0007\u001a\u001e\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\t2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u0013H\u0007\u00a8\u0006\u0018"}, d2 = {"DetailsScreen", "", "ids", "", "", "types", "Lcom/alpha/dailynewsapp/Home/di/HomeFeedItem$Type;", "startIndex", "navKey", "", "viewModel", "Lcom/alpha/dailynewsapp/Details/di/DetailsViewModel;", "dbViewModel", "Lcom/alpha/dailynewsapp/Database/NewsDb/di/SavedViewModel;", "DetailsContent", "details", "Lcom/alpha/dailynewsapp/Home/di/HomeFeedItem$Details;", "DetailsOfflineState", "onBack", "Lkotlin/Function0;", "DetailsPageLoadingState", "DetailsPageErrorState", "error", "onRetry", "app_debug"})
public final class DetailsScreenKt {
    
    @androidx.compose.runtime.Composable()
    public static final void DetailsScreen(@org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.Integer> ids, @org.jetbrains.annotations.NotNull()
    java.util.List<? extends com.alpha.dailynewsapp.Home.di.HomeFeedItem.Type> types, int startIndex, @org.jetbrains.annotations.NotNull()
    java.lang.String navKey, @org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Details.di.DetailsViewModel viewModel, @org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Database.NewsDb.di.SavedViewModel dbViewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void DetailsContent(@org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Home.di.HomeFeedItem.Details details) {
    }
    
    /**
     * Full-screen state shown when the device is offline and zero pages are cached.
     */
    @androidx.compose.runtime.Composable()
    public static final void DetailsOfflineState(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onBack) {
    }
    
    /**
     * Per-page loading indicator (shown while a single page's API call is in flight).
     */
    @androidx.compose.runtime.Composable()
    public static final void DetailsPageLoadingState() {
    }
    
    /**
     * Per-page error state with a retry button that re-fires loadPage for that index.
     */
    @androidx.compose.runtime.Composable()
    public static final void DetailsPageErrorState(@org.jetbrains.annotations.NotNull()
    java.lang.String error, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onRetry) {
    }
}