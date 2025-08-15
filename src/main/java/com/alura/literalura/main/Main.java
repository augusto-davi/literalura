package com.alura.literalura.main;

import com.alura.literalura.model.*;
import com.alura.literalura.repository.*;
import com.alura.literalura.service.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class Main {
    private final Scanner keyboard = new Scanner(System.in);
    private final ConsumoAPI consumoAPI = new ConsumoAPI();
    private final ConversorDados conversorDados = new ConversorDados();
    private final ILivroRepo bookRepository;
    private final IAutorRepo authorRepository;

    public Main(ILivroRepo bookRepository, IAutorRepo authorRepository) { this.bookRepository = bookRepository; this.authorRepository = authorRepository; }

    public void start() {
        var option = -1;

        while (option != 0) {
            var menu = """
                    Escolha o número de sua opção
                    
                    1 - Buscar livro pelo título
                    2 - Listar livros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos em um determinado ano
                    5 - Listar livros em um determinado idioma           
                    0 - Exit
                    """;

            System.out.println(menu);

            if (keyboard.hasNextInt()) {
                option = keyboard.nextInt();
                keyboard.nextLine();

                switch (option) {
                    case 1:
                        searchBookByTitle();
                        break;
                    case 2:
                        listRegisteredBooks();
                        break;
                    case 3:
                        listRegisteredAuthors();
                        break;
                    case 4:
                        ListAuthorsAliveInAGivenYear();
                        break;
                    case 5:
                        listBooksByLanguage();
                        break;
                    case 0:
                        System.out.println("\nFechando a aplicação...");
                        break;
                    default:
                        System.out.println("\nOpção inválida");
                }

            } else {
                System.out.println("\nValor inválido");
                keyboard.next();
            }
        }
    }

    @Transactional
    private void searchBookByTitle() {
        String BASE_URL = "https://gutendex.com/books/?search=";
        System.out.println("\nDigite o nome do livro:");
        var title = keyboard.nextLine();

        if (!title.isBlank() && !isANumber(title)) {

            var json = consumoAPI.obterDados(BASE_URL + title.replace(" ", "%20"));
            var data = conversorDados.obtainData(json, DadosRecord.class);
            Optional<LivroRecord> searchBook = data.results()
                    .stream()
                    .filter(b -> b.title().toLowerCase().contains(title.toLowerCase()))
                    .findFirst();

            if (searchBook.isPresent()) {
                LivroRecord livroRecord = searchBook.get();

                if (!verifiedBookExistence(livroRecord)) {
                    Livro book = new Livro(livroRecord);
                    AutorRecord autorRecord = livroRecord.author().getFirst();
                    Optional<Autor> optionalAuthor = authorRepository.findByName(autorRecord.name());

                    if (optionalAuthor.isPresent()) {
                        Autor existingAuthor = optionalAuthor.get();
                        book.setAuthor(existingAuthor);
                        existingAuthor.getBooks().add(book);
                        authorRepository.save(existingAuthor);
                    } else {
                        Autor newAuthor = new Autor(autorRecord);
                        book.setAuthor(newAuthor);
                        newAuthor.getBooks().add(book);
                        authorRepository.save(newAuthor);
                    }

                    bookRepository.save(book);

                } else {
                    System.out.println("\nLivro já adicionado");
                }

            } else {
                System.out.println("\nLivro não encontrado");
            }

        } else {
            System.out.println("\nValor inválido");
        }

    }

    private void listRegisteredBooks() {
        List<Livro> books = bookRepository.findAll();

        if(!books.isEmpty()) {
            System.out.println("\nLivros registrados");
            books.forEach(System.out::println);
        } else {
            System.out.println("\nNenhum livro registrado");
        }

    }

    private void listRegisteredAuthors() {
        List<Autor> authors = authorRepository.findAll();

        if(!authors.isEmpty()) {
            System.out.println("\nAutores Registrados");
            authors.forEach(System.out::println);
        } else {
            System.out.println("\nNenhum autor registrado");
        }

    }

    private boolean verifiedBookExistence(LivroRecord livroRecord) {
        Livro book = new Livro(livroRecord);
        return bookRepository.verifiedBDExistence(book.getTitle());
    }

    private void ListAuthorsAliveInAGivenYear() {
        System.out.println("\nDigite o ano: ");

        if (keyboard.hasNextInt()) {
            var year = keyboard.nextInt();
            List<Autor> authors = authorRepository.findAuthorsAlive(year);

            if (!authors.isEmpty()) {
                System.out.println("\nAutores vivos no ano " + year);
                authors.forEach(System.out::println);
            } else {
                System.out.println("\nSelecione outro ano.");
            }

        } else {
            System.out.println("\nValor inválido");
            keyboard.next();
        }

    }

    private void listBooksByLanguage() {
        var option = -1;
        String language = "";

        System.out.println("\nSelecione a linguagem");
        var languagesMenu = """
               \n
               1 - English
               2 - French
               3 - Portuguese
               """;

        System.out.println(languagesMenu);

        if (keyboard.hasNextInt()) {
            option = keyboard.nextInt();

            switch (option) {
                case 1:
                    language = "en";
                    break;
                case 2:
                    language = "fr";
                    break;
                case 3:
                    language = "pt";
                    break;
                default:
                    System.out.println("\nOpção inválida");
            }

            System.out.println("\nLivros registrados:");
            List<Livro> books = bookRepository.findBooksByLanguage(language);

            if (!books.isEmpty()) {
                books.forEach(System.out::println);
            } else {
                System.out.println("\nSelecione outro idioma.");
            }

        } else {
            System.out.println("\nValor inválido");
            keyboard.next();
        }

    }

    private boolean isANumber(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }


}
