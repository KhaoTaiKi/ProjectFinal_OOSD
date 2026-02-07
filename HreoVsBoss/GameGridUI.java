package HreoVsBoss;
import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class GameGridUI extends JFrame {
    private final int SIZE = 8;
    private JPanel[][] cells = new JPanel[SIZE][SIZE];

    public GameGridUI() {
        setTitle("Dungeon VTT - Viewer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 600);
        setLayout(new BorderLayout());

        JPanel gridPanel = new JPanel(new GridLayout(SIZE, SIZE));
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                cells[r][c] = new JPanel(new BorderLayout());
                Color bg = (r + c) % 2 == 0 ? new Color(230, 230, 230) : new Color(200, 200, 200);
                cells[r][c].setBackground(bg);
                cells[r][c].setBorder(new LineBorder(Color.GRAY, 1));
                gridPanel.add(cells[r][c]);
            }
        }
        add(gridPanel, BorderLayout.CENTER);
        setLocationRelativeTo(null);
        setVisible(true); // เปิดหน้าต่างทันทีที่สร้าง
    }

    // ฟังก์ชันนี้จะถูกเรียกโดย Originator เท่านั้น
    public void updateView(int hR, int hC, int bR, int bC) {
        // ล้างกระดานเก่า
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                cells[r][c].removeAll();
                cells[r][c].repaint();
            }
        }
        // วาดตัวละครใหม่
        placeLabel(hR, hC, "🛡️", new Color(50, 150, 50));
        placeLabel(bR, bC, "👾", new Color(200, 50, 50));

        // สั่งให้จอวาดใหม่เดี๋ยวนี้
        SwingUtilities.invokeLater(() -> {
            this.revalidate();
            this.repaint();
        });
    }

    private void placeLabel(int r, int c, String text, Color color) {
        JLabel l = new JLabel(text, SwingConstants.CENTER);
        l.setFont(new Font("Segoe UI Emoji", Font.BOLD, 24));
        l.setOpaque(true);
        l.setBackground(color);
        l.setForeground(Color.WHITE);
        cells[r][c].add(l);
    }
}