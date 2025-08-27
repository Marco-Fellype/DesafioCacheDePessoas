package Desafio;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		List<Pessoa> banco = new ArrayList<>();
	       List<Pessoa> cache = new LinkedList<>();
	       Scanner sc = new Scanner(System.in);

	       banco.add(new Pessoa(1, "Ana", 30));
	       banco.add(new Pessoa(2, "Carlos", 25));
	       banco.add(new Pessoa(3, "Maria", 28));

	       while (true) {
	           System.out.print("Digite um ID de pessoa: ");
	           int id = sc.nextInt();

	           Pessoa pessoaCache = cache.stream()
	                   .filter(pessoa -> pessoa.getId() == id)
	                   .findFirst()
	                   .orElse(null);

	           if (pessoaCache != null) {
	               System.out.println("Pessoa encontrada no cache: " + pessoaCache);
	           } else {
	             
	               Pessoa pessoaBanco = banco.stream()
	                       .filter(pessoa -> pessoa.getId() == id)
	                       .findFirst()
	                       .orElse(null);

	               if (pessoaBanco != null) {
	                   System.out.println("Pessoa buscada no banco e adicionada ao cache: " + pessoaBanco);

	                   if (cache.size() == 10) {
	                       cache.removeFirst();
	                   }

	                   cache.add(pessoaBanco);
	               } else {
	                   System.out.println("Pessoa não encontrada no banco.");
	               }
	           }
	       }
	   }
	
	}


