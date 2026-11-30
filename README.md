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
