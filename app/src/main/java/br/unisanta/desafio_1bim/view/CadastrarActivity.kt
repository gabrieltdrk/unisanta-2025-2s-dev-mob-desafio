package br.unisanta.desafio_1bim.view

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import br.unisanta.desafio_1bim.R
import br.unisanta.desafio_1bim.model.Item
import br.unisanta.desafio_1bim.model.ItemDaoImpl
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CadastrarActivity : AppCompatActivity() {

    private lateinit var edtNome: TextInputEditText
    private lateinit var edtValor: TextInputEditText
    private lateinit var edtLink: TextInputEditText
    private lateinit var btnVerLista: MaterialButton
    private lateinit var btnCadastrar: MaterialButton

    private var modoCadastro = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cadastrar)

        edtNome = findViewById(R.id.edtNome)
        edtValor = findViewById(R.id.edtValor)
        edtLink = findViewById(R.id.edtLink)
        btnVerLista = findViewById(R.id.btnVerLista)
        btnCadastrar = findViewById(R.id.btnCadastrar)

        btnVerLista.setOnClickListener {
            val intent = Intent(this, UsuariosActivity::class.java)
            startActivity(intent)
        }

        btnCadastrar.setOnClickListener {
            if (!modoCadastro) {
                modoCadastro = true
                btnCadastrar.text = "Salvar"
            } else {
                val nome = edtNome.text.toString()
                val valor = edtValor.text.toString()
                val link = edtLink.text.toString()

                // Verificar se os campos estão preenchidos
                if (nome.isEmpty() || valor.isEmpty() || link.isEmpty()) {
                    Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                // Validar valor como numérico
                val valorDouble = valor.toDoubleOrNull()
                if (valorDouble == null || valorDouble <= 0) {
                    Toast.makeText(this, "Digite um valor válido", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                // Criar o objeto do usuário
                val usuario = Item(nome, valor, link)

                // Usando corrotinas para realizar o cadastro de forma assíncrona
                CoroutineScope(Dispatchers.Main).launch {
                    val sucesso = withContext(Dispatchers.IO) {
                        ItemDaoImpl.cadastrar(usuario)
                    }

                    // Resultado do cadastro
                    if (sucesso) {
                        Toast.makeText(this@CadastrarActivity, "Cadastro realizado com sucesso!", Toast.LENGTH_SHORT).show()
                        modoCadastro = false
                        btnVerLista.visibility = View.VISIBLE
                        btnCadastrar.text = "Cadastrar"
                        edtNome.text?.clear()
                        edtValor.text?.clear()
                        edtLink.text?.clear()
                    } else {
                        Toast.makeText(this@CadastrarActivity, "Usuário já cadastrado", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }
}
