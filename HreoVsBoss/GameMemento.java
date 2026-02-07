package HreoVsBoss;
    /// [Memento Class]
    /// หน้าที่: กล่องเก็บความทรงจำ
    /// เก็บข้อมูลอย่างเดียว ห้ามแก้ไขข้อมูล
public class GameMemento {
    /// เก็บ State ที่สำคัญของ ณ เวลานั้นๆ
    /// ใช้ final เพื่อห้ามไม่ให้แก้ไขข้อมูล
    private final int heroRow, heroCol;
    private final int bossRow, bossCol;

    public GameMemento(int hR,int hC, int bR, int bC){
        this.heroRow = hR;
        this.heroCol = hC;
        this.bossRow = bR;
        this.bossCol = bC;
    }

    /// Getter Methods
    /// return ค่าคืนไปที่ตัว Originator
    public int getHeroRow(){return heroRow;}
    public int getHeroCol(){return heroCol;}
    public int getBossRow(){return  bossRow;}
    public int getBossCol(){return bossCol;}

}
