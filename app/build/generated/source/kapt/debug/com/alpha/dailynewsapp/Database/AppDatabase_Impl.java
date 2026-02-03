package com.alpha.dailynewsapp.Database;

import androidx.annotation.NonNull;
import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenDelegate;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import com.alpha.dailynewsapp.Database.ChannelPrefs.data.NewsPreferenceDao;
import com.alpha.dailynewsapp.Database.ChannelPrefs.data.NewsPreferenceDao_Impl;
import com.alpha.dailynewsapp.Database.NewsDb.data.SavedItemDao;
import com.alpha.dailynewsapp.Database.NewsDb.data.SavedItemDao_Impl;
import com.alpha.dailynewsapp.offlineViewTryout.OVDb.ArticleDao;
import com.alpha.dailynewsapp.offlineViewTryout.OVDb.ArticleDao_Impl;
import com.alpha.dailynewsapp.offlineViewTryout.OVDb.RemoteKeyDao;
import com.alpha.dailynewsapp.offlineViewTryout.OVDb.RemoteKeyDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile SavedItemDao _savedItemDao;

  private volatile NewsPreferenceDao _newsPreferenceDao;

  private volatile ArticleDao _articleDao;

  private volatile RemoteKeyDao _remoteKeyDao;

  @Override
  @NonNull
  protected RoomOpenDelegate createOpenDelegate() {
    final RoomOpenDelegate _openDelegate = new RoomOpenDelegate(2, "53bb8528466465a329caca69afb2216d", "e1244ae3fbb7c0021d5979729beaaf1b") {
      @Override
      public void createAllTables(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `saved_items` (`id` INTEGER NOT NULL, `type` TEXT NOT NULL, `title` TEXT NOT NULL, `summary` TEXT, `imageUrl` TEXT, `url` TEXT NOT NULL, PRIMARY KEY(`id`))");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `news_preferences` (`id` INTEGER NOT NULL, `sites` TEXT NOT NULL, PRIMARY KEY(`id`))");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `articles` (`id` INTEGER NOT NULL, `title` TEXT NOT NULL, `summary` TEXT NOT NULL, `imageUrl` TEXT, `newsSite` TEXT NOT NULL, `publishedAt` TEXT NOT NULL, PRIMARY KEY(`id`))");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `remote_keys` (`articleId` INTEGER NOT NULL, `nextOffset` INTEGER, PRIMARY KEY(`articleId`))");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '53bb8528466465a329caca69afb2216d')");
      }

      @Override
      public void dropAllTables(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `saved_items`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `news_preferences`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `articles`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `remote_keys`");
      }

      @Override
      public void onCreate(@NonNull final SQLiteConnection connection) {
      }

      @Override
      public void onOpen(@NonNull final SQLiteConnection connection) {
        internalInitInvalidationTracker(connection);
      }

      @Override
      public void onPreMigrate(@NonNull final SQLiteConnection connection) {
        DBUtil.dropFtsSyncTriggers(connection);
      }

      @Override
      public void onPostMigrate(@NonNull final SQLiteConnection connection) {
      }

      @Override
      @NonNull
      public RoomOpenDelegate.ValidationResult onValidateSchema(
          @NonNull final SQLiteConnection connection) {
        final Map<String, TableInfo.Column> _columnsSavedItems = new HashMap<String, TableInfo.Column>(6);
        _columnsSavedItems.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSavedItems.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSavedItems.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSavedItems.put("summary", new TableInfo.Column("summary", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSavedItems.put("imageUrl", new TableInfo.Column("imageUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSavedItems.put("url", new TableInfo.Column("url", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysSavedItems = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesSavedItems = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoSavedItems = new TableInfo("saved_items", _columnsSavedItems, _foreignKeysSavedItems, _indicesSavedItems);
        final TableInfo _existingSavedItems = TableInfo.read(connection, "saved_items");
        if (!_infoSavedItems.equals(_existingSavedItems)) {
          return new RoomOpenDelegate.ValidationResult(false, "saved_items(com.alpha.dailynewsapp.Database.NewsDb.data.SavedItem).\n"
                  + " Expected:\n" + _infoSavedItems + "\n"
                  + " Found:\n" + _existingSavedItems);
        }
        final Map<String, TableInfo.Column> _columnsNewsPreferences = new HashMap<String, TableInfo.Column>(2);
        _columnsNewsPreferences.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNewsPreferences.put("sites", new TableInfo.Column("sites", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysNewsPreferences = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesNewsPreferences = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoNewsPreferences = new TableInfo("news_preferences", _columnsNewsPreferences, _foreignKeysNewsPreferences, _indicesNewsPreferences);
        final TableInfo _existingNewsPreferences = TableInfo.read(connection, "news_preferences");
        if (!_infoNewsPreferences.equals(_existingNewsPreferences)) {
          return new RoomOpenDelegate.ValidationResult(false, "news_preferences(com.alpha.dailynewsapp.Database.ChannelPrefs.data.NewsPreferenceEntity).\n"
                  + " Expected:\n" + _infoNewsPreferences + "\n"
                  + " Found:\n" + _existingNewsPreferences);
        }
        final Map<String, TableInfo.Column> _columnsArticles = new HashMap<String, TableInfo.Column>(6);
        _columnsArticles.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsArticles.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsArticles.put("summary", new TableInfo.Column("summary", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsArticles.put("imageUrl", new TableInfo.Column("imageUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsArticles.put("newsSite", new TableInfo.Column("newsSite", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsArticles.put("publishedAt", new TableInfo.Column("publishedAt", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysArticles = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesArticles = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoArticles = new TableInfo("articles", _columnsArticles, _foreignKeysArticles, _indicesArticles);
        final TableInfo _existingArticles = TableInfo.read(connection, "articles");
        if (!_infoArticles.equals(_existingArticles)) {
          return new RoomOpenDelegate.ValidationResult(false, "articles(com.alpha.dailynewsapp.offlineViewTryout.OVDb.ArticleEntity).\n"
                  + " Expected:\n" + _infoArticles + "\n"
                  + " Found:\n" + _existingArticles);
        }
        final Map<String, TableInfo.Column> _columnsRemoteKeys = new HashMap<String, TableInfo.Column>(2);
        _columnsRemoteKeys.put("articleId", new TableInfo.Column("articleId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRemoteKeys.put("nextOffset", new TableInfo.Column("nextOffset", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysRemoteKeys = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesRemoteKeys = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoRemoteKeys = new TableInfo("remote_keys", _columnsRemoteKeys, _foreignKeysRemoteKeys, _indicesRemoteKeys);
        final TableInfo _existingRemoteKeys = TableInfo.read(connection, "remote_keys");
        if (!_infoRemoteKeys.equals(_existingRemoteKeys)) {
          return new RoomOpenDelegate.ValidationResult(false, "remote_keys(com.alpha.dailynewsapp.offlineViewTryout.OVDb.RemoteKey).\n"
                  + " Expected:\n" + _infoRemoteKeys + "\n"
                  + " Found:\n" + _existingRemoteKeys);
        }
        return new RoomOpenDelegate.ValidationResult(true, null);
      }
    };
    return _openDelegate;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final Map<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final Map<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "saved_items", "news_preferences", "articles", "remote_keys");
  }

  @Override
  public void clearAllTables() {
    super.performClear(false, "saved_items", "news_preferences", "articles", "remote_keys");
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final Map<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(SavedItemDao.class, SavedItemDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(NewsPreferenceDao.class, NewsPreferenceDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ArticleDao.class, ArticleDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(RemoteKeyDao.class, RemoteKeyDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final Set<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public SavedItemDao savedItemDao() {
    if (_savedItemDao != null) {
      return _savedItemDao;
    } else {
      synchronized(this) {
        if(_savedItemDao == null) {
          _savedItemDao = new SavedItemDao_Impl(this);
        }
        return _savedItemDao;
      }
    }
  }

  @Override
  public NewsPreferenceDao newsPreferenceDao() {
    if (_newsPreferenceDao != null) {
      return _newsPreferenceDao;
    } else {
      synchronized(this) {
        if(_newsPreferenceDao == null) {
          _newsPreferenceDao = new NewsPreferenceDao_Impl(this);
        }
        return _newsPreferenceDao;
      }
    }
  }

  @Override
  public ArticleDao articleDao() {
    if (_articleDao != null) {
      return _articleDao;
    } else {
      synchronized(this) {
        if(_articleDao == null) {
          _articleDao = new ArticleDao_Impl(this);
        }
        return _articleDao;
      }
    }
  }

  @Override
  public RemoteKeyDao remoteKeyDao() {
    if (_remoteKeyDao != null) {
      return _remoteKeyDao;
    } else {
      synchronized(this) {
        if(_remoteKeyDao == null) {
          _remoteKeyDao = new RemoteKeyDao_Impl(this);
        }
        return _remoteKeyDao;
      }
    }
  }
}
