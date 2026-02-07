package HreoVsBoss;

/// [Originator Class]
/// หน้าที่: รับผิดชอบ Business Logic move redo undo save สร้าง Memento
public class DungeonOriginator {
    ///  เก็บสถานะปัจจุบันของเกม
    private int heroRow, heroCol;           /// Hero
    private int bossRow = 7, bossCol = 7;   /// Boss

    private  GameGridUI gui;

    public DungeonOriginator(GameGridUI gui){
        this.gui = gui;
        updateGUI();                        /// สร้างกระดาน
    }
    /// เปลี่ยน State ภายในตามคำสั่ง (w, a, s, d)
    public void moveHero(String direction){
        int dR = 0, dC = 0;
        /// แปลง input เป็นทิศทาง (Row/Col Offset)
        switch (direction.toLowerCase()){
            case "w": dR = -1; break;
            case "s": dR = 1; break;
            case "a": dC = -1; break;
            case  "d": dC = 1; break;
        }
        int newR = heroRow + dR;
        int newC = heroCol + dC;
        /// เช็คขอบกระดาน (0-7) ไม่ให้เดินตกแมพ
        if(newR >=0 && newR < 8 && newC >= 0 && newC < 8){
            /// Update: ถ้าเดินได้จริง ให้อัปเดตตัวแปรตำแหน่ง
            this.heroCol = newC;
            this.heroRow = newR;
            updateGUI();                    /// วาดเพื่อ update ตำแหน่ง
        }else{
            System.out.println("NOT MOVE");
        }
    }
    /// [Method: Create Memento]
    /// ทำหน้าที่ "ถ่ายรูป" สถานะปัจจุบัน แล้วแพ็คใส่กล่อง GameMemento ส่งออกไป
    public GameMemento save(){
        return new GameMemento(heroRow,heroCol,bossRow,bossCol);
    }

    /// [Method: Restore Memento]
    /// ทำหน้าที่ "ย้อนเวลา" โดยรับกล่อง Memento เข้ามา แล้วดึงค่าข้างในมาทับค่าปัจจุบัน
    public void restore(GameMemento m){
        this.heroRow = m.getHeroRow();
        this.heroCol = m.getHeroCol();
        this.bossRow = m.getBossRow();
        this.bossCol = m.getBossCol();
        updateGUI();
    }
    /// Helper Method: สำหรับคุยกับ GUI (แยก Logic ออกจาก View)
    private void updateGUI(){
        gui.updateView(heroRow,heroCol,bossRow,bossCol);
    }

}
