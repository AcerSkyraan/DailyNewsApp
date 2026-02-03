package com.alpha.dailynewsapp.Database.NewsDb.data;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import java.lang.Boolean;
import java.lang.Class;
import java.lang.Integer;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class SavedItemDao_Impl implements SavedItemDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<SavedItem> __insertAdapterOfSavedItem;

  private final EntityDeleteOrUpdateAdapter<SavedItem> __deleteAdapterOfSavedItem;

  public SavedItemDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfSavedItem = new EntityInsertAdapter<SavedItem>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `saved_items` (`id`,`type`,`title`,`summary`,`imageUrl`,`url`) VALUES (?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final SavedItem entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getType() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getType());
        }
        if (entity.getTitle() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getTitle());
        }
        if (entity.getSummary() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getSummary());
        }
        if (entity.getImageUrl() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getImageUrl());
        }
        if (entity.getUrl() == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.getUrl());
        }
      }
    };
    this.__deleteAdapterOfSavedItem = new EntityDeleteOrUpdateAdapter<SavedItem>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `saved_items` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final SavedItem entity) {
        statement.bindLong(1, entity.getId());
      }
    };
  }

  @Override
  public Object insert(final SavedItem item, final Continuation<? super Unit> arg1) {
    if (item == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfSavedItem.insert(_connection, item);
      return Unit.INSTANCE;
    }, arg1);
  }

  @Override
  public Object delete(final SavedItem item, final Continuation<? super Unit> arg1) {
    if (item == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __deleteAdapterOfSavedItem.handle(_connection, item);
      return Unit.INSTANCE;
    }, arg1);
  }

  @Override
  public Flow<List<SavedItem>> getSavedItemsByType(final String type) {
    final String _sql = "SELECT * FROM saved_items WHERE type = ? ORDER BY id DESC";
    return FlowUtil.createFlow(__db, false, new String[] {"saved_items"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (type == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, type);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "type");
        final int _columnIndexOfTitle = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "title");
        final int _columnIndexOfSummary = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "summary");
        final int _columnIndexOfImageUrl = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "imageUrl");
        final int _columnIndexOfUrl = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "url");
        final List<SavedItem> _result = new ArrayList<SavedItem>();
        while (_stmt.step()) {
          final SavedItem _item;
          final int _tmpId;
          _tmpId = (int) (_stmt.getLong(_columnIndexOfId));
          final String _tmpType;
          if (_stmt.isNull(_columnIndexOfType)) {
            _tmpType = null;
          } else {
            _tmpType = _stmt.getText(_columnIndexOfType);
          }
          final String _tmpTitle;
          if (_stmt.isNull(_columnIndexOfTitle)) {
            _tmpTitle = null;
          } else {
            _tmpTitle = _stmt.getText(_columnIndexOfTitle);
          }
          final String _tmpSummary;
          if (_stmt.isNull(_columnIndexOfSummary)) {
            _tmpSummary = null;
          } else {
            _tmpSummary = _stmt.getText(_columnIndexOfSummary);
          }
          final String _tmpImageUrl;
          if (_stmt.isNull(_columnIndexOfImageUrl)) {
            _tmpImageUrl = null;
          } else {
            _tmpImageUrl = _stmt.getText(_columnIndexOfImageUrl);
          }
          final String _tmpUrl;
          if (_stmt.isNull(_columnIndexOfUrl)) {
            _tmpUrl = null;
          } else {
            _tmpUrl = _stmt.getText(_columnIndexOfUrl);
          }
          _item = new SavedItem(_tmpId,_tmpType,_tmpTitle,_tmpSummary,_tmpImageUrl,_tmpUrl);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Flow<List<SavedItem>> getAllSavedItems() {
    final String _sql = "SELECT * FROM saved_items ORDER BY id DESC";
    return FlowUtil.createFlow(__db, false, new String[] {"saved_items"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "type");
        final int _columnIndexOfTitle = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "title");
        final int _columnIndexOfSummary = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "summary");
        final int _columnIndexOfImageUrl = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "imageUrl");
        final int _columnIndexOfUrl = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "url");
        final List<SavedItem> _result = new ArrayList<SavedItem>();
        while (_stmt.step()) {
          final SavedItem _item;
          final int _tmpId;
          _tmpId = (int) (_stmt.getLong(_columnIndexOfId));
          final String _tmpType;
          if (_stmt.isNull(_columnIndexOfType)) {
            _tmpType = null;
          } else {
            _tmpType = _stmt.getText(_columnIndexOfType);
          }
          final String _tmpTitle;
          if (_stmt.isNull(_columnIndexOfTitle)) {
            _tmpTitle = null;
          } else {
            _tmpTitle = _stmt.getText(_columnIndexOfTitle);
          }
          final String _tmpSummary;
          if (_stmt.isNull(_columnIndexOfSummary)) {
            _tmpSummary = null;
          } else {
            _tmpSummary = _stmt.getText(_columnIndexOfSummary);
          }
          final String _tmpImageUrl;
          if (_stmt.isNull(_columnIndexOfImageUrl)) {
            _tmpImageUrl = null;
          } else {
            _tmpImageUrl = _stmt.getText(_columnIndexOfImageUrl);
          }
          final String _tmpUrl;
          if (_stmt.isNull(_columnIndexOfUrl)) {
            _tmpUrl = null;
          } else {
            _tmpUrl = _stmt.getText(_columnIndexOfUrl);
          }
          _item = new SavedItem(_tmpId,_tmpType,_tmpTitle,_tmpSummary,_tmpImageUrl,_tmpUrl);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Flow<Boolean> isSaved(final int itemId) {
    final String _sql = "SELECT EXISTS(SELECT 1 FROM saved_items WHERE id = ?)";
    return FlowUtil.createFlow(__db, false, new String[] {"saved_items"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, itemId);
        final Boolean _result;
        if (_stmt.step()) {
          final Integer _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = (int) (_stmt.getLong(0));
          }
          _result = _tmp == null ? null : _tmp != 0;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
