nếu không có Transaction, khi bước "Hoàn kho" bị lỗi (ví dụ: order.getProductId() trả về null),
đơn hàng vẫn bị đổi trạng thái thành "CANCELLED" vì hibernate sẽ chạy auto-commit 

THiệt hại : Đơn bị huỷ nhưng kho không được hoàn,Dũ liệu sai lệch với thực tế