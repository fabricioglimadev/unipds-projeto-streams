import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class MainClass {

  public static void main(String[] args) {

    List<Veiculo> lista = new ArrayList<>() {{
        add(new Veiculo("Corsa", "Cinza", 25000, 1998, 160));
        add(new Veiculo("Corolla", "Prata", 70000, 2020, 200));
        add(new Veiculo("Corolla", "Preto", 100000, 2023, 210));
        add(new Veiculo("X1", "Branco", 250000, 2023, 250));
        add(new Veiculo("GLA200", "Prata", 300000, 2025, 280));
      }};

    lista.stream().forEach(v -> {
      System.out.println(v);
    });

    List<Veiculo> ordenadaImutavel = lista.stream()
//            .sorted(Comparator.comparing(Veiculo::getMarca))
//            .sorted(Comparator.comparing(v -> v.getMarca()))
            .sorted(Comparator.comparing(Veiculo::getMarca).reversed())
            .toList();//Lista imutável
    System.out.println(ordenadaImutavel);

    List<Veiculo> ordenadaMutavel = lista.stream()
//            .sorted(Comparator.comparing(Veiculo::getMarca))
//            .sorted(Comparator.comparing(v -> v.getMarca()))
            .sorted(Comparator.comparing(Veiculo::getMarca).reversed())
            .collect(Collectors.toList());//Lista mutável
    System.out.println(ordenadaMutavel);

    List<Veiculo> corollas = lista.stream()
            .filter(v -> v.getMarca()
                    .equalsIgnoreCase("corolla"))
            .toList();
    System.out.println(corollas);

    double precoMedio = lista.stream().mapToDouble(Veiculo::getPreco).average().orElse(0.0);
    System.out.println("Preço médio: " + precoMedio);
    double maximo = lista.stream().mapToDouble(Veiculo::getPreco).max().orElse(0.0);
    System.out.println("Preço máximo: " + maximo);
    double minimo = lista.stream().mapToDouble(Veiculo::getPreco).min().getAsDouble();
    System.out.println("Preço mínimo: " + minimo);

    double mediaDosCorollas = lista.stream()
            .filter(v -> v.getMarca().equalsIgnoreCase("corolla"))
            .mapToDouble(Veiculo::getPreco)
            .average().orElse(0.0);
    System.out.println("Médias dos corollas: " + mediaDosCorollas);


    List<Veiculo> listaCorolla = lista.stream()
            .filter(v -> v.getMarca().equalsIgnoreCase("corolla"))
            .map(v -> converterParaMaiusculo(v))//Transformação
            .toList();//List imutável
    System.out.println(listaCorolla);


  }

  public static Veiculo converterParaMaiusculo(Veiculo v){
    return new Veiculo(v.getMarca().toUpperCase(),
                       v.getCor().toUpperCase(),
                       v.getPreco(),
                       v.getAno(),
                       v.getVelMaxima());
  }


}
