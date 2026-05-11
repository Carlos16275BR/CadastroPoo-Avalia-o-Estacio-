package model;
import java.io.*;
import java.util.ArrayList;
 
public class PessoaJuridicaRepo {
 
    private ArrayList<PessoaJuridica> lista = new ArrayList<>();
 
    // Inserir uma nova PessoaJuridica
    public void inserir(PessoaJuridica pj) {
        lista.add(pj);
    }
 
    // Alterar uma PessoaJuridica existente pelo id
    public void alterar(PessoaJuridica pj) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == pj.getId()) {
                lista.set(i, pj);
                return;
            }
        }
    }
 
    // Excluir uma PessoaJuridica pelo id
    public void excluir(int id) {
        lista.removeIf(p -> p.getId() == id);
    }
 
    // Obter uma PessoaJuridica pelo id
    public PessoaJuridica obter(int id) {
        for (PessoaJuridica pj : lista) {
            if (pj.getId() == id) {
                return pj;
            }
        }
        return null;
    }
 
    // Retornar todos os registros
    public ArrayList<PessoaJuridica> obterTodos() {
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
            lista = (ArrayList<PessoaJuridica>) ois.readObject();
        }
    }
}