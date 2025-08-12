package controller;

import model.SudokuBoard;
import view.SudokuView;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Controlador principal do jogo Sudoku: conecta modelo e visão, e gerencia eventos.
public class SudokuController {
    private SudokuBoard board;
    private SudokuView view;

    // Construtor: inicializa o controlador com o modelo e a visão
    public SudokuController(SudokuBoard board, SudokuView view) {
        this.board = board;
        this.view = view;
        initializeGrid();
        setupLayout();
    }

    // Inicializa a grade de campos de texto (interface)
    private void initializeGrid() {
        for (int i = 0; i < view.GRID_SIZE; i++) {
            for (int j = 0; j < view.GRID_SIZE; j++) {
                view.grid[i][j] = createCell(i, j);
            }
        }
    }

    // Cria um campo de texto para uma célula do Sudoku
    private JTextField createCell(int row, int col) {
        JTextField cell = new JTextField();
        cell.setHorizontalAlignment(JTextField.CENTER);
        cell.setFont(new Font("Arial", Font.BOLD, 18));
        cell.setPreferredSize(new Dimension(view.CELL_SIZE, view.CELL_SIZE));
        // Paleta: alterna entre #B2B0E8 e #7A85C1
        if ((row / 3 + col / 3) % 2 == 0) {
            cell.setBackground(new Color(178, 176, 232)); // #B2B0E8
        } else {
            cell.setBackground(new Color(122, 133, 193)); // #7A85C1
        }
        cell.setForeground(new Color(26, 42, 128)); // #1A2A80
        cell.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!(Character.isDigit(c) && c >= '1' && c <= '9') && c != KeyEvent.VK_BACK_SPACE && c != KeyEvent.VK_DELETE) {
                    e.consume();
                }
                if (cell.getText().length() >= 1 && c != KeyEvent.VK_BACK_SPACE && c != KeyEvent.VK_DELETE) {
                    e.consume();
                }
            }
        });
        return cell;
    }

    // Monta o layout da janela principal
    private void setupLayout() {
        JLabel title = new JLabel("SUDOKU  (v1.0)", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        view.setTitleLabel(title);
        JPanel gridPanel = createSudokuGrid();
        view.setMainPanel(gridPanel);
        JPanel buttonPanel = createButtonPanel();
        view.setButtonPanel(buttonPanel);
    }

    // Cria o painel da grade do Sudoku (9x9)
    private JPanel createSudokuGrid() {
        JPanel mainGrid = new JPanel(new GridLayout(3, 3, 2, 2));
        mainGrid.setBackground(new Color(59, 56, 160)); // #3B38A0
        mainGrid.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        for (int box = 0; box < 9; box++) {
            JPanel subGrid = new JPanel(new GridLayout(3, 3, 1, 1));
            subGrid.setBackground(new Color(59, 56, 160)); // #3B38A0
            for (int cell = 0; cell < 9; cell++) {
                int row = (box / 3) * 3 + (cell / 3);
                int col = (box % 3) * 3 + (cell % 3);
                subGrid.add(view.grid[row][col]);
            }
            mainGrid.add(subGrid);
        }
        return mainGrid;
    }

    // Cria o painel com os botões de ação
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        panel.setBackground(new Color(178, 176, 232)); // #B2B0E8
        JButton newGameBtn = createButton("NOVO JOGO", new Color(26, 42, 128)); // #1A2A80
        JButton clearBtn = createButton("LIMPAR", new Color(59, 56, 160)); // #3B38A0
        JButton checkBtn = createButton("VERIFICAR", new Color(122, 133, 193)); // #7A85C1
        JButton solveBtn = createButton("RESOLVER", new Color(178, 176, 232)); // #B2B0E8
        newGameBtn.addActionListener(_ -> newGame());
        clearBtn.addActionListener(_ -> clearGrid());
        checkBtn.addActionListener(_ -> checkSolution());
        solveBtn.addActionListener(_ -> solvePuzzle());
        panel.add(newGameBtn);
        panel.add(clearBtn);
        panel.add(checkBtn);
        panel.add(solveBtn);
        return panel;
    }

    // Cria um botão estilizado com cor e texto
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        // Botão "RESOLVER" (cor clara) recebe texto escuro
        if (color.equals(new Color(178, 176, 232))) {
            button.setForeground(new Color(26, 42, 128)); // #1A2A80
        } else {
            button.setForeground(Color.WHITE);
        }
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setPreferredSize(new Dimension(100, 30));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(color.brighter());
            }
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });
        return button;
    }

    // Inicia um novo jogo com um tabuleiro pré-definido
    private void newGame() {
        clearGrid();
        int[][] puzzle = {
            {5,3,0,0,7,0,0,0,0},
            {6,0,0,1,9,5,0,0,0},
            {0,9,8,0,0,0,0,6,0},
            {8,0,0,0,6,0,0,0,3},
            {4,0,0,8,0,3,0,0,1},
            {7,0,0,0,2,0,0,0,6},
            {0,6,0,0,0,0,2,8,0},
            {0,0,0,4,1,9,0,0,5},
            {0,0,0,0,8,0,0,7,9}
        };
        board.setBoard(puzzle);
        for (int i = 0; i < view.GRID_SIZE; i++) {
            for (int j = 0; j < view.GRID_SIZE; j++) {
                if (puzzle[i][j] != 0) {
                    view.grid[i][j].setText(String.valueOf(puzzle[i][j]));
                    view.grid[i][j].setEditable(false);
                    // Células fixas: cor #3B38A0, texto branco
                    view.grid[i][j].setBackground(new Color(59, 56, 160));
                    view.grid[i][j].setForeground(Color.WHITE);
                }
            }
        }
        JOptionPane.showMessageDialog(view, "Novo jogo iniciado!");
    }

    // Limpa a grade e permite edição em todas as células
    private void clearGrid() {
        board.clear();
        for (int i = 0; i < view.GRID_SIZE; i++) {
            for (int j = 0; j < view.GRID_SIZE; j++) {
                view.grid[i][j].setText("");
                view.grid[i][j].setEditable(true);
                // Paleta: alterna entre #B2B0E8 e #7A85C1
                if ((i / 3 + j / 3) % 2 == 0) {
                    view.grid[i][j].setBackground(new Color(178, 176, 232));
                } else {
                    view.grid[i][j].setBackground(new Color(122, 133, 193));
                }
                view.grid[i][j].setForeground(new Color(26, 42, 128));
            }
        }
    }

    // Verifica se a solução atual está correta
    private void checkSolution() {
        updateBoardFromGrid();
        if (board.isComplete() && board.isValid()) {
            JOptionPane.showMessageDialog(view, "Parabéns! Quebra-cabeça resolvido corretamente!");
        } else {
            JOptionPane.showMessageDialog(view, "A solução não é válida. Continue tentando!");
        }
    }

    // Resolve automaticamente o Sudoku atual
    private void solvePuzzle() {
        updateBoardFromGrid();
        if (board.solve()) {
            updateGridFromBoard();
            JOptionPane.showMessageDialog(view, "Quebra-cabeça resolvido!");
        } else {
            JOptionPane.showMessageDialog(view, "Nenhuma solução existe para este quebra-cabeça!");
        }
    }

    // Atualiza o modelo com os valores da interface
    private void updateBoardFromGrid() {
        int[][] b = new int[view.GRID_SIZE][view.GRID_SIZE];
        for (int i = 0; i < view.GRID_SIZE; i++) {
            for (int j = 0; j < view.GRID_SIZE; j++) {
                String text = view.grid[i][j].getText();
                b[i][j] = text.isEmpty() ? 0 : Integer.parseInt(text);
            }
        }
        board.setBoard(b);
    }

    // Atualiza a interface com os valores do modelo
    private void updateGridFromBoard() {
        int[][] b = board.getBoard();
        for (int i = 0; i < view.GRID_SIZE; i++) {
            for (int j = 0; j < view.GRID_SIZE; j++) {
                view.grid[i][j].setText(String.valueOf(b[i][j]));
            }
        }
    }
}
