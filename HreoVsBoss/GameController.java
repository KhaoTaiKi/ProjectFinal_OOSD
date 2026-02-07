package HreoVsBoss;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Stack;

/// [Caretaker & Controller] คลาสหลักทำหน้าที่รับคำสั่งและดูแลรักษา Memento (State)
public class GameController {
    public static void main(String[] args) {
        /// 1. Setup: สร้าง GUI (View) และ Originator (Logic) เชื่อมต่อกัน
        GameGridUI gui = new GameGridUI();
        DungeonOriginator game = new DungeonOriginator(gui);

        /// 2. Memento Storage: เตรียมโครงสร้างข้อมูลสำหรับเก็บ State
        /// - Stack: ใช้สำหรับ Undo/Redo (LIFO: เข้าทีหลัง ออกก่อน)
        Stack<GameMemento> undoStack = new Stack<>();
        Stack<GameMemento> redoStack = new Stack<>();
        /// - HashMap: ใช้สำหรับระบบ Save/Load (เก็บแบบระบุชื่อ Key-Value)
        Map<String, GameMemento> saveSlots = new HashMap<>();

        Scanner sc = new Scanner(System.in);
        System.out.println("=== Dungeon VTT Control ===");
        System.out.println("พิมพ์: w, a, s, d (เดิน) | u (Undo) | r (Redo)");
        System.out.println("คำสั่งพิเศษ: save [ชื่อ] | load [ชื่อ] | exit");

        /// 3. Game Loop: วนลูปรับคำสั่งจากผู้ใช้ตลอดเวลา
        while (true){
            System.out.println("> ");
            String input = sc.nextLine().trim();
            String[] parts = input.split(" ");
            String cmd = parts[0].toLowerCase();

            switch (cmd){
                /// [Case: เดิน] w, a, s, d
                case "w": case "a": case "s": case "d":
                    /// ก่อนเดิน: ต้อง Snapshot (Save) สถานะปัจจุบันเก็บเข้า Undo Stack ไว้ก่อน
                    undoStack.push(game.save());
                    /// เมื่อมีการเดินใหม่ ประวัติ Redo (อนาคต) ถือว่าโมฆะ ต้องล้างทิ้ง
                    redoStack.clear();
                    /// สั่งให้ Originator คำนวณการเดิน
                    game.moveHero(cmd);
                    break;

                /// [Case: Undo] ย้อนกลับ
                case "u":
                    if(!undoStack.isEmpty()){
                        /// เก็บสถานะปัจจุบันไว้ใน Redo เผื่อเปลี่ยนใจอยากกลับมาใหม่
                        redoStack.push(game.save());
                        /// ดึง (Pop) สถานะเก่าจาก Undo Stack มา Restore ใส่ Originator
                        game.restore(undoStack.pop());
                    }else{
                        System.out.println("NOT Undo");
                    }
                    break;

                /// [Case: Redo] ทำซ้ำ (ไปข้างหน้า)
                case "r":
                    if (!redoStack.isEmpty()){
                        /// เก็บสถานะปัจจุบันไว้ใน Undo เผื่ออยากย้อนกลับอีก
                        undoStack.push(game.save());
                        /// ดึง (Pop) สถานะอนาคตจาก Redo Stack มา Restore
                        game.restore(redoStack.pop());
                    }else {
                        System.out.println("NOT Redo");
                    }
                    break;

                /// [Case: Save] บันทึกเกมลง Slot
                case "save":
                    if(parts.length > 1){
                        /// สร้าง Memento แล้วเก็บลง Map ตามชื่อ Key ที่ผู้ใช้ตั้งไว้
                        saveSlots.put(parts[1], game.save());
                    }
                    break;

                /// [Case: Load] โหลดเกมจาก Slot
                case "load":
                    if (parts.length > 1 && saveSlots.containsKey(parts[1])){
                        /// ก่อนโหลด: เซฟสถานะปัจจุบันกันพลาด
                        undoStack.push(game.save());
                        redoStack.clear();
                        /// ดึง Memento จาก Map มา Restore กลับไปที่ตัวเกม
                        game.restore(saveSlots.get(parts[1]));
                    }else{
                        System.out.println("NOT SAVE NAME");
                    }
                    break; /// อย่าลืม break ตรงนี้ด้วยนะครับ!

                case "exit":
                    System.exit(0);
                    break;
            }

        }

    }

}