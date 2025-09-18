package br.unisanta.desafio_1bim.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import br.unisanta.desafio_1bim.R
import br.unisanta.desafio_1bim.model.Item
import com.bumptech.glide.Glide

class ItemAdapter(private val items: List<Item>) :
    RecyclerView.Adapter<ItemAdapter.ItemViewHolder>() {

    inner class ItemViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txvNome: TextView = itemView.findViewById(R.id.txvNome)
        val txvValor: TextView = itemView.findViewById(R.id.txvValor)
        val imgView: ImageView = itemView.findViewById(R.id.imgView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_usuario, parent, false)
        return ItemViewHolder(view)
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val item = items[position]
        holder.txvNome.text = item.nome
        holder.txvValor.text = item.valor

        Glide.with(holder.itemView.context)
            .load(item.link)
            .into(holder.imgView)
    }

    override fun getItemCount(): Int = items.size
}
