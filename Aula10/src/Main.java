import com.mycompany.aula10.animais.Animal;
import com.mycompany.aula10.meuPacote.Saudacoes;
import com.mycompany.aula10.escola.*;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Pessoa> pessoas = new ArrayList<>();

        Pessoa p1 = new Pessoa("Jose", 19);
        Pessoa p2 = new Pessoa("João", 22);
        Pessoa p3 = new Pessoa("Maria", 53);
        Pessoa p4 = new Pessoa("David", 67);

        pessoas.add(p1);
        pessoas.add(p2);
        pessoas.add(p3);
        pessoas.add(p4);

        System.out.println(pessoas);
        System.out.println(
                pessoas.contains(new Pessoa("Jose", 19))
        );

        if(p1.equals(p2)) {
            System.out.println("a");
        }

        Set<Pessoa> setPessoas = new HashSet();
        setPessoas.add(p1);
        setPessoas.add(p2);
        setPessoas.add(p3);
        setPessoas.add(p4);
        System.out.println(setPessoas);

        //---HashMap

        Map<String, Pessoa> mapPessoas = new HashMap();
        mapPessoas.put("$" + p1.getNome(), p1);
        mapPessoas.put("$" + p2.getNome(), p2);
        mapPessoas.put("$" + p3.getNome(), p3);
        mapPessoas.put("$" + p4.getNome(), p4);

        System.out.println(mapPessoas);
        System.out.println(mapPessoas.get("$David"));

        // Segunda parte, pacotes e visibilidades

        Saudacoes s = new Saudacoes();
        s.dizOi();

        Animal a = new Animal();
        a.especie = "Cobra";

        Aluno aa = new Aluno("Tiago");
    }

}