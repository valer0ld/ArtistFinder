package com.valer0ld.artistfinder.data.storage

import android.content.Context
import android.graphics.Bitmap
import android.graphics.ImageDecoder
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.util.UUID
import javax.inject.Inject
import androidx.core.net.toUri

class AvatarLocalStorage @Inject constructor(
    @ApplicationContext private val context: Context
) {

    suspend fun saveAvatar(
        uriString: String,
        userId: Long
    ): String = withContext(Dispatchers.IO) {

        val uri = uriString.toUri()

        val source = ImageDecoder.createSource(
            context.contentResolver,
            uri
        )

        val bitmap = ImageDecoder.decodeBitmap(source) { decoder, info, _ ->

            val maxSize = 512
            val width = info.size.width
            val height = info.size.height

            val scale = minOf(
                1f,
                maxSize.toFloat() / maxOf(width, height)
            )

            decoder.allocator = ImageDecoder.ALLOCATOR_SOFTWARE

            decoder.setTargetSize(
                (width * scale).toInt().coerceAtLeast(1),
                (height * scale).toInt().coerceAtLeast(1)
            )
        }

        try {
            val directory = File(context.filesDir, "avatars").apply {
                mkdirs()
            }

            val fileName = "avatar_${userId}_${UUID.randomUUID()}.webp"
            val file = File(directory, fileName)

            FileOutputStream(file).use { output ->
                check(
                    bitmap.compress(
                        Bitmap.CompressFormat.WEBP_LOSSY,
                        85,
                        output
                    )
                ) {
                    "Не удалось сохранить аватар"
                }
            }

            fileName
        } finally {
            bitmap.recycle()
        }
    }

    fun getAvatarFile(fileName: String): File? {
        val directory = File(context.filesDir, "avatars")
        val file = File(directory, fileName)

        return file.takeIf {
            it.isFile && it.parentFile?.canonicalFile == directory.canonicalFile
        }
    }

    fun deleteAvatar(fileName: String) {
        getAvatarFile(fileName)?.delete()
    }
}