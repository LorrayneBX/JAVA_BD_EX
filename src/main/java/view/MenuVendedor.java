package view;

import Model.Vendedor;
import dao.VendedorDAO;

import static javax.swing.JOptionPane.INFORMATION_MESSAGE;
import static javax.swing.JOptionPane.showInputDialog;

public class MenuVendedor {
    public void menu(){
        String[] item = {"Cadastrar","Listar","Pesquisar", "Atualizar","Excluir","Sair"};
        String opcao;

        do {
            opcao = (String) showInputDialog(null,"Selecione uma opção",
                    "Menu Vendedor", INFORMATION_MESSAGE,null, item, item[0]);

            switch (opcao.toLowerCase()){
                case "inserir" -> inserir();
            }
        }
        while (!opcao.toLowerCase().equals("sair"));

    }

    public void inserir(){
        Vendedor vendedor = new Vendedor();
        String nome = showInputDialog("Nome");
        vendedor.setNome(nome);
        new VendedorDAO().inserir(vendedor);
    }
}
