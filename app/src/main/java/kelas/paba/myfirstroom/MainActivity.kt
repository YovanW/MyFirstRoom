package kelas.paba.myfirstroom

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import kelas.paba.myfirstroom.database.Note
import kelas.paba.myfirstroom.database.NoteRoomDatabase
import kelas.paba.myfirstroom.databinding.ActivityTambahDataBinding
import kelas.paba.myfirstroom.helper.DateHelper.getCurrentDate
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTambahDataBinding
    private lateinit var DB: NoteRoomDatabase
    private var tanggal: String = getCurrentDate()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTambahDataBinding.inflate(layoutInflater)
        setContentView(binding.root)

        DB = NoteRoomDatabase.getDatabase(this)

        binding.btnTambah.setOnClickListener {
            CoroutineScope(Dispatchers.IO).launch {
                DB.noteDao().insert(
                    Note(
                        id = 0,
                        judul = binding.etJudul.text.toString(),
                        deskripsi = binding.etDeskripsi.text.toString(),
                        tanggal = tanggal
                    )
                )
                withContext(Dispatchers.Main) {
                    finish()
                }
            }
        }
    }
}