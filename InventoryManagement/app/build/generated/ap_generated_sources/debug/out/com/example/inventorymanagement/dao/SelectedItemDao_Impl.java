package com.example.inventorymanagement.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.inventorymanagement.models.DateTypeConverter;
import com.example.inventorymanagement.models.SelectedItem;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Callable;

@SuppressWarnings({"unchecked", "deprecation"})
public final class SelectedItemDao_Impl implements SelectedItemDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<SelectedItem> __insertionAdapterOfSelectedItem;

  public SelectedItemDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSelectedItem = new EntityInsertionAdapter<SelectedItem>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `selected_items` (`id`,`item_name`,`quantity`,`price`,`total`,`customer_id`,`purchased_date`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final SelectedItem entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getItemName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getItemName());
        }
        statement.bindLong(3, entity.getQuantity());
        statement.bindDouble(4, entity.getPrice());
        statement.bindDouble(5, entity.getTotal());
        statement.bindLong(6, entity.getCustomerId());
        final Long _tmp = DateTypeConverter.fromDate(entity.getPurchasedDate());
        if (_tmp == null) {
          statement.bindNull(7);
        } else {
          statement.bindLong(7, _tmp);
        }
      }
    };
  }

  @Override
  public void insertSelectedItem(final SelectedItem selectedItems) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfSelectedItem.insert(selectedItems);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public LiveData<List<SelectedItem>> getSelectedItemByDate(final Date targetDate) {
    final String _sql = "SELECT * FROM selected_items WHERE strftime('%Y-%m-%d', purchased_date / 1000, 'unixepoch') = strftime('%Y-%m-%d', ? / 1000, 'unixepoch')";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    final Long _tmp = DateTypeConverter.fromDate(targetDate);
    if (_tmp == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindLong(_argIndex, _tmp);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"selected_items"}, false, new Callable<List<SelectedItem>>() {
      @Override
      @Nullable
      public List<SelectedItem> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfItemName = CursorUtil.getColumnIndexOrThrow(_cursor, "item_name");
          final int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
          final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "price");
          final int _cursorIndexOfTotal = CursorUtil.getColumnIndexOrThrow(_cursor, "total");
          final int _cursorIndexOfCustomerId = CursorUtil.getColumnIndexOrThrow(_cursor, "customer_id");
          final int _cursorIndexOfPurchasedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "purchased_date");
          final List<SelectedItem> _result = new ArrayList<SelectedItem>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SelectedItem _item;
            _item = new SelectedItem();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpItemName;
            if (_cursor.isNull(_cursorIndexOfItemName)) {
              _tmpItemName = null;
            } else {
              _tmpItemName = _cursor.getString(_cursorIndexOfItemName);
            }
            _item.setItemName(_tmpItemName);
            final int _tmpQuantity;
            _tmpQuantity = _cursor.getInt(_cursorIndexOfQuantity);
            _item.setQuantity(_tmpQuantity);
            final double _tmpPrice;
            _tmpPrice = _cursor.getDouble(_cursorIndexOfPrice);
            _item.setPrice(_tmpPrice);
            final double _tmpTotal;
            _tmpTotal = _cursor.getDouble(_cursorIndexOfTotal);
            _item.setTotal(_tmpTotal);
            final long _tmpCustomerId;
            _tmpCustomerId = _cursor.getLong(_cursorIndexOfCustomerId);
            _item.setCustomerId(_tmpCustomerId);
            final Date _tmpPurchasedDate;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfPurchasedDate)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfPurchasedDate);
            }
            _tmpPurchasedDate = DateTypeConverter.toDate(_tmp_1);
            _item.setPurchasedDate(_tmpPurchasedDate);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<List<SelectedItem>> getSelectedItemByMonth(final Date targetDate) {
    final String _sql = "SELECT * FROM selected_items WHERE strftime('%Y-%m', purchased_date / 1000, 'unixepoch') = strftime('%Y-%m', ? / 1000, 'unixepoch')";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    final Long _tmp = DateTypeConverter.fromDate(targetDate);
    if (_tmp == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindLong(_argIndex, _tmp);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"selected_items"}, false, new Callable<List<SelectedItem>>() {
      @Override
      @Nullable
      public List<SelectedItem> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfItemName = CursorUtil.getColumnIndexOrThrow(_cursor, "item_name");
          final int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
          final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "price");
          final int _cursorIndexOfTotal = CursorUtil.getColumnIndexOrThrow(_cursor, "total");
          final int _cursorIndexOfCustomerId = CursorUtil.getColumnIndexOrThrow(_cursor, "customer_id");
          final int _cursorIndexOfPurchasedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "purchased_date");
          final List<SelectedItem> _result = new ArrayList<SelectedItem>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SelectedItem _item;
            _item = new SelectedItem();
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpItemName;
            if (_cursor.isNull(_cursorIndexOfItemName)) {
              _tmpItemName = null;
            } else {
              _tmpItemName = _cursor.getString(_cursorIndexOfItemName);
            }
            _item.setItemName(_tmpItemName);
            final int _tmpQuantity;
            _tmpQuantity = _cursor.getInt(_cursorIndexOfQuantity);
            _item.setQuantity(_tmpQuantity);
            final double _tmpPrice;
            _tmpPrice = _cursor.getDouble(_cursorIndexOfPrice);
            _item.setPrice(_tmpPrice);
            final double _tmpTotal;
            _tmpTotal = _cursor.getDouble(_cursorIndexOfTotal);
            _item.setTotal(_tmpTotal);
            final long _tmpCustomerId;
            _tmpCustomerId = _cursor.getLong(_cursorIndexOfCustomerId);
            _item.setCustomerId(_tmpCustomerId);
            final Date _tmpPurchasedDate;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfPurchasedDate)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfPurchasedDate);
            }
            _tmpPurchasedDate = DateTypeConverter.toDate(_tmp_1);
            _item.setPurchasedDate(_tmpPurchasedDate);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
