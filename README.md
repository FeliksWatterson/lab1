# Lab 1

Chương trình Java tính điểm của hai lượt chơi. Hai bit thấp nhất của đầu vào biểu diễn kết quả lượt 1 và lượt 2, theo thứ tự từ bit thấp nhất. Bit 1 cộng số điểm bằng số thứ tự của lượt. Bit 0 trừ số điểm tương ứng. Phương thức `score` dùng vòng lặp `for` và rẽ nhánh `if/else` để tính tổng điểm.

## Chạy chương trình

Cần JDK 21 và Maven.

```sh
mvn compile
java -cp target/classes lab1.ScoreCalculator
```

Ví dụ trong `main` thắng lượt 1 và thua lượt 2. Kết quả in ra là `Score: -1`.

## Kiểm thử bao phủ câu lệnh

Chạy `mvn verify` để thực thi các ca kiểm thử JUnit 5 và tạo báo cáo JaCoCo tại `target/site/jacoco/index.html`.

`ScoreCalculatorStatementTest` kiểm tra đầu ra của `main`. Ví dụ `0b01` khởi tạo điểm, thực thi cả câu lệnh cộng và trừ, thoát vòng lặp, trả kết quả và in kết quả. Báo cáo JaCoCo đo tỷ lệ bao phủ dòng và lệnh bytecode.

## Kiểm thử bao phủ đường đi

Vòng lặp trong `score` chạy đúng hai lượt. Ở mỗi lượt, `if/else` có hai kết quả khả thi, nên có đúng bốn đường đi. `ScoreCalculatorPathTest` chạy một ca tham số hóa cho từng đường đi.

| Đầu vào | Lượt 1 | Lượt 2 | Điểm mong đợi |
| --- | --- | --- | ---: |
| `0b00` (0) | Thua | Thua | -3 |
| `0b01` (1) | Thắng | Thua | -1 |
| `0b10` (2) | Thua | Thắng | 1 |
| `0b11` (3) | Thắng | Thắng | 3 |

Phương thức `main` gọi `score` với giá trị cố định `0b01`, vì vậy đường đi từ điểm vào chương trình đã được kiểm thử trong `ScoreCalculatorStatementTest`.
