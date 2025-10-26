package com.example.inventorymanagement.dao;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.inventorymanagement.models.CustomersInfoWithItems;
import com.example.inventorymanagement.models.DateTypeConverter;
import java.lang.Class;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;

@SuppressWarnings({"unchecked", "deprecation"})
public final class CustomersDao_Impl implements CustomersDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<CustomersInfoWithItems> __insertionAdapterOfCustomersInfoWithItems;

  public CustomersDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfCustomersInfoWithItems = new EntityInsertionAdapter<CustomersInfoWithItems>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `customers_purchased_item` (`customer_id`,`customer_name`,`customer_mobile`,`invoice_number`,`sales_date`,`total`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final CustomersInfoWithItems entity) {
        statement.bindLong(1, entity.getCustomerId());
        if (entity.getCustomerName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getCustomerName());
        }
        if (entity.getCustomerMobile() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getCustomerMobile());
        }
        statement.bindLong(4, entity.getInvoiceNumber());
        final Long _tmp = DateTypeConverter.fromDate(entity.getSalesDate());
        if (_tmp == null) {
          statement.bindNull(5);
        } else {
          statement.bindLong(5, _tmp);
        }
        statement.bindDouble(6, entity.getTotal());
      }
    };
  }

  @Override
  public long insertCustomer(final CustomersInfoWithItems customersInfoWithItems) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfCustomersInfoWithItems.insertAndReturnId(customersInfoWithItems);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
