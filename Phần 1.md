PHẦN 1: Phân tích & thiết kế
1. Input / Output

Input:

productId
quantity (thường = 1)

Output:

Thành công: tạo Order + giảm stock
Thất bại:
"Hết hàng"
"Hệ thống đang bận, vui lòng thử lại sau"
2. Vấn đề
Nhiều user mua cùng lúc
2 thread cùng đọc stock = 1
→ cùng trừ → stock = -1 (bán lố)
3. Giải pháp
Dùng Optimistic Lock (khuyến nghị)
Thêm @Version vào Product
Nếu 2 transaction cùng update:
→ 1 cái thành công
→ 1 cái lỗi (OptimisticLockException)
4. Luồng xử lý
Begin transaction
Lấy Product
Kiểm tra stock
Trừ stock
Tạo Order
Commit
Nếu lỗi → rollback