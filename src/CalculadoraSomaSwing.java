import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
// Aqui as importações dos pacotes necessarios para o projeto

public class CalculadoraSomaSwing extends JFrame {
// Criação de uma classe CalculadoraSomaSwing que herda características de JFrame.

    private JTextField txtN1;
    private JTextField txtN2;
    private JLabel lblResultado;
    private JButton btnSomar;
// Declaração de componentes da janela

    public CalculadoraSomaSwing() {
        // Metodo especial construtor.

        setTitle("Somar Valores");
        setSize(400, 200);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Titulo da janela, tamanho, e fechamento total

        txtN1 = new JTextField();
        txtN1.setBounds(60, 60, 50, 30);

        JLabel lblMais = new JLabel("+");
        lblMais.setBounds(125, 65, 20, 20);

        txtN2 = new JTextField();
        txtN2.setBounds(150, 60, 50, 30);

        btnSomar = new JButton("=");
        btnSomar.setBounds(230, 58, 60, 35);

        lblResultado = new JLabel("0");
        lblResultado.setBounds(310, 65, 100, 20);
        // Config botões

        btnSomar.addActionListener(new ActionListener() {
            //Botão somar
            @Override
            //anotação - Estou sobrescrevendo um metodo que ja existe (só acontece se clicar no botão)
            public void actionPerformed(ActionEvent e) {
                // Metodo

                int n1 = Integer.parseInt(txtN1.getText());
                int n2 = Integer.parseInt(txtN2.getText());
                //Alteração de String para int

                int soma = n1 + n2;

                lblResultado.setText(String.valueOf(soma));
            }
        });

        add(txtN1);
        add(lblMais);
        add(txtN2);
        add(btnSomar);
        add(lblResultado);
        //Adicionando os botões a janela
    }

    public static void main(String[] args) {
        //Inicio do programa
        CalculadoraSomaSwing tela = new CalculadoraSomaSwing();
        //Criando a janela
        tela.setVisible(true);
        //Deixando a janela visivel

    }
}