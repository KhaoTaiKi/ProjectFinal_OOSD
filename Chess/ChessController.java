package Chess;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Stack;

/// [Caretaker] คลาสผู้คุมกฎ: จัดการ Input และดูแลรักษา History (Memento)
public class ChessController {
    public static void main(String[] args) {
        /// 1. Initialization: สร้าง View และ Originator แล้วเชื่อมกัน
        ChessGridUI gui = new ChessGridUI();
        ChessOriginator game = new ChessOriginator(gui);

        /// 2. History Containers:
        /// - undoStack: เก็บอดีต (LIFO) เอาไว้ย้อนกลับ
        Stack<ChessMemento> undoStack = new Stack<>();
        /// - redoStack: เก็บอนาคต (ที่เพิ่ง Undo มา) เอาไว้ทำซ้ำ
        Stack<ChessMemento> redoStack = new Stack<>();
        /// - saveSlots: ตู้เซฟเก็บข้อมูลแบบ Key-Value (ชื่อเซฟ -> Memento)
        Map<String, ChessMemento> saveSlots = new HashMap<>();

        Scanner sc = new Scanner(System.in);
        System.out.println("=== Chess MVC Control (ID System) ===");
        System.out.println("คำสั่ง: move [r1] [c1] [r2] [c2] | u (Undo) | r (Redo)");
        System.out.println("       save [name] | load [name] | exit");

        while (true){
            System.out.println(">");
            String input = sc.nextLine().trim();
            if(input.isEmpty()) continue;

            String[] parts = input.split(" ");
            String cmd = parts[0].toLowerCase();
            switch (cmd){
                case "move":
                    if(parts.length == 5){
                        int r1 = Integer.parseInt(parts[1]),
                                c1 = Integer.parseInt(parts[2]),
                                r2 = Integer.parseInt(parts[3]),
                                c2 = Integer.parseInt(parts[4]);

                        /// [Action: Move]
                        /// 1. Snapshot: ถ่ายรูปสถานะปัจจุบันเก็บเข้า Undo Stack ก่อนเปลี่ยนแปลง
                        undoStack.push(game.save());
                        /// 2. Clear Redo: เมื่อเกิดไทม์ไลน์ใหม่ อนาคตเก่าถือเป็นโมฆะ
                        redoStack.clear();
                        /// 3. Execute: สั่ง Originator ให้เดินหมาก
                        game.movePiece(r1,c1,r2,c2);
                    }
                    break;

                case "u" :
                    if (!undoStack.isEmpty()){
                        /// [Action: Undo]
                        /// 1. Backup: เก็บหน้าปัจจุบันไว้ใน Redo (เผื่อเปลี่ยนใจ)
                        redoStack.push(game.save());
                        /// 2. Restore: ดึงอดีตล่าสุดจาก Undo Stack มาทับปัจจุบัน
                        game.restore(undoStack.pop());
                    }
                    break;

                case "r":
                    if(!redoStack.isEmpty()){
                        /// [Action: Redo]
                        /// 1. Backup: เก็บหน้าปัจจุบันไว้ใน Undo
                        undoStack.push(game.save());
                        /// 2. Restore: ดึงอนาคตจาก Redo Stack มาใช้งาน
                        game.restore(redoStack.pop());
                    }
                    break;

                case "save" :
                    if(parts.length > 1){
                        /// [Action: Save] สร้าง Memento แล้วฝากไว้ใน HashMap ตามชื่อ
                        saveSlots.put(parts[1], game.save());
                    }
                    break;

                case "load":
                    if(parts.length >1 && saveSlots.containsKey(parts[1])){
                        /// [Action: Load]
                        /// 1. Safety Save: กันพลาดด้วยการ Save ลง Undo ก่อน
                        undoStack.push(game.save());
                        redoStack.clear();
                        /// 2. Restore: ดึงข้อมูลจาก HashMap มาใส่ Originator
                        game.restore(saveSlots.get(parts[1]));
                    }
                    break;
            }
        }
    }
}