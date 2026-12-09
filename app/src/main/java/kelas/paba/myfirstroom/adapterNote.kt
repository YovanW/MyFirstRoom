package kelas.paba.myfirstroom

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import kelas.paba.myfirstroom.database.Note

class adapterNote(private var daftarNote: List<Note>) :
    RecyclerView.Adapter<adapterNote.ListViewHolder>() {

    private lateinit var onItemClickCallback: OnItemClickCallback

    interface OnItemClickCallback {
        fun delData(dtNote: Note)
    }

    fun setOnItemClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    class ListViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvJudul: TextView = itemView.findViewById(R.id.tvJudul)
        val tvDeskripsi: TextView = itemView.findViewById(R.id.tvDeskripsi)
        val tvTanggal: TextView = itemView.findViewById(R.id.tvTanggal)
        val btnDelete: ImageButton = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.rv_item, parent, false)
        return ListViewHolder(view)
    }

    override fun getItemCount(): Int = daftarNote.size

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val note = daftarNote[position]
        holder.tvJudul.text = note.judul
        holder.tvDeskripsi.text = note.deskripsi
        holder.tvTanggal.text = note.tanggal

        holder.btnDelete.setOnClickListener {
            if (::onItemClickCallback.isInitialized) {
                onItemClickCallback.delData(note)
            }
        }

        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, TambahData::class.java)
            intent.putExtra("noteId", note.id)
            intent.putExtra("addEdit", 1)
            holder.itemView.context.startActivity(intent)
        }
    }

    fun isiData(list: List<Note>) {
        daftarNote = list
        notifyDataSetChanged()
    }
}