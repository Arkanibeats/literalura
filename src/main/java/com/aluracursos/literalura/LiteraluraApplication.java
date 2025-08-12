package com.aluracursos.literalura;



import com.aluracursos.literalura.service.LibroService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Scanner;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {
	private final LibroService libroService;

	public LiteraluraApplication(LibroService libroService) {
		this.libroService = libroService;
	}

	public static void main(String[] args) {
		SpringApplication.run(LiteraluraApplication.class, args);
	}

	@Override
	public void run(String... args) {
		Scanner scanner = new Scanner(System.in);
		int opcion = -1;

		while (opcion != 6) {
			System.out.println("\n📚 Menú LiterAlura:");
			System.out.println("1. Buscar libros por término");
			System.out.println("2. Listar libros registrados");
			System.out.println("3. Listar autores registrados");
			System.out.println("4. Listar autores vivos en un año");
			System.out.println("5. Salir");

			try {
				opcion = Integer.parseInt(scanner.nextLine());
				switch (opcion) {
					case 1 -> {
						System.out.print("🔎 Ingresa el término de búsqueda: ");
						String termino = scanner.nextLine();
						libroService.buscarYGuardarLibros(termino);
					}
					case 2 -> libroService.listarLibros();
					case 3 -> libroService.listarAutoresRegistrados();
					case 4 -> {
						System.out.print("📅 Ingresa el año: ");
						int año = Integer.parseInt(scanner.nextLine());
						libroService.listarAutoresVivosEn(año);
					}
					case 5 -> System.out.println("👋 ¡Hasta luego!");
					default -> System.out.println("❗ Opción inválida.");
				}
			} catch (NumberFormatException e) {
				System.out.println("⚠️ Ingresa un número válido.");
			}
		}
	}
}