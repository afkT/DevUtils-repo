package afkt.db.database.room.module.note

import androidx.room3.ColumnTypeConverter
import java.util.*

/**
 * detail: Note 数据库实体类转换
 * @author Ttt
 */
class NoteConverter {

    @ColumnTypeConverter
    fun convertToEntityPropertyDate(databaseValue: Long): Date? {
        return if (databaseValue == 0L) null else Date(databaseValue)
    }

    @ColumnTypeConverter
    fun convertToDatabaseValueDate(entityProperty: Date?): Long {
        return entityProperty?.time ?: 0L
    }

    @ColumnTypeConverter
    fun convertToEntityPropertyNoteType(databaseValue: String?): NoteType? {
        return databaseValue?.let { runCatching { NoteType.valueOf(it) }.getOrNull() }
    }

    @ColumnTypeConverter
    fun convertToDatabaseValueNoteType(entityProperty: NoteType?): String? {
        return entityProperty?.name
    }

//    @ColumnTypeConverter
//    fun convertToEntityPropertyNotePicture(databaseValue: String?): List<NotePicture>? {
//        return databaseValue?.let {
//            runCatching {
//                it.fromJson<List<NotePicture>>(
//                    typeOfT = TypeUtils.getListType(NotePicture::class.java)
//                )
//            }.getOrNull()
//        }
//    }
//
//    @ColumnTypeConverter
//    fun convertToDatabaseValueNotePicture(entityProperty: List<NotePicture>?): String? {
//        return entityProperty?.toJson()
//    }
}