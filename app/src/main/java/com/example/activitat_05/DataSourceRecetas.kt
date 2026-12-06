package com.example.activitat_05

object DataSourceRecetas {
    val recetas: MutableList<Receta> = mutableListOf(
        Receta("Khorovats", "Carne a la brasa (cerdo, cordero o ternera) en brocheta, con verduras asadas.", false, false, "Armenia", R.drawable.img),
        Receta("Jiaozi", "Empanadillas al vapor rellenas de cerdo y col.", false, true, "China", R.drawable.gyoza),
        Receta("Tortilla de patatas", "Huevos, patata y cebolla cuajados en sartén.", true, false, "Española", R.drawable.tortilla),
        Receta("Asado", "Carne de vaca cocinada a la parrilla con sal gruesa.", false, false, "Argentina", R.drawable.asado),
        Receta("Borsch", "Sopa de remolacha con col, patata y carne, servida con crema agria.", false, false, "Ucraniana", R.drawable.borsch),
        Receta("Sushi", "Bolitas de arroz avinagrado con pescado crudo, alga nori y verduras.", false, false, "Japonesa", R.drawable.sushi),
        Receta("Pizza margarita", "Masa con tomate, mozzarella y albahaca.", true, true, "Italiana", R.drawable.margarita),
        Receta("Ramen", "Fideos de trigo en caldo con huevo y cerdo.", false, true, "Japonesa", R.drawable.ramen),
        Receta("Ensalada griega", "Tomate, pepino, cebolla, aceitunas y queso feta.", true, false, "Griega", R.drawable.griega),
        Receta("Paella valenciana", "Arroz con pollo, conejo y verduras cocinado en paella.", false, false, "Española", R.drawable.paella)
    )
    //SEGUIR AQUI (PASO 2)
}