package org.example.app_com_interface;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class CadastroController {
    @FXML
    TextField txtNome ;

    @FXML
    TextField txtEmail ;

    @FXML
    PasswordField txtSenha;

    CadastroDAO cadastroDAO = new CadastroDAO();

    @FXML
    PasswordField txtConfirmarSenha;


    @FXML
    Button btnVoltar;

    @FXML
    Button btnCadastrar;

    @FXML
    protected void voltar() throws Exception {
        HelloApplication.trocadorDeTelas("hello-view.fxml");
    }

    @FXML
    protected void cadastrar(){
        String nome = txtNome.getText();
        String email = txtEmail.getText();
        String senha = txtSenha.getText();
        String confirmarSenha = txtConfirmarSenha.getText();
        if()
    }
}
