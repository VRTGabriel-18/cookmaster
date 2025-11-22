package cookmaster;

import cookmaster.modelo.Ingrediente;
import cookmaster.modelo.LibroRecetas;
import cookmaster.modelo.Paso;
import cookmaster.modelo.Receta;
import cookmaster.modelo.TipoReceta;
import cookmaster.modelo.Util.Validador;

public class Main {
    private static LibroRecetas libro = LibroRecetas.getInstance();

    public static void main(String[] args) {
        System.out.println("CookMaster – Sistema de Recetas ===\n");

        // Crear recetas de ejemplo
        crearRecetaTiramisu();
        crearRecetaLimonada();
        
        // Mostrar resumen
        libro.mostrarRecetasRegistradas();
        libro.mostrarDetallesLibro();
        
        // Menú interactivo
        menuInteractivo();
    }

    private static void crearRecetaTiramisu() {
        System.out.println("Creando receta de tipo: POSTRE");
        
        Receta tiramisu = new Receta.Builder()
                .setNombre("Tiramisú")
                .setTipo(TipoReceta.POSTRE)
                .setTiempoPreparacion(40)
                .setNivelDulce("Medio")
                .agregarIngrediente(new Ingrediente("Café", 200, "ml"))
                .agregarIngrediente(new Ingrediente("Mascarpone", 250, "g"))
                .agregarIngrediente(new Ingrediente("Huevos", 3, "unidades"))
                .agregarIngrediente(new Ingrediente("Azúcar", 80, "g"))
                .agregarPaso(new Paso(1, "Preparar el café fuerte y dejar enfriar."))
                .agregarPaso(new Paso(2, "Separar yemas y claras. Batir las yemas con el azúcar hasta obtener una mezcla pálida."))
                .agregarPaso(new Paso(3, "Mezclar el queso mascarpone con las yemas azucaradas hasta integrar."))
                .agregarPaso(new Paso(4, "Humedecer los bizcochos en café y formar capas alternando con la crema de mascarpone."))
                .agregarPaso(new Paso(5, "Refrigerar al menos 3 horas y espolvorear cacao antes de servir."))
                .build();

        libro.agregarReceta(tiramisu);
    }

    private static void crearRecetaLimonada() {
        System.out.println("Creando receta de tipo: BEBIDA");
        
        Receta limonada = new Receta.Builder()
                .setNombre("Limonada Natural")
                .setTipo(TipoReceta.BEBIDA)
                .setTiempoPreparacion(10)
                .setEsFrio(true)
                .agregarIngrediente(new Ingrediente("Limones", 4, "unidades"))
                .agregarIngrediente(new Ingrediente("Azúcar", 100, "g"))
                .agregarIngrediente(new Ingrediente("Agua", 1, "litro"))
                .agregarPaso(new Paso(1, "Exprimir los limones para obtener el jugo."))
                .agregarPaso(new Paso(2, "Mezclar el jugo de limón con el azúcar y revolver hasta disolver."))
                .agregarPaso(new Paso(3, "Agregar el agua y mezclar bien."))
                .agregarPaso(new Paso(4, "Servir con hielo y decorar con rodajas de limón."))
                .build();

        libro.agregarReceta(limonada);
    }

    private static void menuInteractivo() {
        boolean continuar = true;
        
        while (continuar) {
            System.out.println("\n=== MENÚ COOKMASTER ===");
            System.out.println("1. Ver recetas registradas");
            System.out.println("2. Ver detalles de una receta");
            System.out.println("3. Crear nueva receta");
            System.out.println("4. Salir");
            
            int opcion = Validador.leerEntero("Seleccione una opción: ");
            
            switch (opcion) {
                case 1:
                    libro.mostrarRecetasRegistradas();
                    break;
                case 2:
                    mostrarDetallesReceta();
                    break;
                case 3:
                    crearNuevaReceta();
                    break;
                case 4:
                    continuar = false;
                    System.out.println("¡Gracias por usar CookMaster!");
                    break;
                default:
                    System.out.println("Opción no válida. Por favor seleccione 1-4.");
            }
        }
    }

    private static void mostrarDetallesReceta() {
        libro.mostrarRecetasRegistradas();
        if (libro.getTotalRecetas() > 0) {
            int numero = Validador.leerEntero("\nIngrese el número de la receta a ver: ");
            if (numero >= 1 && numero <= libro.getTotalRecetas()) {
                Receta receta = libro.getRecetas().get(numero - 1);
                receta.mostrarDetalles();
            } else {
                System.out.println("Número de receta no válido.");
            }
        }
    }

    private static void crearNuevaReceta() {
        System.out.println("\n--- Crear Nueva Receta ---");
        
        String nombre = Validador.leerString("Nombre de la receta: ");
        
        System.out.println("Tipo de receta:");
        System.out.println("1. POSTRE");
        System.out.println("2. PLATO_FUERTE");
        System.out.println("3. BEBIDA");
        int tipoOp = Validador.leerEntero("Seleccione el tipo (1-3): ");
        
        TipoReceta tipo;
        switch (tipoOp) {
            case 1: tipo = TipoReceta.POSTRE; break;
            case 2: tipo = TipoReceta.PLATO_FUERTE; break;
            case 3: tipo = TipoReceta.BEBIDA; break;
            default: 
                System.out.println("Tipo no válido. Se usará POSTRE por defecto.");
                tipo = TipoReceta.POSTRE;
        }
        
        int tiempo = Validador.leerEntero("Tiempo de preparación (minutos): ");
        
        // Crear builder
        Receta.Builder builder = new Receta.Builder()
                .setNombre(nombre)
                .setTipo(tipo)
                .setTiempoPreparacion(tiempo);
        
        // Atributos específicos por tipo
        switch (tipo) {
            case POSTRE:
                String nivelDulce = Validador.leerString("Nivel de dulce (Bajo/Medio/Alto): ");
                builder.setNivelDulce(nivelDulce);
                break;
            case BEBIDA:
                boolean esFrio = Validador.leerSiNo("¿Es bebida fría? (S/N): ");
                builder.setEsFrio(esFrio);
                break;
            case PLATO_FUERTE:
                boolean esPicante = Validador.leerSiNo("¿Es picante? (S/N): ");
                builder.setEsPicante(esPicante);
                break;
        }
        
        // Ingredientes
        System.out.println("\n--- Ingredientes ---");
        boolean agregarMas = true;
        while (agregarMas) {
            String nomIng = Validador.leerString("Nombre del ingrediente: ");
            double cant = Validador.leerDouble("Cantidad: ");
            String unidad = Validador.leerString("Unidad: ");
            
            builder.agregarIngrediente(new Ingrediente(nomIng, cant, unidad));
            
            agregarMas = Validador.leerSiNo("¿Agregar otro ingrediente? (S/N): ");
        }
        
        // Pasos
        System.out.println("\n--- Pasos de Preparación ---");
        int numPaso = 1;
        boolean agregarPasos = true;
        while (agregarPasos) {
            String descPaso = Validador.leerString("Descripción del paso " + numPaso + ": ");
            builder.agregarPaso(new Paso(numPaso, descPaso));
            numPaso++;
            
            agregarPasos = Validador.leerSiNo("¿Agregar otro paso? (S/N): ");
        }
        
        try {
            Receta nuevaReceta = builder.build();
            libro.agregarReceta(nuevaReceta);
            System.out.println("¡Receta creada exitosamente!");
        } catch (IllegalStateException e) {
            System.out.println("Error al crear la receta: " + e.getMessage());
        }
    }
}