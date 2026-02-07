package Chess;

/// [Originator Class] "สมองของเกม" หรือ "เจ้าของสถานะ"
/// หน้าที่หลัก:
/// 1. ถือครอง Internal State (กระดานหมากรุก)
/// 2. มี Business Logic (กฎกติกาการเดิน)
/// 3. สร้างและอ่าน Memento เพื่อ Save/Load
public class ChessOriginator {

    // Internal State: เก็บข้อมูลกระดานปัจจุบัน
    private String[][] board;
    private ChessGridUI gui; // Reference ไปยัง View (เพื่อสั่งวาดภาพ)

    public ChessOriginator(ChessGridUI gui){
        this.gui = gui;
        initializeBoard(); // ตั้งค่าตัวหมากเริ่มต้น (Rook, Knight, etc.)
        updateGUI();       // สั่งวาดกระดานครั้งแรกทันทีที่เริ่มเกม
    }

    // ฟังก์ชันตั้งค่ากระดาน (Reset Board)
    private void initializeBoard(){
        this.board = new String[8][8];
        // 1. เคลียร์กระดานให้ว่างเปล่า ("..")
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                board[i][j] = "..";
            }
        }

        // 2. วางตัวหมากตามตำแหน่งมาตรฐาน (ใช้รหัสย่อ ID เช่น "BR", "WP")
        String[] pieces = {"R", "N", "B", "Q", "K", "B", "N", "R"};

        // วางหมากดำ (Black)
        for (int i = 0; i < 8; i++) {
            board[0][i] = "B" + pieces[i];
            board[1][i] = "BP";
        }
        // วางหมากขาว (White)
        for (int i = 0; i < 8; i++){
            board[7][i] = "W" + pieces[i];
            board[6][i] = "WP";
        }
    }

    /// [Business Logic] ฟังก์ชันคำนวณการเดิน
    /// ทำหน้าที่เปลี่ยนแปลง State ภายในตามคำสั่ง
    public void movePiece(int r1, int c1, int r2, int c2){
        if(isvalid(r1,c1) && isvalid(r2,c2)){
            String pieceID = board[r1][c1]; // ดึงข้อมูลจากพิกัดต้นทาง

            /// Validation: เช็คว่าช่องต้นทางมีตัวหมากจริงหรือไม่? (ไม่ใช่ "..")
            if(!pieceID.equals("..")){
                // Update State: ย้ายตัวหมากไปช่องใหม่ และลบช่องเก่าทิ้ง
                board[r2][c2] = pieceID;
                board[r1][c1] = "..";

                // Notify View: แจ้ง GUI ให้วาดภาพใหม่ตามข้อมูลล่าสุด
                updateGUI();
            }else{
                System.out.println("❌ ไม่มีตัวหมากที่ช่องต้นทาง");
            }
        }else {
            System.out.println("❌ พิกัดผิด");
        }
    }

    private boolean isvalid(int r, int c){
        return  r >= 0 && r < 8 && c >=0 && c < 8;
    }

    /// [Method: Save] สร้าง Memento (Snapshot)
    /// ถ่ายรูปสถานะปัจจุบันเก็บใส่กล่อง ChessMemento แล้วส่งออกไป
    public  ChessMemento save(){
        return new ChessMemento(this.board);
    }

    /// [Method: Restore] กู้คืนสถานะ
    /// รับกล่อง Memento เข้ามา แล้วเอาข้อมูลข้างในมาทับสถานะปัจจุบัน (ย้อนเวลา)
    public void restore(ChessMemento m){
        this.board = m.getState(); // รับ Deep Copy กลับมา
        updateGUI(); // สั่งวาดกระดานใหม่ทันที
    }

    private void updateGUI(){
        gui.updateView(this.board);
    }
}