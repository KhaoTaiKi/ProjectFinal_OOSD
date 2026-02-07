package Chess;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class ChessGridUI extends JFrame {
    private final int SIZE = 8;
    private JPanel[][] cells = new JPanel[SIZE][SIZE];

    public ChessGridUI() {
        setTitle("Chess MVC - Professional IDs");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650, 650);
        setLayout(new BorderLayout());

        JPanel gridPanel = new JPanel(new GridLayout(SIZE, SIZE));

        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                cells[row][col] = createCell(row, col);
                gridPanel.add(cells[row][col]);
            }
        }

        add(gridPanel, BorderLayout.CENTER);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JPanel createCell(int r, int c) {
        JPanel cell = new JPanel(new BorderLayout());
        // สีไม้แบบคลาสสิก (Light/Dark Wood)
        Color bgColor = (r + c) % 2 == 0 ? new Color(240, 217, 181) : new Color(181, 136, 99);
        cell.setBackground(bgColor);
        cell.setBorder(new LineBorder(new Color(0, 0, 0, 50), 1));
        return cell;
    }

    // ✅ ฟังก์ชันอัปเดตหน้าจอ (รับรหัส ID มาแปลผล)
    public void updateView(String[][] boardState) {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                String code = boardState[r][c]; // รับค่าเช่น "BR", "WP", ".."

                cells[r][c].removeAll(); // ล้างช่องเก่า

                if (!code.equals("..")) {
                    // 1. แปลงรหัสเป็น Unicode
                    String unicode = getUnicodeFromID(code);

                    // 2. กำหนดสี (ดำ หรือ เทาเข้ม)
                    Color color = code.startsWith("B") ? Color.BLACK : new Color(50, 50, 50);

                    placePieceInCell(r, c, unicode, color);
                }

                cells[r][c].revalidate();
                cells[r][c].repaint();
            }
        }
    }

    private void placePieceInCell(int row, int col, String unicode, Color color) {
        JLabel piece = new JLabel(unicode, SwingConstants.CENTER);
        piece.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 45));
        piece.setForeground(color);
        cells[row][col].add(piece);
    }

    // 🧠 Translator: แปลงรหัส ID เป็น Unicode
    private String getUnicodeFromID(String id) {
        // format: สี (B/W) + ตัวหมาก (R,N,B,Q,K,P)
        switch (id) {
            // หมากดำ (ใช้ตัวทึบ)
            case "BR": return "♜"; case "BN": return "♞"; case "BB": return "♝";
            case "BQ": return "♛"; case "BK": return "♚"; case "BP": return "♟";

            // หมากขาว (ใช้ตัวโปร่ง เพื่อให้เห็นชัดบนพื้นสีไม้)
            case "WR": return "♖"; case "WN": return "♘"; case "WB": return "♗";
            case "WQ": return "♕"; case "WK": return "♔"; case "WP": return "♙";

            default: return "?";
        }
    }
}