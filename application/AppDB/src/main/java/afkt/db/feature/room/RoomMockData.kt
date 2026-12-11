package afkt.db.feature.room

import afkt.db.database.room.module.note.*
import afkt.db.feature.MockData
import androidx.room3.withWriteTransaction
import dev.utils.DevFinal
import dev.utils.common.RandomUtils
import java.util.*
import kotlin.random.Random

/**
 * detail: 模拟数据
 * @author Ttt
 */
object RoomMockData {

    suspend fun insertNotes(number: Int = RandomUtils.getRandom(1, 10)) {
        val database = NoteDatabase.database() ?: return
        val noteDao = database.noteDao ?: return
        database.withWriteTransaction {
            repeat(number) { insertNote(noteDao) }
        }
    }

    private suspend fun insertNote(noteDao: NoteDao) {
        val index = Random.nextInt(MockData.titles.size)
        val note = Note(
            id = 0,
            title = MockData.titles[index],
            content = MockData.contents[index],
            type = NoteType.entries.toTypedArray().random(),
            createdAt = Date(
                System.currentTimeMillis() - RandomUtils.nextLongRange(
                    DevFinal.TIME.MONTH_MS,
                    DevFinal.TIME.YEAR_MS
                )
            )
        )
        val noteId = noteDao.insertNote(note)
        if (noteId != 0L && note.type != NoteType.TEXT) {
            // 随机插入图片
            val list = List(Random.nextInt(1, 4)) {
                createNotePicture(noteId)
            }
            noteDao.insertNotePictures(list)
        }
    }

    private fun createNotePicture(noteId: Long): NotePicture {
        val pictureUrl = String.format(
            "https://picsum.photos/id/%s/300",
            RandomUtils.getRandom(1, 101)
        )
        return NotePicture(noteId = noteId, picture = pictureUrl)
    }
}