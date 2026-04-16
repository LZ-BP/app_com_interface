package org.example.app_com_interface;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.util.Duration;

import java.util.Random;import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.util.Duration;

import java.util.Random;

public class CadastroController {
    @FXML
    TextField txtNome ;

    @FXML
    TextField txtEmail ;

    @FXML
    PasswordField txtSenha;


    @FXML
    PasswordField txtConfirmarSenha;


    @FXML
    Button btnVoltar;

    @FXML
    Button btnCadastrar;

    @FXML
    protected void voltar() throws Exception {
        HelloApplication.trocadorDeTelas("telaLogin.fxml");
    }


    @FXML
    protected void cadastrar(){
        String nome = txtNome.getText();
        String email = txtEmail.getText();
        String senha = txtSenha.getText();
        String confirmarSenha = txtConfirmarSenha.getText();

        if(nome.isBlank() || senha.isBlank() || email.isBlank() || confirmarSenha.isBlank()){

            Alert alerta = new  Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Campos obrigatorios");
            alerta.setHeaderText(null);
            alerta.setContentText("Preencha os campos obrigatorios");
            alerta.showAndWait();

            return;
        }

        if(!(senha.equals(confirmarSenha))){

            Alert alerta = new  Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Senhas não conferem");
            alerta.setHeaderText(null);
            alerta.setContentText("As senhas não conferem, tente novamente");
            alerta.showAndWait();

            return;
        }



        CadastroDAO cadastroDAO = new CadastroDAO();


        cadastroDAO.cadastraUsuario(nome, email, senha);

        Alert alerta = new  Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Cadastro realizado");
        alerta.setHeaderText(null);
        alerta.setContentText("Cadastro realizado com sucesso");
        alerta.showAndWait();

        txtNome.clear();
        txtEmail.clear();
        txtSenha.clear();
        txtConfirmarSenha.clear();
    }










    public class GlitchController {

        @FXML
        private Label titulo;

        private Timeline glitchTimeline;
        private Random random = new Random();

        @FXML
        public void initialize() {
            glitchTimeline = new Timeline(
                    new KeyFrame(Duration.millis(50), e -> {
                        double x = random.nextInt(5) - 2;
                        double y = random.nextInt(5) - 2;
                        titulo.setTranslateX(x);
                        titulo.setTranslateY(y);
                    })
            );
            glitchTimeline.setCycleCount(Timeline.INDEFINITE);
        }

        @FXML
        public void startGlitch() {
            glitchTimeline.play();
        }

        @FXML
        public void stopGlitch() {
            glitchTimeline.stop();
            titulo.setTranslateX(0);
            titulo.setTranslateY(0);
        }
    }
}
