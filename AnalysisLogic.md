# BÀI 3: Vận dụng chuyên sâu - Bảo mật động bằng Custom Annotation

## Phân tích

### Input

Các hàm giao dịch nhận dữ liệu:

- withdraw(amount, otp)
- transfer(toUser, amount, otp)

OTP có thể:

- hợp lệ
- null
- chuỗi rỗng

### Output

Nếu OTP hợp lệ:

```text
Rút tiền thành công
Chuyển khoản thành công
```

Nếu OTP null hoặc rỗng:

```text
OTP không hợp lệ
```

---

Dùng Custom Annotation `@RequiresOTP` tối ưu hơn quét theo tên hàm.

Ví dụ quét theo tên:

```text
execution(* *withdraw*(..))
```

có thể sai khi đổi tên method hoặc thêm method mới.

Khó bảo trì và dễ bỏ sót.

Custom Annotation giúp đánh dấu đúng method cần bảo mật.

Ví dụ:

```java
@RequiresOTP
public String withdraw(...)
```

Ưu điểm:

- rõ ràng
- dễ đọc
- không phụ thuộc tên hàm
- thêm giao dịch mới chỉ cần gắn annotation
- tách logic bảo mật khỏi business logic

Phù hợp nguyên tắc:

- Separation of Concerns
- giảm lặp code
- dễ mở rộng và bảo trì