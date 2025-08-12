
import model.SudokuBoard;
import view.SudokuView;
import controller.SudokuController;

import javax.swing.*;

public class App 
{
    public static void main(String[] args) 
    {
        // Inicia a interface gráfica
        SwingUtilities.invokeLater(() -> 
        {
            // Cria os componentes do jogo
            SudokuBoard board = new SudokuBoard();
            SudokuView view = new SudokuView();
            // Cria o controlador
            new SudokuController(board, view);
            view.setVisible(true);
        });
    }
}