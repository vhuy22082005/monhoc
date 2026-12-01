package com.example.monhoc

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.monhoc.databinding.ActivityMainBinding
import com.example.monhoc.databinding.Item2108Binding

data class Monhoc(
    val tenmonhoc: String,
    val sotinchi: Int,
    val loai: String
)
class ItemAdapter_2108(
    private val ds: MutableList<Monhoc>
) : RecyclerView.Adapter<ItemAdapter_2108.VH>() {

    class VH(val b: Item2108Binding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(Item2108Binding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun getItemCount() = ds.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = ds[position]
        holder.b.txtDong12108.text = item.tenmonhoc
        holder.b.txtDong22108.text = "${item.sotinchi} | ${item.loai}"
    }
}
class MainActivity : AppCompatActivity() {

    private lateinit var b: ActivityMainBinding
    private val danhSach_2108 = mutableListOf<Monhoc>()
    private lateinit var adapter_2108: ItemAdapter_2108

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityMainBinding.inflate(layoutInflater)
        setContentView(b.root)

        // Khởi tạo và gắn RecyclerView
        adapter_2108 = ItemAdapter_2108(danhSach_2108)
        b.rcvDanhSach2108.layoutManager = LinearLayoutManager(this)
        b.rcvDanhSach2108.adapter = adapter_2108
        b.btnDangKy2108.setOnClickListener {
             Dangky_2108()
        }
    }

    fun Dangky_2108() {
          val tenmonhoc = b.edtInput12108.text.toString().trim()
          val c2 = b.edtInput22108.text.toString().trim()


          if (tenmonhoc.isEmpty() || c2.isEmpty()) {
              Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show()
              return
           }


           if (tenmonhoc.length !in 5..30) {
               Toast.makeText(this, "Tên môn học phải từ 5 đến 30 ký tự!", Toast.LENGTH_SHORT).show()
               b.edtInput12108.requestFocus()
               return
           }
           val sotinchi = c2.toIntOrNull() ?: 0
           if (sotinchi !in 1..100) {
           Toast.makeText(this, "Số tín chỉ phải nằm trong khoảng từ 1 đến 3 tín chỉ!", Toast.LENGTH_SHORT).show()
           b.edtInput22108.requestFocus()
           return
        }

        val loaiChon =
            if (b.rbOpt12108.isChecked) b.rbOpt12108.text.toString()
                else b.rbOpt22108.text.toString()
            danhSach_2108.add(Monhoc(tenmonhoc,sotinchi , loaiChon))
            adapter_2108.notifyItemInserted(danhSach_2108.size - 1)

             b.txtKetQua2108.text = "Thông tin: $tenmonhoc | $sotinchi | $loaiChon"
             Toast.makeText(this, "Đã xử lý thành công: $tenmonhoc", Toast.LENGTH_SHORT).show()

    }
}