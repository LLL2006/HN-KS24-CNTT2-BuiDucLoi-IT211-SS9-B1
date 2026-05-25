# Phân tích tác hại của System.out.println() trên Production

- Không lưu trữ log lâu dài:
  Khi server restart hoặc crash, toàn bộ thông tin log từ System.out.println() sẽ mất, gây khó khăn cho việc truy vết lỗi.

- Không phân loại được mức độ log:
  System.out.println() không hỗ trợ các cấp độ log như INFO, WARN, ERROR nên khó giám sát và phân tích hệ thống.

- Không hỗ trợ quản lý log chuyên nghiệp:
  Không thể ghi log ra file, xoay vòng log (log rotation), tìm kiếm tập trung hoặc tích hợp với các hệ thống monitoring như ELK/Splunk.