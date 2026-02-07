package Chess;

/// [Memento Class] "กล่องเก็บความทรงจำ"
/// หน้าที่: เก็บสถานะของกระดาน (State) ณ ช่วงเวลานั้นๆ ไว้
/// กฎเหล็ก: ข้อมูลข้างในต้องแก้ไขไม่ได้ (Immutable) เพื่อความปลอดภัยของ Save File
public class ChessMemento {

    // เก็บ State เป็น Array 2 มิติ (ใช้ final เพื่อยืนยันว่าจะไม่ถูกเปลี่ยนค่า)
    private final String[][] boardState;

    /// [Constructor] รับค่ากระดานเข้ามาเก็บ (Snapshot)
    public ChessMemento(String[][] board){
        this.boardState = new String[8][8];

        /// [Critical Point: Deep Copy]
        /// จุดนี้สำคัญมาก! เราต้องวนลูป .clone() เพื่อสร้างกระดานใหม่แยกออกมาต่างหาก 100%
        /// ถ้าใช้ = เฉยๆ (Shallow Copy) เวลาเดินหมากข้างนอก เซฟเก่าจะเปลี่ยนค่าตามไปด้วย (บั๊กยอดฮิต)
        for (int i = 0; i < 8; i++) {
            this.boardState[i] = board[i].clone();
        }
    }

    /// [Getter] ส่งข้อมูลสถานะกลับไปให้ Originator เพื่อทำการ Restore
    public String[][] getState(){
        String[][] copy = new String[8][8];

        /// [Defensive Copy]
        /// ตอนส่งค่าคืน ก็ต้อง Copy ออกไปอีกรอบครับ
        /// เพื่อป้องกันไม่ให้ใครเอาตัวแปรนี้ไปแก้ แล้วกระทบข้อมูลต้นฉบับในกล่อง Memento
        for (int i = 0; i < 8; i++) {
            copy[i] = this.boardState[i].clone();
        }
        return copy;
    }
}