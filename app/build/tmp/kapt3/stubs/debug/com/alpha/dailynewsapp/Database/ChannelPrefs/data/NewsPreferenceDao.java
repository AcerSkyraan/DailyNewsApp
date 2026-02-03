package com.alpha.dailynewsapp.Database.ChannelPrefs.data;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u00a7@\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\b\u00a8\u0006\n\u00c0\u0006\u0003"}, d2 = {"Lcom/alpha/dailynewsapp/Database/ChannelPrefs/data/NewsPreferenceDao;", "", "savePreference", "", "pref", "Lcom/alpha/dailynewsapp/Database/ChannelPrefs/data/NewsPreferenceEntity;", "(Lcom/alpha/dailynewsapp/Database/ChannelPrefs/data/NewsPreferenceEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPreference", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearPreference", "app_debug"})
@androidx.room.Dao()
public abstract interface NewsPreferenceDao {
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object savePreference(@org.jetbrains.annotations.NotNull()
    com.alpha.dailynewsapp.Database.ChannelPrefs.data.NewsPreferenceEntity pref, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM news_preferences WHERE id = 0")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPreference(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.alpha.dailynewsapp.Database.ChannelPrefs.data.NewsPreferenceEntity> $completion);
    
    @androidx.room.Query(value = "DELETE FROM news_preferences")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object clearPreference(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}