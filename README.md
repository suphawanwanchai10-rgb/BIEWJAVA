# BIEWJAVA - Lab 01: ระบบเมนูร้านกาแฟ (Coffee Shop Menu)

**[Lab 01] สร้าง Class และ Object พื้นฐาน: ระบบเมนูร้านกาแฟ**  
รายวิชา Java OOP — ฝึกความเข้าใจโครงสร้างของ Class, Object, Attribute, Method และ Constructor ในภาษา Java

## โครงสร้างโปรเจกต์

```text
BIEWJAVA/
├── .gitignore
├── README.md
├── assets/
│   └── output.png
└── src/
    ├── MenuItem.java
    └── Main.java
```

## รายละเอียดคลาส

### `MenuItem` (`src/MenuItem.java`)
- **Attributes:**
  - `itemId` (`String`) — รหัสเมนู
  - `itemName` (`String`) — ชื่อเมนู
  - `price` (`double`) — ราคาต่อแก้ว/ชิ้น (บาท)
  - `category` (`String`) — หมวดหมู่เมนู
- **Constructors:**
  - `MenuItem()` — Default Constructor กำหนดค่าเริ่มต้น
  - `MenuItem(String itemId, String itemName, double price, String category)` — Parameterized Constructor รับค่าครบทุก Attribute
- **Methods:**
  - `displayInfo()` — แสดงรายละเอียดเมนูในรูปแบบ `"[รหัส] ชื่อเมนู (หมวดหมู่)\nราคา บาท"`
  - `calculateTotal(int quantity)` — คำนวณและคืนค่าราคารวมตามจำนวนแก้ว/ชิ้นที่สั่ง

### `Main` (`src/Main.java`)
- ทดสอบสร้าง Object จากคลาส `MenuItem` ทั้งแบบ Parameterized Constructor (3 เมนู: `Espresso`, `Green Tea`, `Croissant`) และ Default Constructor
- เรียกใช้ `displayInfo()` เพื่อแสดงรายการเมนูทั้งหมด
- เรียกใช้ `calculateTotal(int quantity)` เพื่อคำนวณราคารวมเมื่อสั่งซื้อแต่ละเมนูในจำนวนที่ต่างกัน (`2`, `3`, `4`)

## วิธีคอมไพล์และรันโปรแกรม

```bash
javac -encoding UTF-8 -d out src/MenuItem.java src/Main.java
java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp out Main
```

## ภาพผลลัพธ์การทำงาน (Output)

![Coffee Shop Menu Output](assets/output.png)

---

## งานอื่น ๆ ใน Repository

- [Lab 02: Encapsulation และ ArrayList - ระบบตะกร้าสั่งซื้อ (Order Cart)](lab02/README.md) (`lab02/`)

