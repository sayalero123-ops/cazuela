package es.santacatalina.alejandrosayalero.cazuela.data

import es.santacatalina.alejandrosayalero.cazuela.R

object RecetasEjemplo {
    val recetas = listOf(
        Receta(
            id = 1,
            titulo = "Tortilla de patatas",
            tiempoMin = 40,
            dificultad = 3,
            tipo = TipoPlato.SEGUNDO,
            ingredientes = listOf("4 patatas", "1 cebolla", "6 huevos", "Aceite de oliva", "Sal"),
            preparacion = listOf(
                "Pelar y cortar las patatas y la cebolla en láminas finas",
                "Pochar a fuego lento en abundante aceite unos 20 minutos",
                "Batir los huevos con sal y mezclar con la patata escurrida",
                "Cuajar por un lado, dar la vuelta con un plato y cuajar por el otro"
            ),
            imagen = R.drawable.segundo_tortilla,
            favorita = true
        ),
        Receta(
            id = 2,
            titulo = "Pulpo a la gallega",
            tiempoMin = 60,
            dificultad = 3,
            tipo = TipoPlato.SEGUNDO,
            ingredientes = listOf("1 pulpo de 2 kg", "3 patatas", "Pimentón dulce", "Pimentón picante", "Sal gruesa", "Aceite de oliva"),
            preparacion = listOf(
                "Asustar el pulpo metiéndolo y sacándolo tres veces del agua hirviendo",
                "Cocerlo unos 40 minutos y dejarlo reposar en el agua 10 minutos",
                "Cocer las patatas en rodajas en el agua del pulpo",
                "Cortar el pulpo con tijeras sobre las patatas",
                "Aliñar con sal gruesa, pimentón y un chorro de aceite"
            ),
            imagen = R.drawable.segundo_pulpo_gallega
        ),
        Receta(
            id = 3,
            titulo = "Paella valenciana",
            tiempoMin = 75,
            dificultad = 4,
            tipo = TipoPlato.PRIMERO,
            ingredientes = listOf("400 g de arroz bomba", "500 g de pollo", "300 g de conejo", "200 g de judía verde", "100 g de garrofó", "1 tomate rallado", "Azafrán", "Pimentón dulce", "Aceite de oliva", "Sal"),
            preparacion = listOf(
                "Dorar el pollo y el conejo troceados en la paella con aceite",
                "Añadir la judía y el garrofó y rehogar unos minutos",
                "Incorporar el tomate y el pimentón y sofreír",
                "Cubrir con agua, añadir el azafrán y la sal y cocer 20 minutos",
                "Repartir el arroz y cocer 18 minutos sin remover",
                "Dejar reposar 5 minutos tapada con un paño"
            ),
            imagen = R.drawable.primero_paella,
            favorita = true
        ),
        Receta(
            id = 4,
            titulo = "Gazpacho andaluz",
            tiempoMin = 15,
            dificultad = 1,
            tipo = TipoPlato.PRIMERO,
            ingredientes = listOf("1 kg de tomates maduros", "1 pimiento verde", "1 pepino", "1 diente de ajo", "50 g de pan del día anterior", "Aceite de oliva", "Vinagre de Jerez", "Sal"),
            preparacion = listOf(
                "Lavar y trocear los tomates, el pimiento y el pepino pelado",
                "Remojar el pan en agua y escurrirlo",
                "Triturar todo junto con el ajo, el aceite, el vinagre y la sal",
                "Colar si se quiere más fino y enfriar en la nevera al menos 2 horas"
            ),
            imagen = R.drawable.primero_gazpacho
        ),
        Receta(
            id = 5,
            titulo = "Salmorejo cordobés",
            tiempoMin = 20,
            dificultad = 2,
            tipo = TipoPlato.PRIMERO,
            ingredientes = listOf("1 kg de tomates maduros", "200 g de pan de telera", "1 diente de ajo", "150 ml de aceite de oliva", "2 huevos cocidos", "100 g de jamón serrano", "Sal"),
            preparacion = listOf(
                "Triturar los tomates y colarlos",
                "Añadir el pan troceado y el ajo y dejar que el pan se empape",
                "Triturar añadiendo el aceite poco a poco hasta que emulsione",
                "Salar y enfriar en la nevera",
                "Servir con huevo cocido y jamón picados por encima"
            ),
            imagen = R.drawable.primero_salmorejo
        ),
        Receta(
            id = 6,
            titulo = "Croquetas de jamón",
            tiempoMin = 90,
            dificultad = 4,
            tipo = TipoPlato.ENTRANTE,
            ingredientes = listOf("150 g de jamón serrano", "1 l de leche entera", "100 g de harina", "80 g de mantequilla", "1/2 cebolla", "2 huevos", "Pan rallado", "Nuez moscada", "Aceite para freír"),
            preparacion = listOf(
                "Pochar la cebolla picada en la mantequilla",
                "Añadir el jamón picado y la harina y tostar un par de minutos",
                "Incorporar la leche caliente poco a poco sin dejar de remover hasta tener una bechamel espesa",
                "Dejar enfriar la masa en la nevera varias horas",
                "Formar las croquetas, pasarlas por huevo y pan rallado",
                "Freír en aceite muy caliente hasta que estén doradas"
            ),
            imagen = R.drawable.entrante_croquetas,
            favorita = true
        ),
        Receta(
            id = 7,
            titulo = "Pan con tomate",
            tiempoMin = 5,
            dificultad = 1,
            tipo = TipoPlato.ENTRANTE,
            ingredientes = listOf("4 rebanadas de pan de payés", "2 tomates maduros", "1 diente de ajo", "Aceite de oliva", "Sal"),
            preparacion = listOf(
                "Tostar las rebanadas de pan",
                "Frotar el ajo sobre el pan tostado",
                "Restregar medio tomate sobre cada rebanada",
                "Aliñar con aceite y una pizca de sal"
            ),
            imagen = R.drawable.entrante_pan_con_tomate
        ),
        Receta(
            id = 8,
            titulo = "Pimientos de Padrón",
            tiempoMin = 10,
            dificultad = 1,
            tipo = TipoPlato.ENTRANTE,
            ingredientes = listOf("300 g de pimientos de Padrón", "Aceite de oliva", "Sal gruesa"),
            preparacion = listOf(
                "Lavar y secar bien los pimientos",
                "Calentar abundante aceite en una sartén",
                "Freír los pimientos hasta que la piel se ampolle, moviéndolos para que no se quemen",
                "Escurrir sobre papel y espolvorear con sal gruesa"
            ),
            imagen = R.drawable.entrante_pimientos_padron
        ),
        Receta(
            id = 9,
            titulo = "Flan de huevo",
            tiempoMin = 50,
            dificultad = 2,
            tipo = TipoPlato.POSTRE,
            ingredientes = listOf("4 huevos", "500 ml de leche", "100 g de azúcar", "1 vaina de vainilla", "Azúcar para el caramelo"),
            preparacion = listOf(
                "Hacer un caramelo con azúcar y cubrir el fondo de las flaneras",
                "Calentar la leche con la vainilla y dejar templar",
                "Batir los huevos con el azúcar y mezclar con la leche",
                "Verter en las flaneras y cocer al baño maría en el horno a 160 °C unos 40 minutos",
                "Enfriar en la nevera y desmoldar"
            ),
            imagen = R.drawable.postre_flan,
            favorita = true
        ),
        Receta(
            id = 10,
            titulo = "Churros",
            tiempoMin = 30,
            dificultad = 3,
            tipo = TipoPlato.POSTRE,
            ingredientes = listOf("250 g de harina", "250 ml de agua", "1 pizca de sal", "Aceite para freír", "Azúcar para espolvorear"),
            preparacion = listOf(
                "Hervir el agua con la sal",
                "Echar la harina de golpe y remover hasta tener una masa sin grumos",
                "Meter la masa en una churrera o manga con boquilla de estrella",
                "Freír tiras de masa en aceite muy caliente hasta que estén doradas",
                "Escurrir y espolvorear con azúcar"
            ),
            imagen = R.drawable.postre_churros
        ),
        Receta(
            id = 11,
            titulo = "Horchata de chufa",
            tiempoMin = 25,
            dificultad = 2,
            tipo = TipoPlato.BEBIDA,
            ingredientes = listOf("250 g de chufas", "1 l de agua", "120 g de azúcar", "1 rama de canela", "Piel de limón"),
            preparacion = listOf(
                "Remojar las chufas en agua durante 24 horas",
                "Escurrirlas y triturarlas con el litro de agua",
                "Dejar reposar con la canela y la piel de limón una hora en la nevera",
                "Colar con un paño apretando bien",
                "Añadir el azúcar, remover y servir muy fría"
            ),
            imagen = R.drawable.bebida_horchata
        ),
        Receta(
            id = 12,
            titulo = "Sangría",
            tiempoMin = 15,
            dificultad = 1,
            tipo = TipoPlato.BEBIDA,
            ingredientes = listOf("1 botella de vino tinto", "1 naranja", "1 melocotón", "1 limón", "2 cucharadas de azúcar", "1 rama de canela", "500 ml de gaseosa", "Hielo"),
            preparacion = listOf(
                "Trocear la fruta y ponerla en una jarra",
                "Añadir el vino, el azúcar y la canela",
                "Dejar macerar en la nevera al menos 2 horas",
                "Añadir la gaseosa y el hielo justo antes de servir"
            ),
            imagen = R.drawable.bebida_sangria,
            favorita = true
        )
    )
}