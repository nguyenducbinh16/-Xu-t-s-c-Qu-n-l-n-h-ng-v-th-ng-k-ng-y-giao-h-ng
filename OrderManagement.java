import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class OrderManagement {

    public static void main(String[] args) {
        // Khởi tạo danh sách 5 đơn hàng
        List<Order> orders = new ArrayList<>();

        orders.add(new Order(1, "Nguyễn Văn An", LocalDate.of(2025, 3, 10), LocalDate.of(2025, 3, 15)));
        orders.add(new Order(2, "Trần Thị Bình", LocalDate.of(2025, 3, 12), null));           // Chưa giao
        orders.add(new Order(3, "Lê Văn Cường", LocalDate.of(2025, 3, 15), LocalDate.of(2025, 3, 20)));
        orders.add(new Order(4, "Phạm Thị Dung", LocalDate.of(2025, 3, 17), null));           // Chưa giao
        orders.add(new Order(5, "Hoàng Văn Em", LocalDate.of(2025, 3, 18), LocalDate.of(2025, 3, 22)));

        System.out.println("=== QUẢN LÝ ĐƠN HÀNG ===\n");

        // 1. Liệt kê tất cả đơn hàng
        System.out.println("1. TẤT CẢ ĐƠN HÀNG:");
        printOrders(orders);

        // 2. Liệt kê đơn hàng đã giao
        System.out.println("\n2. ĐƠN HÀNG ĐÃ ĐƯỢC GIAO:");
        List<Order> deliveredOrders = orders.stream()
                .filter(order -> order.getDeliveryDate().isPresent())
                .collect(Collectors.toList());
        printOrders(deliveredOrders);

        // 3. Liệt kê đơn hàng chưa giao
        System.out.println("\n3. ĐƠN HÀNG CHƯA ĐƯỢC GIAO:");
        List<Order> notDeliveredOrders = orders.stream()
                .filter(order -> order.getDeliveryDate().isEmpty())
                .collect(Collectors.toList());
        printOrders(notDeliveredOrders);

        // 4. Đếm số đơn hàng đã giao trong khoảng thời gian 2025-03-17 đến 2025-03-23
        System.out.println("\n4. THỐNG KÊ ĐƠN HÀNG ĐÃ GIAO TRONG KHOẢNG 17/03/2025 - 23/03/2025:");
        long countDeliveredInPeriod = orders.stream()
                .filter(order -> order.getDeliveryDate().isPresent())
                .filter(order -> {
                    LocalDate delivery = order.getDeliveryDate().get();
                    return !delivery.isBefore(LocalDate.of(2025, 3, 17)) &&
                            !delivery.isAfter(LocalDate.of(2025, 3, 23));
                })
                .count();

        System.out.println("Số đơn hàng đã giao trong khoảng thời gian: " + countDeliveredInPeriod);

        // 5. In thông tin chi tiết tất cả đơn hàng
        System.out.println("\n5. CHI TIẾT TẤT CẢ ĐƠN HÀNG:");
        orders.forEach(order -> System.out.println(order.toDisplayString()));
    }

    // Hàm hỗ trợ in danh sách đơn hàng
    private static void printOrders(List<Order> orderList) {
        if (orderList.isEmpty()) {
            System.out.println("Không có đơn hàng nào.");
            return;
        }
        orderList.forEach(order -> System.out.println(order.toDisplayString()));
    }
}