package model;

// Classe que representa o tabuleiro do Sudoku (lógica do jogo)
public class SudokuBoard {
    // Tamanho do tabuleiro (9x9)
    public static final int GRID_SIZE = 9;
    private int[][] board;

    // Construtor: inicializa o tabuleiro vazio
    public SudokuBoard() {
        board = new int[GRID_SIZE][GRID_SIZE];
    }

    // Retorna o tabuleiro atual
    public int[][] getBoard() {
        return board;
    }

    // Define o tabuleiro com novos valores
    public void setBoard(int[][] newBoard) {
        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                board[i][j] = newBoard[i][j];
            }
        }
    }

    // Limpa o tabuleiro (deixa todas as células vazias)
    public void clear() {
        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                board[i][j] = 0;
            }
        }
    }

    // Verifica se o tabuleiro está válido (linhas, colunas e caixas)
    public boolean isValid() {
        for (int i = 0; i < GRID_SIZE; i++) {
            if (!isValidGroup(getRow(i)) || !isValidGroup(getCol(i)) || !isValidGroup(getBox(i))) {
                return false;
            }
        }
        return true;
    }

    // Verifica se o tabuleiro está completo (sem células vazias)
    public boolean isComplete() {
        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                if (board[i][j] == 0) return false;
            }
        }
        return true;
    }

    // Verifica se um grupo (linha, coluna ou caixa) é válido
    private boolean isValidGroup(int[] group) {
        boolean[] seen = new boolean[10];
        for (int num : group) {
            if (num != 0) {
                if (seen[num]) return false;
                seen[num] = true;
            }
        }
        return true;
    }

    // Retorna uma linha do tabuleiro
    private int[] getRow(int row) {
        return board[row];
    }

    // Retorna uma coluna do tabuleiro
    private int[] getCol(int col) {
        int[] column = new int[GRID_SIZE];
        for (int i = 0; i < GRID_SIZE; i++) {
            column[i] = board[i][col];
        }
        return column;
    }

    // Retorna uma caixa 3x3 do tabuleiro
    private int[] getBox(int boxIndex) {
        int[] box = new int[GRID_SIZE];
        int startRow = (boxIndex / 3) * 3;
        int startCol = (boxIndex % 3) * 3;
        int index = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                box[index++] = board[startRow + i][startCol + j];
            }
        }
        return box;
    }

    // Resolve o Sudoku usando backtracking
    public boolean solve() {
        for (int row = 0; row < GRID_SIZE; row++) {
            for (int col = 0; col < GRID_SIZE; col++) {
                if (board[row][col] == 0) {
                    for (int num = 1; num <= 9; num++) {
                        if (isValidMove(row, col, num)) {
                            board[row][col] = num;
                            if (solve()) {
                                return true;
                            }
                            board[row][col] = 0;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    // Verifica se é possível colocar um número em uma posição
    public boolean isValidMove(int row, int col, int num) {
        for (int x = 0; x < GRID_SIZE; x++) {
            if (board[row][x] == num) return false;
        }
        for (int x = 0; x < GRID_SIZE; x++) {
            if (board[x][col] == num) return false;
        }
        int startRow = row - row % 3;
        int startCol = col - col % 3;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i + startRow][j + startCol] == num) return false;
            }
        }
        return true;
    }
}
