package com.alpha.dailynewsapp.Database.ChannelPrefs.di;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0010J\u000e\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0017"}, d2 = {"Lcom/alpha/dailynewsapp/Database/ChannelPrefs/di/InfoViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/alpha/dailynewsapp/PreferencesInfo/domain/repository/InfoRepository;", "prefRepository", "Lcom/alpha/dailynewsapp/Database/ChannelPrefs/domain/repository/PreferenceRepository;", "<init>", "(Lcom/alpha/dailynewsapp/PreferencesInfo/domain/repository/InfoRepository;Lcom/alpha/dailynewsapp/Database/ChannelPrefs/domain/repository/PreferenceRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/alpha/dailynewsapp/Database/ChannelPrefs/di/InfoUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "loadInfo", "", "onSiteToggle", "site", "", "onConfirmClick", "onSearch", "query", "app_debug"})
public final class InfoViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.alpha.dailynewsapp.PreferencesInfo.domain.repository.InfoRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.alpha.dailynewsapp.Database.ChannelPrefs.domain.repository.PreferenceRepository prefRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.alpha.dailynewsapp.Database.ChannelPrefs.di.InfoUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.alpha.dailynewsapp.Database.ChannelPrefs.di.InfoUiState> uiState = null;
    
    public InfoViewModel(@org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.PreferencesInfo.domain.repository.InfoRepository repository, @org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Database.ChannelPrefs.domain.repository.PreferenceRepository prefRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.alpha.dailynewsapp.Database.ChannelPrefs.di.InfoUiState> getUiState() {
        return null;
    }
    
    public final void loadInfo() {
    }
    
    public final void onSiteToggle(@org.jetbrains.annotations.NotNull()
    java.lang.String site) {
    }
    
    public final void onConfirmClick() {
    }
    
    public final void onSearch(@org.jetbrains.annotations.NotNull()
    java.lang.String query) {
    }
}