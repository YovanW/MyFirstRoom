package kelas.paba.myfirstroom

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import kelas.paba.myfirstroom.database.Note
import kelas.paba.myfirstroom.database.NoteRoomDatabase
import kelas.paba.myfirstroom.helper.DateHelper.getCurrentDate
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class TambahData : AppCompatActivity() {

    private lateinit var etJudul: EditText
    private lateinit var etDeskripsi: EditText
    private lateinit var btnTambah: Button
    private lateinit var btnUpdate: Button
    private lateinit var DB: NoteRoomDatabase
    private var tanggal: String = getCurrentDate()

    private var iID: Int = 0
    private var iAddEdit: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tambah_data)

        etJudul = findViewById(R.id.etJudul)
        etDeskripsi = findViewById(R.id.etDeskripsi)
        btnTambah = findViewById(R.id.btnTambah)
        btnUpdate = findViewById(R.id.btnUpdate)

        DB = NoteRoomDatabase.getDatabase(this)

        iID = intent.getIntExtra("noteId", 0)
        iAddEdit = intent.getIntExtra("addEdit", 0)

        if (iAddEdit == 0) {
            btnTambah.visibility = View.VISIBLE
            btnUpdate.visibility = View.GONE
            etJudul.isEnabled = true
        } else {
            btnTambah.visibility = View.GONE
            btnUpdate.visibility = View.VISIBLE
            etJudul.isEnabled = false

            CoroutineScope(Dispatchers.IO).launch {
                val noteItem = DB.noteDao().getNote(iID)
                withContext(Dispatchers.Main) {
                    etJudul.setText(noteItem.judul)
                    etDeskripsi.setText(noteItem.deskripsi)
                }
            }
        }

        btnTambah.setOnClickListener {
            val judul = etJudul.text.toString()
            val deskripsi = etDeskripsi.text.toString()
            CoroutineScope(Dispatchers.IO).launch {
                DB.noteDao().insert(
                    Note(id = 0, judul = judul, deskripsi = deskripsi, tanggal = tanggal)
                )
                withContext(Dispatchers.Main) { finish() }
            }
        }

        btnUpdate.setOnClickListener {
            val judul = etJudul.text.toString()
            val deskripsi = etDeskripsi.text.toString()
            CoroutineScope(Dispatchers.IO).launch {
                DB.noteDao().update(judul, deskripsi, iID)
                withContext(Dispatchers.Main) { finish() }
            }
        }
    }
}