package org.example;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;



public class App {
  private static ArrayList<Book> biblioteca = new ArrayList<>();
  static Scanner scan = new Scanner(System.in);

  public static void main(String[] args) {

    Book book0 = new Book("Java: Como programar","PJ DEITEL Harvey Deitel", 2012);
    Book book1 = new Book("Pequeno Principe", "Maquiavel", 1890);
    Book book2 = new Book("Biblia","Jesus Cristo", 33);
    Book book3= new Book("Harry Potter","J. K. Rowling",1998);

    biblioteca.add(book0);
    biblioteca.add(book1);
    biblioteca.add(book2);
    biblioteca.add(book3);
    int i=0;
    while (i<1){
      System.out.println("O QUE DESEJA FAZER");
      System.out.printf(" 1- Ver todos os livros %n" +
              " 2- Emprestar algum livro %n" +
              " 3- Doar um livro %n " +
              "4- Pesquisar por Autor %n" +
              " 5- SAIR %n");
      int decida= scan.nextInt();
      scan.nextLine();
      switch (decida){
        case 1:
          listar();
          break;
        case 2:
          emprestar();
          break;
        case 3:
          doar();
          break;
        case 4:
          pesquisar();
        case 5:
          i++;
          break;

        default:
          System.out.println("Digite novamente!! ");
      }
    }
  }

  static void listar(){
    carregarBiblioteca();
    for (int i = 0; i < biblioteca.size(); i++) {
      Book livro = biblioteca.get(i);
      System.out.println("-----------------------------------------------------");
      System.out.println(livro.getTitle());
      System.out.println(livro.getAutor());
      System.out.println(livro.getAge());
    }
  }

  static void emprestar(){
    System.out.println("Digite o id do livro: ");
    int id= scan.nextInt();
    biblioteca.remove(id);
  }
  static void doar(){
    Book book4= new Book(null,null, 0);
    System.out.println("Digite o nome do livro: ");
    String titulo= scan.nextLine();
    book4.setTitle(titulo);
    System.out.println("Digite o nome do autor: ");
    String autor = scan.nextLine();
    book4.setAutor(autor);
    System.out.println("Digite o ano em que foi lamçado esse livro: ");
    int ano= scan.nextInt();
    book4.setAge(ano);
    biblioteca.add(book4);
    salvarBiblioteca();
  }
  public static void pesquisar(){
    List<Book> encontrados = new ArrayList<>();
    System.out.println("\n__Buscar__");
    System.out.println("Digite o nome termo: ");
    String termo= scan.nextLine().toLowerCase();
    for (Book book:biblioteca){
      if (book.getTitle().toLowerCase().contains(termo) || book.getAutor().toLowerCase().contains(termo)){
        encontrados.add(book);
      }
    }
    if (encontrados.isEmpty()){
      System.out.println("NENHUM LIVRO FOI ENCONTRADO");
    }
    else{
      System.out.println(encontrados.size()+" livros encontrados");
      for (int i = 0; i < encontrados.size(); i++) {
        Book livro = encontrados.get(i);
        System.out.println("-----------------------------------------------------");
        System.out.println(livro.getTitle());
        System.out.println(livro.getAutor());
        System.out.println(livro.getAge());
      }
    }
  }
  static void salvarBiblioteca(){
    Gson gson= new Gson();
    try(FileWriter fileWriter= new FileWriter("biblioteca.json")) {
      gson.toJson(biblioteca,fileWriter);
      System.out.println("Salvado com sucesso");

    } 
    catch (IOException e) {
      System.out.println("ERRO AO SALVAR:"+ e.getMessage());
    }
  }
  static void carregarBiblioteca() {
    Gson gson = new Gson();
    try (FileReader reader = new FileReader("biblioteca.json")) {
        Type listType = new TypeToken<ArrayList<Book>>() {}.getType();
        biblioteca = gson.fromJson(reader, listType);
        System.out.println("📚 Biblioteca carregada com sucesso!");
    }
    catch (IOException e) {
      System.out.println("Nenhuma biblioteca encontrada. Iniciando nova.");
    }
  }
}