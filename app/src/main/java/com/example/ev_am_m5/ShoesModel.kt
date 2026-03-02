package com.example.ev_am_m5

data class ShoesModel(

       val id: Int,
       val nombre:  String,
       val urlImagen : String,
       val precio :Double


)


fun returnShoeList(): List<ShoesModel> {
    val shoeList = mutableListOf<ShoesModel>()

    val shoeItem1 = ShoesModel(1,"Zapato 1", "https://example.com/zapato1.jpg", 99.99)
    shoeList.add(ShoesModel(1, "Zapato 1", "https://example.com/zapato1.jpg", 99.99))
    shoeList.add(ShoesModel(2, "Zapato 2", "https://example.com/zapato2.jpg", 79.99))
    shoeList.add(ShoesModel(3, "Zapato 3", "https://example.com/zapato3.jpg", 149.99))
    shoeList.add(ShoesModel(4, "Zapato 4", "https://example.com/zapato4.jpg", 129.99))
    shoeList.add(ShoesModel(5, "Zapato 5", "https://example.com/zapato5.jpg", 109.99))
    shoeList.add(ShoesModel(6, "Zapato 6", "https://example.com/zapato6.jpg", 89.99))
    shoeList.add(ShoesModel(7, "Zapato 7", "https://example.com/zapato7.jpg", 199.99))
    shoeList.add(ShoesModel(8, "Zapato 8", "https://example.com/zapato8.jpg", 169.99))
    shoeList.add(ShoesModel(9, "Zapato 9", "https://example.com/zapato9.jpg", 119.99))
    shoeList.add(ShoesModel(10, "Zapato 10", "https://example.com/zapato10.jpg", 149.99))

    return shoeList
}


