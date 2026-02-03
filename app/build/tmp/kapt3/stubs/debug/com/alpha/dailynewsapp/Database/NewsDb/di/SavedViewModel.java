package com.alpha.dailynewsapp.Database.NewsDb.di;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000eJ\u001a\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0018J\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2 = {"Lcom/alpha/dailynewsapp/Database/NewsDb/di/SavedViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/alpha/dailynewsapp/Database/NewsDb/domain/SavedRepository;", "<init>", "(Lcom/alpha/dailynewsapp/Database/NewsDb/domain/SavedRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/alpha/dailynewsapp/Database/NewsDb/di/SavedUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "_searchQuery", "", "collectJob", "Lkotlinx/coroutines/Job;", "loadSaved", "", "type", "updateSearch", "query", "toggleSave", "item", "Lcom/alpha/dailynewsapp/Database/NewsDb/data/SavedItem;", "isItemSaved", "Lkotlinx/coroutines/flow/Flow;", "", "itemId", "", "app_debug"})
public final class SavedViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.alpha.dailynewsapp.Database.NewsDb.domain.SavedRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.alpha.dailynewsapp.Database.NewsDb.di.SavedUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.alpha.dailynewsapp.Database.NewsDb.di.SavedUiState> uiState = null;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String _searchQuery = "";
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job collectJob;
    
    public SavedViewModel(@org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Database.NewsDb.domain.SavedRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.alpha.dailynewsapp.Database.NewsDb.di.SavedUiState> getUiState() {
        return null;
    }
    
    public final void loadSaved(@org.jetbrains.annotations.Nullable()
    java.lang.String type) {
    }
    
    public final void updateSearch(@org.jetbrains.annotations.NotNull()
    java.lang.String query, @org.jetbrains.annotations.Nullable()
    java.lang.String type) {
    }
    
    public final void toggleSave(@org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Database.NewsDb.data.SavedItem item) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.lang.Boolean> isItemSaved(int itemId) {
        return null;
    }
}