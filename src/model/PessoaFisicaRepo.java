package model;
import java.io.*;
import java.util.ArrayList;
 
public class PessoaFisicaRepo {
 
    private ArrayList<PessoaFisica> lista = new ArrayList<>();
 
    // Inserir uma nova PessoaFisica
    public void inserir(PessoaFisica pf) {
        lista.add(pf);
    }
 
    // Alterar uma PessoaFisica existente pelo id
    public void alterar(PessoaFisica pf) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == pf.getId()) {
                lista.set(i, pf);
                return;
            }
        }
    }
 
    // Excluir uma PessoaFisica pelo id
    public void excluir(int id) {
        lista.removeIf(p -> p.getId() == id);
    }
 
    // Obter uma PessoaFisica pelo id
    public PessoaFisica obter(int id) {
        for (PessoaFisica pf : lista) {
            if (pf.getId() == id) {
                return pf;
            }
        }
        return null;
    }
 
    // Retornar todos os registros
    public ArrayList<PessoaFisica> obterTodos() {
        return lista;
    }
 
    // Persistir (salvar) os dados em arquivo binário
    public void persistir(String arquivo) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(arquivo))) {
            oos.writeObject(lista);
        }
    }
 
    // Recuperar os dados de um arquivo binário
    @SuppressWarnings("unchecked")
    public void recuperar(String arquivo) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo))) {
            lista = (ArrayList<PessoaFisica>) ois.readObject();
        }
    }
}