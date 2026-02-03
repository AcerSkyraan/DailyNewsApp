package com.alpha.dailynewsapp.Details.di;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u001e\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00158F\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006\""}, d2 = {"Lcom/alpha/dailynewsapp/Details/di/DetailsViewModel;", "Landroidx/lifecycle/ViewModel;", "articlesRepo", "Lcom/alpha/dailynewsapp/Details/domain/repository/ArticlesDetailsRepository;", "blogsRepo", "Lcom/alpha/dailynewsapp/Details/domain/repository/BlogApiDetailsRepository;", "reportsRepo", "Lcom/alpha/dailynewsapp/Details/domain/repository/ReportApiDetailsRepository;", "<init>", "(Lcom/alpha/dailynewsapp/Details/domain/repository/ArticlesDetailsRepository;Lcom/alpha/dailynewsapp/Details/domain/repository/BlogApiDetailsRepository;Lcom/alpha/dailynewsapp/Details/domain/repository/ReportApiDetailsRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/alpha/dailynewsapp/Details/di/DetailsUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "_pages", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Lcom/alpha/dailynewsapp/Home/di/HomeFeedItem$Details;", "pages", "", "getPages", "()Ljava/util/List;", "initPages", "", "count", "", "loadPage", "index", "type", "Lcom/alpha/dailynewsapp/Home/di/HomeFeedItem$Type;", "id", "", "app_debug"})
public final class DetailsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.alpha.dailynewsapp.Details.domain.repository.ArticlesDetailsRepository articlesRepo = null;
    @org.jetbrains.annotations.NotNull()
    private final com.alpha.dailynewsapp.Details.domain.repository.BlogApiDetailsRepository blogsRepo = null;
    @org.jetbrains.annotations.NotNull()
    private final com.alpha.dailynewsapp.Details.domain.repository.ReportApiDetailsRepository reportsRepo = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.alpha.dailynewsapp.Details.di.DetailsUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.alpha.dailynewsapp.Details.di.DetailsUiState> uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.snapshots.SnapshotStateList<com.alpha.dailynewsapp.Home.di.HomeFeedItem.Details> _pages = null;
    
    public DetailsViewModel(@org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Details.domain.repository.ArticlesDetailsRepository articlesRepo, @org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Details.domain.repository.BlogApiDetailsRepository blogsRepo, @org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Details.domain.repository.ReportApiDetailsRepository reportsRepo) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.alpha.dailynewsapp.Details.di.DetailsUiState> getUiState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.alpha.dailynewsapp.Home.di.HomeFeedItem.Details> getPages() {
        return null;
    }
    
    /**
     * Reset everything and pre-allocate null slots.
     * Called once per fresh DetailsScreen instance (guaranteed by navKey).
     */
    public final void initPages(int count) {
    }
    
    public final void loadPage(int index, @org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Home.di.HomeFeedItem.Type type, @org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
}