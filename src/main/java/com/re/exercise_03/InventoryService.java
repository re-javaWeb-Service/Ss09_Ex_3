package com.re.exercise_03;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j // 1. Tự động khởi tạo log (DRY)
public class InventoryService {

    // (Đã xóa dòng khai báo Logger thủ công dài dòng)

    public void updateStock(String productId, int qty) {
        // 2. Chuyển chuỗi log sang chuẩn Parameterized, không dùng dấu +
        log.info("Bắt đầu cập nhật kho cho SP: {}, SL: {}", productId, qty);
    }
}
