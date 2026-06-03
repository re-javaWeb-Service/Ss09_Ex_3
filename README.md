### Tại sao Parameterized `{}` lại tối ưu hiệu năng hơn dùng dấu `+`?

1. **Tránh lãng phí tài nguyên khởi tạo chuỗi:** Khi dùng toán tử `+`, Java bắt buộc phải thực hiện cộng chuỗi và tạo ra một đối tượng `String` mới trong bộ nhớ (Memory Allocation) **ngay lập tức**, bất kể mức log đó (ví dụ: DEBUG, INFO) có đang được bật hay không.
2. **Cơ chế hoạt động lười biếng (Lazy Evaluation):** Khi dùng Parameterized `{}`, thư viện SLF4J sẽ kiểm tra xem cấp độ log (Log Level) hiện tại có cho phép in ra không. Chỉ khi được phép in, nó mới bắt đầu thay thế `{}` bằng các biến tương ứng. Nếu không được phép in, thao tác ghép chuỗi sẽ bị bỏ qua, giúp tiết kiệm đáng kể CPU và RAM cho hệ thống."# Ss09_Ex_3" 
"# Ss09_Ex_3" 
