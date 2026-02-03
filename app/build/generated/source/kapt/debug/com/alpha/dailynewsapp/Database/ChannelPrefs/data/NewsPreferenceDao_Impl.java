package com.alpha.dailynewsapp.Database.ChannelPrefs.data;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import java.lang.Class;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class NewsPreferenceDao_Impl implements NewsPreferenceDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<NewsPreferenceEntity> __insertAdapterOfNewsPreferenceEntity;

  public NewsPreferenceDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfNewsPreferenceEntity = new EntityInsertAdapter<NewsPreferenceEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `news_preferences` (`id`,`sites`) VALUES (?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final NewsPreferenceEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getSites() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getSites());
        }
      }
    };
  }

  @Override
  public Object savePreference(final NewsPreferenceEntity pref,
      final Continuation<? super Unit> arg1) {
    if (pref == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfNewsPreferenceEntity.insert(_connection, pref);
      return Unit.INSTANCE;
    }, arg1);
  }

  @Override
  public Object getPreference(final Continuation<? super NewsPreferenceEntity> arg0) {
    final String _sql = "SELECT * FROM news_preferences WHERE id = 0";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfSites = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "sites");
        final NewsPreferenceEntity _result;
        if (_stmt.step()) {
          final int _tmpId;
          _tmpId = (int) (_stmt.getLong(_columnIndexOfId));
          final String _tmpSites;
          if (_stmt.isNull(_columnIndexOfSites)) {
            _tmpSites = null;
          } else {
            _tmpSites = _stmt.getText(_columnIndexOfSites);
          }
          _result = new NewsPreferenceEntity(_tmpId,_tmpSites);
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, arg0);
  }

  @Override
  public Object clearPreference(final Continuation<? super Unit> arg0) {
    final String _sql = "DELETE FROM news_preferences";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, arg0);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
