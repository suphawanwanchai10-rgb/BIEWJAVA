# Lab 02: ระบบตะกร้าสั่งซื้อ (Order Cart)

**[Lab 02] Encapsulation และ ArrayList: ระบบตะกร้าสั่งซื้อ (Order Cart)**  
รหัสนักศึกษา: `69409010904`

## โครงสร้างไฟล์

```text
lab02/
├── README.md
├── assets/
│   └── output.png
└── src/
    ├── MenuItem.java
    ├── OrderCart.java
    └── Main.java
```

## รายละเอียดคลาส

### 1. `MenuItem` (`lab02/src/MenuItem.java`)
- **Attributes (`private`):** `itemId`, `itemName`, `price`, `category`
- **Encapsulation & Validation:**
  - มี Getter และ Setter ครบทุก Attribute
  - `setPrice(double price)` ตรวจสอบว่าราคาต้องมากกว่า `0` หากติดลบหรือเป็น `0` จะแจ้งเตือนและตั้งค่าเริ่มต้นเป็น `10.0` บาท

### 2. `OrderCart` (`lab02/src/OrderCart.java`)
- **Attributes (`private`):** `orderId` (`String`), `items` (`ArrayList<MenuItem>`)
- **Methods:**
  - `addItem(MenuItem item)` — เพิ่มเมนูลงตะกร้า
  - `removeItem(String itemId)` — ลบเมนูออกจากตะกร้าตามรหัสสินค้า
  - `getGrandTotal()` — วนลูปคำนวณยอดรวมราคาสินค้าทั้งหมดในตะกร้า
  - `printReceipt()` — แสดงรายการสินค้าทั้งหมดในตะกร้าและยอดรวมสุทธิ

### 3. `Main` (`lab02/src/Main.java`)
- จำลองการเพิ่มสินค้า 4 รายการ (`Espresso`, `Green Tea`, `Croissant`, `Iced Latte`)
- ลบสินค้าออก 1 รายการ (`M002`)
- ทดสอบใส่ราคาติดลบ (`-45.0`) และราคา `0.0` เพื่อตรวจสอบ Validation
- พิมพ์ใบเสร็จแสดงรายการสินค้าคงเหลือและยอดรวมสุทธิ

## วิธีคอมไพล์และรันโปรแกรม (จาก Root ของ Repository)

```bash
javac -encoding UTF-8 -d out lab02/src/MenuItem.java lab02/src/OrderCart.java lab02/src/Main.java
java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp out Main
```

## ภาพผลลัพธ์การทำงาน (Output)

![Order Cart Output](assets/output.png)
