package com.capgemini.training.javamethodslearning.level3;

/**
 * Performs matrix addition, subtraction, multiplication, transpose, determinant and inverse.
 *
 * @since 28-12-2026
 */
public class MatrixOperations {
    public static double[][] createRandomMatrix(int rows, int columns) {
        double[][] matrix = new double[rows][columns];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = (int) (Math.random() * 10);
            }
        }
        return matrix;
    }

    public static double[][] add(double[][] a, double[][] b) {
        double[][] result = new double[a.length][a[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                result[i][j] = a[i][j] + b[i][j];
            }
        }
        return result;
    }

    public static double[][] subtract(double[][] a, double[][] b) {
        double[][] result = new double[a.length][a[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                result[i][j] = a[i][j] - b[i][j];
            }
        }
        return result;
    }

    public static double[][] multiply(double[][] a, double[][] b) {
        double[][] result = new double[a.length][b[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b[0].length; j++) {
                for (int k = 0; k < b.length; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return result;
    }

    public static double[][] transpose(double[][] a) {
        double[][] result = new double[a[0].length][a.length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                result[j][i] = a[i][j];
            }
        }
        return result;
    }

    public static double determinant2x2(double[][] m) {
        return m[0][0] * m[1][1] - m[0][1] * m[1][0];
    }

    public static double determinant3x3(double[][] m) {
        return m[0][0] * (m[1][1] * m[2][2] - m[1][2] * m[2][1])
                - m[0][1] * (m[1][0] * m[2][2] - m[1][2] * m[2][0])
                + m[0][2] * (m[1][0] * m[2][1] - m[1][1] * m[2][0]);
    }

    // Returns null when the matrix has no inverse
    public static double[][] inverse2x2(double[][] m) {
        double determinant = determinant2x2(m);
        if (determinant == 0) {
            return null;
        }
        return new double[][] {
            {m[1][1] / determinant, -m[0][1] / determinant},
            {-m[1][0] / determinant, m[0][0] / determinant}
        };
    }

    public static double[][] inverse3x3(double[][] m) {
        double determinant = determinant3x3(m);
        if (determinant == 0) {
            return null;
        }
        double[][] inverse = new double[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                // Cofactor of row j, column i, using wrap-around indexes
                inverse[i][j] = (m[(j + 1) % 3][(i + 1) % 3] * m[(j + 2) % 3][(i + 2) % 3]
                        - m[(j + 1) % 3][(i + 2) % 3] * m[(j + 2) % 3][(i + 1) % 3]) / determinant;
            }
        }
        return inverse;
    }

    public static void display(String title, double[][] matrix) {
        System.out.println(title);
        if (matrix == null) {
            System.out.println("No inverse (determinant is 0)");
            return;
        }
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.printf("%8.2f ", matrix[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        for (int size = 2; size <= 3; size++) {
            double[][] a = createRandomMatrix(size, size);
            double[][] b = createRandomMatrix(size, size);
            display("Matrix A", a);
            display("Matrix B", b);
            display("A + B", add(a, b));
            display("A - B", subtract(a, b));
            display("A x B", multiply(a, b));
            display("Transpose of A", transpose(a));
            System.out.println("Determinant of A: " + (size == 2 ? determinant2x2(a) : determinant3x3(a)));
            display("Inverse of A", size == 2 ? inverse2x2(a) : inverse3x3(a));
        }
    }
}
