package br.unisanta.desafio_1bim.model

interface ItemDao {
    fun cadastrar(item: Item): Boolean
    fun listarItems(): List<Item>
}