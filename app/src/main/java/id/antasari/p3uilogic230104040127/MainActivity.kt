package id.antasari.p3uilogic230104040127

import android.graphics.Color
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private var counter = 1
    private val hobbies = mutableListOf("membaca", "mengaji") // Memperbaiki struktur list

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi View berdasarkan ID di XML
        val mainLayout = findViewById<LinearLayout>(R.id.mainLayout)
        val switchTheme = findViewById<Switch>(R.id.switchTheme)
        val etName = findViewById<EditText>(R.id.etName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etAge = findViewById<EditText>(R.id.etAge)
        val btnAddHobby = findViewById<Button>(R.id.btnAddHobby)
        val tvHobbies = findViewById<TextView>(R.id.tvHobbies)
        val btnMinus = findViewById<Button>(R.id.btnMinus)
        val btnPlus = findViewById<Button>(R.id.btnPlus)
        val tvCounter = findViewById<TextView>(R.id.tvCounter)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)
        val tvResult = findViewById<TextView>(R.id.tvResult)
        val tvTitle = findViewById<TextView>(R.id.tvTitle)

        // Logika Dark Mode (Sinkron dengan Tema Coklat)
        switchTheme.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                // Mode Coklat Tua (Dark Mode)
                mainLayout.setBackgroundColor(Color.parseColor("#3E2723"))
                tvTitle.setTextColor(Color.WHITE)
                etName.setTextColor(Color.WHITE)
                etEmail.setTextColor(Color.WHITE)
                etAge.setTextColor(Color.WHITE)
                tvHobbies.setTextColor(Color.WHITE)
                tvResult.setTextColor(Color.WHITE)
                tvCounter.setTextColor(Color.WHITE)

                // Mengubah warna hint agar tetap terbaca
                etName.setHintTextColor(Color.LTGRAY)
                etEmail.setHintTextColor(Color.LTGRAY)
                etAge.setHintTextColor(Color.LTGRAY)
            } else {
                // Mode Coklat Muda (Sesuai background awal XML)
                mainLayout.setBackgroundColor(Color.parseColor("#EFEBE9"))
                tvTitle.setTextColor(Color.parseColor("#5D4037"))
                etName.setTextColor(Color.BLACK)
                etEmail.setTextColor(Color.BLACK)
                etAge.setTextColor(Color.BLACK)
                tvHobbies.setTextColor(Color.parseColor("#5D4037"))
                tvResult.setTextColor(Color.parseColor("#8D6E63"))
                tvCounter.setTextColor(Color.parseColor("#5D4037"))

                etName.setHintTextColor(Color.GRAY)
                etEmail.setHintTextColor(Color.GRAY)
                etAge.setHintTextColor(Color.GRAY)
            }
        }

        // Tambah hobi
        btnAddHobby.setOnClickListener {
            hobbies.add("Hobi Baru ${hobbies.size + 1}")
            tvHobbies.text = hobbies.joinToString(", ")
        }

        // Counter
        btnPlus.setOnClickListener {
            counter++
            tvCounter.text = counter.toString()
        }
        btnMinus.setOnClickListener {
            if (counter > 0) counter--
            tvCounter.text = counter.toString()
        }

        // Submit
        btnSubmit.setOnClickListener {
            val name = etName.text.toString()
            val email = etEmail.text.toString()
            val age = etAge.text.toString()

            if (name.isNotEmpty()) {
                val result = """
                    Halo, $name!
                    Umur: $age
                    Email: $email
                    Hobi: ${hobbies.joinToString(", ")}
                    Counter: $counter
                """.trimIndent()
                tvResult.text = result
                Toast.makeText(this, "Data $name tersimpan!", Toast.LENGTH_SHORT).show()
            } else {
                etName.error = "Nama wajib diisi"
            }
        }
    }
} // Kurung tutup untuk class MainActivity (HANYA SATU DI SINI)