package kelas.paba.myfirstroom

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doOnTextChanged
import androidx.recyclerview.widget.LinearLayoutManager
import kelas.paba.myfirstroom.database.Note
import kelas.paba.myfirstroom.database.NoteRoomDatabase
import kelas.paba.myfirstroom.databinding.ActivityMainBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var DB: NoteRoomDatabase
    private lateinit var adapterN: adapterNote
    private var arNote: List<Note> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        DB = NoteRoomDatabase.getDatabase(this)

        adapterN = adapterNote(arNote)
        binding.rvNotes.layoutManager = LinearLayoutManager(this)
        binding.rvNotes.adapter = adapterN

        binding.fabAdd.setOnClickListener {
            startActivity(Intent(this, TambahData::class.java))
        }

        adapterN.setOnItemClickCallback(object : adapterNote.OnItemClickCallback {
            override fun delData(dtNote: Note) {
                CoroutineScope(Dispatchers.IO).launch {
                    DB.noteDao().delete(dtNote)
                    val data = DB.noteDao().selectAll()
                    withContext(Dispatchers.Main) {
                        arNote = data
                        tampilkanData()
                    }
                }
            }
        })

        binding.etSearch.doOnTextChanged { text, _, _, _ ->
            tampilkanData(text?.toString().orEmpty().trim())
        }
    }

    override fun onStart() {
        super.onStart()
        CoroutineScope(Dispatchers.IO).launch {
            val data = DB.noteDao().selectAll()
            withContext(Dispatchers.Main) {
                arNote = data
                Log.d("data ROOM", arNote.toString())
                tampilkanData()
            }
        }
    }

    private fun tampilkanData(
        keyword: String = binding.etSearch.text?.toString().orEmpty().trim()
    ) {
        val hasil = if (keyword.isEmpty()) arNote else arNote.filter {
            it.judul.orEmpty().contains(keyword, ignoreCase = true) ||
                    it.deskripsi.orEmpty().contains(keyword, ignoreCase = true)
        }
        adapterN.isiData(hasil)
    }
}