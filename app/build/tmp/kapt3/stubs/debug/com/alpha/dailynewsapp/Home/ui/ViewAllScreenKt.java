package com.alpha.dailynewsapp.Home.ui;

@kotlin.Metadata(mv = {2, 2, 0}, k = 2, xi = 48, d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\u001a$\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0005H\u0007\u001a4\u0010\u0006\u001a\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0007\u001a\u0012\u0010\u000f\u001a\u00020\u00012\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0007\u001a&\u0010\u0012\u001a\u00020\u00012\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0005H\u0007\u001a&\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u000b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0007\u001a8\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00032\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\b\b\u0002\u0010\u001d\u001a\u00020\u001eH\u0007\u00a8\u0006\u001f"}, d2 = {"ViewAllTopAppBar", "", "query", "", "onQueryChange", "Lkotlin/Function1;", "ViewAllResultList", "items", "", "Lcom/alpha/dailynewsapp/Home/di/HomeFeedItem;", "isLoading", "", "isPaging", "onLoadMore", "Lkotlin/Function0;", "ViewAllScreen", "viewModel", "Lcom/alpha/dailynewsapp/Home/di/HomeViewModel;", "ViewAllContent", "selectedCategory", "onCategorySelect", "FakeCategoryChip", "title", "isSelected", "onSelected", "RecommendationCardVA", "subtitle", "imageUrl", "onClickAction", "modifier", "Landroidx/compose/ui/Modifier;", "app_debug"})
public final class ViewAllScreenKt {
    
    @androidx.compose.runtime.Composable()
    public static final void ViewAllTopAppBar(@org.jetbrains.annotations.NotNull()
    java.lang.String query, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onQueryChange) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void ViewAllResultList(@org.jetbrains.annotations.NotNull()
    java.util.List<? extends com.alpha.dailynewsapp.Home.di.HomeFeedItem> items, boolean isLoading, boolean isPaging, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onLoadMore) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void ViewAllScreen(@org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Home.di.HomeViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void ViewAllContent(@org.jetbrains.annotations.Nullable()
    java.lang.String selectedCategory, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onCategorySelect) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void FakeCategoryChip(@org.jetbrains.annotations.NotNull()
    java.lang.String title, boolean isSelected, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onSelected) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void RecommendationCardVA(@org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String subtitle, @org.jetbrains.annotations.NotNull()
    java.lang.String imageUrl, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onClickAction, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
}