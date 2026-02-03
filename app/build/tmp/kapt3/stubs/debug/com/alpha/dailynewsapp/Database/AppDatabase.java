package com.alpha.dailynewsapp.Database;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&\u00a8\u0006\f"}, d2 = {"Lcom/alpha/dailynewsapp/Database/AppDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "savedItemDao", "Lcom/alpha/dailynewsapp/Database/NewsDb/data/SavedItemDao;", "newsPreferenceDao", "Lcom/alpha/dailynewsapp/Database/ChannelPrefs/data/NewsPreferenceDao;", "articleDao", "Lcom/alpha/dailynewsapp/offlineViewTryout/OVDb/ArticleDao;", "remoteKeyDao", "Lcom/alpha/dailynewsapp/offlineViewTryout/OVDb/RemoteKeyDao;", "app_debug"})
@androidx.room.Database(entities = {com.alpha.dailynewsapp.Database.NewsDb.data.SavedItem.class, com.alpha.dailynewsapp.Database.ChannelPrefs.data.NewsPreferenceEntity.class, com.alpha.dailynewsapp.offlineViewTryout.OVDb.ArticleEntity.class, com.alpha.dailynewsapp.offlineViewTryout.OVDb.RemoteKey.class}, version = 2, exportSchema = false)
public abstract class AppDatabase extends androidx.room.RoomDatabase {
    
    public AppDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.alpha.dailynewsapp.Database.NewsDb.data.SavedItemDao savedItemDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.alpha.dailynewsapp.Database.ChannelPrefs.data.NewsPreferenceDao newsPreferenceDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.alpha.dailynewsapp.offlineViewTryout.OVDb.ArticleDao articleDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.alpha.dailynewsapp.offlineViewTryout.OVDb.RemoteKeyDao remoteKeyDao();
}