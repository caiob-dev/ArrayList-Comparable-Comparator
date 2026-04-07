package br.com.alura.screenmatch;

import br.com.alura.screenmatch.modelos.Filme;
import br.com.alura.screenmatch.modelos.Serie;
import br.com.alura.screenmatch.modelos.Titulo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class PrincipalComListas {
    public void main(String[] args) {
    Filme meuFilme = new Filme("O poderoso chefão", 1970);
    meuFilme.avalia(8);

    Filme outroFilme = new Filme("Avatar", 2023);
        outroFilme.avalia(7);

    Filme filmeDoCaio = new Filme("Avengers end game", 2019);
        filmeDoCaio.avalia(10);

    Serie lost = new Serie("Lost", 2000);
        lost.avalia(8);

    ArrayList<Titulo> lista = new ArrayList<>();
        lista.add(filmeDoCaio);
        lista.add(meuFilme);
        lista.add(outroFilme);
        lista.add(lost);

    for (Titulo item : lista) {
        System.out.println(item.getNome());
        if (item instanceof Filme filme && filme.getClassificacao() > 2) {
            System.out.println("Classificação: " + filme.getClassificacao());
        }
       // Filme filme = (Filme) item;
        //System.out.println("Classificação: " + filme.getClassificacao());
    }
        System.out.println("Antes da ordenação: " + lista);
        Collections.sort(lista);
        System.out.println("Depois da ordenação: " + lista);

        lista.sort(Comparator.comparing(Titulo::getAnoDeLancamento));
        System.out.println(lista);

        //lista.forEach(item -> System.out.println(item));
    }
}
