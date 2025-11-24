package hkapp;

import java.util.*;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Map<Integer, Book> books = new LinkedHashMap<>();
    private static int nextId = 1;

    public static void main(String[] args) {
        printHelloKittyBanner();
        seedSampleBooks();
        while (true) {
            System.out.println("\n--- Hello Kitty Biblioteca ---");
            System.out.println("1) Añadir libro (tema Hello Kitty)"); 
            System.out.println("2) Listar libros"); 
            System.out.println("3) Prestar libro (simulación)"); 
            System.out.println("4) Devolver libro (simulación)"); 
            System.out.println("5) Mostrar libros prestados"); 
            System.out.println("0) Salir"); 
            System.out.print("Elige una opción: ");
            String opt = scanner.nextLine().trim();
            switch (opt) {
                case "1": addBook(); break;
                case "2": listBooks(); break;
                case "3": lendBook(); break;
                case "4": returnBook(); break;
                case "5": showLent(); break;
                case "0": System.out.println("¡Adiós!"); System.exit(0);
                default: System.out.println("Opción inválida, intenta de nuevo."); 
            }
        }
    }

    private static void printHelloKittyBanner() {
        System.out.println("\n  _   _      _ _           _  _  _       _   _ _  "); 
        System.out.println(" | | | | ___| | | ___  ___| |\| || |__ _| |_(_) |_"); 
        System.out.println(" | |_| |/ _ \ | |/ _ \/ __| . ` || / _` | __| | __|"); 
        System.out.println(" |  _  |  __/ | |  __/\__ \ |\  || | (_| | |_| | |_ "); 
        System.out.println(" |_| |_|\___|_|_|\___||___/_| \_||_|\__,_|\__|_|\__|");
        System.out.println("             Hello Kitty Biblioteca \n"); 
    }

    private static void seedSampleBooks() {
        addBookInternal("Hello Kitty Adventures", "Yuko Shimizu", 2010, 3);
        addBookInternal("Sanrio Stories", "Sanrio Team", 2015, 2);
    }

    private static void addBook() {
        System.out.print("Título: ");
        String title = scanner.nextLine().trim();
        if (title.isEmpty()) { System.out.println("Título vacío, cancelado."); return; }
        System.out.print("Autor: ");
        String author = scanner.nextLine().trim();
        System.out.print("Año: ");
        String yearS = scanner.nextLine().trim();
        Integer year = null;
        try { if (!yearS.isEmpty()) year = Integer.parseInt(yearS); } catch (NumberFormatException e) {}
        System.out.print("Copias: ");
        int copies = 1;
        try { copies = Integer.parseInt(scanner.nextLine().trim()); } catch (Exception e) { copies = 1; }
        addBookInternal(title, author.isEmpty() ? "Desconocido" : author, year, copies);
        System.out.println("¡Libro añadido con el espíritu de Hello Kitty!");
    }

    private static void addBookInternal(String title, String author, Integer year, int copies) {
        Book b = new Book(nextId++, title, author, year, copies, copies);
        books.put(b.getId(), b);
    }

    private static void listBooks() {
        System.out.println("\nLista de libros:"); 
        books.values().forEach(b -> System.out.println(b));
    }

    private static void lendBook() {
        System.out.print("ID del libro a prestar: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            Book b = books.get(id);
            if (b == null) { System.out.println("Libro no encontrado."); return; }
            if (b.getAvailable() <= 0) { System.out.println("No hay copias disponibles."); return; }
            System.out.print("Nombre del fan que toma el libro: ");
            String name = scanner.nextLine().trim();
            b.setAvailable(b.getAvailable() - 1);
            b.getLentTo().add(name);
            System.out.println("¡Préstamo realizado! Que lo disfrute ");
        } catch (NumberFormatException e) {
            System.out.println("ID inválido."); 
        }
    }

    private static void returnBook() {
        System.out.print("ID del libro a devolver: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            Book b = books.get(id);
            if (b == null) { System.out.println("Libro no encontrado."); return; }
            if (b.getLentTo().isEmpty()) { System.out.println("No hay registros de préstamos para este libro."); return; }
            System.out.println("Préstamos actuales: " + b.getLentTo());
            System.out.print("Nombre del fan que devuelve: ");
            String name = scanner.nextLine().trim();
            if (b.getLentTo().remove(name)) {
                b.setAvailable(b.getAvailable() + 1);
                System.out.println("Devolución registrada. Gracias ");
            } else {
                System.out.println("Nombre no encontrado en préstamos."); 
            }
        } catch (NumberFormatException e) {
            System.out.println("ID inválido."); 
        }
    }

    private static void showLent() {
        System.out.println("\nLibros prestados actualmente:"); 
        books.values().stream().filter(b -> !b.getLentTo().isEmpty()).forEach(b -> {
            System.out.println(b.getId() + ") " + b.getTitle() + " - Prestado a: " + b.getLentTo());
        });
    }

    // Book inner class
    static class Book {
        private final int id;
        private final String title;
        private final String author;
        private final Integer year;
        private final int total;
        private int available;
        private final List<String> lentTo = new ArrayList<>();

        public Book(int id, String title, String author, Integer year, int total, int available) {
            this.id = id; this.title = title; this.author = author; this.year = year; this.total = total; this.available = available;
        }
        public int getId() { return id; }
        public String getTitle() { return title; }
        public int getAvailable() { return available; }
        public void setAvailable(int a) { this.available = a; }
        public List<String> getLentTo() { return lentTo; }
        @Override public String toString() {
            return String.format("[%d] %s — %s (%s) Copias: %d disponibles: %d", id, title, author, year == null ? "?" : year, total, available);
        }
    }
}
