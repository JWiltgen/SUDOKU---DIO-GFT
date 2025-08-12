package view;

import javax.swing.*;
import java.awt.*;

// Classe responsável pela interface gráfica do Sudoku
public class SudokuView extends JFrame {
    // Grade de campos de texto (interface)
    public JTextField[][] grid;
    public final int GRID_SIZE = 9;
    public final int CELL_SIZE = 50;

    // Construtor: configura a janela principal
    public SudokuView() {
        setTitle("SUDOKU (v1.0)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        grid = new JTextField[GRID_SIZE][GRID_SIZE];
        setSize(600, 700);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    // Adiciona o painel principal (grade)
    public void setMainPanel(JPanel panel) {
        add(panel, BorderLayout.CENTER);
    }

    // Adiciona o título
    public void setTitleLabel(JLabel label) {
        add(label, BorderLayout.NORTH);
    }

    // Adiciona o painel de botões
    public void setButtonPanel(JPanel panel) {
        add(panel, BorderLayout.SOUTH);
    }
}
