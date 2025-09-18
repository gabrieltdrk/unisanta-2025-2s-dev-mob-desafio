package br.unisanta.desafio_1bim.model

object ItemDaoImpl: ItemDao {
    private val items = mutableListOf<Item>()

    override fun cadastrar(item: Item): Boolean {
        if (items.any { it.nome == item.nome }) return false
        items.add(item)
        return true
    }

    override fun listarItems(): List<Item> {
        return items
    }
}