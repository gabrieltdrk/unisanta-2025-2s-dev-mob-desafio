package br.unisanta.desafio_1bim.view

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.unisanta.desafio_1bim.R
import br.unisanta.desafio_1bim.adapter.ItemAdapter
import br.unisanta.desafio_1bim.model.ItemDaoImpl
import com.google.android.material.floatingactionbutton.FloatingActionButton

class UsuariosActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_usuarios)

        recyclerView = findViewById(R.id.recyclerViewUsuarios)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = ItemAdapter(ItemDaoImpl.listarItems())
        val fabVoltar: FloatingActionButton = findViewById(R.id.fabVoltar)

        fabVoltar.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

    }

}