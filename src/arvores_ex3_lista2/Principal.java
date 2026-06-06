package arvores_ex3_lista2;

import br.edu.fateczl.arvore.inteiro.ArvoreChar.ArvoreChar;

public class Principal {

	public static void main(String[] args) {
		ArvoreChar arvore = new ArvoreChar();
		
		char[] vetor = {'k','d','b','c','f','m','l','t','p','r','z'};
		
		for(char i : vetor) {
			arvore.insert(i);
		}
		
		try {
			arvore.prefixSearch();
			System.out.println(" ");
			arvore.infixSearch();
			System.out.println(" ");
			arvore.postfixSearch();
			
			arvore.remove('m');
			
			System.out.println(" ");
			System.out.println("Depois da remocao: ");
			arvore.prefixSearch();
			System.out.println(" ");
			arvore.infixSearch();
			System.out.println(" ");
			arvore.postfixSearch();
			
			System.out.println(" ");
			
			arvore.search('r');
			
		}catch(Exception e) {
			System.err.println(e.getMessage());
		}

	}

}
